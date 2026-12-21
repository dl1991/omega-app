package com.mibot.core.general;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"MEMORY_SEARCH_LIMIT", "", "memoryOn", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MemoryToolsKt {
    private static final int MEMORY_SEARCH_LIMIT = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean memoryOn(ToolContext ctx) {
        return (ctx.getConfig().getMemory() == null || ctx.getConfig().getUtterances() == null) ? false : true;
    }
}
