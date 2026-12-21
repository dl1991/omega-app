package com.openminis.app.provider;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: LLMProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/channels/ChannelResult;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.provider.LLMProviderKt$withIdleTimeout$1$1$result$1", f = "LLMProvider.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {})
final class LLMProviderKt$withIdleTimeout$1$1$result$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChannelResult<? extends T>>, Object> {
    final /* synthetic */ ReceiveChannel<T> $channel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LLMProviderKt$withIdleTimeout$1$1$result$1(ReceiveChannel<? extends T> receiveChannel, Continuation<? super LLMProviderKt$withIdleTimeout$1$1$result$1> continuation) {
        super(2, continuation);
        this.$channel = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LLMProviderKt$withIdleTimeout$1$1$result$1(this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChannelResult<? extends T>> continuation) {
        return ((LLMProviderKt$withIdleTimeout$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object holder;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objMo14685receiveCatchingJP2dKIU = this.$channel.mo14685receiveCatchingJP2dKIU(this);
                if (objMo14685receiveCatchingJP2dKIU == coroutine_suspended) {
                    return coroutine_suspended;
                }
                holder = objMo14685receiveCatchingJP2dKIU;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                holder = ((ChannelResult) $result).getHolder();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ChannelResult.m14693boximpl(holder);
    }
}
