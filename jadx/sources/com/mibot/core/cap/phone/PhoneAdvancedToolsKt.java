package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"fail", "Lcom/mibot/core/tool/ToolExecution;", "error", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneAdvancedToolsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution fail(String error) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }
}
