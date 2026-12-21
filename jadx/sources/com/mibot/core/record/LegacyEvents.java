package com.mibot.core.record;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.PlaceKind;
import com.openminis.app.data.session.SessionStorage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LegacyEvents.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\t2\u0006\u0010\n\u001a\u00020\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/record/LegacyEvents;", "", "<init>", "()V", "upgrade", "Lkotlinx/serialization/json/JsonElement;", "e", "str", "", "Lkotlinx/serialization/json/JsonObject;", "k", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyEvents {
    public static final LegacyEvents INSTANCE = new LegacyEvents();

    private LegacyEvents() {
    }

    public final JsonElement upgrade(JsonElement e) {
        Pair pair;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(e, "e");
        JsonObject o = e instanceof JsonObject ? (JsonObject) e : null;
        if (o == null) {
            return e;
        }
        Object obj = o.get((Object) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (!Intrinsics.areEqual(contentOrNull, "screen_text")) {
            if (!Intrinsics.areEqual(contentOrNull, "screen_saved")) {
                return o;
            }
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, SessionStorage.MEDIA_DIR);
            JsonElement it = (JsonElement) o.get((Object) "atMs");
            if (it != null) {
                builder$iv.put("atMs", it);
            }
            JsonElement it2 = (JsonElement) o.get((Object) "screenshotId");
            if (it2 != null) {
                builder$iv.put("mediaId", it2);
            }
            JsonElement it3 = (JsonElement) o.get((Object) "step");
            if (it3 != null) {
                builder$iv.put("step", it3);
            }
            JsonElement it4 = (JsonElement) o.get((Object) KnowledgeIndex.APP);
            if (it4 != null) {
                builder$iv.put("place", it4);
            }
            return builder$iv.build();
        }
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "observed");
        JsonElement it5 = (JsonElement) o.get((Object) "atMs");
        if (it5 != null) {
            builder$iv2.put("atMs", it5);
        }
        JsonElement it6 = (JsonElement) o.get((Object) "step");
        if (it6 != null) {
            builder$iv2.put("step", it6);
        }
        JsonElementBuildersKt.put(builder$iv2, "kind", ObsKind.Read.getWire());
        String site = INSTANCE.str(o, KnowledgeIndex.SITE);
        String app = INSTANCE.str(o, KnowledgeIndex.APP);
        if (site == null || (pair = TuplesKt.to(PlaceKind.Site, site)) == null) {
            pair = app != null ? TuplesKt.to(PlaceKind.App, app) : null;
        }
        if (pair != null) {
            PlaceKind k = (PlaceKind) pair.component1();
            String n = (String) pair.component2();
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv3, "kind", k.getWire());
            JsonElementBuildersKt.put(builder$iv3, HintConstants.AUTOFILL_HINT_NAME, n);
            Unit unit = Unit.INSTANCE;
            builder$iv2.put("place", builder$iv3.build());
            JsonElementBuildersKt.put(builder$iv2, "source", k == PlaceKind.Site ? WebToolKt.WEB : "phone");
        }
        Object obj2 = o.get((Object) "names");
        Iterable iterable = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (iterable != null) {
            Iterable $this$mapNotNull$iv = iterable;
            int $i$f$mapNotNull = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                JsonElement it7 = (JsonElement) element$iv$iv$iv;
                int $i$f$mapNotNull2 = $i$f$mapNotNull;
                JsonPrimitive jsonPrimitive2 = it7 instanceof JsonPrimitive ? (JsonPrimitive) it7 : null;
                String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                if (contentOrNull2 != null) {
                    destination$iv$iv.add(contentOrNull2);
                }
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                $i$f$mapNotNull = $i$f$mapNotNull2;
            }
            listEmptyList = (List) destination$iv$iv;
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        JsonElementBuildersKt.put(builder$iv2, "text", CollectionsKt.joinToString$default(listEmptyList, StringUtils.LF, null, null, 0, null, null, 62, null));
        JsonElement it8 = (JsonElement) o.get((Object) "inputs");
        if (it8 != null) {
            builder$iv2.put("inputs", it8);
        }
        JsonElement it9 = (JsonElement) o.get((Object) "focused");
        if (it9 != null) {
            builder$iv2.put("focused", it9);
        }
        return builder$iv2.build();
    }

    private final String str(JsonObject $this$str, String k) {
        Object obj = $this$str.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
