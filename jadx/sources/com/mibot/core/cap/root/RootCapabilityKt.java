package com.mibot.core.cap.root;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ROOT", "", "rootPort", "Lcom/mibot/core/cap/root/RootPort;", "Lcom/mibot/core/tool/ToolContext;", "getRootPort", "(Lcom/mibot/core/tool/ToolContext;)Lcom/mibot/core/cap/root/RootPort;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RootCapabilityKt {
    public static final String ROOT = "root";

    public static final RootPort getRootPort(ToolContext $this$rootPort) {
        Intrinsics.checkNotNullParameter($this$rootPort, "<this>");
        RootCapability rootCapability = (RootCapability) $this$rootPort.get(RootCapability.INSTANCE.getKEY());
        if (rootCapability != null) {
            return rootCapability.getPort();
        }
        return null;
    }
}
