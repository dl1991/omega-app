package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Interaction.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/run/Interaction;", "", "publish", "Lcom/mibot/core/run/DeliveryState;", "ask", "Lcom/mibot/core/run/Delivery$Ask;", "(Lcom/mibot/core/run/Delivery$Ask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolved", "", "askId", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Interaction {
    Object publish(Delivery.Ask ask, Continuation<? super DeliveryState> continuation);

    void resolved(String askId);
}
