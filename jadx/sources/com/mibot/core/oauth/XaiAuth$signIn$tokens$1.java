package com.mibot.core.oauth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: XaiAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/oauth/DevicePoll;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.oauth.XaiAuth$signIn$tokens$1", f = "XaiAuth.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
final class XaiAuth$signIn$tokens$1 extends SuspendLambda implements Function2<String, Continuation<? super DevicePoll>, Object> {
    final /* synthetic */ DeviceCodeClient $client;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XaiAuth$signIn$tokens$1(DeviceCodeClient deviceCodeClient, Continuation<? super XaiAuth$signIn$tokens$1> continuation) {
        super(2, continuation);
        this.$client = deviceCodeClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$1 = new XaiAuth$signIn$tokens$1(this.$client, continuation);
        xaiAuth$signIn$tokens$1.L$0 = obj;
        return xaiAuth$signIn$tokens$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super DevicePoll> continuation) {
        return ((XaiAuth$signIn$tokens$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws AccountSignInException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String it = (String) this.L$0;
                this.label = 1;
                Object objPoll = this.$client.poll(it, this);
                return objPoll == coroutine_suspended ? coroutine_suspended : objPoll;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
