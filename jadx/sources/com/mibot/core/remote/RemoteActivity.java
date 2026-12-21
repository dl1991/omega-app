package com.mibot.core.remote;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteHost.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/remote/RemoteActivity;", "", "recentClients", "", "lastRequestAtMs", "", "<init>", "(ILjava/lang/Long;)V", "getRecentClients", "()I", "getLastRequestAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(ILjava/lang/Long;)Lcom/mibot/core/remote/RemoteActivity;", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteActivity {
    private final Long lastRequestAtMs;
    private final int recentClients;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteActivity() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RemoteActivity copy$default(RemoteActivity remoteActivity, int i, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = remoteActivity.recentClients;
        }
        if ((i2 & 2) != 0) {
            l = remoteActivity.lastRequestAtMs;
        }
        return remoteActivity.copy(i, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRecentClients() {
        return this.recentClients;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getLastRequestAtMs() {
        return this.lastRequestAtMs;
    }

    public final RemoteActivity copy(int recentClients, Long lastRequestAtMs) {
        return new RemoteActivity(recentClients, lastRequestAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteActivity)) {
            return false;
        }
        RemoteActivity remoteActivity = (RemoteActivity) other;
        return this.recentClients == remoteActivity.recentClients && Intrinsics.areEqual(this.lastRequestAtMs, remoteActivity.lastRequestAtMs);
    }

    public int hashCode() {
        return (Integer.hashCode(this.recentClients) * 31) + (this.lastRequestAtMs == null ? 0 : this.lastRequestAtMs.hashCode());
    }

    public String toString() {
        return "RemoteActivity(recentClients=" + this.recentClients + ", lastRequestAtMs=" + this.lastRequestAtMs + ")";
    }

    public RemoteActivity(int recentClients, Long lastRequestAtMs) {
        this.recentClients = recentClients;
        this.lastRequestAtMs = lastRequestAtMs;
    }

    public /* synthetic */ RemoteActivity(int i, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : l);
    }

    public final Long getLastRequestAtMs() {
        return this.lastRequestAtMs;
    }

    public final int getRecentClients() {
        return this.recentClients;
    }
}
