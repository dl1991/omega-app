package com.mibot.core.run;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0014\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/run/Channel;", "", "id", "", "getId", "()Ljava/lang/String;", "confirms", "", "getConfirms", "()Z", "isAlive", "peer", "Lcom/mibot/core/run/ChannelPeer;", RootControl.KEY_START, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "sink", "Lcom/mibot/core/run/ChannelInputSink;", "acknowledge", "", "messageId", "send", "Lcom/mibot/core/run/SendOutcome;", "delivery", "Lcom/mibot/core/run/Delivery;", "(Lcom/mibot/core/run/ChannelPeer;Lcom/mibot/core/run/Delivery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Channel {
    void acknowledge(String messageId);

    boolean getConfirms();

    String getId();

    boolean isAlive(ChannelPeer peer);

    Object send(ChannelPeer channelPeer, Delivery delivery, Continuation<? super SendOutcome> continuation);

    AutoCloseable start(ChannelInputSink sink);

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isAlive(Channel $this, ChannelPeer peer) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            return true;
        }

        public static void acknowledge(Channel $this, String messageId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
        }
    }
}
