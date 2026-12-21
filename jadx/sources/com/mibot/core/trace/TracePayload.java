package com.mibot.core.trace;

import com.mibot.core.model.InferenceProtocol;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.record.Redactor;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okio.ByteString;

/* JADX INFO: compiled from: TracePayload.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007JB\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u0016\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 J&\u0010!\u001a\u00020\"2\u0006\u0010!\u001a\u00020#2\u0016\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mibot/core/trace/TracePayload;", "", "<init>", "()V", "MAX_BLOCK", "", "MASK", "", "HIDDEN_TYPES", "", "HIDDEN_FIELDS", "headers", "Lkotlin/text/Regex;", "url", "userInfo", "dataUri", "assignment", "identifier", "scrub", "value", "label", "blocks", "", "Lcom/mibot/core/trace/RequestBlock;", "body", "Lkotlinx/serialization/json/JsonObject;", "messages", "Lcom/mibot/core/model/Message;", "verb", "Lkotlin/Function1;", "Lcom/mibot/core/tool/Verb;", "protocol", "Lcom/mibot/core/model/InferenceProtocol;", "reply", "Lcom/mibot/core/trace/CapturedReply;", "Lcom/mibot/core/model/ModelReply;", "View", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TracePayload {
    private static final String MASK = "[redacted]";
    public static final int MAX_BLOCK = 32768;
    public static final TracePayload INSTANCE = new TracePayload();
    private static final Set<String> HIDDEN_TYPES = SetsKt.setOf(new String[]{"reasoning", "reasoning_content", "thinking", "redacted_thinking"});
    private static final Set<String> HIDDEN_FIELDS = SetsKt.setOf(new String[]{"encrypted_content", "reasoning_content", "thinking", "signature", "thoughtSignature", "thought_signature"});
    private static final Regex headers = new Regex("(?im)\\b(?:authorization|proxy-authorization|set-cookie|cookie)\\s*:\\s*[^\\r\\n]*");
    private static final Regex url = new Regex("https?://[^\\s\"'<>]+", RegexOption.IGNORE_CASE);
    private static final Regex userInfo = new Regex("(://)[^/?#\\s]*@");
    private static final Regex dataUri = new Regex("(?i)data:[^,\\s\"']{0,100};base64,[a-z0-9+/=_-]+");
    private static final Regex assignment = new Regex("(?i)((?:\\b(?:password|passwd|token|api[_-]?key|secret|otp|pin|authorization|cookie|session[_-]?id)|密码|口令)\\s*[=:：]\\s*)[^\\s,;&]+");
    private static final Regex identifier = new Regex("[a-zA-Z0-9_.:/-]{1,96}");

    private TracePayload() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String scrub(String value) {
        String urls = url.replace(dataUri.replace(value, "[attachment]"), new Function1() { // from class: com.mibot.core.trace.TracePayload$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TracePayload.scrub$lambda$0((MatchResult) obj);
            }
        });
        return Redactor.INSTANCE.evidence(Redactor.INSTANCE.pageData(assignment.replace(headers.replace(urls, MASK), "$1[redacted]")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scrub$lambda$0(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String address = userInfo.replace(m.getValue(), "$1");
        int cut = StringsKt.indexOfAny$default(address, new char[]{'?', '#'}, 0, false, 6, (Object) null);
        if (cut < 0) {
            return address;
        }
        return StringsKt.take(address, cut) + "?[redacted]";
    }

    public final String label(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length() > 96) {
            return "other";
        }
        String it = scrub(value);
        if (!identifier.matches(it)) {
            it = null;
        }
        return it == null ? "other" : it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence blocks$lambda$2(Message it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.asSequence(it.getParts());
    }

    public final List<RequestBlock> blocks(JsonObject body, List<Message> messages, Function1<? super String, ? extends Verb> verb, InferenceProtocol protocol) {
        JsonElement it;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Sequence $this$filterIsInstance$iv = SequencesKt.flatMap(CollectionsKt.asSequence(messages), new Function1() { // from class: com.mibot.core.trace.TracePayload$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return TracePayload.blocks$lambda$2((Message) obj);
            }
        });
        Sequence sequenceFilter = SequencesKt.filter($this$filterIsInstance$iv, new Function1<Object, Boolean>() { // from class: com.mibot.core.trace.TracePayload$blocks$$inlined$filterIsInstance$1
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m43invoke(Object it2) {
                return Boolean.valueOf(it2 instanceof Part.Image);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator images = sequenceFilter.iterator();
        View view = new View(images, verb);
        List $this$blocks_u24lambda_u247 = CollectionsKt.createListBuilder();
        for (Map.Entry entry : ((Map) body).entrySet()) {
            String k = (String) entry.getKey();
            JsonElement v = (JsonElement) entry.getValue();
            if (!Intrinsics.areEqual(k, protocol.getInstruction()) && !Intrinsics.areEqual(k, "tools") && !Intrinsics.areEqual(k, protocol.getMessages())) {
                blocks$lambda$7$block(view, $this$blocks_u24lambda_u247, k, v);
            }
        }
        String path = protocol.getInstruction();
        if (path != null && (it = (JsonElement) body.get(path)) != null) {
            blocks$lambda$7$block(view, $this$blocks_u24lambda_u247, path, it);
        }
        Object obj = body.get("tools");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            int index$iv = 0;
            for (Object item$iv : (Iterable) jsonArray) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement v2 = (JsonElement) item$iv;
                blocks$lambda$7$block(view, $this$blocks_u24lambda_u247, "tools[" + index$iv + "]", v2);
                index$iv = index$iv2;
            }
        }
        Object obj2 = body.get(protocol.getMessages());
        JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray2 != null) {
            Iterable $this$forEachIndexed$iv = (Iterable) jsonArray2;
            int index$iv3 = 0;
            for (Object item$iv2 : $this$forEachIndexed$iv) {
                int index$iv4 = index$iv3 + 1;
                if (index$iv3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement v3 = (JsonElement) item$iv2;
                blocks$lambda$7$block(view, $this$blocks_u24lambda_u247, protocol.getMessages() + "[" + index$iv3 + "]", v3);
                index$iv3 = index$iv4;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            }
        }
        return CollectionsKt.build($this$blocks_u24lambda_u247);
    }

    private static final void blocks$lambda$7$block(View view, List<RequestBlock> list, String path, JsonElement value) {
        String digest = ByteString.Companion.encodeUtf8(value.toString()).sha256().hex();
        view.setTruncation(null);
        String cleaned = View.clean$default(view, value, 0, 2, null).toString();
        list.add(new RequestBlock(path, digest, StringsKt.take(cleaned, MAX_BLOCK), view.reasonFor(cleaned)));
    }

    public final CapturedReply reply(ModelReply reply, Function1<? super String, ? extends Verb> verb) {
        Intrinsics.checkNotNullParameter(reply, "reply");
        Intrinsics.checkNotNullParameter(verb, "verb");
        View view = new View(CollectionsKt.emptyList().iterator(), verb);
        StringBuilder $this$reply_u24lambda_u249 = new StringBuilder();
        for (Part.Text text : reply.getParts()) {
            if (text instanceof Part.Text) {
                $this$reply_u24lambda_u249.append(View.clean$default(view, JsonElementKt.JsonPrimitive(text.getText()), 0, 2, null)).append('\n');
            } else if (!(text instanceof Part.ToolCall)) {
                Unit unit = Unit.INSTANCE;
            } else {
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "type", "function_call");
                JsonElementBuildersKt.put(builder$iv, "name", ((Part.ToolCall) text).getName());
                JsonElementBuildersKt.put(builder$iv, "call_id", ((Part.ToolCall) text).getId());
                JsonElementBuildersKt.put(builder$iv, "arguments", ((Part.ToolCall) text).getArgsJson());
                $this$reply_u24lambda_u249.append(View.clean$default(view, builder$iv.build(), 0, 2, null)).append('\n');
            }
            if ($this$reply_u24lambda_u249.length() > 32768) {
                break;
            }
        }
        String visible = $this$reply_u24lambda_u249.toString();
        String reason = view.reasonFor(visible);
        return new CapturedReply(reason != null ? StringsKt.take(visible, MAX_BLOCK) + "\n[truncated]" : visible, reason);
    }

    /* JADX INFO: compiled from: TracePayload.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0007*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0007H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/mibot/core/trace/TracePayload$View;", "", "images", "", "Lcom/mibot/core/model/Part$Image;", "verb", "Lkotlin/Function1;", "", "Lcom/mibot/core/tool/Verb;", "<init>", "(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V", "calls", "", "truncation", "getTruncation", "()Ljava/lang/String;", "setTruncation", "(Ljava/lang/String;)V", "reasonFor", "text", "clean", "Lkotlinx/serialization/json/JsonElement;", "v", "depth", "", "Lkotlinx/serialization/json/JsonObject;", "key", "encoded", "Lkotlinx/serialization/json/JsonPrimitive;", "original", "safe", "parsed", "s", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class View {
        private final Map<String, Verb> calls;
        private final Iterator<Part.Image> images;
        private String truncation;
        private final Function1<String, Verb> verb;

        /* JADX WARN: Multi-variable type inference failed */
        public View(Iterator<Part.Image> it, Function1<? super String, ? extends Verb> function1) {
            Intrinsics.checkNotNullParameter(it, "images");
            Intrinsics.checkNotNullParameter(function1, "verb");
            this.images = it;
            this.verb = function1;
            this.calls = new LinkedHashMap();
        }

        public final String getTruncation() {
            return this.truncation;
        }

        public final void setTruncation(String str) {
            this.truncation = str;
        }

        public final String reasonFor(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String str = this.truncation;
            if (str != null) {
                return str;
            }
            if (text.length() > 32768) {
                return "block_size_limit";
            }
            return null;
        }

        public static /* synthetic */ JsonElement clean$default(View view, JsonElement jsonElement, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return view.clean(jsonElement, i);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:119:0x0252  */
        /* JADX WARN: Code duplicated, block: B:63:0x014c  */
        /* JADX WARN: Code duplicated, block: B:65:0x0159  */
        /* JADX WARN: Code duplicated, block: B:66:0x015c  */
        /* JADX WARN: Code duplicated, block: B:68:0x015f  */
        /* JADX WARN: Code duplicated, block: B:69:0x0164  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final JsonElement clean(JsonElement v, int depth) {
            Object obj;
            JsonObject jsonObject;
            String strText;
            int i;
            Map map;
            JsonElement jsonElementClean;
            Intrinsics.checkNotNullParameter(v, "v");
            if (depth > 32) {
                this.truncation = "nesting_limit";
                return JsonElementKt.JsonPrimitive("[truncated]");
            }
            if ((v instanceof JsonPrimitive) && ((JsonPrimitive) v).isString() && ((JsonPrimitive) v).getContent().length() > 32768) {
                this.truncation = "block_size_limit";
                String strTake = StringsKt.take(((JsonPrimitive) v).getContent(), TracePayload.MAX_BLOCK);
                int iLastIndexOfAny$default = StringsKt.lastIndexOfAny$default(strTake, new char[]{' ', '\n', '\r', '\t'}, 0, false, 6, (Object) null);
                return JsonElementKt.JsonPrimitive(TracePayload.INSTANCE.scrub(iLastIndexOfAny$default < 0 ? "" : StringsKt.take(strTake, iLastIndexOfAny$default)) + "[truncated]");
            }
            if (v instanceof JsonArray) {
                Iterable iterable = (Iterable) v;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(clean((JsonElement) it.next(), depth + 1));
                }
                return new JsonArray(arrayList);
            }
            if (!(v instanceof JsonObject)) {
                return ((v instanceof JsonPrimitive) && ((JsonPrimitive) v).isString()) ? JsonElementKt.JsonPrimitive(TracePayload.INSTANCE.scrub(((JsonPrimitive) v).getContent())) : v;
            }
            String strClean$str = clean$str(v, "type");
            Part.Image imageText = null;
            if (strClean$str != null) {
                switch (strClean$str) {
                    case "image_url":
                        Object obj2 = ((JsonObject) v).get("image_url");
                        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        strText = jsonObject2 != null ? text(jsonObject2, "url") : null;
                        break;
                    case "input_image":
                        strText = clean$str(v, "image_url");
                        break;
                    case "image":
                        Object obj3 = ((JsonObject) v).get("source");
                        JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                        strText = jsonObject3 != null ? text(jsonObject3, "data") : null;
                        break;
                    default:
                        obj = ((JsonObject) v).get("inlineData");
                        if (obj instanceof JsonObject) {
                            jsonObject = (JsonObject) obj;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            strText = text(jsonObject, "data");
                        } else {
                            strText = null;
                        }
                        break;
                }
            } else {
                obj = ((JsonObject) v).get("inlineData");
                if (obj instanceof JsonObject) {
                    jsonObject = (JsonObject) obj;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    strText = text(jsonObject, "data");
                } else {
                    strText = null;
                }
            }
            if (strText != null) {
                imageText = this.images.hasNext() ? this.images.next() : null;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "input_image");
                JsonElementBuildersKt.put(jsonObjectBuilder, "width", Integer.valueOf(imageText != null ? imageText.getWidth() : 0));
                JsonElementBuildersKt.put(jsonObjectBuilder, "height", Integer.valueOf(imageText != null ? imageText.getHeight() : 0));
                JsonElementBuildersKt.put(jsonObjectBuilder, "sha256", ByteString.Companion.encodeUtf8(strText).sha256().hex());
                return jsonObjectBuilder.build();
            }
            if (CollectionsKt.contains(TracePayload.HIDDEN_TYPES, strClean$str) || Intrinsics.areEqual(clean$str(v, "password"), "true") || Intrinsics.areEqual(clean$str(v, "isPassword"), "true") || StringsKt.equals(strClean$str, "password", true) || Intrinsics.areEqual(clean$str(v, "thought"), "true")) {
                return JsonElementKt.JsonPrimitive(TracePayload.MASK);
            }
            String str = "call_id";
            String strClean$str2 = clean$str(v, "call_id");
            if (strClean$str2 == null) {
                strClean$str2 = clean$str(v, "id");
            }
            String str2 = "function_call";
            if (strClean$str2 != null) {
                if (strClean$str != null) {
                    switch (strClean$str.hashCode()) {
                        case -983248288:
                            if (strClean$str.equals("tool_use")) {
                                imageText = clean$str(v, "name");
                            }
                            break;
                        case 1380938712:
                            if (strClean$str.equals("function")) {
                                Object obj4 = ((JsonObject) v).get("function");
                                JsonObject jsonObject4 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                if (jsonObject4 != null) {
                                    imageText = text(jsonObject4, "name");
                                }
                            }
                            break;
                        case 2053138021:
                            if (strClean$str.equals("function_call")) {
                                imageText = clean$str(v, "name");
                            }
                            break;
                    }
                }
                if (imageText != null) {
                    this.calls.put(strClean$str2, (Verb) this.verb.invoke(imageText));
                }
            }
            Map map2 = (Map) v;
            int i2 = 0;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
            Map map3 = map2;
            for (Object obj5 : map3.entrySet()) {
                Object key = ((Map.Entry) obj5).getKey();
                Map.Entry entry = (Map.Entry) obj5;
                String str3 = strText;
                String str4 = (String) entry.getKey();
                Map map4 = map2;
                Map map5 = (JsonElement) entry.getValue();
                String str5 = strClean$str2;
                if (Redactor.INSTANCE.secretName$core(str4) || TracePayload.HIDDEN_FIELDS.contains(str4)) {
                    i = i2;
                    map = map3;
                } else {
                    i = i2;
                    map = map3;
                    if (!StringsKt.contains(str4, "base64", true)) {
                        if (Intrinsics.areEqual(str4, "reasoning") && !(map5 instanceof JsonObject)) {
                            jsonElementClean = (JsonElement) JsonElementKt.JsonPrimitive(TracePayload.MASK);
                            str = str;
                            strClean$str = strClean$str;
                            str2 = str2;
                        } else if (Intrinsics.areEqual(str4, "arguments") && (Intrinsics.areEqual(strClean$str, str2) || clean$str(v, "name") != null)) {
                            jsonElementClean = clean$arguments(this, depth, clean$str(v, "name"), map5);
                            str = str;
                            strClean$str = strClean$str;
                            str2 = str2;
                        } else if (Intrinsics.areEqual(str4, "input") && Intrinsics.areEqual(strClean$str, "tool_use")) {
                            jsonElementClean = clean$arguments(this, depth, clean$str(v, "name"), map5);
                            str = str;
                            strClean$str = strClean$str;
                            str2 = str2;
                        } else if (Intrinsics.areEqual(str4, "args") && clean$str(v, "name") != null) {
                            jsonElementClean = clean$arguments(this, depth, clean$str(v, "name"), map5);
                            str = str;
                            strClean$str = strClean$str;
                            str2 = str2;
                        } else if (Intrinsics.areEqual(str4, "output") && Intrinsics.areEqual(strClean$str, "function_call_output")) {
                            jsonElementClean = clean$result(this, depth, this.calls.get(clean$str(v, str)), map5);
                            str = str;
                            strClean$str = strClean$str;
                            str2 = str2;
                        } else {
                            String str6 = "content";
                            if (Intrinsics.areEqual(str4, "content") && Intrinsics.areEqual(strClean$str, "tool_result")) {
                                jsonElementClean = clean$result(this, depth, this.calls.get(clean$str(v, "tool_use_id")), map5);
                                str = str;
                                strClean$str = strClean$str;
                                str2 = str2;
                            } else if (Intrinsics.areEqual(str4, "content") && Intrinsics.areEqual(clean$str(v, "role"), "tool")) {
                                jsonElementClean = clean$result(this, depth, this.calls.get(clean$str(v, "tool_call_id")), map5);
                                str = str;
                                strClean$str = strClean$str;
                                str2 = str2;
                            } else if (Intrinsics.areEqual(str4, "response") && clean$str(v, "name") != null && (map5 instanceof JsonObject) && map5.containsKey("content")) {
                                Map map6 = map5;
                                str = str;
                                strClean$str = strClean$str;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map6.size()));
                                Map map7 = map6;
                                for (Object obj6 : map7.entrySet()) {
                                    Map map8 = map7;
                                    Object key2 = ((Map.Entry) obj6).getKey();
                                    Map.Entry entry2 = (Map.Entry) obj6;
                                    String str7 = str4;
                                    String str8 = (String) entry2.getKey();
                                    String str9 = str2;
                                    JsonElement jsonElement = (JsonElement) entry2.getValue();
                                    linkedHashMap2.put(key2, Intrinsics.areEqual(str8, str6) ? clean$result(this, depth, (Verb) this.verb.invoke(clean$str(v, "name")), jsonElement) : clean(jsonElement, depth + 1));
                                    map7 = map8;
                                    str2 = str9;
                                    str4 = str7;
                                    str6 = str6;
                                }
                                str2 = str2;
                                jsonElementClean = (JsonElement) new JsonObject(linkedHashMap2);
                            } else {
                                str = str;
                                strClean$str = strClean$str;
                                str2 = str2;
                                jsonElementClean = clean(map5, depth + 1);
                            }
                        }
                    }
                    linkedHashMap.put(key, jsonElementClean);
                    strClean$str2 = str5;
                    map2 = map4;
                    strText = str3;
                    map3 = map;
                    i2 = i;
                    str = str;
                    strClean$str = strClean$str;
                    str2 = str2;
                }
                jsonElementClean = (JsonElement) JsonElementKt.JsonPrimitive(TracePayload.MASK);
                linkedHashMap.put(key, jsonElementClean);
                strClean$str2 = str5;
                map2 = map4;
                strText = str3;
                map3 = map;
                i2 = i;
                str = str;
                strClean$str = strClean$str;
                str2 = str2;
            }
            return new JsonObject(linkedHashMap);
        }

        private static final String clean$str(JsonElement $v, String key) {
            Object obj = ((JsonObject) $v).get(key);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001d  */
        private static final JsonElement clean$arguments(View this$0, int $depth, String name, JsonElement args) {
            String raw;
            JsonPrimitive jsonPrimitive = args instanceof JsonPrimitive ? (JsonPrimitive) args : null;
            if (jsonPrimitive != null) {
                JsonPrimitive it = jsonPrimitive;
                JsonPrimitive jsonPrimitive2 = it.isString() ? jsonPrimitive : null;
                if (jsonPrimitive2 == null || (raw = jsonPrimitive2.getContent()) == null) {
                    raw = args.toString();
                }
            } else {
                raw = args.toString();
            }
            JsonElement safe = this$0.clean(this$0.parsed(Redactor.INSTANCE.args((Verb) this$0.verb.invoke(name), raw, true)), $depth + 1);
            return ((args instanceof JsonPrimitive) && ((JsonPrimitive) args).isString()) ? this$0.encoded(raw, safe) : safe;
        }

        private static final JsonElement clean$result(View this$0, int $depth, Verb op, JsonElement item) {
            int $i$f$map;
            Iterable $this$mapTo$iv$iv;
            JsonElement jsonElementClean;
            Verb verb = op;
            if (verb == Verb.AskUser) {
                return JsonElementKt.JsonPrimitive(TracePayload.MASK);
            }
            if (!(item instanceof JsonArray)) {
                return clean$result$plain(this$0, verb, $depth, item);
            }
            Iterable $this$map$iv = (Iterable) item;
            int $i$f$map2 = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv2 = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv2) {
                Map map = (JsonElement) item$iv$iv;
                if (!(map instanceof JsonObject) || !Intrinsics.areEqual(this$0.text((JsonObject) map, "type"), "text")) {
                    $i$f$map = $i$f$map2;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                    jsonElementClean = this$0.clean(map, $depth + 1);
                } else {
                    Map $this$mapValues$iv = map;
                    Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
                    Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
                    Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                    for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                        Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                        Map $this$mapValuesTo$iv$iv2 = $this$mapValuesTo$iv$iv;
                        Object key = it$iv$iv.getKey();
                        Map.Entry entry = (Map.Entry) element$iv$iv$iv;
                        int $i$f$map3 = $i$f$map2;
                        String field = (String) entry.getKey();
                        Iterable $this$mapTo$iv$iv3 = $this$mapTo$iv$iv2;
                        JsonElement element = (JsonElement) entry.getValue();
                        destination$iv$iv2.put(key, Intrinsics.areEqual(field, "text") ? clean$result$plain(this$0, verb, $depth, element) : this$0.clean(element, $depth + 1));
                        verb = op;
                        $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv2;
                        $this$mapTo$iv$iv2 = $this$mapTo$iv$iv3;
                        $i$f$map2 = $i$f$map3;
                    }
                    $i$f$map = $i$f$map2;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                    jsonElementClean = (JsonElement) new JsonObject(destination$iv$iv2);
                }
                destination$iv$iv.add(jsonElementClean);
                verb = op;
                $this$map$iv = $this$map$iv;
                $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                $i$f$map2 = $i$f$map;
            }
            return new JsonArray((List) destination$iv$iv);
        }

        private static final JsonElement clean$result$plain(View this$0, Verb $op, int $depth, JsonElement element) {
            JsonElement value;
            String content = null;
            JsonPrimitive jsonPrimitive = element instanceof JsonPrimitive ? (JsonPrimitive) element : null;
            if (jsonPrimitive != null) {
                JsonPrimitive it = jsonPrimitive;
                if (!it.isString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    content = jsonPrimitive.getContent();
                }
            }
            String raw = content;
            if (raw == null || (value = this$0.parsed(raw)) == null) {
                value = element;
            }
            JsonElement safe = this$0.clean(value instanceof JsonObject ? (JsonElement) Redactor.INSTANCE.result($op, (JsonObject) value) : value, $depth + 1);
            return raw == null ? safe : this$0.encoded(raw, safe);
        }

        private final String text(JsonObject $this$text, String key) {
            Object obj = $this$text.get(key);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
            return null;
        }

        private final JsonPrimitive encoded(String original, JsonElement safe) {
            if (Intrinsics.areEqual(parsed(original), safe)) {
                return JsonElementKt.JsonPrimitive(original);
            }
            return ((safe instanceof JsonPrimitive) && ((JsonPrimitive) safe).isString()) ? (JsonPrimitive) safe : JsonElementKt.JsonPrimitive(safe.toString());
        }

        private final JsonElement parsed(String s) {
            Object objJsonPrimitive;
            try {
                Result.Companion companion = Result.Companion;
                View view = this;
                objJsonPrimitive = Result.constructor-impl(Json.Default.parseToJsonElement(s));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objJsonPrimitive = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(objJsonPrimitive) != null) {
                objJsonPrimitive = JsonElementKt.JsonPrimitive(s);
            }
            return (JsonElement) objJsonPrimitive;
        }
    }
}
