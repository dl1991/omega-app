package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.AgentTool;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/cap/mcp/McpToolAssembly;", "", "tool", "Lcom/mibot/core/tool/AgentTool;", "failure", "", "<init>", "(Lcom/mibot/core/tool/AgentTool;Ljava/lang/String;)V", "getTool", "()Lcom/mibot/core/tool/AgentTool;", "getFailure", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpToolAssembly {
    private final String failure;
    private final AgentTool tool;

    public static /* synthetic */ McpToolAssembly copy$default(McpToolAssembly mcpToolAssembly, AgentTool agentTool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            agentTool = mcpToolAssembly.tool;
        }
        if ((i & 2) != 0) {
            str = mcpToolAssembly.failure;
        }
        return mcpToolAssembly.copy(agentTool, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AgentTool getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFailure() {
        return this.failure;
    }

    public final McpToolAssembly copy(AgentTool tool, String failure) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        return new McpToolAssembly(tool, failure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpToolAssembly)) {
            return false;
        }
        McpToolAssembly mcpToolAssembly = (McpToolAssembly) other;
        return Intrinsics.areEqual(this.tool, mcpToolAssembly.tool) && Intrinsics.areEqual(this.failure, mcpToolAssembly.failure);
    }

    public int hashCode() {
        return (this.tool.hashCode() * 31) + (this.failure == null ? 0 : this.failure.hashCode());
    }

    public String toString() {
        return "McpToolAssembly(tool=" + this.tool + ", failure=" + this.failure + ")";
    }

    public McpToolAssembly(AgentTool tool, String failure) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        this.tool = tool;
        this.failure = failure;
    }

    public final String getFailure() {
        return this.failure;
    }

    public final AgentTool getTool() {
        return this.tool;
    }
}
