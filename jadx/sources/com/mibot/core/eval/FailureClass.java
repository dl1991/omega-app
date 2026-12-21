package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Scoring.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/eval/FailureClass;", "", "<init>", "(Ljava/lang/String;I)V", "perception", "grounding", "route", "barrier", "app_state", "input", "guard_stop", "step_limit", "model_error", "false_success", "verifier_reject", "gate", "harness", "unknown", "unverified_wrong", "interference", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum FailureClass {
    perception,
    grounding,
    route,
    barrier,
    app_state,
    input,
    guard_stop,
    step_limit,
    model_error,
    false_success,
    verifier_reject,
    gate,
    harness,
    unknown,
    unverified_wrong,
    interference;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<FailureClass> getEntries() {
        return $ENTRIES;
    }
}
