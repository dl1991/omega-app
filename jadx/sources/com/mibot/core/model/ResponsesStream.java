package com.mibot.core.model;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.provider.StopReasons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ResponsesModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012$\u0010\u0006\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u001bJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0006\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000ej\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/model/ResponsesStream;", "", "onText", "Lkotlin/Function1;", "", "", "errorOf", "Lkotlin/Function3;", "Lcom/mibot/core/model/ModelError;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "json", "Lkotlinx/serialization/json/Json;", "visible", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "items", "", "Lkotlinx/serialization/json/JsonObject;", "final", "incomplete", "", "accept", "data", "failure", "e", "fromBody", "Lcom/mibot/core/model/ModelReply;", "text", RunFacts.LEGACY_FINISH, "usageOf", "Lcom/mibot/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ResponsesStream {
    private final Function3<String, String, String, ModelError> errorOf;
    private JsonObject final;
    private boolean incomplete;
    private final List<JsonObject> items;
    private final Json json;
    private final Function1<String, Unit> onText;
    private final StringBuilder visible;

    /* JADX WARN: Multi-variable type inference failed */
    public ResponsesStream(Function1<? super String, Unit> onText, Function3<? super String, ? super String, ? super String, ? extends ModelError> errorOf) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        Intrinsics.checkNotNullParameter(errorOf, "errorOf");
        this.onText = onText;
        this.errorOf = errorOf;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.ResponsesStream$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ResponsesStream.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.visible = new StringBuilder();
        this.items = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean accept(String data) throws ModelError {
        JsonObject jsonObject;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(data, OpenAiCompatModel.STREAM_DONE)) {
            return false;
        }
        try {
            JsonElement toJsonElement = this.json.parseToJsonElement(data);
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (Exception e) {
            jsonObject = null;
        }
        if (jsonObject == null) {
            throw new ModelError.BadResponse("流式响应不是合法 JSON", null, 2, null);
        }
        String str2 = ResponsesModelKt.str(jsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1737091636:
                    if (str2.equals("response.output_item.done")) {
                        Object obj = jsonObject.get("item");
                        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                        if (jsonObject2 != null) {
                            this.items.add(jsonObject2);
                        }
                    }
                    break;
                case -975974101:
                    if (str2.equals("response.incomplete")) {
                        Object obj2 = jsonObject.get("response");
                        JsonObject jsonObject3 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        if (jsonObject3 == null) {
                            jsonObject3 = new JsonObject(MapsKt.emptyMap());
                        }
                        this.final = jsonObject3;
                        this.incomplete = true;
                    }
                    break;
                case -183760246:
                    if (str2.equals("response.failed")) {
                        Object obj3 = jsonObject.get("response");
                        JsonObject jsonObject4 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                        JsonElement jsonElement = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "error") : null;
                        throw failure(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null);
                    }
                    break;
                case 96784904:
                    if (str2.equals("error")) {
                        Object obj4 = jsonObject.get("error");
                        JsonObject jsonObject5 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                        if (jsonObject5 == null) {
                            jsonObject5 = jsonObject;
                        }
                        throw failure(jsonObject5);
                    }
                    break;
                case 814923998:
                    if (str2.equals("response.completed")) {
                        Object obj5 = jsonObject.get("response");
                        JsonObject jsonObject6 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
                        if (jsonObject6 == null) {
                            jsonObject6 = new JsonObject(MapsKt.emptyMap());
                        }
                        this.final = jsonObject6;
                    }
                    break;
                case 1836015944:
                    if (str2.equals("response.output_text.delta") && (str = ResponsesModelKt.str(jsonObject, "delta")) != null) {
                        String str3 = (str.length() > 0) == true ? str : null;
                        if (str3 != null) {
                            this.visible.append(str3);
                            Function1<String, Unit> function1 = this.onText;
                            String string = this.visible.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            function1.invoke(string);
                        }
                    }
                    break;
            }
        }
        return this.final != null;
    }

    private final ModelError failure(JsonObject e) {
        String code = e != null ? ResponsesModelKt.str(e, "code") : null;
        String message = e != null ? ResponsesModelKt.str(e, "message") : null;
        if (message == null) {
            message = "";
        }
        ModelError modelErrorInvoke = this.errorOf.invoke(code, message, e != null ? ResponsesModelKt.str(e, "param") : null);
        return modelErrorInvoke == null ? new ModelError.BadResponse(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{code, StringsKt.take(message, 200)}), StringUtils.SPACE, null, null, 0, null, null, 62, null), null, 2, null) : modelErrorInvoke;
    }

    public final ModelReply fromBody(String text) throws ModelError {
        JsonObject root;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JsonElement toJsonElement = this.json.parseToJsonElement(text);
            root = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (Exception e) {
            root = null;
        }
        if (root == null) {
            throw new ModelError.BadResponse("返回内容不是合法 JSON", null, 2, null);
        }
        Object obj = root.get((Object) "error");
        JsonObject it = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (it != null) {
            throw failure(it);
        }
        this.final = root;
        this.incomplete = Intrinsics.areEqual(ResponsesModelKt.str(root, NotificationCompat.CATEGORY_STATUS), "incomplete");
        return finish();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    public final ModelReply finish() throws ModelError.StreamCut, ModelError.ContentRefused, ModelError.BadResponse {
        boolean z;
        List withReasoning;
        StopReason stop;
        List output;
        String p0;
        String str;
        Collection destination$iv$iv;
        JsonObject response = this.final;
        if (response == null) {
            throw new ModelError.StreamCut();
        }
        Collection collectionEmptyList = this.items;
        if (collectionEmptyList.isEmpty()) {
            Object obj = response.get((Object) "output");
            Iterable iterable = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (iterable != null) {
                Iterable $this$filterIsInstance$iv = iterable;
                Collection destination$iv$iv2 = new ArrayList();
                for (JsonElement jsonElement : $this$filterIsInstance$iv) {
                    if (jsonElement instanceof JsonObject) {
                        destination$iv$iv2.add(jsonElement);
                    }
                }
                destination$iv$iv = (List) destination$iv$iv2;
            } else {
                destination$iv$iv = null;
            }
            collectionEmptyList = destination$iv$iv == null ? CollectionsKt.emptyList() : destination$iv$iv;
        }
        List output2 = (List) collectionEmptyList;
        List reasoning = new ArrayList();
        StringBuilder thinking = new StringBuilder();
        StringBuilder text = new StringBuilder();
        boolean refusal = false;
        List calls = new ArrayList();
        for (Object element$iv : output2) {
            JsonObject item = (JsonObject) element$iv;
            String str2 = ResponsesModelKt.str(item, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -669405410:
                        output = output2;
                        if (str2.equals("reasoning")) {
                            Object obj2 = item.get((Object) ShellService.KEY_COPY_SUMMARY);
                            Iterable iterable2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                            if (iterable2 != null) {
                                Iterable $this$forEach$iv = iterable2;
                                int $i$f$forEach = 0;
                                for (Object element$iv2 : $this$forEach$iv) {
                                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                                    JsonElement s = (JsonElement) element$iv2;
                                    int $i$f$forEach2 = $i$f$forEach;
                                    JsonObject jsonObject = s instanceof JsonObject ? (JsonObject) s : null;
                                    if (jsonObject != null && (p0 = ResponsesModelKt.str(jsonObject, "text")) != null) {
                                        thinking.append(p0);
                                    }
                                    $this$forEach$iv = $this$forEach$iv2;
                                    $i$f$forEach = $i$f$forEach2;
                                }
                            }
                            if (item.get((Object) "encrypted_content") != null) {
                                reasoning.add(new JsonObject(MapsKt.minus((Map<? extends String, ? extends V>) MapsKt.minus(item, "id"), NotificationCompat.CATEGORY_STATUS)));
                            }
                        }
                        break;
                    case 954925063:
                        output = output2;
                        if (str2.equals("message")) {
                            Object obj3 = item.get((Object) "content");
                            Iterable iterable3 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                            if (iterable3 != null) {
                                Iterable $this$forEach$iv3 = iterable3;
                                int $i$f$forEach3 = 0;
                                for (Object element$iv3 : $this$forEach$iv3) {
                                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                                    JsonElement c = (JsonElement) element$iv3;
                                    int $i$f$forEach4 = $i$f$forEach3;
                                    JsonObject o = c instanceof JsonObject ? (JsonObject) c : null;
                                    if (o != null) {
                                        String str3 = ResponsesModelKt.str(o, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                                        boolean refusal2 = refusal;
                                        if (Intrinsics.areEqual(str3, "output_text")) {
                                            String p1 = ResponsesModelKt.str(o, "text");
                                            if (p1 != null) {
                                                text.append(p1);
                                            }
                                        } else if (Intrinsics.areEqual(str3, StopReasons.REFUSAL)) {
                                            refusal = true;
                                        }
                                        refusal = refusal2;
                                    }
                                    $this$forEach$iv3 = $this$forEach$iv4;
                                    $i$f$forEach3 = $i$f$forEach4;
                                }
                            }
                        }
                        break;
                    case 2053138021:
                        if (str2.equals("function_call")) {
                            String id = ResponsesModelKt.str(item, "call_id");
                            if (id == null) {
                                throw new ModelError.BadResponse("工具调用缺少编号", null, 2, null);
                            }
                            String name = ResponsesModelKt.str(item, HintConstants.AUTOFILL_HINT_NAME);
                            if (name == null) {
                                throw new ModelError.BadResponse("工具调用缺少名称", null, 2, null);
                            }
                            List list = calls;
                            String str4 = ResponsesModelKt.str(item, "arguments");
                            if (str4 != null) {
                                String str5 = str4;
                                if (str5.length() == 0) {
                                    str5 = null;
                                }
                                str = str5;
                                if (str == null) {
                                    str = "{}";
                                }
                            } else {
                                str = "{}";
                            }
                            list.add(new Part.ToolCall(id, name, str, (String) null, 8, (DefaultConstructorMarker) null));
                            output = output2;
                        } else {
                            output = output2;
                        }
                        break;
                    default:
                        output = output2;
                        break;
                }
            } else {
                output = output2;
            }
            output2 = output;
        }
        if (text.length() == 0) {
            if (this.visible.length() > 0) {
                text.append((CharSequence) this.visible);
            }
        }
        Object obj4 = response.get((Object) "incomplete_details");
        JsonObject jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        String reason = jsonObject2 != null ? ResponsesModelKt.str(jsonObject2, HelperHandoff.KEY_REASON) : null;
        if (refusal) {
            if ((text.length() == 0) && calls.isEmpty()) {
                throw new ModelError.ContentRefused();
            }
        }
        if (this.incomplete && Intrinsics.areEqual(reason, StopReasons.CONTENT_FILTER)) {
            if ((text.length() == 0) && calls.isEmpty()) {
                throw new ModelError.ContentRefused();
            }
        }
        if (reasoning.isEmpty() || calls.isEmpty()) {
            z = true;
            withReasoning = calls;
        } else {
            z = true;
            withReasoning = CollectionsKt.plus((Collection) CollectionsKt.listOf(Part.ToolCall.copy$default((Part.ToolCall) CollectionsKt.first(calls), null, null, null, new JsonArray(reasoning).toString(), 7, null)), (Iterable) CollectionsKt.drop(calls, 1));
        }
        List $this$finish_u24lambda_u2411 = CollectionsKt.createListBuilder();
        if (thinking.length() > 0 ? z : false) {
            String string = thinking.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            $this$finish_u24lambda_u2411.add(new Part.Thinking(string, (String) null, 2, (DefaultConstructorMarker) null));
        }
        if (text.length() > 0) {
            String string2 = text.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            $this$finish_u24lambda_u2411.add(new Part.Text(string2));
        }
        $this$finish_u24lambda_u2411.addAll(withReasoning);
        List parts = CollectionsKt.build($this$finish_u24lambda_u2411);
        if (!calls.isEmpty()) {
            stop = StopReason.ToolUse;
        } else if (this.incomplete && Intrinsics.areEqual(reason, "max_output_tokens")) {
            stop = StopReason.MaxTokens;
        } else {
            stop = this.incomplete ? StopReason.Other : StopReason.EndTurn;
        }
        return new ModelReply(parts, stop, usageOf((JsonElement) response.get((Object) "usage")));
    }

    private final Usage usageOf(JsonElement el) {
        Integer numUsageOf$int;
        JsonObject u = el instanceof JsonObject ? (JsonObject) el : null;
        if (u == null || (numUsageOf$int = usageOf$int(u, "input_tokens")) == null) {
            return null;
        }
        int input = numUsageOf$int.intValue();
        Object obj = u.get((Object) "input_tokens_details");
        Integer numUsageOf$int2 = usageOf$int(obj instanceof JsonObject ? (JsonObject) obj : null, "cached_tokens");
        int cached = numUsageOf$int2 != null ? numUsageOf$int2.intValue() : 0;
        Integer numUsageOf$int3 = usageOf$int(u, "output_tokens");
        int output = numUsageOf$int3 != null ? numUsageOf$int3.intValue() : 0;
        Object obj2 = u.get((Object) "output_tokens_details");
        Integer numUsageOf$int4 = usageOf$int(obj2 instanceof JsonObject ? (JsonObject) obj2 : null, "reasoning_tokens");
        int reasoning = RangesKt.coerceIn(numUsageOf$int4 != null ? numUsageOf$int4.intValue() : 0, 0, output);
        return new Usage(input, output, RangesKt.coerceAtMost(cached, input), reasoning);
    }

    private static final Integer usageOf$int(JsonObject o, String k) {
        JsonElement jsonElement = o != null ? (JsonElement) o.get((Object) k) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }
}
