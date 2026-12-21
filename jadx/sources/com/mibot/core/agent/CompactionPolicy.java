package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompactionPolicy.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ0\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/agent/CompactionPolicy;", "", "<init>", "()V", "sent", "Lkotlin/Pair;", "Lcom/mibot/core/agent/CompactionState;", "", "s", "folded", "", "overflow", "retried", "shrinks", "Lkotlin/Function0;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompactionPolicy {
    public static final CompactionPolicy INSTANCE = new CompactionPolicy();

    private CompactionPolicy() {
    }

    public final Pair<CompactionState, Boolean> sent(CompactionState s, int folded) {
        Intrinsics.checkNotNullParameter(s, "s");
        boolean report = folded > 0 && !(folded == s.getLastFolded() && s.getAggressive() == s.getLastAggressive());
        return TuplesKt.to(CompactionState.copy$default(s, false, folded, s.getAggressive(), 1, null), Boolean.valueOf(report));
    }

    public final Pair<CompactionState, Boolean> overflow(CompactionState s, boolean retried, Function0<Boolean> shrinks) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(shrinks, "shrinks");
        return TuplesKt.to(CompactionState.copy$default(s, true, 0, false, 6, null), Boolean.valueOf(!retried && shrinks.invoke().booleanValue()));
    }
}
