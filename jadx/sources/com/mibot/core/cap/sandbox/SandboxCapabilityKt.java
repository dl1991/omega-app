package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxCapability.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"sandboxRunner", "Lcom/mibot/core/cap/sandbox/SandboxTools;", "Lcom/mibot/core/tool/ToolContext;", "getSandboxRunner", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/cap/sandbox/SandboxTools;", "sandboxAvailable", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxCapabilityKt {
    public static final SandboxTools getSandboxRunner(ToolContext $this$sandboxRunner) {
        Intrinsics.checkNotNullParameter($this$sandboxRunner, "<this>");
        SandboxCapability sandboxCapability = (SandboxCapability) $this$sandboxRunner.get(SandboxCapability.INSTANCE.getKEY());
        if (sandboxCapability != null) {
            return sandboxCapability.getRunner();
        }
        return null;
    }

    public static final boolean sandboxAvailable(ToolContext $this$sandboxAvailable) {
        Intrinsics.checkNotNullParameter($this$sandboxAvailable, "<this>");
        SandboxCapability sandboxCapability = (SandboxCapability) $this$sandboxAvailable.get(SandboxCapability.INSTANCE.getKEY());
        return sandboxCapability != null && sandboxCapability.available();
    }
}
