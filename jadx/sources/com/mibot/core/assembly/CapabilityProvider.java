package com.mibot.core.assembly;

import com.mibot.core.capability.Capability;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.RunSpec;
import kotlin.Metadata;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: RunAssembler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/mibot/core/assembly/CapabilityProvider;", "", "id", "", "getId", "()Ljava/lang/String;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/mibot/core/capability/Capability;", "spec", "Lcom/mibot/core/run/RunSpec;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CapabilityProvider {
    String getId();

    Capability open(RunSpec spec);
}
