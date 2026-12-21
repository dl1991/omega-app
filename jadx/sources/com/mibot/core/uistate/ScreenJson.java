package com.mibot.core.uistate;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScreenText.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/uistate/ScreenJson;", "", "<init>", "()V", "elements", "Lkotlin/Pair;", "Lkotlinx/serialization/json/JsonArray;", "", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "maxElements", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenJson {
    public static final ScreenJson INSTANCE = new ScreenJson();

    private ScreenJson() {
    }

    public final Pair<JsonArray, Integer> elements(ScreenSnapshot s, int maxElements) {
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((UiElement) element$iv$iv).getMeaningful()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List all = (List) destination$iv$iv;
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        for (UiElement e : CollectionsKt.take(all, maxElements)) {
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "ref", e.getRef());
            JsonElementBuildersKt.put(builder$iv2, InterfacesKt.DESCRIBED_ROLE, e.getRole());
            JsonElementBuildersKt.put(builder$iv2, HintConstants.AUTOFILL_HINT_NAME, e.getName());
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            int centerX = e.getCenterX();
            int $i$f$buildJsonArray2 = $i$f$buildJsonArray;
            int $i$f$buildJsonArray3 = s.getWidth();
            JsonElementBuildersKt.put(builder$iv3, "x", Integer.valueOf(ScreenPortKt.normalize(centerX, $i$f$buildJsonArray3)));
            JsonElementBuildersKt.put(builder$iv3, "y", Integer.valueOf(ScreenPortKt.normalize(e.getCenterY(), s.getHeight())));
            Unit unit = Unit.INSTANCE;
            builder$iv2.put("center", builder$iv3.build());
            Iterable $this$map$iv = e.getBounds();
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(JsonElementKt.JsonPrimitive(Integer.valueOf(((Number) item$iv$iv).intValue())));
                $this$map$iv = $this$map$iv;
            }
            builder$iv2.put("bounds", new JsonArray((List) destination$iv$iv2));
            String it = e.getResourceId();
            if (it != null) {
                JsonElementBuildersKt.put(builder$iv2, "resourceId", it);
            }
            if (e.getHint()) {
                JsonElementBuildersKt.put(builder$iv2, "hint", (Boolean) true);
            }
            builder$iv.add(builder$iv2.build());
            $i$f$buildJsonArray = $i$f$buildJsonArray2;
        }
        JsonArray arr = builder$iv.build();
        return TuplesKt.to(arr, Integer.valueOf(RangesKt.coerceAtLeast(all.size() - arr.size(), 0)));
    }
}
