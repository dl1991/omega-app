package com.openminis.app.ui.chat;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopLateGuard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\tJ\r\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/LiveTurnGuard;", "", "<init>", "()V", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "live", "Lcom/openminis/app/ui/chat/LiveTurnGuard$Live;", "begin", "", "markAssistant", "", "gen", "assistantId", "", "end", "cancel", "isLive", "", "liveGeneration", "()Ljava/lang/Long;", "liveAssistantId", "acceptsStreamingWrite", "Live", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveTurnGuard {
    public static final int $stable = 8;
    private final AtomicLong generation = new AtomicLong(0);
    private volatile Live live;

    /* JADX INFO: compiled from: StopLateGuard.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/LiveTurnGuard$Live;", "", "generation", "", "assistantId", "", "<init>", "(JLjava/lang/String;)V", "getGeneration", "()J", "getAssistantId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Live {
        private final String assistantId;
        private final long generation;

        public static /* synthetic */ Live copy$default(Live live, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = live.generation;
            }
            if ((i & 2) != 0) {
                str = live.assistantId;
            }
            return live.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAssistantId() {
            return this.assistantId;
        }

        public final Live copy(long generation, String assistantId) {
            return new Live(generation, assistantId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Live)) {
                return false;
            }
            Live live = (Live) other;
            return this.generation == live.generation && Intrinsics.areEqual(this.assistantId, live.assistantId);
        }

        public int hashCode() {
            return (Long.hashCode(this.generation) * 31) + (this.assistantId == null ? 0 : this.assistantId.hashCode());
        }

        public String toString() {
            return "Live(generation=" + this.generation + ", assistantId=" + this.assistantId + ")";
        }

        public Live(long generation, String assistantId) {
            this.generation = generation;
            this.assistantId = assistantId;
        }

        public final String getAssistantId() {
            return this.assistantId;
        }

        public final long getGeneration() {
            return this.generation;
        }
    }

    public final synchronized long begin() {
        long gen;
        gen = this.generation.incrementAndGet();
        this.live = new Live(gen, null);
        return gen;
    }

    public final synchronized void markAssistant(long gen, String assistantId) {
        Intrinsics.checkNotNullParameter(assistantId, "assistantId");
        Live live = this.live;
        boolean z = false;
        if (live != null && live.getGeneration() == gen) {
            z = true;
        }
        if (z) {
            this.live = new Live(gen, assistantId);
        }
    }

    public final synchronized void end(long gen) {
        Live live = this.live;
        boolean z = false;
        if (live != null && live.getGeneration() == gen) {
            z = true;
        }
        if (z) {
            this.live = null;
        }
    }

    public final synchronized String cancel() {
        String was;
        Live live = this.live;
        was = live != null ? live.getAssistantId() : null;
        this.generation.incrementAndGet();
        this.live = null;
        return was;
    }

    public final boolean isLive(long gen) {
        Live live = this.live;
        return live != null && live.getGeneration() == gen;
    }

    public final Long liveGeneration() {
        Live live = this.live;
        if (live != null) {
            return Long.valueOf(live.getGeneration());
        }
        return null;
    }

    public final String liveAssistantId() {
        Live live = this.live;
        if (live != null) {
            return live.getAssistantId();
        }
        return null;
    }

    public final boolean acceptsStreamingWrite(String assistantId) {
        Intrinsics.checkNotNullParameter(assistantId, "assistantId");
        Live l = this.live;
        if (l == null) {
            return false;
        }
        return Intrinsics.areEqual(l.getAssistantId(), assistantId);
    }
}
