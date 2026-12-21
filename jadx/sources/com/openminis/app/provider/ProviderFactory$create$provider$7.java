package com.openminis.app.provider;

import com.openminis.app.auth.CopilotOAuthManager;
import com.openminis.app.data.model.LLMError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ProviderFactory.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.provider.ProviderFactory$create$provider$7", f = "ProviderFactory.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
final class ProviderFactory$create$provider$7 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ CopilotOAuthManager $oauthManager;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderFactory$create$provider$7(CopilotOAuthManager copilotOAuthManager, Continuation<? super ProviderFactory$create$provider$7> continuation) {
        super(1, continuation);
        this.$oauthManager = copilotOAuthManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ProviderFactory$create$provider$7(this.$oauthManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((ProviderFactory$create$provider$7) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws LLMError.InvalidApiKey {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objValidAccessToken = this.$oauthManager.validAccessToken(this);
                if (objValidAccessToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objValidAccessToken;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object $result2 = (String) $result;
        if ($result2 != null) {
            return $result2;
        }
        throw new LLMError.InvalidApiKey(null, 1, null);
    }
}
