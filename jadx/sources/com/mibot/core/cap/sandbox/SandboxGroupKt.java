package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SandboxGroup.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"SANDBOX", "", "TIMEOUT", "res", "r", "Lcom/mibot/core/tool/ToolExecution;", "k", "ok", "", "output", "Lcom/mibot/core/observation/Observation;", "text", "place", "Lcom/mibot/core/observation/Place;", "authored", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxGroupKt {
    public static final String SANDBOX = "sandbox";
    private static final String TIMEOUT = "Time limit in seconds, 1-600 (default 60). The command is stopped when it runs out.";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String res(ToolExecution r, String k) {
        Object obj = r.getContent().get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ok(ToolExecution r) {
        return Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true));
    }

    static /* synthetic */ Observation output$default(String str, Place place, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            place = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return output(str, place, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observation output(String text, Place place, String authored) {
        return new Observation(ObsKind.Output, text, "sandbox", place, null, null, null, authored, null, 0, 0L, 0, 3952, null);
    }
}
