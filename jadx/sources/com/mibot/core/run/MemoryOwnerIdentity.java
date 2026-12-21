package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/run/MemoryOwnerIdentity;", "Lcom/mibot/core/run/OwnerIdentity;", "<init>", "()V", "owners", "", "Lkotlin/Pair;", "", "bind", "", "peer", "Lcom/mibot/core/run/ChannelPeer;", "unbind", "isOwner", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryOwnerIdentity implements OwnerIdentity {
    private final Set<Pair<String, String>> owners = new LinkedHashSet();

    public final synchronized void bind(ChannelPeer peer) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        this.owners.add(TuplesKt.to(peer.getChannelId(), peer.getPeerId()));
    }

    public final synchronized void unbind(ChannelPeer peer) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        this.owners.remove(TuplesKt.to(peer.getChannelId(), peer.getPeerId()));
    }

    @Override // com.mibot.core.run.OwnerIdentity
    public synchronized boolean isOwner(ChannelPeer peer) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        return this.owners.contains(TuplesKt.to(peer.getChannelId(), peer.getPeerId()));
    }
}
