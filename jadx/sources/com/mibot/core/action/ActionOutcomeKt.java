package com.mibot.core.action;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ActionOutcome.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"execution", "Lcom/mibot/core/tool/ToolExecution;", "Lcom/mibot/core/action/ActionOutcome;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionOutcomeKt {
    public static final ToolExecution execution(ActionOutcome $this$execution) {
        Intrinsics.checkNotNullParameter($this$execution, "<this>");
        if ($this$execution instanceof ActionOutcome.Ran) {
            return ((ActionOutcome.Ran) $this$execution).getExec();
        }
        if ($this$execution instanceof ActionOutcome.Refused) {
            return new ToolExecution(((ActionOutcome.Refused) $this$execution).getContent(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
        }
        if (!($this$execution instanceof ActionOutcome.Cancelled)) {
            throw new NoWhenBranchMatchedException();
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", RemoteStatus.CANCELLED);
        JsonElementBuildersKt.put(builder$iv, "executed", (Boolean) false);
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }
}
