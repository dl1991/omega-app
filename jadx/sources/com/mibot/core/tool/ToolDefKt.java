package com.mibot.core.tool;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ToolDef.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0000\u001a-\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\u0010\n\u001a\u0010\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0000\"\u000e\u0010\r\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"str", "Lkotlinx/serialization/json/JsonObject;", "d", "", "enum", "", "int", "min", "", "max", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lkotlinx/serialization/json/JsonObject;", "bool", "strArray", "REASON_NOTE", "COORD", "REF", "SNAP", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolDefKt {
    public static final String COORD = "Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.";
    public static final String REASON_NOTE = "Optional short note on why you are calling this, in the user's language; shown to the user as the step label.";
    public static final String REF = "Element ref such as @e3 from the latest read of this screen; must be paired with its snapshotId.";
    public static final String SNAP = "snapshotId of the screen read that produced the ref. A mismatch returns ref_expired.";

    public static final JsonObject str(String d, List<String> list) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(builder$iv, "description", d);
        if (list != null) {
            List<String> $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            builder$iv.put("enum", new JsonArray((List) destination$iv$iv));
        }
        return builder$iv.build();
    }

    public static /* synthetic */ JsonObject str$default(String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return str(str, list);
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    public static final JsonObject m8855int(String d, Integer min, Integer max) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        JsonElementBuildersKt.put(builder$iv, "description", d);
        if (min != null) {
            int it = min.intValue();
            JsonElementBuildersKt.put(builder$iv, "minimum", Integer.valueOf(it));
        }
        if (max != null) {
            int it2 = max.intValue();
            JsonElementBuildersKt.put(builder$iv, "maximum", Integer.valueOf(it2));
        }
        return builder$iv.build();
    }

    public static /* synthetic */ JsonObject int$default(String str, Integer num, Integer num2, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        return m8855int(str, num, num2);
    }

    public static final JsonObject bool(String d) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "boolean");
        JsonElementBuildersKt.put(builder$iv, "description", d);
        return builder$iv.build();
    }

    public static final JsonObject strArray(String d, int max) {
        Intrinsics.checkNotNullParameter(d, "d");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "array");
        JsonElementBuildersKt.put(builder$iv, "description", d);
        JsonElementBuildersKt.put(builder$iv, "maxItems", Integer.valueOf(max));
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        Unit unit = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        return builder$iv.build();
    }
}
