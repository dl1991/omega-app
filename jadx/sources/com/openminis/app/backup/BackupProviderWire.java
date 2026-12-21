package com.openminis.app.backup;

import com.openminis.app.data.model.ProviderConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BackupProviderWire.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0002R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/backup/BackupProviderWire;", "", "<init>", "()V", "REQUIRED_FIELDS", "", "", "", "ANDROID_DEFAULT_FALLBACK", "IOS_DEFAULT_FALLBACK", "withDefaults", "Lkotlinx/serialization/json/Json;", "encode", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "withFields", "Lkotlinx/serialization/json/JsonObject;", "obj", "full", "fields", "iosFallback", "group", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupProviderWire {
    private static final String ANDROID_DEFAULT_FALLBACK = "default";
    private static final String IOS_DEFAULT_FALLBACK = "limited";
    public static final BackupProviderWire INSTANCE = new BackupProviderWire();
    private static final Map<String, List<String>> REQUIRED_FIELDS = MapsKt.mapOf(TuplesKt.to("instances", CollectionsKt.listOf((Object[]) new String[]{"isEnabled", "appendV1Suffix"})), TuplesKt.to("modelEntries", CollectionsKt.listOf((Object[]) new String[]{"isHidden", "isCustom"})), TuplesKt.to("modelGroups", CollectionsKt.listOf((Object[]) new String[]{"strategy", "fallbackStrategy"})));
    private static final Json withDefaults = JsonKt.Json(BackupFormat.INSTANCE.getJson(), new Function1() { // from class: com.openminis.app.backup.BackupProviderWire$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BackupProviderWire.withDefaults$lambda$0((JsonBuilder) obj);
        }
    });
    public static final int $stable = 8;

    private BackupProviderWire() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit withDefaults$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final String encode(ProviderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        JsonObject slim = JsonElementKt.getJsonObject(BackupFormat.INSTANCE.getJson().encodeToJsonElement(ProviderConfig.INSTANCE.serializer(), config));
        JsonObject full = JsonElementKt.getJsonObject(withDefaults.encodeToJsonElement(ProviderConfig.INSTANCE.serializer(), config));
        LinkedHashMap out = new LinkedHashMap(slim);
        Iterator<Map.Entry<String, List<String>>> it = REQUIRED_FIELDS.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<String>> next = it.next();
            String key = next.getKey();
            List<String> value = next.getValue();
            Object obj = full.get((Object) key);
            JsonArray fullItems = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (fullItems == null) {
                fullItems = new JsonArray(CollectionsKt.emptyList());
            }
            Object obj2 = slim.get((Object) key);
            JsonArray slimItems = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (slimItems == null) {
                slimItems = new JsonArray(CollectionsKt.emptyList());
            }
            LinkedHashMap linkedHashMap = out;
            JsonArray $this$mapIndexed$iv = slimItems;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement item = (JsonElement) item$iv$iv;
                JsonObject obj3 = item instanceof JsonObject ? (JsonObject) item : null;
                if (obj3 != null) {
                    BackupProviderWire backupProviderWire = INSTANCE;
                    int index = index$iv$iv;
                    Object orNull = CollectionsKt.getOrNull(fullItems, index);
                    JsonObject withFields = backupProviderWire.withFields(obj3, orNull instanceof JsonObject ? (JsonObject) orNull : null, value);
                    item = Intrinsics.areEqual(key, "modelGroups") ? INSTANCE.iosFallback(withFields) : withFields;
                }
                destination$iv$iv.add(item);
                index$iv$iv = index$iv$iv2;
                slim = slim;
                full = full;
                it = it;
            }
            linkedHashMap.put(key, new JsonArray((List) destination$iv$iv));
            slim = slim;
        }
        if (!out.containsKey("sessionBindings")) {
            out.put("sessionBindings", new JsonObject(MapsKt.emptyMap()));
        }
        return BackupFormat.INSTANCE.getJson().encodeToString(JsonObject.INSTANCE.serializer(), new JsonObject(out));
    }

    private final JsonObject withFields(JsonObject obj, JsonObject full, List<String> fields) {
        JsonElement it;
        if (full != null) {
            List<String> $this$all$iv = fields;
            boolean z = true;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                for (Object element$iv : $this$all$iv) {
                    if (!obj.containsKey(element$iv)) {
                        z = false;
                        break;
                    }
                }
            }
            if (!z) {
                LinkedHashMap merged = new LinkedHashMap(obj);
                for (String field : fields) {
                    if (!merged.containsKey(field) && (it = (JsonElement) full.get((Object) field)) != null) {
                        merged.put(field, it);
                    }
                }
                return new JsonObject(merged);
            }
        }
        return obj;
    }

    private final JsonObject iosFallback(JsonObject group) {
        Object obj = group.get("fallbackStrategy");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String value = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        return !Intrinsics.areEqual(value, "default") ? group : new JsonObject(MapsKt.plus(group, TuplesKt.to("fallbackStrategy", JsonElementKt.JsonPrimitive(IOS_DEFAULT_FALLBACK))));
    }
}
