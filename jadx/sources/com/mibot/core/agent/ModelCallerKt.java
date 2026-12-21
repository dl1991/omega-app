package com.mibot.core.agent;

import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¨\u0006\u0006"}, d2 = {"visibleReads", "", "", "messages", "", "Lcom/mibot/core/model/Message;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelCallerKt {
    public static final Set<String> visibleReads(List<Message> messages) {
        JsonObject obj;
        String p0;
        Intrinsics.checkNotNullParameter(messages, "messages");
        HashSet out = new HashSet();
        for (Message m : messages) {
            for (Part p : m.getParts()) {
                if (p instanceof Part.ToolResult) {
                    try {
                        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(((Part.ToolResult) p).getContent());
                        obj = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    } catch (SerializationException e) {
                        obj = null;
                    }
                    if (obj != null) {
                        Object obj2 = obj.get((Object) "screen");
                        JsonObject shown = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        if (shown == null) {
                            JsonObject it = obj;
                            shown = it.get((Object) "elements") instanceof JsonArray ? obj : null;
                            if (shown == null) {
                            }
                        }
                        Object obj3 = shown.get((Object) "snapshotId");
                        JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive != null && (p0 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                            out.add(p0);
                        }
                    }
                }
            }
        }
        return out;
    }
}
