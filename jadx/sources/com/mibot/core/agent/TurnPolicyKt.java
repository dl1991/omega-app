package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import kotlin.Metadata;

/* JADX INFO: compiled from: TurnPolicy.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"ANSWER_OR_FAILURE", "", "getANSWER_OR_FAILURE", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TurnPolicyKt {
    public static final String getANSWER_OR_FAILURE() {
        return Feedback.INSTANCE.get("answer_or_failure");
    }
}
