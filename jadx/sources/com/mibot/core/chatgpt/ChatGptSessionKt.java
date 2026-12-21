package com.mibot.core.chatgpt;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.oauth.LoopbackCallback;
import com.mibot.core.observation.ObservationKt;
import java.io.Closeable;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0094\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0086@¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u001c\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\tH\u0082@¢\u0006\u0002\u0010\u0019\u001a^\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0082@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"signInWithChatGpt", "Lcom/mibot/core/chatgpt/ChatGptSession;", "auth", "Lcom/mibot/core/chatgpt/ChatGptAuth;", "hostId", "", "clientId", "previous", "openBrowser", "Lkotlin/Function1;", "", "onRegistered", "page", "Lcom/mibot/core/chatgpt/SignInException;", "timeoutMs", "", "finishTimeoutMs", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "(Lcom/mibot/core/chatgpt/ChatGptAuth;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/chatgpt/ChatGptSession;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishSignIn", "Lkotlin/Result;", "block", "Lkotlin/coroutines/Continuation;", "", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeSignIn", "params", "", "attempt", "Lcom/mibot/core/chatgpt/SignInAttempt;", "(Lcom/mibot/core/chatgpt/ChatGptAuth;Ljava/util/Map;Lcom/mibot/core/chatgpt/SignInAttempt;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatGptSessionKt {

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptSessionKt$completeSignIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptSessionKt", f = "ChatGptSession.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {150, TarConstants.LF_OFFSET}, m = "completeSignIn", n = {"auth", "attempt", MainScreenWatch.KEY_NOW, "issued", MainScreenWatch.KEY_NOW, "issued", "tokens", "idToken"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptSessionKt.completeSignIn(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptSessionKt$finishSignIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptSessionKt", f = "ChatGptSession.kt", i = {0}, l = {129}, m = "finishSignIn", n = {"timeoutMs"}, s = {"J$0"})
    static final class C12141 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C12141(Continuation<? super C12141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objFinishSignIn = ChatGptSessionKt.finishSignIn(0L, null, this);
            return objFinishSignIn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishSignIn : Result.m13174boximpl(objFinishSignIn);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptSessionKt$signInWithChatGpt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptSessionKt", f = "ChatGptSession.kt", i = {0}, l = {118}, m = "signInWithChatGpt", n = {"outcome"}, s = {"L$0"})
    static final class C12151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12151(Continuation<? super C12151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptSessionKt.signInWithChatGpt(null, null, null, null, null, null, null, 0L, 0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:21:0x0081, B:23:0x0087, B:33:0x00a2, B:36:0x00ac), top: B:74:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117 A[Catch: all -> 0x0133, TRY_ENTER, TryCatch #2 {all -> 0x0133, blocks: (B:50:0x0100, B:54:0x0117, B:55:0x0132), top: B:70:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object signInWithChatGpt(ChatGptAuth auth, String str, String clientId, ChatGptSession previous, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super SignInException, String> function3, long timeoutMs, long finishTimeoutMs, Function0<Long> function0, Continuation<? super ChatGptSession> continuation) {
        C12151 c12151;
        Throwable th;
        Closeable closeable;
        ChatGptSession hint;
        String idToken;
        String email;
        Ref.ObjectRef outcome;
        if (continuation instanceof C12151) {
            c12151 = (C12151) continuation;
            if ((c12151.label & Integer.MIN_VALUE) != 0) {
                c12151.label -= Integer.MIN_VALUE;
            } else {
                c12151 = new C12151(continuation);
            }
        } else {
            c12151 = new C12151(continuation);
        }
        C12151 c12152 = c12151;
        Object $result = c12152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12152.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Ref.ObjectRef outcome2 = new Ref.ObjectRef();
                LoopbackCallback loopbackCallbackOpen$default = LoopbackCallback.Companion.open$default(LoopbackCallback.INSTANCE, 0, 1, null);
                try {
                    LoopbackCallback cb = loopbackCallbackOpen$default;
                    final SignInAttempt attempt = auth.newAttempt(cb.getRedirectUri());
                    if (previous == null) {
                        hint = null;
                        if (hint != null) {
                            idToken = hint.getIdToken();
                        } else {
                            idToken = null;
                        }
                        if (previous != null) {
                            email = null;
                        } else {
                            email = null;
                        }
                        function1.invoke(auth.authorizeUrl(attempt, clientId, str, idToken, email));
                        Function1<? super Map<String, String>, Boolean> function4 = new Function1() { // from class: com.mibot.core.chatgpt.ChatGptSessionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ChatGptSessionKt.signInWithChatGpt$lambda$3$lambda$2(attempt, (Map) obj));
                            }
                        };
                        ChatGptSessionKt$signInWithChatGpt$3$3 chatGptSessionKt$signInWithChatGpt$3$3 = new ChatGptSessionKt$signInWithChatGpt$3$3(finishTimeoutMs, outcome2, function3, auth, attempt, clientId, function2, function0, null);
                        c12152.L$0 = outcome2;
                        c12152.L$1 = loopbackCallbackOpen$default;
                        c12152.label = 1;
                        $result = cb.await(timeoutMs, function4, chatGptSessionKt$signInWithChatGpt$3$3, c12152);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        closeable = loopbackCallbackOpen$default;
                        outcome = outcome2;
                        if (((Map) $result) == null) {
                            throw new SignInException(SignInFailure.TimedOut, null, null, null, 14, null);
                        }
                        CloseableKt.closeFinally(closeable, null);
                        T t = outcome.element;
                        Intrinsics.checkNotNull(t);
                        Object value = ((Result) t).getValue();
                        ResultKt.throwOnFailure(value);
                        return value;
                    }
                    try {
                        if (previous.getSignedIn() && Intrinsics.areEqual(previous.getClientId(), clientId)) {
                            hint = previous;
                        } else {
                            hint = null;
                        }
                        if (hint != null) {
                            idToken = hint.getIdToken();
                        } else {
                            idToken = null;
                        }
                        if (previous != null || (email = previous.getEmail()) == null) {
                            email = null;
                        } else if ((clientId != null ? 1 : 0) == 0) {
                            email = null;
                        }
                        try {
                            function1.invoke(auth.authorizeUrl(attempt, clientId, str, idToken, email));
                            Function1<? super Map<String, String>, Boolean> function5 = new Function1() { // from class: com.mibot.core.chatgpt.ChatGptSessionKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(ChatGptSessionKt.signInWithChatGpt$lambda$3$lambda$2(attempt, (Map) obj));
                                }
                            };
                            ChatGptSessionKt$signInWithChatGpt$3$3 chatGptSessionKt$signInWithChatGpt$3$4 = new ChatGptSessionKt$signInWithChatGpt$3$3(finishTimeoutMs, outcome2, function3, auth, attempt, clientId, function2, function0, null);
                            c12152.L$0 = outcome2;
                            c12152.L$1 = loopbackCallbackOpen$default;
                            c12152.label = 1;
                            $result = cb.await(timeoutMs, function5, chatGptSessionKt$signInWithChatGpt$3$4, c12152);
                            if ($result == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            closeable = loopbackCallbackOpen$default;
                            outcome = outcome2;
                            try {
                                if (((Map) $result) == null) {
                                    throw new SignInException(SignInFailure.TimedOut, null, null, null, 14, null);
                                }
                                CloseableKt.closeFinally(closeable, null);
                                T t2 = outcome.element;
                                Intrinsics.checkNotNull(t2);
                                Object value2 = ((Result) t2).getValue();
                                ResultKt.throwOnFailure(value2);
                                return value2;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = loopbackCallbackOpen$default;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        closeable = loopbackCallbackOpen$default;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    closeable = loopbackCallbackOpen$default;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(closeable, th);
                    throw th6;
                }
            case 1:
                closeable = (Closeable) c12152.L$1;
                outcome = (Ref.ObjectRef) c12152.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    if (((Map) $result) == null) {
                        throw new SignInException(SignInFailure.TimedOut, null, null, null, 14, null);
                    }
                    CloseableKt.closeFinally(closeable, null);
                    T t3 = outcome.element;
                    Intrinsics.checkNotNull(t3);
                    Object value3 = ((Result) t3).getValue();
                    ResultKt.throwOnFailure(value3);
                    return value3;
                } catch (Throwable th7) {
                    th = th7;
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptSessionKt$signInWithChatGpt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C12162 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C12162 INSTANCE = new C12162();

        C12162() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean signInWithChatGpt$lambda$3$lambda$2(SignInAttempt $attempt, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.get("state"), $attempt.getState());
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptSessionKt$finishSignIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/chatgpt/ChatGptSession;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptSessionKt$finishSignIn$2", f = "ChatGptSession.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatGptSession>, Object> {
        final /* synthetic */ Function1<Continuation<? super ChatGptSession>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super ChatGptSession>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatGptSession> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super ChatGptSession>, Object> function1 = this.$block;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object finishSignIn(long timeoutMs, Function1<? super Continuation<? super ChatGptSession>, ? extends Object> function1, Continuation<? super Result<ChatGptSession>> continuation) {
        C12141 c12141;
        Object objWithTimeout;
        if (continuation instanceof C12141) {
            c12141 = (C12141) continuation;
            if ((c12141.label & Integer.MIN_VALUE) != 0) {
                c12141.label -= Integer.MIN_VALUE;
            } else {
                c12141 = new C12141(continuation);
            }
        } else {
            c12141 = new C12141(continuation);
        }
        Object $result = c12141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12141.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.INSTANCE;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
                    c12141.J$0 = timeoutMs;
                    c12141.label = 1;
                    objWithTimeout = TimeoutKt.withTimeout(timeoutMs, anonymousClass2, c12141);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    timeoutMs = c12141.J$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeout = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Result.m13175constructorimpl(objWithTimeout);
        } catch (SignInException e) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(e));
        } catch (TimeoutCancellationException e2) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(new SignInException(SignInFailure.Network, "no answer in " + (timeoutMs / ((long) 1000)) + "s", e2, null, 8, null)));
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            Result.Companion companion4 = Result.INSTANCE;
            SignInFailure signInFailure = SignInFailure.Network;
            String message = e4.getMessage();
            if (message == null) {
                message = "";
            }
            return Result.m13175constructorimpl(ResultKt.createFailure(new SignInException(signInFailure, message, e4, null, 8, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:43:0x013e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0142  */
    /* JADX WARN: Code duplicated, block: B:47:0x0153  */
    /* JADX WARN: Code duplicated, block: B:48:0x0155  */
    /* JADX WARN: Code duplicated, block: B:51:0x0169  */
    /* JADX WARN: Code duplicated, block: B:53:0x016f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object completeSignIn(ChatGptAuth chatGptAuth, Map<String, String> map, SignInAttempt signInAttempt, String clientId, Function1<? super String, Unit> function1, Function0<Long> function0, Continuation<? super ChatGptSession> continuation) throws SignInException {
        AnonymousClass1 anonymousClass1;
        ChatGptAuth auth;
        SignInAttempt attempt;
        Function0<Long> function2;
        Object objExchange;
        String issued;
        TokenResult r;
        String message;
        String str;
        TokenSet tokens;
        String idToken;
        Object objVerifyIdToken;
        String issued2;
        String idToken2;
        IdClaims who;
        String refreshToken;
        String str2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                auth = chatGptAuth;
                attempt = signInAttempt;
                function2 = function0;
                Pair<String, String> callback = auth.readCallback(map, attempt, clientId);
                String code = callback.component1();
                String issued3 = callback.component2();
                if (!Intrinsics.areEqual(issued3, clientId)) {
                    function1.invoke(issued3);
                }
                anonymousClass1.L$0 = auth;
                anonymousClass1.L$1 = attempt;
                anonymousClass1.L$2 = function2;
                anonymousClass1.L$3 = issued3;
                anonymousClass1.label = 1;
                objExchange = auth.exchange(issued3, code, attempt, anonymousClass1);
                if (objExchange == coroutine_suspended) {
                    return coroutine_suspended;
                }
                issued = issued3;
                r = (TokenResult) objExchange;
                if (r instanceof TokenResult.Ok) {
                    if (!(r instanceof TokenResult.Rejected)) {
                        throw ChatGptAuth.INSTANCE.rejected((TokenResult.Rejected) r);
                    }
                    if (r instanceof TokenResult.Failed) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SignInFailure signInFailure = SignInFailure.Network;
                    message = ((TokenResult.Failed) r).getError().getMessage();
                    if (message == null) {
                        str = "";
                    } else {
                        str = message;
                    }
                    throw new SignInException(signInFailure, str, ((TokenResult.Failed) r).getError(), null, 8, null);
                }
                tokens = ((TokenResult.Ok) r).getTokens();
                idToken = tokens.getIdToken();
                if (idToken != null) {
                    throw new SignInException(SignInFailure.IdToken, "no id_token", null, null, 12, null);
                }
                String nonce = attempt.getNonce();
                anonymousClass1.L$0 = function2;
                anonymousClass1.L$1 = issued;
                anonymousClass1.L$2 = tokens;
                anonymousClass1.L$3 = idToken;
                anonymousClass1.label = 2;
                objVerifyIdToken = auth.verifyIdToken(idToken, issued, nonce, anonymousClass1);
                if (objVerifyIdToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                issued2 = issued;
                idToken2 = idToken;
                who = (IdClaims) objVerifyIdToken;
                if (!tokens.getScopes().contains(ChatGptAuth.PLAN_SCOPE)) {
                    throw new SignInException(SignInFailure.NoPlanScope, "scope", null, "no_plan_scope", 4, null);
                }
                String sub = who.getSub();
                String email = who.getEmail();
                String accessToken = tokens.getAccessToken();
                refreshToken = tokens.getRefreshToken();
                if (refreshToken == null) {
                    str2 = "";
                } else {
                    str2 = refreshToken;
                }
                return new ChatGptSession(issued2, sub, email, accessToken, str2, idToken2, function2.invoke().longValue() + (tokens.getExpiresInSec() * ((long) 1000)), tokens.getScopes());
            case 1:
                String issued4 = (String) anonymousClass1.L$3;
                Function0<Long> function3 = (Function0) anonymousClass1.L$2;
                attempt = (SignInAttempt) anonymousClass1.L$1;
                auth = (ChatGptAuth) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                function2 = function3;
                issued = issued4;
                objExchange = $result;
                r = (TokenResult) objExchange;
                if (r instanceof TokenResult.Ok) {
                    if (!(r instanceof TokenResult.Rejected)) {
                        throw ChatGptAuth.INSTANCE.rejected((TokenResult.Rejected) r);
                    }
                    if (r instanceof TokenResult.Failed) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SignInFailure signInFailure2 = SignInFailure.Network;
                    message = ((TokenResult.Failed) r).getError().getMessage();
                    if (message == null) {
                        str = "";
                    } else {
                        str = message;
                    }
                    throw new SignInException(signInFailure2, str, ((TokenResult.Failed) r).getError(), null, 8, null);
                }
                tokens = ((TokenResult.Ok) r).getTokens();
                idToken = tokens.getIdToken();
                if (idToken != null) {
                    throw new SignInException(SignInFailure.IdToken, "no id_token", null, null, 12, null);
                }
                String nonce2 = attempt.getNonce();
                anonymousClass1.L$0 = function2;
                anonymousClass1.L$1 = issued;
                anonymousClass1.L$2 = tokens;
                anonymousClass1.L$3 = idToken;
                anonymousClass1.label = 2;
                objVerifyIdToken = auth.verifyIdToken(idToken, issued, nonce2, anonymousClass1);
                if (objVerifyIdToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                issued2 = issued;
                idToken2 = idToken;
                who = (IdClaims) objVerifyIdToken;
                if (!tokens.getScopes().contains(ChatGptAuth.PLAN_SCOPE)) {
                    throw new SignInException(SignInFailure.NoPlanScope, "scope", null, "no_plan_scope", 4, null);
                }
                String sub2 = who.getSub();
                String email2 = who.getEmail();
                String accessToken2 = tokens.getAccessToken();
                refreshToken = tokens.getRefreshToken();
                if (refreshToken == null) {
                    str2 = "";
                } else {
                    str2 = refreshToken;
                }
                return new ChatGptSession(issued2, sub2, email2, accessToken2, str2, idToken2, function2.invoke().longValue() + (tokens.getExpiresInSec() * ((long) 1000)), tokens.getScopes());
            case 2:
                idToken2 = (String) anonymousClass1.L$3;
                tokens = (TokenSet) anonymousClass1.L$2;
                String issued5 = (String) anonymousClass1.L$1;
                Function0<Long> function4 = (Function0) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                issued2 = issued5;
                function2 = function4;
                objVerifyIdToken = $result;
                who = (IdClaims) objVerifyIdToken;
                if (!tokens.getScopes().contains(ChatGptAuth.PLAN_SCOPE)) {
                    throw new SignInException(SignInFailure.NoPlanScope, "scope", null, "no_plan_scope", 4, null);
                }
                String sub3 = who.getSub();
                String email3 = who.getEmail();
                String accessToken3 = tokens.getAccessToken();
                refreshToken = tokens.getRefreshToken();
                if (refreshToken == null) {
                    str2 = "";
                } else {
                    str2 = refreshToken;
                }
                return new ChatGptSession(issued2, sub3, email3, accessToken3, str2, idToken2, function2.invoke().longValue() + (tokens.getExpiresInSec() * ((long) 1000)), tokens.getScopes());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
