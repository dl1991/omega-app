package com.mibot.cap.phone.shell.adb;

import android.net.nsd.NsdServiceInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/net/nsd/NsdServiceInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2$info$1", f = "NsdAdbServiceFinder.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
final class NsdAdbServiceFinder$findPorts$2$info$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NsdServiceInfo>, Object> {
    final /* synthetic */ Channel<NsdServiceInfo> $services;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NsdAdbServiceFinder$findPorts$2$info$1(Channel<NsdServiceInfo> channel, Continuation<? super NsdAdbServiceFinder$findPorts$2$info$1> continuation) {
        super(2, continuation);
        this.$services = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NsdAdbServiceFinder$findPorts$2$info$1(this.$services, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NsdServiceInfo> continuation) {
        return ((NsdAdbServiceFinder$findPorts$2$info$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object holder;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object obj = this.$services.mo14685receiveCatchingJP2dKIU(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                holder = obj;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                holder = ((ChannelResult) $result).getHolder();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ChannelResult.m14698getOrNullimpl(holder);
    }
}
