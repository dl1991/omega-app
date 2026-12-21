package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Outbox.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/run/DeliveryRecord;", "", "peer", "Lcom/mibot/core/run/ChannelPeer;", "delivery", "Lcom/mibot/core/run/Delivery;", "state", "Lcom/mibot/core/run/DeliveryState;", "<init>", "(Lcom/mibot/core/run/ChannelPeer;Lcom/mibot/core/run/Delivery;Lcom/mibot/core/run/DeliveryState;)V", "getPeer", "()Lcom/mibot/core/run/ChannelPeer;", "getDelivery", "()Lcom/mibot/core/run/Delivery;", "getState", "()Lcom/mibot/core/run/DeliveryState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeliveryRecord {
    private final Delivery delivery;
    private final ChannelPeer peer;
    private final DeliveryState state;

    public static /* synthetic */ DeliveryRecord copy$default(DeliveryRecord deliveryRecord, ChannelPeer channelPeer, Delivery delivery, DeliveryState deliveryState, int i, Object obj) {
        if ((i & 1) != 0) {
            channelPeer = deliveryRecord.peer;
        }
        if ((i & 2) != 0) {
            delivery = deliveryRecord.delivery;
        }
        if ((i & 4) != 0) {
            deliveryState = deliveryRecord.state;
        }
        return deliveryRecord.copy(channelPeer, delivery, deliveryState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChannelPeer getPeer() {
        return this.peer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Delivery getDelivery() {
        return this.delivery;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeliveryState getState() {
        return this.state;
    }

    public final DeliveryRecord copy(ChannelPeer peer, Delivery delivery, DeliveryState state) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Intrinsics.checkNotNullParameter(state, "state");
        return new DeliveryRecord(peer, delivery, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryRecord)) {
            return false;
        }
        DeliveryRecord deliveryRecord = (DeliveryRecord) other;
        return Intrinsics.areEqual(this.peer, deliveryRecord.peer) && Intrinsics.areEqual(this.delivery, deliveryRecord.delivery) && this.state == deliveryRecord.state;
    }

    public int hashCode() {
        return (((this.peer.hashCode() * 31) + this.delivery.hashCode()) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "DeliveryRecord(peer=" + this.peer + ", delivery=" + this.delivery + ", state=" + this.state + ")";
    }

    public DeliveryRecord(ChannelPeer peer, Delivery delivery, DeliveryState state) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Intrinsics.checkNotNullParameter(state, "state");
        this.peer = peer;
        this.delivery = delivery;
        this.state = state;
    }

    public final Delivery getDelivery() {
        return this.delivery;
    }

    public final ChannelPeer getPeer() {
        return this.peer;
    }

    public final DeliveryState getState() {
        return this.state;
    }
}
