package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: EvidenceLog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"RECENT_READS", "", "MAX_READ_CHARS", "MAX_ACTION_LOG", "USER_FACTS", "USER_FACT_CHARS", "argStr", "", "Lkotlinx/serialization/json/JsonObject;", "k", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EvidenceLogKt {
    private static final int MAX_ACTION_LOG = 30;
    public static final int MAX_READ_CHARS = 6000;
    public static final int RECENT_READS = 3;
    private static final int USER_FACTS = 6;
    private static final int USER_FACT_CHARS = 4000;

    public static final String argStr(JsonObject $this$argStr, String k) {
        Intrinsics.checkNotNullParameter($this$argStr, "<this>");
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = $this$argStr.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }
}
