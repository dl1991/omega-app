package com.mibot.core.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/model/ContentChunks;", "", "text", "", "thinking", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getThinking", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ContentChunks {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String text;
    private final String thinking;

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ContentChunks$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/model/ContentChunks;", "content", "Lkotlinx/serialization/json/JsonArray;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ContentChunks of(JsonArray content) {
            Iterable $this$forEach$iv;
            String p0;
            String p1;
            String p2;
            Intrinsics.checkNotNullParameter(content, "content");
            StringBuilder text = new StringBuilder();
            StringBuilder thinking = new StringBuilder();
            JsonArray $this$forEach$iv2 = content;
            for (Object element$iv : $this$forEach$iv2) {
                JsonElement el = (JsonElement) element$iv;
                JsonObject c = el instanceof JsonObject ? (JsonObject) el : null;
                if (c == null) {
                    $this$forEach$iv = $this$forEach$iv2;
                } else {
                    Object obj = c.get((Object) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    if (Intrinsics.areEqual(contentOrNull, "text")) {
                        Object obj2 = c.get((Object) "text");
                        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive2 == null || (p2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                            $this$forEach$iv = $this$forEach$iv2;
                        } else {
                            text.append(p2);
                            $this$forEach$iv = $this$forEach$iv2;
                        }
                    } else if (Intrinsics.areEqual(contentOrNull, "thinking")) {
                        Object obj3 = (JsonElement) c.get((Object) "thinking");
                        if (!(obj3 instanceof JsonArray)) {
                            $this$forEach$iv = $this$forEach$iv2;
                            if ((obj3 instanceof JsonPrimitive) && (p0 = JsonElementKt.getContentOrNull((JsonPrimitive) obj3)) != null) {
                                thinking.append(p0);
                            }
                        } else {
                            for (Object element$iv2 : (Iterable) obj3) {
                                JsonElement inner = (JsonElement) element$iv2;
                                JsonObject jsonObject = inner instanceof JsonObject ? (JsonObject) inner : null;
                                JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "text") : null;
                                Iterable $this$forEach$iv3 = $this$forEach$iv2;
                                JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                                if (jsonPrimitive3 != null && (p1 = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                                    thinking.append(p1);
                                }
                                $this$forEach$iv2 = $this$forEach$iv3;
                            }
                            $this$forEach$iv = $this$forEach$iv2;
                        }
                    } else {
                        $this$forEach$iv = $this$forEach$iv2;
                    }
                }
                $this$forEach$iv2 = $this$forEach$iv;
            }
            String string = text.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = thinking.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new ContentChunks(string, string2);
        }
    }

    public ContentChunks(String text, String thinking) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(thinking, "thinking");
        this.text = text;
        this.thinking = thinking;
    }

    public final String getText() {
        return this.text;
    }

    public final String getThinking() {
        return this.thinking;
    }
}
