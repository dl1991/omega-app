package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ToolDef.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/tool/ToolDef;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "props", "", "Lkotlinx/serialization/json/JsonObject;", "required", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getDescription", "getProps", "()Ljava/util/Map;", "getRequired", "()Ljava/util/List;", "allowed", "", "getAllowed", "()Ljava/util/Set;", "ownReason", "", "getOwnReason", "()Z", "spec", "Lcom/mibot/core/model/ToolSpec;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolDef {
    private final Set<String> allowed;
    private final String description;
    private final String name;
    private final boolean ownReason;
    private final Map<String, JsonObject> props;
    private final List<String> required;

    public ToolDef(String name, String description, Map<String, JsonObject> props, List<String> required) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(required, "required");
        this.name = name;
        this.description = description;
        this.props = props;
        this.required = required;
        this.allowed = SetsKt.plus(this.props.keySet(), HelperHandoff.KEY_REASON);
        this.ownReason = this.props.containsKey(HelperHandoff.KEY_REASON);
    }

    public /* synthetic */ ToolDef(String str, String str2, Map map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<String, JsonObject> getProps() {
        return this.props;
    }

    public final List<String> getRequired() {
        return this.required;
    }

    public final Set<String> getAllowed() {
        return this.allowed;
    }

    public final boolean getOwnReason() {
        return this.ownReason;
    }

    public final ToolSpec spec() {
        String str = this.name;
        String str2 = this.description;
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i = 0;
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        for (Map.Entry<String, JsonObject> entry : this.props.entrySet()) {
            int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
            String k = entry.getKey();
            JsonObject v = entry.getValue();
            builder$iv2.put(k, v);
            $i$f$buildJsonObject = $i$f$buildJsonObject2;
            i = i;
        }
        if (!this.ownReason) {
            builder$iv2.put(HelperHandoff.KEY_REASON, ToolDefKt.str$default(ToolDefKt.REASON_NOTE, null, 2, null));
        }
        Unit unit = Unit.INSTANCE;
        builder$iv.put("properties", builder$iv2.build());
        Iterable $this$map$iv = this.required;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.JsonPrimitive(it));
        }
        builder$iv.put("required", new JsonArray((List) destination$iv$iv));
        JsonElementBuildersKt.put(builder$iv, "additionalProperties", (Boolean) false);
        Unit unit2 = Unit.INSTANCE;
        return new ToolSpec(str, str2, builder$iv.build().toString());
    }
}
