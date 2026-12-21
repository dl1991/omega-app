package com.mibot.core.model;

import com.mibot.core.context.StepSummary;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: LeakedToolMarkup.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J&\u0010\"\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0$H\u0002J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0&2\u0006\u0010'\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mibot/core/model/LeakedToolMarkup;", "", "<init>", "()V", "B", "", "bars", "prefix", "INVOKE", "Lkotlin/text/Regex;", "PARAM", "TAG", "TOOL_CALL_BLOCK", "PIPE_TOOL_CALL_BLOCK", "json", "Lkotlinx/serialization/json/Json;", "PARTIAL_TAIL", "stripMarkup", "text", "scan", "Lcom/mibot/core/model/LeakedToolMarkup$Scan;", "repair", "Lcom/mibot/core/model/ModelReply;", "reply", "paramsJson", "block", "jsonValue", "Lkotlinx/serialization/json/JsonElement;", "raw", "callId", "c", "Lcom/mibot/core/model/LeakedToolMarkup$Invocation;", "index", "", "extractJsonBlocks", "calls", "", "invocationsOf", "", "body", "Invocation", "Scan", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeakedToolMarkup {
    private static final String B = "[｜|]";
    public static final LeakedToolMarkup INSTANCE = new LeakedToolMarkup();
    private static final Regex INVOKE = new Regex(INSTANCE.bars("<") + "\\s*invoke\\s+name\\s*=\\s*\"([^\"]*)\"\\s*>(.*?)</[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}\\s*invoke\\s*>", RegexOption.DOT_MATCHES_ALL);
    private static final Regex PARAM = new Regex(INSTANCE.bars("<") + "\\s*parameter\\s+name\\s*=\\s*\"([^\"]*)\"(?:\\s+string\\s*=\\s*\"(true|false)\")?\\s*>(.*?)</[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}\\s*parameter\\s*>", RegexOption.DOT_MATCHES_ALL);
    private static final Regex TAG = new Regex("</?[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}[^>]*>");
    private static final Regex TOOL_CALL_BLOCK = new Regex("<tool_call>\\s*(.*?)\\s*</tool_call>", RegexOption.DOT_MATCHES_ALL);
    private static final Regex PIPE_TOOL_CALL_BLOCK = new Regex("<[｜|]{1,2}tool_call[｜|]{1,2}\\s*>(.*?)</[｜|]{1,2}tool_call[｜|]{1,2}\\s*>", RegexOption.DOT_MATCHES_ALL);
    private static final Json json = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.model.LeakedToolMarkup$$ExternalSyntheticLambda1
        public final Object invoke(Object obj) {
            return LeakedToolMarkup.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, (Object) null);
    private static final Regex PARTIAL_TAIL = new Regex("^/?[｜|]{1,2}\\s*(?:D(?:S(?:M(?:L.*)?)?)?)?$", RegexOption.DOT_MATCHES_ALL);

    /* JADX INFO: compiled from: LeakedToolMarkup.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/model/LeakedToolMarkup$Invocation;", "", "name", "", "argsJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getArgsJson", "component1", "component2", "copy", "equals", "", StepSummary.OTHER, "hashCode", "", "toString", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Invocation {
        private final String argsJson;
        private final String name;

        public static /* synthetic */ Invocation copy$default(Invocation invocation, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invocation.name;
            }
            if ((i & 2) != 0) {
                str2 = invocation.argsJson;
            }
            return invocation.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArgsJson() {
            return this.argsJson;
        }

        public final Invocation copy(String name, String argsJson) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            return new Invocation(name, argsJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Invocation)) {
                return false;
            }
            Invocation invocation = (Invocation) other;
            return Intrinsics.areEqual(this.name, invocation.name) && Intrinsics.areEqual(this.argsJson, invocation.argsJson);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.argsJson.hashCode();
        }

        public String toString() {
            return "Invocation(name=" + this.name + ", argsJson=" + this.argsJson + ")";
        }

        public Invocation(String name, String argsJson) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            this.name = name;
            this.argsJson = argsJson;
        }

        public final String getArgsJson() {
            return this.argsJson;
        }

        public final String getName() {
            return this.name;
        }
    }

    private LeakedToolMarkup() {
    }

    /* JADX INFO: compiled from: LeakedToolMarkup.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/model/LeakedToolMarkup$Scan;", "", "text", "", "calls", "", "Lcom/mibot/core/model/LeakedToolMarkup$Invocation;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getCalls", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", StepSummary.OTHER, "hashCode", "", "toString", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Scan {
        private final List<Invocation> calls;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Scan copy$default(Scan scan, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = scan.text;
            }
            if ((i & 2) != 0) {
                list = scan.calls;
            }
            return scan.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Invocation> component2() {
            return this.calls;
        }

        public final Scan copy(String text, List<Invocation> calls) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(calls, "calls");
            return new Scan(text, calls);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scan)) {
                return false;
            }
            Scan scan = (Scan) other;
            return Intrinsics.areEqual(this.text, scan.text) && Intrinsics.areEqual(this.calls, scan.calls);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.calls.hashCode();
        }

        public String toString() {
            return "Scan(text=" + this.text + ", calls=" + this.calls + ")";
        }

        public Scan(String text, List<Invocation> list) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(list, "calls");
            this.text = text;
            this.calls = list;
        }

        public final List<Invocation> getCalls() {
            return this.calls;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final String bars(String prefix) {
        return prefix + "[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final String stripMarkup(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return scan(text).getText();
    }

    public final Scan scan(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return new Scan(text, CollectionsKt.emptyList());
        }
        String rest = text;
        List calls = new ArrayList();
        if (StringsKt.contains(rest, "DSML", true)) {
            for (MatchResult m : Regex.findAll$default(INVOKE, rest, 0, 2, (Object) null)) {
                String name = StringsKt.trim((String) m.getGroupValues().get(1)).toString();
                if (!(name.length() == 0)) {
                    calls.add(new Invocation(name, paramsJson((String) m.getGroupValues().get(2))));
                }
            }
            if (!calls.isEmpty()) {
                rest = INVOKE.replace(rest, " ");
            }
            rest = TAG.replace(rest, " ");
        }
        String rest2 = extractJsonBlocks(extractJsonBlocks(rest, TOOL_CALL_BLOCK, calls), PIPE_TOOL_CALL_BLOCK, calls);
        int lt = StringsKt.lastIndexOf$default(rest2, '<', 0, false, 6, (Object) null);
        if (lt >= 0) {
            String tail = rest2.substring(lt + 1);
            Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
            if (!StringsKt.contains$default(tail, '>', false, 2, (Object) null) && PARTIAL_TAIL.matches(tail)) {
                String strSubstring = rest2.substring(0, lt);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                rest2 = strSubstring;
            }
        }
        if (calls.isEmpty() && Intrinsics.areEqual(rest2, text)) {
            return new Scan(text, CollectionsKt.emptyList());
        }
        return new Scan(StringsKt.trim(new Regex("\n{3,}").replace(CollectionsKt.joinToString$default(StringsKt.lines(rest2), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.model.LeakedToolMarkup$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return LeakedToolMarkup.scan$lambda$1((String) obj);
            }
        }, 30, (Object) null), "\n\n")).toString(), calls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scan$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trimEnd(it).toString();
    }

    public final ModelReply repair(ModelReply reply) {
        boolean z;
        LeakedToolMarkup leakedToolMarkup = this;
        Intrinsics.checkNotNullParameter(reply, "reply");
        Iterable $this$none$iv = reply.getParts();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Part it2 = (Part) element$iv;
                    if ((it2 instanceof Part.Text) || (it2 instanceof Part.Thinking)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            return reply;
        }
        List out = new ArrayList();
        List calls = new ArrayList();
        boolean changed = false;
        for (Part p : reply.getParts()) {
            if (p instanceof Part.Thinking) {
                String cleaned = leakedToolMarkup.stripMarkup(((Part.Thinking) p).getText());
                if (!Intrinsics.areEqual(cleaned, ((Part.Thinking) p).getText())) {
                    changed = true;
                }
                if (cleaned.length() > 0) {
                    out.add(new Part.Thinking(cleaned, (String) null, 2, (DefaultConstructorMarker) null));
                }
            } else if (!(p instanceof Part.Text)) {
                out.add(p);
            } else {
                Scan scan = leakedToolMarkup.scan(((Part.Text) p).getText());
                if (!Intrinsics.areEqual(scan.getText(), ((Part.Text) p).getText()) || !scan.getCalls().isEmpty()) {
                    changed = true;
                }
                if (scan.getText().length() > 0) {
                    out.add(new Part.Text(scan.getText()));
                }
                Iterable $this$forEach$iv = scan.getCalls();
                for (Object element$iv2 : $this$forEach$iv) {
                    Invocation c = (Invocation) element$iv2;
                    calls.add(new Part.ToolCall(INSTANCE.callId(c, calls.size()), c.getName(), c.getArgsJson(), (String) null, 8, (DefaultConstructorMarker) null));
                    changed = changed;
                }
                leakedToolMarkup = this;
            }
        }
        if (!changed) {
            return reply;
        }
        CollectionsKt.addAll(out, calls);
        return new ModelReply(out, calls.isEmpty() ? reply.getStopReason() : StopReason.ToolUse, reply.getUsage());
    }

    private final String paramsJson(String block) {
        if (Regex.find$default(PARAM, block, 0, 2, (Object) null) == null) {
            return "{}";
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        for (MatchResult m : Regex.findAll$default(PARAM, block, 0, 2, (Object) null)) {
            String name = StringsKt.trim((String) m.getGroupValues().get(1)).toString();
            if (!(name.length() == 0)) {
                String raw = (String) m.getGroupValues().get(3);
                boolean isString = true ^ Intrinsics.areEqual(m.getGroupValues().get(2), "false");
                builder$iv.put(name, isString ? (JsonElement) JsonElementKt.JsonPrimitive(raw) : INSTANCE.jsonValue(raw));
            }
        }
        return builder$iv.build().toString();
    }

    private final JsonElement jsonValue(String raw) {
        try {
            return json.parseToJsonElement(raw);
        } catch (Exception e) {
            return JsonElementKt.JsonPrimitive(raw);
        }
    }

    private final String callId(Invocation c, int index) {
        return "leaked_" + Integer.toHexString((c.getName() + "\u0000" + c.getArgsJson()).hashCode()) + "_" + index;
    }

    private final String extractJsonBlocks(String text, Regex block, final List<Invocation> calls) {
        return block.replace(text, new Function1() { // from class: com.mibot.core.model.LeakedToolMarkup$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return LeakedToolMarkup.extractJsonBlocks$lambda$6(calls, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence extractJsonBlocks$lambda$6(List $calls, MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        List<Invocation> listInvocationsOf = INSTANCE.invocationsOf((String) m.getGroupValues().get(1));
        if (listInvocationsOf.isEmpty()) {
            value = m.getValue();
        } else {
            value = " ";
            CollectionsKt.addAll($calls, listInvocationsOf);
        }
        return value;
    }

    private final List<Invocation> invocationsOf(String body) {
        List items;
        List items2;
        Iterable $this$mapNotNull$iv;
        String string;
        String contentOrNull;
        try {
            Iterable toJsonElement = json.parseToJsonElement(body);
            if (toJsonElement instanceof JsonArray) {
                items = CollectionsKt.toList(toJsonElement);
            } else {
                if (!(toJsonElement instanceof JsonObject)) {
                    return CollectionsKt.emptyList();
                }
                items = CollectionsKt.listOf(toJsonElement);
            }
            List $this$mapNotNull$iv2 = items;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
                Iterable iterable = toJsonElement;
                Invocation invocation = null;
                JsonObject obj = jsonObject instanceof JsonObject ? jsonObject : null;
                if (obj == null) {
                    items2 = items;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                } else {
                    Object obj2 = obj.get("name");
                    items2 = items;
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    String name = (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? null : StringsKt.trim(contentOrNull).toString();
                    if (name == null) {
                        name = "";
                    }
                    if (name.length() == 0) {
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    } else {
                        JsonElement args = (JsonElement) obj.get("arguments");
                        if (args == null) {
                            args = (JsonElement) obj.get("parameters");
                        }
                        if (args == null) {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            string = "{}";
                        } else {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            if (args instanceof JsonPrimitive) {
                                Intrinsics.checkNotNull(args, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
                                string = JsonElementKt.getContentOrNull((JsonPrimitive) args);
                                if (string == null) {
                                    string = "{}";
                                }
                            } else {
                                string = args.toString();
                            }
                        }
                        invocation = new Invocation(name, string);
                    }
                }
                if (invocation != null) {
                    destination$iv$iv.add(invocation);
                }
                toJsonElement = iterable;
                items = items2;
                $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            }
            return (List) destination$iv$iv;
        } catch (Exception e) {
            return CollectionsKt.emptyList();
        }
    }
}
