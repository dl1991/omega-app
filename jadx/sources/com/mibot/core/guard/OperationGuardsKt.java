package com.mibot.core.guard;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OperationGuards.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\u0006\u001a\u0016\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {BuildConfig.UPDATE_CHANNEL, "", "e", "Lkotlinx/serialization/json/JsonElement;", "num", "", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Double;", "SWIPE_KEYS", "", "actionSignature", "tool", "args", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OperationGuardsKt {
    private static final List<String> SWIPE_KEYS = CollectionsKt.listOf((Object[]) new String[]{"startX", "startY", "endX", "endY"});

    /* JADX WARN: Multi-variable type inference failed */
    private static final String stable(final JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            return CollectionsKt.joinToString$default(CollectionsKt.sorted(((JsonObject) jsonElement).keySet()), ",", "{", "}", 0, null, new Function1() { // from class: com.mibot.core.guard.OperationGuardsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OperationGuardsKt.stable$lambda$0(jsonElement, (String) obj);
                }
            }, 24, null);
        }
        return jsonElement instanceof JsonArray ? CollectionsKt.joinToString$default((Iterable) jsonElement, ",", "[", "]", 0, null, new Function1() { // from class: com.mibot.core.guard.OperationGuardsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OperationGuardsKt.stable$lambda$1((JsonElement) obj);
            }
        }, 24, null) : jsonElement.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence stable$lambda$0(JsonElement $e, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        JsonPrimitive JsonPrimitive = JsonElementKt.JsonPrimitive(it);
        Object obj = ((JsonObject) $e).get((Object) it);
        Intrinsics.checkNotNull(obj);
        return JsonPrimitive + ":" + stable((JsonElement) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence stable$lambda$1(JsonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return stable(it);
    }

    private static final Double num(JsonElement e) {
        JsonPrimitive jsonPrimitive = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getDoubleOrNull(jsonPrimitive);
        }
        return null;
    }

    public static final String actionSignature(String tool, JsonObject args) {
        boolean z;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Map n = MapsKt.toMutableMap(args);
        n.remove(HelperHandoff.KEY_REASON);
        Double x = num((JsonElement) n.get("x"));
        Double y = num((JsonElement) n.get("y"));
        if (x != null && y != null) {
            double d = 50;
            n.put("x", JsonElementKt.JsonPrimitive(Long.valueOf((long) Math.floor(x.doubleValue() / d))));
            n.put("y", JsonElementKt.JsonPrimitive(Long.valueOf((long) Math.floor(y.doubleValue() / d))));
        }
        Iterable $this$map$iv = SWIPE_KEYS;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(num((JsonElement) n.get(it)));
        }
        List s = (List) destination$iv$iv;
        List $this$all$iv = s;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator it2 = $this$all$iv.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object element$iv = it2.next();
                    Double it3 = (Double) element$iv;
                    if (!(it3 != null)) {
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
            Object obj = s.get(2);
            Intrinsics.checkNotNull(obj);
            double dDoubleValue = ((Number) obj).doubleValue();
            Object obj2 = s.get(0);
            Intrinsics.checkNotNull(obj2);
            double dx = dDoubleValue - ((Number) obj2).doubleValue();
            Object obj3 = s.get(3);
            Intrinsics.checkNotNull(obj3);
            double dDoubleValue2 = ((Number) obj3).doubleValue();
            Object obj4 = s.get(1);
            Intrinsics.checkNotNull(obj4);
            double dy = dDoubleValue2 - ((Number) obj4).doubleValue();
            boolean vertical = Math.abs(dy) >= Math.abs(dx);
            n.put("swipeDirection", JsonElementKt.JsonPrimitive((vertical ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : "H") + ((vertical ? dy : dx) < 0.0d ? "-" : "+")));
            Iterable $this$forEach$iv = SWIPE_KEYS;
            for (Object element$iv2 : $this$forEach$iv) {
                String it4 = (String) element$iv2;
                n.remove(it4);
            }
        }
        return tool + "|" + stable(new JsonObject(n));
    }
}
