package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Interaction.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/run/ChannelInteraction;", "Lcom/mibot/core/run/Interaction;", "outbox", "Lcom/mibot/core/run/Outbox;", "channel", "Lcom/mibot/core/run/Channel;", "peer", "Lcom/mibot/core/run/ChannelPeer;", "<init>", "(Lcom/mibot/core/run/Outbox;Lcom/mibot/core/run/Channel;Lcom/mibot/core/run/ChannelPeer;)V", "publish", "Lcom/mibot/core/run/DeliveryState;", "ask", "Lcom/mibot/core/run/Delivery$Ask;", "(Lcom/mibot/core/run/Delivery$Ask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolved", "", "askId", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelInteraction implements Interaction {
    private final Channel channel;
    private final Outbox outbox;
    private final ChannelPeer peer;

    /* JADX INFO: renamed from: com.mibot.core.run.ChannelInteraction$publish$1, reason: invalid class name */
    /* JADX INFO: compiled from: Interaction.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.run.ChannelInteraction", f = "Interaction.kt", i = {}, l = {20}, m = "publish", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelInteraction.this.publish(null, this);
        }
    }

    public ChannelInteraction(Outbox outbox, Channel channel, ChannelPeer peer) {
        Intrinsics.checkNotNullParameter(outbox, "outbox");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(peer, "peer");
        this.outbox = outbox;
        this.channel = channel;
        this.peer = peer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.run.Interaction
    public Object publish(Delivery.Ask ask, Continuation<? super DeliveryState> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objDeliver;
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
                anonymousClass1.label = 1;
                objDeliver = this.outbox.deliver(this.channel, this.peer, ask, anonymousClass1);
                if (objDeliver == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objDeliver = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((DeliveryRecord) objDeliver).getState();
    }

    @Override // com.mibot.core.run.Interaction
    public void resolved(String askId) {
        Intrinsics.checkNotNullParameter(askId, "askId");
    }
}
