package com.mibot.core.model;

import com.mibot.core.eval.RunFacts;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: GeminiModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u0007R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/model/GeminiStream;", "", "onText", "Lkotlin/Function1;", "", "", "parseChunk", "Lcom/mibot/core/model/ModelReply;", "usageOf", "Lkotlinx/serialization/json/JsonElement;", "Lcom/mibot/core/model/Usage;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "json", "Lkotlinx/serialization/json/Json;", "visible", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "thinking", "calls", "", "Lcom/mibot/core/model/Part$ToolCall;", "usage", "finishReason", "accept", "", "data", RunFacts.LEGACY_FINISH, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class GeminiStream {
    private final List<Part.ToolCall> calls;
    private String finishReason;
    private final Json json;
    private final Function1<String, Unit> onText;
    private final Function1<String, ModelReply> parseChunk;
    private final StringBuilder thinking;
    private Usage usage;
    private final Function1<JsonElement, Usage> usageOf;
    private final StringBuilder visible;

    /* JADX WARN: Multi-variable type inference failed */
    public GeminiStream(Function1<? super String, Unit> onText, Function1<? super String, ModelReply> parseChunk, Function1<? super JsonElement, Usage> usageOf) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        Intrinsics.checkNotNullParameter(parseChunk, "parseChunk");
        Intrinsics.checkNotNullParameter(usageOf, "usageOf");
        this.onText = onText;
        this.parseChunk = parseChunk;
        this.usageOf = usageOf;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.GeminiStream$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiStream.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.visible = new StringBuilder();
        this.thinking = new StringBuilder();
        this.calls = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final boolean accept(String data) throws ModelError.BadResponse {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(data));
            boolean z = false;
            Usage usageInvoke = this.usageOf.invoke((JsonElement) jsonObject.get((Object) "usageMetadata"));
            if (usageInvoke != null) {
                this.usage = usageInvoke;
                z = true;
            }
            Object obj = jsonObject.get((Object) "candidates");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            JsonElement jsonElement = jsonArray != null ? (JsonElement) CollectionsKt.firstOrNull((List) jsonArray) : null;
            JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject2 == null) {
                return this.finishReason != null && z;
            }
            Object obj2 = jsonObject2.get((Object) "finishReason");
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                String str = contentOrNull.length() > 0 ? contentOrNull : null;
                if (str != null) {
                    this.finishReason = str;
                }
            }
            int i = 0;
            for (Part part : this.parseChunk.invoke(data).getParts()) {
                if (part instanceof Part.Text) {
                    this.visible.append(((Part.Text) part).getText());
                    Function1<String, Unit> function1 = this.onText;
                    String string = this.visible.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    function1.invoke(string);
                } else if (part instanceof Part.Thinking) {
                    this.thinking.append(((Part.Thinking) part).getText());
                } else if (part instanceof Part.ToolCall) {
                    this.calls.add(Intrinsics.areEqual(((Part.ToolCall) part).getId(), new StringBuilder().append("gemini-").append(i).append("-").append(((Part.ToolCall) part).getName()).toString()) ? Part.ToolCall.copy$default((Part.ToolCall) part, "gemini-" + this.calls.size() + "-" + ((Part.ToolCall) part).getName(), null, null, null, 14, null) : (Part.ToolCall) part);
                    i++;
                }
                jsonObject = jsonObject;
                jsonObject2 = jsonObject2;
            }
            return this.finishReason != null && z;
        } catch (Exception e) {
            throw new ModelError.BadResponse("流式响应不是合法 JSON", e);
        }
    }

    public final ModelReply finish() throws ModelError.StreamCut {
        StopReason stop;
        if (this.finishReason == null) {
            throw new ModelError.StreamCut();
        }
        List $this$finish_u24lambda_u244 = CollectionsKt.createListBuilder();
        if (this.thinking.length() > 0) {
            String string = this.thinking.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            $this$finish_u24lambda_u244.add(new Part.Thinking(string, (String) null, 2, (DefaultConstructorMarker) null));
        }
        if (this.visible.length() > 0) {
            String string2 = this.visible.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            $this$finish_u24lambda_u244.add(new Part.Text(string2));
        }
        $this$finish_u24lambda_u244.addAll(this.calls);
        List parts = CollectionsKt.build($this$finish_u24lambda_u244);
        String str = this.finishReason;
        if (Intrinsics.areEqual(str, "STOP")) {
            stop = !this.calls.isEmpty() ? StopReason.ToolUse : StopReason.EndTurn;
        } else {
            stop = Intrinsics.areEqual(str, "MAX_TOKENS") ? StopReason.MaxTokens : StopReason.Other;
        }
        return new ModelReply(parts, stop, this.usage);
    }
}
