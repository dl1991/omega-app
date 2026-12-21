package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import java.io.Closeable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: OpenRouterAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001aT\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"signInWithOpenRouter", "", "auth", "Lcom/mibot/core/oauth/OpenRouterAuth;", "openBrowser", "Lkotlin/Function1;", "", "page", "Lcom/mibot/core/oauth/AccountSignInException;", "timeoutMs", "", "finishTimeoutMs", "(Lcom/mibot/core/oauth/OpenRouterAuth;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OpenRouterAuthKt {

    /* JADX INFO: renamed from: com.mibot.core.oauth.OpenRouterAuthKt$signInWithOpenRouter$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenRouterAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.OpenRouterAuthKt", f = "OpenRouterAuth.kt", i = {0}, l = {127}, m = "signInWithOpenRouter", n = {"outcome"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenRouterAuthKt.signInWithOpenRouter(null, null, null, 0L, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0 A[Catch: all -> 0x00d8, TRY_ENTER, TryCatch #1 {all -> 0x00d8, blocks: (B:24:0x00a9, B:28:0x00c0, B:29:0x00d7, B:20:0x009f), top: B:42:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object signInWithOpenRouter(final OpenRouterAuth auth, Function1<? super String, Unit> function1, Function1<? super AccountSignInException, String> function2, long timeoutMs, long finishTimeoutMs, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Closeable closeable;
        Object objAwait;
        Ref.ObjectRef outcome;
        Closeable closeable2;
        Throwable th;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Ref.ObjectRef outcome2 = new Ref.ObjectRef();
                LoopbackCallback loopbackCallbackOpen$default = LoopbackCallback.Companion.open$default(LoopbackCallback.INSTANCE, 0, 1, null);
                try {
                    LoopbackCallback cb = loopbackCallbackOpen$default;
                    final OpenRouterAttempt attempt = auth.newAttempt(cb.redirectUri("localhost"));
                    function1.invoke(auth.authorizeUrl(attempt));
                    Function1<? super Map<String, String>, Boolean> function3 = new Function1() { // from class: com.mibot.core.oauth.OpenRouterAuthKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(OpenRouterAuthKt.signInWithOpenRouter$lambda$1$lambda$0(auth, attempt, (Map) obj));
                        }
                    };
                    OpenRouterAuthKt$signInWithOpenRouter$2$2 openRouterAuthKt$signInWithOpenRouter$2$2 = new OpenRouterAuthKt$signInWithOpenRouter$2$2(finishTimeoutMs, outcome2, function2, auth, attempt, null);
                    anonymousClass2.L$0 = outcome2;
                    anonymousClass2.L$1 = loopbackCallbackOpen$default;
                    anonymousClass2.label = 1;
                    closeable = loopbackCallbackOpen$default;
                    try {
                        objAwait = cb.await(timeoutMs, function3, openRouterAuthKt$signInWithOpenRouter$2$2, anonymousClass2);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        outcome = outcome2;
                        if (((Map) objAwait) != null) {
                            throw new AccountSignInException(AccountSignInFailure.TimedOut, null, null, 6, null);
                        }
                        CloseableKt.closeFinally(closeable, null);
                        T t = outcome.element;
                        Intrinsics.checkNotNull(t);
                        Object value = ((Result) t).getValue();
                        ResultKt.throwOnFailure(value);
                        return value;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable2 = closeable;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(closeable2, th);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    closeable = loopbackCallbackOpen$default;
                    closeable2 = closeable;
                    th = th;
                    throw th;
                }
            case 1:
                closeable2 = (Closeable) anonymousClass2.L$1;
                outcome = (Ref.ObjectRef) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    closeable = closeable2;
                    objAwait = $result;
                    if (((Map) objAwait) != null) {
                        throw new AccountSignInException(AccountSignInFailure.TimedOut, null, null, 6, null);
                    }
                    CloseableKt.closeFinally(closeable, null);
                    T t2 = outcome.element;
                    Intrinsics.checkNotNull(t2);
                    Object value2 = ((Result) t2).getValue();
                    ResultKt.throwOnFailure(value2);
                    return value2;
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object signInWithOpenRouter$default(OpenRouterAuth openRouterAuth, Function1 function1, Function1 function2, long j, long j2, Continuation continuation, int i, Object obj) {
        long j3;
        long j4;
        if ((i & 8) == 0) {
            j3 = j;
        } else {
            j3 = 300000;
        }
        if ((i & 16) == 0) {
            j4 = j2;
        } else {
            j4 = 20000;
        }
        return signInWithOpenRouter(openRouterAuth, function1, function2, j3, j4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean signInWithOpenRouter$lambda$1$lambda$0(OpenRouterAuth $auth, OpenRouterAttempt $attempt, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $auth.accepts(it, $attempt);
    }
}
