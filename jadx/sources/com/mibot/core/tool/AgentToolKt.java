package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentTool.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"writesScreen", "", "Lcom/mibot/core/tool/AgentTool;", "getWritesScreen", "(Lcom/mibot/core/tool/AgentTool;)Z", "readOnly", "getReadOnly", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentToolKt {
    public static final boolean getWritesScreen(AgentTool $this$writesScreen) {
        Intrinsics.checkNotNullParameter($this$writesScreen, "<this>");
        return ($this$writesScreen.getRisk() == Risk.Read || $this$writesScreen.getOffScreen() || $this$writesScreen.getComposite()) ? false : true;
    }

    public static final boolean getReadOnly(AgentTool $this$readOnly) {
        Intrinsics.checkNotNullParameter($this$readOnly, "<this>");
        return ($this$readOnly.getRisk() != Risk.Read || $this$readOnly.getOffScreen() || $this$readOnly.getComposite()) ? false : true;
    }
}
