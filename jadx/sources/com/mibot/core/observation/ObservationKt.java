package com.mibot.core.observation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Observation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"tag", "Lcom/mibot/core/observation/ReadTag;", "Lcom/mibot/core/observation/Observation;", "getTag", "(Lcom/mibot/core/observation/Observation;)Lcom/mibot/core/observation/ReadTag;", "CORE_SOURCE", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ObservationKt {
    public static final String CORE_SOURCE = "core";

    public static final ReadTag getTag(Observation $this$tag) {
        Intrinsics.checkNotNullParameter($this$tag, "<this>");
        return new ReadTag($this$tag.getId(), $this$tag.getForm());
    }
}
