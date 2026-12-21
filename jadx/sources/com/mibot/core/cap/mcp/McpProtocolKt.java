package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.verify.Verifier;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0000¨\u0006\u0012"}, d2 = {"mcpToolDescriptor", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "o", "Lkotlinx/serialization/json/JsonObject;", "mcpErrorMessage", "", "error", "Lkotlinx/serialization/json/JsonElement;", "fallback", "mcpResourceDescriptor", "Lcom/mibot/core/cap/mcp/McpResourceDescriptor;", "mcpPromptDescriptor", "Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "mcpResourceResult", "Lcom/mibot/core/cap/mcp/McpResult;", "result", "mcpPromptResult", "mcpToolResult", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpProtocolKt {
    public static final McpToolDescriptor mcpToolDescriptor(JsonObject o) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("annotations");
        JsonObject annotations = obj instanceof JsonObject ? (JsonObject) obj : null;
        Object obj2 = o.get(HintConstants.AUTOFILL_HINT_NAME);
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        String str = contentOrNull == null ? "" : contentOrNull;
        Object obj3 = o.get("description");
        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        String str2 = contentOrNull2 == null ? "" : contentOrNull2;
        Object obj4 = o.get("inputSchema");
        JsonObject jsonObject = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        if (jsonObject == null) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        JsonObject jsonObject2 = jsonObject;
        JsonElement jsonElement = annotations != null ? (JsonElement) annotations.get((Object) "readOnlyHint") : null;
        JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        Boolean booleanOrNull = jsonPrimitive3 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive3) : null;
        JsonElement jsonElement2 = annotations != null ? (JsonElement) annotations.get((Object) "destructiveHint") : null;
        JsonPrimitive jsonPrimitive4 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        Boolean booleanOrNull2 = jsonPrimitive4 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive4) : null;
        JsonElement jsonElement3 = annotations != null ? (JsonElement) annotations.get((Object) "openWorldHint") : null;
        JsonPrimitive jsonPrimitive5 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        McpAnnotations mcpAnnotations = new McpAnnotations(booleanOrNull, booleanOrNull2, jsonPrimitive5 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive5) : null);
        Object obj5 = o.get("estimatedCostUnits");
        JsonPrimitive jsonPrimitive6 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        return new McpToolDescriptor(str, str2, jsonObject2, mcpAnnotations, (jsonPrimitive6 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive6)) == null) ? 0L : longOrNull.longValue());
    }

    public static /* synthetic */ String mcpErrorMessage$default(JsonElement jsonElement, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "JSON-RPC error";
        }
        return mcpErrorMessage(jsonElement, str);
    }

    public static final String mcpErrorMessage(JsonElement error, String fallback) {
        JsonElement it;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        JsonObject jsonObject = error instanceof JsonObject ? (JsonObject) error : null;
        if (jsonObject != null && (it = (JsonElement) jsonObject.get((Object) "message")) != null) {
            JsonPrimitive jsonPrimitive = it instanceof JsonPrimitive ? (JsonPrimitive) it : null;
            String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            if (contentOrNull != null) {
                return contentOrNull;
            }
        }
        return fallback;
    }

    public static final McpResourceDescriptor mcpResourceDescriptor(JsonObject o) {
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("uri");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        Object obj2 = o.get(HintConstants.AUTOFILL_HINT_NAME);
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (contentOrNull2 == null) {
            contentOrNull2 = "";
        }
        Object obj3 = o.get("description");
        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        String str = contentOrNull3 != null ? contentOrNull3 : "";
        Object obj4 = o.get("mimeType");
        JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        return new McpResourceDescriptor(contentOrNull, contentOrNull2, str, jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null);
    }

    public static final McpPromptDescriptor mcpPromptDescriptor(JsonObject o) {
        List listEmptyList;
        String str;
        McpPromptArgument mcpPromptArgument;
        Intrinsics.checkNotNullParameter(o, "o");
        String str2 = HintConstants.AUTOFILL_HINT_NAME;
        Object obj = o.get(HintConstants.AUTOFILL_HINT_NAME);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        String str3 = "";
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        String str4 = "description";
        Object obj2 = o.get("description");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (contentOrNull2 == null) {
            contentOrNull2 = "";
        }
        Object obj3 = o.get("arguments");
        Iterable iterable = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (iterable != null) {
            Iterable $this$mapNotNull$iv = iterable;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement element = (JsonElement) element$iv$iv$iv;
                JsonObject arg = element instanceof JsonObject ? (JsonObject) element : null;
                if (arg != null) {
                    str = str3;
                    Object obj4 = arg.get((Object) str2);
                    JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                    if (contentOrNull3 == null) {
                        contentOrNull3 = str;
                    }
                    Object obj5 = arg.get((Object) str4);
                    JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                    String contentOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                    if (contentOrNull4 == null) {
                        contentOrNull4 = str;
                    }
                    Object obj6 = arg.get((Object) "required");
                    JsonPrimitive jsonPrimitive5 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                    mcpPromptArgument = new McpPromptArgument(contentOrNull3, contentOrNull4, jsonPrimitive5 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive5), (Object) true) : false);
                } else {
                    str = str3;
                    mcpPromptArgument = null;
                }
                if (mcpPromptArgument != null) {
                    destination$iv$iv.add(mcpPromptArgument);
                }
                str3 = str;
                str2 = str2;
                str4 = str4;
            }
            listEmptyList = (List) destination$iv$iv;
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new McpPromptDescriptor(contentOrNull, contentOrNull2, listEmptyList);
    }

    public static final McpResult mcpResourceResult(JsonObject result) {
        String text;
        JsonArray contents;
        String text2;
        Iterable $this$mapNotNull$iv;
        int $i$f$mapNotNull;
        String mime;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get("contents");
        JsonArray contents2 = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (contents2 != null) {
            JsonArray $this$mapNotNull$iv2 = contents2;
            int $i$f$mapNotNull2 = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                JsonElement element = (JsonElement) element$iv$iv$iv;
                JsonObject item = element instanceof JsonObject ? (JsonObject) element : null;
                if (item == null) {
                    contents = contents2;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    text2 = null;
                } else {
                    Object obj2 = item.get((Object) "text");
                    contents = contents2;
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    text2 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    if (text2 == null) {
                        Object obj3 = item.get((Object) "mimeType");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive2 == null || (mime = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                            mime = "application/octet-stream";
                        }
                        Object obj4 = item.get((Object) "blob");
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                        String blob = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                        if (blob != null) {
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                            text2 = "[blob: " + mime + ReadableCore.listSeparatorKey + blob.length() + " base64 chars]";
                        } else {
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                            Object obj5 = item.get((Object) "uri");
                            JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                            text2 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                        }
                    } else {
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                    }
                }
                if (text2 != null) {
                    destination$iv$iv.add(text2);
                }
                contents2 = contents;
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                $i$f$mapNotNull2 = $i$f$mapNotNull;
            }
            text = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
        } else {
            text = null;
        }
        if (text == null) {
            text = "";
        }
        String string = text;
        if (string.length() == 0) {
            string = result.toString();
        }
        return new McpResult(string, false, 0L, 6, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final McpResult mcpPromptResult(JsonObject result) {
        String str;
        String strJoinToString$default;
        String str2;
        String role;
        JsonArray messages;
        Iterable $this$mapNotNull$iv;
        int $i$f$mapNotNull;
        String str3;
        String contentOrNull;
        String contentOrNull2;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get("description");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String description = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        String str4 = "";
        if (description == null) {
            description = "";
        }
        Object obj2 = result.get("messages");
        JsonArray messages2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (messages2 != null) {
            JsonArray $this$mapNotNull$iv2 = messages2;
            int $i$f$mapNotNull2 = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                JsonElement element = (JsonElement) element$iv$iv$iv;
                JsonObject message = element instanceof JsonObject ? (JsonObject) element : null;
                if (message == null) {
                    str2 = str4;
                    messages = messages2;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    str3 = null;
                } else {
                    str2 = str4;
                    Object obj3 = message.get((Object) InterfacesKt.DESCRIBED_ROLE);
                    JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    if (jsonPrimitive2 == null || (role = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                        role = "message";
                    }
                    Object obj4 = message.get((Object) "content");
                    JsonObject jsonObject = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                    if (jsonObject == null) {
                        messages = messages2;
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        str3 = null;
                    } else {
                        JsonObject content = jsonObject;
                        Object obj5 = content.get((Object) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                        messages = messages2;
                        JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                        String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                        if (contentOrNull3 != null) {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                            switch (contentOrNull3.hashCode()) {
                                case -341064690:
                                    if (contentOrNull3.equals("resource")) {
                                        Object obj6 = content.get((Object) "resource");
                                        JsonObject resource = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
                                        JsonElement jsonElement = resource != null ? (JsonElement) resource.get((Object) "text") : null;
                                        JsonPrimitive jsonPrimitive4 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                                        if (jsonPrimitive4 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) {
                                            JsonElement jsonElement2 = resource != null ? (JsonElement) resource.get((Object) "uri") : null;
                                            JsonPrimitive jsonPrimitive5 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                                            contentOrNull = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                                            if (contentOrNull == null) {
                                                contentOrNull = str2;
                                            }
                                        }
                                        str3 = role + ": " + contentOrNull;
                                        break;
                                    }
                                    break;
                                case 3556653:
                                    if (contentOrNull3.equals("text")) {
                                        Object obj7 = content.get((Object) "text");
                                        JsonPrimitive jsonPrimitive6 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                                        String contentOrNull4 = jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null;
                                        if (contentOrNull4 == null) {
                                            contentOrNull4 = str2;
                                        }
                                        str3 = role + ": " + contentOrNull4;
                                    }
                                    break;
                                case 100313435:
                                    if (contentOrNull3.equals(Verifier.IMAGE)) {
                                        Object obj8 = content.get((Object) "mimeType");
                                        JsonPrimitive jsonPrimitive7 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
                                        if (jsonPrimitive7 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive7)) == null) {
                                            contentOrNull2 = str2;
                                        }
                                        str3 = role + ": [image: " + contentOrNull2 + "]";
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                        }
                        str3 = null;
                    }
                }
                if (str3 != null) {
                    destination$iv$iv.add(str3);
                }
                str4 = str2;
                messages2 = messages;
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                $i$f$mapNotNull2 = $i$f$mapNotNull;
            }
            str = str4;
            strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
        } else {
            str = "";
            strJoinToString$default = null;
        }
        String body = strJoinToString$default == null ? str : strJoinToString$default;
        String[] strArr = new String[2];
        String it = description;
        strArr[0] = !StringsKt.isBlank(it) ? description : null;
        strArr[1] = !StringsKt.isBlank(body) ? body : null;
        return new McpResult(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null), false, 0L, 6, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final McpResult mcpToolResult(JsonObject result) {
        String text;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        Long longOrNull;
        JsonArray content;
        String it;
        String contentOrNull;
        String it2;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get("isError");
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        boolean isError = jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true) : false;
        Object obj2 = result.get("content");
        JsonArray content2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (content2 != null) {
            JsonArray $this$mapNotNull$iv = content2;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement element = (JsonElement) element$iv$iv$iv;
                JsonObject item = element instanceof JsonObject ? (JsonObject) element : null;
                if (item == null) {
                    content = content2;
                    it = null;
                } else {
                    Object obj3 = item.get((Object) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    String contentOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                    if (contentOrNull2 != null) {
                        content = content2;
                        switch (contentOrNull2.hashCode()) {
                            case -341064690:
                                if (contentOrNull2.equals("resource")) {
                                    Object obj4 = item.get((Object) "resource");
                                    JsonObject resource = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                    JsonElement jsonElement2 = resource != null ? (JsonElement) resource.get((Object) "text") : null;
                                    JsonPrimitive jsonPrimitive4 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                                    if (jsonPrimitive4 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) {
                                        JsonElement jsonElement3 = resource != null ? (JsonElement) resource.get((Object) "uri") : null;
                                        JsonPrimitive jsonPrimitive5 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                                        it = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                                    } else {
                                        it = contentOrNull;
                                    }
                                    break;
                                }
                                break;
                            case 3556653:
                                if (contentOrNull2.equals("text")) {
                                    Object obj5 = item.get((Object) "text");
                                    JsonPrimitive jsonPrimitive6 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                    it = jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null;
                                }
                                break;
                            case 100313435:
                                if (contentOrNull2.equals(Verifier.IMAGE)) {
                                    Object obj6 = item.get((Object) "mimeType");
                                    JsonPrimitive jsonPrimitive7 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                                    if (jsonPrimitive7 == null || (it2 = JsonElementKt.getContentOrNull(jsonPrimitive7)) == null || (it = "[image: " + it2 + "]") == null) {
                                        it = "[image]";
                                    }
                                    break;
                                }
                                break;
                        }
                    } else {
                        content = content2;
                    }
                    it = null;
                }
                if (it != null) {
                    destination$iv$iv.add(it);
                }
                content2 = content;
            }
            text = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
        } else {
            text = null;
        }
        String full = "";
        if (text == null) {
            text = "";
        }
        JsonElement structured = (JsonElement) result.get("structuredContent");
        if (text.length() > 0) {
            full = text;
        } else {
            String string = structured != null ? structured.toString() : null;
            if (string != null) {
                full = string;
            }
        }
        Object obj7 = result.get("_meta");
        JsonObject jsonObject = obj7 instanceof JsonObject ? (JsonObject) obj7 : null;
        long cost = (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) "costUnits")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) ? 0L : longOrNull.longValue();
        return new McpResult(full, isError, cost);
    }
}
