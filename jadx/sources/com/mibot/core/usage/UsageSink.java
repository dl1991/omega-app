package com.mibot.core.usage;

import com.mibot.core.model.Usage;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/mibot/core/usage/UsageSink;", "", "record", "", "source", "Lcom/mibot/core/usage/UsageSource;", "usage", "Lcom/mibot/core/model/Usage;", "httpAttempts", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UsageSink {
    void record(UsageSource source, Usage usage);

    void record(UsageSource source, Usage usage, int httpAttempts);

    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void record(UsageSink $this, UsageSource source, Usage usage, int httpAttempts) {
            Intrinsics.checkNotNullParameter(source, "source");
            $this.record(source, usage);
        }
    }
}
