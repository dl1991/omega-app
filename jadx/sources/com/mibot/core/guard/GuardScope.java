package com.mibot.core.guard;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;

/* JADX INFO: compiled from: OperationGuards.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000eH\u0000¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u000e\u0010\u001f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mibot/core/guard/GuardScope;", "", "canStop", "", "<init>", "(Z)V", "getCanStop", "()Z", "loop", "Lkotlin/collections/ArrayDeque;", "", "getLoop$core", "()Lkotlin/collections/ArrayDeque;", "loopWarnedAt", "", "getLoopWarnedAt$core", "()I", "setLoopWarnedAt$core", "(I)V", "seen", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "getSeen$core", "()Ljava/util/HashSet;", "rereads", "getRereads$core", "setRereads$core", "warnedAt", "getWarnedAt$core", "setWarnedAt$core", "epoch", "sync", "", MainScreenWatch.KEY_NOW, "sync$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuardScope {
    private final boolean canStop;
    private int epoch;
    private int loopWarnedAt;
    private int rereads;
    private int warnedAt;
    private final ArrayDeque<String> loop = new ArrayDeque<>();
    private final HashSet<Long> seen = new HashSet<>();

    public GuardScope(boolean canStop) {
        this.canStop = canStop;
    }

    public final boolean getCanStop() {
        return this.canStop;
    }

    public final ArrayDeque<String> getLoop$core() {
        return this.loop;
    }

    /* JADX INFO: renamed from: getLoopWarnedAt$core, reason: from getter */
    public final int getLoopWarnedAt() {
        return this.loopWarnedAt;
    }

    public final void setLoopWarnedAt$core(int i) {
        this.loopWarnedAt = i;
    }

    public final HashSet<Long> getSeen$core() {
        return this.seen;
    }

    /* JADX INFO: renamed from: getRereads$core, reason: from getter */
    public final int getRereads() {
        return this.rereads;
    }

    public final void setRereads$core(int i) {
        this.rereads = i;
    }

    /* JADX INFO: renamed from: getWarnedAt$core, reason: from getter */
    public final int getWarnedAt() {
        return this.warnedAt;
    }

    public final void setWarnedAt$core(int i) {
        this.warnedAt = i;
    }

    public final void sync$core(int now) {
        if (now == this.epoch) {
            return;
        }
        this.epoch = now;
        this.seen.clear();
        this.rereads = 0;
        this.warnedAt = 0;
    }
}
