package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/mibot/core/cap/mcp/LegacyResultReader;", "", "<init>", "()V", "resultToResource", "Lcom/mibot/core/cap/mcp/McpResult;", "result", "Lkotlinx/serialization/json/JsonObject;", "resultToPrompt", "resultToMcpResult", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LegacyResultReader {
    public static final LegacyResultReader INSTANCE = new LegacyResultReader();

    private LegacyResultReader() {
    }

    public final McpResult resultToResource(JsonObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return McpProtocolKt.mcpResourceResult(result);
    }

    public final McpResult resultToPrompt(JsonObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return McpProtocolKt.mcpPromptResult(result);
    }

    public final McpResult resultToMcpResult(JsonObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return McpProtocolKt.mcpToolResult(result);
    }
}
