package com.mibot.core.usage;

import com.mibot.core.model.ChatModel;
import com.mibot.core.model.StreamingChatModel;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"metered", "Lcom/mibot/core/model/ChatModel;", "source", "Lcom/mibot/core/usage/UsageSource;", "sink", "Lcom/mibot/core/usage/UsageSink;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MeteredModelKt {
    public static final ChatModel metered(ChatModel $this$metered, UsageSource source, UsageSink sink) {
        Intrinsics.checkNotNullParameter($this$metered, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return $this$metered instanceof StreamingChatModel ? new MeteredStreamingModel((StreamingChatModel) $this$metered, source, sink) : new MeteredModel($this$metered, source, sink);
    }
}
