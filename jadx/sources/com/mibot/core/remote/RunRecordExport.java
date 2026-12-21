package com.mibot.core.remote;

import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSummary;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RunRecordExport.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u001e\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/remote/RunRecordExport;", "", "<init>", "()V", "FORMAT", "", "RUN_ID", "Lkotlin/text/Regex;", "getRUN_ID", "()Lkotlin/text/Regex;", "JSON_TEXT", "", "", "of", "Lcom/mibot/core/remote/RunRecordExport$Payload;", "record", "Lcom/mibot/core/remote/RunExportRecord;", "redact", "Lkotlinx/serialization/json/JsonElement;", "element", "putNullable", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "key", "value", "Payload", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class RunRecordExport {
    public static final int FORMAT = 1;
    public static final RunRecordExport INSTANCE = new RunRecordExport();
    private static final Regex RUN_ID = new Regex("\\d{8}-\\d{6}-[a-z0-9]{6}");
    private static final Set<String> JSON_TEXT = SetsKt.setOf(new String[]{"argsJson", "resultJson", "detailJson"});

    private RunRecordExport() {
    }

    public final Regex getRUN_ID() {
        return RUN_ID;
    }

    /* JADX INFO: compiled from: RunRecordExport.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/remote/RunRecordExport$Payload;", "", "json", "Lkotlinx/serialization/json/JsonObject;", "jsonl", "", "<init>", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "getJson", "()Lkotlinx/serialization/json/JsonObject;", "getJsonl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public static final /* data */ class Payload {
        private final JsonObject json;
        private final String jsonl;

        public static /* synthetic */ Payload copy$default(Payload payload, JsonObject jsonObject, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                jsonObject = payload.json;
            }
            if ((i & 2) != 0) {
                str = payload.jsonl;
            }
            return payload.copy(jsonObject, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonObject getJson() {
            return this.json;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJsonl() {
            return this.jsonl;
        }

        public final Payload copy(JsonObject json, String jsonl) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(jsonl, "jsonl");
            return new Payload(json, jsonl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.areEqual(this.json, payload.json) && Intrinsics.areEqual(this.jsonl, payload.jsonl);
        }

        public int hashCode() {
            return (this.json.hashCode() * 31) + this.jsonl.hashCode();
        }

        public String toString() {
            return "Payload(json=" + this.json + ", jsonl=" + this.jsonl + ")";
        }

        public Payload(JsonObject json, String jsonl) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(jsonl, "jsonl");
            this.json = json;
            this.jsonl = jsonl;
        }

        public final JsonObject getJson() {
            return this.json;
        }

        public final String getJsonl() {
            return this.jsonl;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x010f  */
    public final Payload of(RunExportRecord record) throws NoWhenBranchMatchedException {
        boolean partial;
        boolean z;
        JsonElement jsonElementRedact;
        Intrinsics.checkNotNullParameter(record, "record");
        Iterable $this$map$iv = record.getEvents();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            RunEvent.Media media = (RunEvent) item$iv$iv;
            if (!(media instanceof RunEvent.Media)) {
                jsonElementRedact = INSTANCE.redact(RunEvent.Companion.getJson().parseToJsonElement(RunEvent.Companion.encode(media)));
            } else {
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "type", "media");
                JsonElementBuildersKt.put(builder$iv, "atMs", Long.valueOf(media.getAtMs()));
                JsonElementBuildersKt.put(builder$iv, "mediaId", Integer.valueOf(media.getMediaId()));
                JsonElementBuildersKt.put(builder$iv, "step", Integer.valueOf(media.getStep()));
                jsonElementRedact = (JsonElement) builder$iv.build();
            }
            destination$iv$iv.add(jsonElementRedact);
        }
        List events = (List) destination$iv$iv;
        RunSummary it = record.getSummary();
        JsonElement summary = it != null ? INSTANCE.redact(RunEvent.Companion.getJson().parseToJsonElement(RunEvent.Companion.getJson().encodeToString(RunSummary.Companion.serializer(), it))) : null;
        RunSummary summary2 = record.getSummary();
        if ((summary2 != null ? summary2.getEndedAtMs() : null) == null) {
            Iterable $this$none$iv = record.getEvents();
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it2 = $this$none$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object element$iv = it2.next();
                        if (((RunEvent) element$iv) instanceof RunEvent.TaskEnded) {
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
                partial = true;
            } else {
                partial = false;
            }
        } else {
            partial = false;
        }
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "exportFormat", (Number) 1);
        JsonElementBuildersKt.put(builder$iv2, "partial", Boolean.valueOf(partial));
        JsonElementBuildersKt.put(builder$iv2, "includesScreenshots", false);
        INSTANCE.putNullable(builder$iv2, "task_id", record.getTaskId());
        INSTANCE.putNullable(builder$iv2, "conversation_id", record.getConversationId());
        INSTANCE.putNullable(builder$iv2, "run_id", record.getRunId());
        builder$iv2.put("run", summary == null ? (JsonElement) JsonNull.INSTANCE : summary);
        Map mapBuild = builder$iv2.build();
        JsonObject json = new JsonObject(MapsKt.plus(mapBuild, TuplesKt.to("events", new JsonArray(events))));
        StringBuilder $this$of_u24lambda_u246 = new StringBuilder();
        $this$of_u24lambda_u246.append(mapBuild.toString());
        $this$of_u24lambda_u246.append('\n');
        List $this$forEach$iv = events;
        for (Object element$iv2 : $this$forEach$iv) {
            $this$of_u24lambda_u246.append(((JsonElement) element$iv2).toString());
            $this$of_u24lambda_u246.append('\n');
        }
        String jsonl = $this$of_u24lambda_u246.toString();
        return new Payload(json, jsonl);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JsonElement redact(JsonElement element) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(element, "element");
        if (!(element instanceof JsonObject)) {
            if (!(element instanceof JsonArray)) {
                if (element instanceof JsonPrimitive) {
                    return (JsonElement) (((JsonPrimitive) element).isString() ? JsonElementKt.JsonPrimitive(Redactor.INSTANCE.text(((JsonPrimitive) element).getContent())) : (JsonPrimitive) element);
                }
                throw new NoWhenBranchMatchedException();
            }
            Iterable $this$map$iv = (Iterable) element;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement p0 = (JsonElement) item$iv$iv;
                destination$iv$iv.add(redact(p0));
            }
            return new JsonArray((List) destination$iv$iv);
        }
        Map $this$mapValues$iv = (Map) element;
        Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String key2 = (String) entry.getKey();
            JsonPrimitive jsonPrimitive = (JsonElement) entry.getValue();
            destination$iv$iv2.put(key, (JSON_TEXT.contains(key2) && (jsonPrimitive instanceof JsonPrimitive) && jsonPrimitive.isString()) ? (JsonElement) JsonElementKt.JsonPrimitive(Redactor.INSTANCE.pageData(jsonPrimitive.getContent())) : INSTANCE.redact(jsonPrimitive));
        }
        return new JsonObject(destination$iv$iv2);
    }

    private final void putNullable(JsonObjectBuilder $this$putNullable, String key, String value) {
        if (value == null) {
            $this$putNullable.put(key, JsonNull.INSTANCE);
        } else {
            JsonElementBuildersKt.put($this$putNullable, key, value);
        }
    }
}
