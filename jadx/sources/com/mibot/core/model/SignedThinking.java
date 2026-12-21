package com.mibot.core.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AnthropicModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/model/SignedThinking;", "", "<init>", "()V", "signed", "", "endpoint", "signature", "redacted", "data", "block", "Lkotlinx/serialization/json/JsonObject;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/mibot/core/model/Part$Thinking;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignedThinking {
    public static final SignedThinking INSTANCE = new SignedThinking();

    private SignedThinking() {
    }

    public final String signed(String endpoint, String signature) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(signature, "signature");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "endpoint", endpoint);
        JsonElementBuildersKt.put(builder$iv, "signature", signature);
        return builder$iv.build().toString();
    }

    public final String redacted(String endpoint, String data) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(data, "data");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "endpoint", endpoint);
        JsonElementBuildersKt.put(builder$iv, "redacted", data);
        return builder$iv.build().toString();
    }

    public final JsonObject block(Part.Thinking p, String endpoint) {
        Object objM13175constructorimpl;
        String signature;
        String data;
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        String it = p.getOpaque();
        if (it != null) {
            SignedThinking signedThinking = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(it);
                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JsonObject o = (JsonObject) objM13175constructorimpl;
            if (o != null) {
                Object obj = o.get((Object) "endpoint");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, endpoint)) {
                    return null;
                }
                Object obj2 = o.get((Object) "redacted");
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                if (jsonPrimitive2 != null && (data = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "redacted_thinking");
                    JsonElementBuildersKt.put(builder$iv, "data", data);
                    return builder$iv.build();
                }
                Object obj3 = o.get((Object) "signature");
                JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                if (jsonPrimitive3 == null || (signature = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                    return null;
                }
                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "thinking");
                JsonElementBuildersKt.put(builder$iv2, "thinking", p.getText());
                JsonElementBuildersKt.put(builder$iv2, "signature", signature);
                return builder$iv2.build();
            }
        }
        return null;
    }
}
