package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContextBuilder.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"KNOWLEDGE_BODY_LIMIT", "", "KNOWLEDGE_TRUNCATED_HINT", "", "clipBody", ChatSearchUnits.BODY, "limit", "hint", "clipKnowledge", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContextBuilderKt {
    public static final int KNOWLEDGE_BODY_LIMIT = 2000;
    public static final String KNOWLEDGE_TRUNCATED_HINT = "…(truncated; use knowledge_read for the full text)";

    public static final String clipBody(String body, int limit, String hint) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(hint, "hint");
        return TokenEstimate.INSTANCE.of(body) <= limit ? body : TokenEstimate.INSTANCE.clip(body, limit, StringUtils.LF + hint);
    }

    public static final String clipKnowledge(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return clipBody(body, 2000, KNOWLEDGE_TRUNCATED_HINT);
    }
}
