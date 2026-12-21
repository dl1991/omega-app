package com.mibot.core.model;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/model/ReasoningVia;", "", "wire", "", "field", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getWire", "()Ljava/lang/String;", "getField", "ReasoningContent", "Reasoning", "ThinkingChunks", "tag", "endpoint", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ReasoningVia {
    ReasoningContent("reasoning_content", "reasoning_content"),
    Reasoning("reasoning", "reasoning"),
    ThinkingChunks("thinking_chunks", null);

    private final String field;
    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<ReasoningVia> fields = CollectionsKt.listOf((Object[]) new ReasoningVia[]{ReasoningContent, Reasoning});

    ReasoningVia(String wire, String field) {
        this.wire = wire;
        this.field = field;
    }

    public final String getField() {
        return this.field;
    }

    public final String getWire() {
        return this.wire;
    }

    public final String tag(String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "endpoint", endpoint);
        JsonElementBuildersKt.put(builder$iv, "via", this.wire);
        return builder$iv.build().toString();
    }

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/model/ReasoningVia$Companion;", "", "<init>", "()V", "fields", "", "Lcom/mibot/core/model/ReasoningVia;", "getFields", "()Ljava/util/List;", "ofField", HintConstants.AUTOFILL_HINT_NAME, "", "of", "opaque", "endpoint", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<ReasoningVia> getFields() {
            return ReasoningVia.fields;
        }

        public final ReasoningVia ofField(String name) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = getFields();
            Iterator it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                ReasoningVia it2 = (ReasoningVia) element$iv;
                if (Intrinsics.areEqual(it2.getField(), name)) {
                    return (ReasoningVia) element$iv;
                }
            }
            element$iv = null;
            return (ReasoningVia) element$iv;
        }

        public final ReasoningVia of(String opaque, String endpoint) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            Object obj = null;
            if (opaque != null) {
                Companion companion = ReasoningVia.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(opaque);
                    objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                JsonObject o = (JsonObject) objM13175constructorimpl;
                if (o != null) {
                    Object obj2 = o.get((Object) "endpoint");
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, endpoint)) {
                        return null;
                    }
                    Object obj3 = o.get((Object) "via");
                    JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    String via = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                    Iterable $this$firstOrNull$iv = ReasoningVia.getEntries();
                    for (Object element$iv : $this$firstOrNull$iv) {
                        ReasoningVia it = (ReasoningVia) element$iv;
                        if (Intrinsics.areEqual(it.getWire(), via)) {
                            obj = element$iv;
                            break;
                        }
                    }
                    return (ReasoningVia) obj;
                }
            }
            return null;
        }
    }

    public static EnumEntries<ReasoningVia> getEntries() {
        return $ENTRIES;
    }
}
