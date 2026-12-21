package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/cap/mcp/McpResultStore;", "", "save", "", "serverId", "toolName", "content", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpResultStore {
    String save(String serverId, String toolName, String content);
}
