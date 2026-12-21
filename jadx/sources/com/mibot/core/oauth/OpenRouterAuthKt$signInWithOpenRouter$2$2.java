package com.mibot.core.oauth;

import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: OpenRouterAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "params", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.oauth.OpenRouterAuthKt$signInWithOpenRouter$2$2", f = "OpenRouterAuth.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
final class OpenRouterAuthKt$signInWithOpenRouter$2$2 extends SuspendLambda implements Function2<Map<String, ? extends String>, Continuation<? super String>, Object> {
    final /* synthetic */ OpenRouterAttempt $attempt;
    final /* synthetic */ OpenRouterAuth $auth;
    final /* synthetic */ long $finishTimeoutMs;
    final /* synthetic */ Ref.ObjectRef<Result<String>> $outcome;
    final /* synthetic */ Function1<AccountSignInException, String> $page;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OpenRouterAuthKt$signInWithOpenRouter$2$2(long j, Ref.ObjectRef<Result<String>> objectRef, Function1<? super AccountSignInException, String> function1, OpenRouterAuth openRouterAuth, OpenRouterAttempt openRouterAttempt, Continuation<? super OpenRouterAuthKt$signInWithOpenRouter$2$2> continuation) {
        super(2, continuation);
        this.$finishTimeoutMs = j;
        this.$outcome = objectRef;
        this.$page = function1;
        this.$auth = openRouterAuth;
        this.$attempt = openRouterAttempt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenRouterAuthKt$signInWithOpenRouter$2$2 openRouterAuthKt$signInWithOpenRouter$2$2 = new OpenRouterAuthKt$signInWithOpenRouter$2$2(this.$finishTimeoutMs, this.$outcome, this.$page, this.$auth, this.$attempt, continuation);
        openRouterAuthKt$signInWithOpenRouter$2$2.L$0 = obj;
        return openRouterAuthKt$signInWithOpenRouter$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends String> map, Continuation<? super String> continuation) {
        return invoke2((Map<String, String>) map, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Map<String, String> map, Continuation<? super String> continuation) {
        return ((OpenRouterAuthKt$signInWithOpenRouter$2$2) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.Result] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Map params = (Map) this.L$0;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    Object objWithTimeout = TimeoutKt.withTimeout(this.$finishTimeoutMs, new OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1(this.$auth, params, this.$attempt, null), this);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithTimeout;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m13175constructorimpl($result);
            } catch (AccountSignInException e) {
                $result = e;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m13175constructorimpl(ResultKt.createFailure((Throwable) $result));
            } catch (TimeoutCancellationException e2) {
                $result = e2;
                $result = $result;
                Result.Companion companion3 = Result.INSTANCE;
                $result = Result.m13175constructorimpl(ResultKt.createFailure(new AccountSignInException(AccountSignInFailure.Network, "timeout", (Throwable) $result)));
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
                $result = e4;
                $result = $result;
                Result.Companion companion4 = Result.INSTANCE;
                $result = Result.m13175constructorimpl(ResultKt.createFailure(new AccountSignInException(AccountSignInFailure.Network, null, (Throwable) $result, 2, null)));
            }
        } catch (AccountSignInException e5) {
            $result = e5;
        } catch (TimeoutCancellationException e6) {
            $result = e6;
        } catch (CancellationException e7) {
            throw e7;
        } catch (Exception e8) {
            $result = e8;
        }
        this.$outcome.element = Result.m13174boximpl($result);
        return this.$page.invoke((AccountSignInException) Result.m13178exceptionOrNullimpl($result));
    }
}
