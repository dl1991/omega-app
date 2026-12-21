package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: CdpCommands.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpEvaluationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "details", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lkotlinx/serialization/json/JsonObject;)V", "getDetails", "()Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpEvaluationException extends RuntimeException {
    private final JsonObject details;

    public final JsonObject getDetails() {
        return this.details;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CdpEvaluationException(JsonObject details) {
        String contentOrNull;
        JsonPrimitive jsonPrimitive;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive2;
        Intrinsics.checkNotNullParameter(details, "details");
        JsonElement jsonElement2 = (JsonElement) details.get("exception");
        if (jsonElement2 == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement = (JsonElement) jsonObject.get((Object) "description")) == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
            JsonElement jsonElement3 = (JsonElement) details.get("text");
            contentOrNull = (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
            if (contentOrNull == null) {
                contentOrNull = "evaluation failed";
            }
        }
        super(contentOrNull);
        this.details = details;
    }
}
