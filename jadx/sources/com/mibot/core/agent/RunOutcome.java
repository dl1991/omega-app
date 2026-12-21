package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeJudge.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/mibot/core/agent/RunOutcome;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "Done", "Partial", "NotPossible", "Unknown", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RunOutcome {
    Done("done"),
    Partial(RcloneChunkedUpload.PARTIAL_SUFFIX),
    NotPossible("not_possible"),
    Unknown("unknown");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    RunOutcome(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: OutcomeJudge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\f"}, d2 = {"Lcom/mibot/core/agent/RunOutcome$Companion;", "", "<init>", "()V", "ofWire", "Lcom/mibot/core/agent/RunOutcome;", "s", "", "recorded", "events", "", "Lcom/mibot/core/record/RunEvent;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RunOutcome ofWire(String s) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = RunOutcome.getEntries();
            Iterator<RunOutcome> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                RunOutcome it2 = (RunOutcome) element$iv;
                if (Intrinsics.areEqual(it2.getWire(), s)) {
                    return (RunOutcome) element$iv;
                }
            }
            element$iv = null;
            return (RunOutcome) element$iv;
        }

        public final RunOutcome recorded(List<? extends RunEvent> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            List<? extends RunEvent> $this$filterIsInstance$iv = events;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof RunEvent.OutcomeJudged) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            RunEvent.OutcomeJudged it = (RunEvent.OutcomeJudged) CollectionsKt.lastOrNull((List) destination$iv$iv);
            if (it == null) {
                return null;
            }
            RunOutcome runOutcomeOfWire = RunOutcome.INSTANCE.ofWire(it.getOutcome());
            return runOutcomeOfWire == null ? RunOutcome.Unknown : runOutcomeOfWire;
        }
    }

    public static EnumEntries<RunOutcome> getEntries() {
        return $ENTRIES;
    }
}
