package com.mibot.core.selfcheck;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfCheckRunner.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001'B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J9\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/mibot/core/selfcheck/SelfCheckState;", "", "phase", "Lcom/mibot/core/selfcheck/SelfCheckState$Phase;", "results", "", "Lcom/mibot/core/selfcheck/CheckResult;", "facts", "Lcom/mibot/core/selfcheck/DeviceFacts;", "elapsedMs", "", "<init>", "(Lcom/mibot/core/selfcheck/SelfCheckState$Phase;Ljava/util/List;Lcom/mibot/core/selfcheck/DeviceFacts;J)V", "getPhase", "()Lcom/mibot/core/selfcheck/SelfCheckState$Phase;", "getResults", "()Ljava/util/List;", "getFacts", "()Lcom/mibot/core/selfcheck/DeviceFacts;", "getElapsedMs", "()J", "of", "check", "Lcom/mibot/core/selfcheck/SelfCheck;", "ended", "", "getEnded", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Phase", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfCheckState {
    private final long elapsedMs;
    private final DeviceFacts facts;
    private final Phase phase;
    private final List<CheckResult> results;

    public SelfCheckState() {
        this(null, null, null, 0L, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelfCheckState copy$default(SelfCheckState selfCheckState, Phase phase, List list, DeviceFacts deviceFacts, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            phase = selfCheckState.phase;
        }
        if ((i & 2) != 0) {
            list = selfCheckState.results;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            deviceFacts = selfCheckState.facts;
        }
        DeviceFacts deviceFacts2 = deviceFacts;
        if ((i & 8) != 0) {
            j = selfCheckState.elapsedMs;
        }
        return selfCheckState.copy(phase, list2, deviceFacts2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Phase getPhase() {
        return this.phase;
    }

    public final List<CheckResult> component2() {
        return this.results;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeviceFacts getFacts() {
        return this.facts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final SelfCheckState copy(Phase phase, List<CheckResult> results, DeviceFacts facts, long elapsedMs) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(results, "results");
        return new SelfCheckState(phase, results, facts, elapsedMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfCheckState)) {
            return false;
        }
        SelfCheckState selfCheckState = (SelfCheckState) other;
        return this.phase == selfCheckState.phase && Intrinsics.areEqual(this.results, selfCheckState.results) && Intrinsics.areEqual(this.facts, selfCheckState.facts) && this.elapsedMs == selfCheckState.elapsedMs;
    }

    public int hashCode() {
        return (((((this.phase.hashCode() * 31) + this.results.hashCode()) * 31) + (this.facts == null ? 0 : this.facts.hashCode())) * 31) + Long.hashCode(this.elapsedMs);
    }

    public String toString() {
        return "SelfCheckState(phase=" + this.phase + ", results=" + this.results + ", facts=" + this.facts + ", elapsedMs=" + this.elapsedMs + ")";
    }

    public SelfCheckState(Phase phase, List<CheckResult> results, DeviceFacts facts, long elapsedMs) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(results, "results");
        this.phase = phase;
        this.results = results;
        this.facts = facts;
        this.elapsedMs = elapsedMs;
    }

    public /* synthetic */ SelfCheckState(Phase phase, List list, DeviceFacts deviceFacts, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        Phase phase2 = (i & 1) != 0 ? Phase.Idle : phase;
        if ((i & 2) != 0) {
            Iterable $this$map$iv = SelfCheck.getEntries();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                SelfCheck it = (SelfCheck) item$iv$iv;
                destination$iv$iv.add(new CheckResult(it, null, null, null, null, 0L, 62, null));
            }
            list2 = (List) destination$iv$iv;
        } else {
            list2 = list;
        }
        this(phase2, list2, (i & 4) != 0 ? null : deviceFacts, (i & 8) != 0 ? 0L : j);
    }

    public final Phase getPhase() {
        return this.phase;
    }

    public final List<CheckResult> getResults() {
        return this.results;
    }

    public final DeviceFacts getFacts() {
        return this.facts;
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/selfcheck/SelfCheckState$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "Idle", "Running", "Done", "Cancelled", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Phase {
        Idle,
        Running,
        Done,
        Cancelled;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    public final CheckResult of(SelfCheck check) {
        Intrinsics.checkNotNullParameter(check, "check");
        return this.results.get(check.ordinal());
    }

    public final boolean getEnded() {
        return this.phase == Phase.Done || this.phase == Phase.Cancelled;
    }
}
