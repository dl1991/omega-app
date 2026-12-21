package com.mibot.core.oauth;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OpenRouterAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.oauth.OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1", f = "OpenRouterAuth.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
final class OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ OpenRouterAttempt $attempt;
    final /* synthetic */ OpenRouterAuth $auth;
    final /* synthetic */ Map<String, String> $params;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1(OpenRouterAuth openRouterAuth, Map<String, String> map, OpenRouterAttempt openRouterAttempt, Continuation<? super OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1> continuation) {
        super(2, continuation);
        this.$auth = openRouterAuth;
        this.$params = map;
        this.$attempt = openRouterAttempt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1(this.$auth, this.$params, this.$attempt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((OpenRouterAuthKt$signInWithOpenRouter$2$2$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws AccountSignInException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objExchange = this.$auth.exchange(this.$auth.readCallback(this.$params, this.$attempt), this.$attempt, this);
                return objExchange == coroutine_suspended ? coroutine_suspended : objExchange;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
