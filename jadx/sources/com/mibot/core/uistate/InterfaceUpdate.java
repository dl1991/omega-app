package com.mibot.core.uistate;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: InterfaceUpdate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/uistate/InterfaceUpdate;", "", "<init>", "()V", "between", "Lkotlinx/serialization/json/JsonObject;", "base", "Lcom/mibot/core/uistate/ModelSnapshot;", "current", "baseVisible", "", "maxElements", "", "flags", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "s", "ref", "", "e", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterfaceUpdate {
    public static final InterfaceUpdate INSTANCE = new InterfaceUpdate();

    private InterfaceUpdate() {
    }

    public static /* synthetic */ JsonObject between$default(InterfaceUpdate interfaceUpdate, ModelSnapshot modelSnapshot, ModelSnapshot modelSnapshot2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 200;
        }
        return interfaceUpdate.between(modelSnapshot, modelSnapshot2, z, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final JsonObject between(ModelSnapshot base, ModelSnapshot current, boolean baseVisible, int maxElements) {
        Map before;
        Intrinsics.checkNotNullParameter(current, "current");
        JsonArray all = ScreenJson.INSTANCE.elements(current.getScreen(), Integer.MAX_VALUE).component1();
        if (base == null || !baseVisible || !Intrinsics.areEqual(base.getPort().getPackageName(), current.getPort().getPackageName())) {
            return between$full(current, all, maxElements);
        }
        if (!current.getScreen().getWindows().isEmpty() && !UiTreeJson.INSTANCE.sameWindows(base.getScreen(), current.getScreen())) {
            return between$full(current, all, maxElements);
        }
        Iterable $this$associateBy$iv = ScreenJson.INSTANCE.elements(base.getScreen(), Integer.MAX_VALUE).getFirst();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (JsonElement jsonElement : $this$associateBy$iv) {
            JsonElement p0 = jsonElement;
            destination$iv$iv.put(ref(p0), jsonElement);
        }
        Map before2 = destination$iv$iv;
        JsonArray $this$associateBy$iv2 = all;
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        for (JsonElement jsonElement2 : $this$associateBy$iv2) {
            JsonElement p1 = jsonElement2;
            destination$iv$iv2.put(ref(p1), jsonElement2);
        }
        Map now = destination$iv$iv2;
        JsonArray $this$filter$iv = all;
        Collection destination$iv$iv3 = new ArrayList();
        for (JsonElement it : $this$filter$iv) {
            if (!before2.containsKey(INSTANCE.ref(it))) {
                destination$iv$iv3.add(it);
            }
        }
        List added = (List) destination$iv$iv3;
        Map destination$iv$iv4 = new LinkedHashMap();
        for (Map.Entry element$iv$iv : before2.entrySet()) {
            if (!now.containsKey(element$iv$iv.getKey())) {
                destination$iv$iv4.put(element$iv$iv.getKey(), element$iv$iv.getValue());
            }
        }
        Iterable $this$map$iv = destination$iv$iv4.values();
        int $i$f$map = 0;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement e = (JsonElement) item$iv$iv;
            Intrinsics.checkNotNull(e, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            JsonObject o = (JsonObject) e;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            Iterable $this$map$iv2 = $this$map$iv;
            Map now2 = now;
            int $i$f$map2 = $i$f$map;
            JsonElementBuildersKt.put(builder$iv, "ref", INSTANCE.ref(e));
            JsonElement it2 = (JsonElement) o.get((Object) HintConstants.AUTOFILL_HINT_NAME);
            if (it2 != null) {
                builder$iv.put(HintConstants.AUTOFILL_HINT_NAME, it2);
            }
            JsonElement it3 = (JsonElement) o.get((Object) InterfacesKt.DESCRIBED_ROLE);
            if (it3 != null) {
                builder$iv.put(InterfacesKt.DESCRIBED_ROLE, it3);
            }
            destination$iv$iv5.add(builder$iv.build());
            $this$map$iv = $this$map$iv2;
            now = now2;
            $i$f$map = $i$f$map2;
        }
        List removed = (List) destination$iv$iv5;
        JsonArray $this$mapNotNull$iv = all;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv6 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        Iterator<JsonElement> it4 = $this$mapNotNullTo$iv$iv.iterator();
        while (true) {
            JsonObject jsonObject = null;
            if (!it4.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it4.next();
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            JsonElement jsonElement3 = (JsonElement) element$iv$iv$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            JsonElement old = (JsonElement) before2.get(INSTANCE.ref(jsonElement3));
            if (old == null || Intrinsics.areEqual(old, jsonElement3)) {
                before = before2;
            } else {
                Intrinsics.checkNotNull(old, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                before = before2;
                JsonElement was = (JsonElement) ((JsonObject) old).get((Object) HintConstants.AUTOFILL_HINT_NAME);
                Intrinsics.checkNotNull(jsonElement3, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                if (Intrinsics.areEqual(was, ((JsonObject) jsonElement3).get((Object) HintConstants.AUTOFILL_HINT_NAME))) {
                    jsonObject = (JsonObject) jsonElement3;
                } else {
                    Map map = (Map) jsonElement3;
                    if (was == null) {
                        was = JsonElementKt.JsonPrimitive("");
                    }
                    jsonObject = new JsonObject(MapsKt.plus(map, TuplesKt.to("was", was)));
                }
            }
            if (jsonObject != null) {
                destination$iv$iv6.add(jsonObject);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            before2 = before;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo;
        }
        List changed = (List) destination$iv$iv6;
        int diffChars = new JsonArray(added).toString().length() + new JsonArray(removed).toString().length() + new JsonArray(changed).toString().length();
        if (diffChars > ((double) all.toString().length()) * 0.5d) {
            return between$full(current, all, maxElements);
        }
        JsonObject treeChanges = current.getScreen().getWindows().isEmpty() ? null : UiTreeJson.INSTANCE.changes(base.getScreen(), current.getScreen());
        if (treeChanges != null && treeChanges.toString().length() > ((double) UiTreeJson.INSTANCE.windows(current.getScreen()).toString().length()) * 0.5d) {
            return between$full(current, all, maxElements);
        }
        List shownAdded = CollectionsKt.take(added, maxElements);
        List shownChanged = CollectionsKt.take(changed, RangesKt.coerceAtLeast(maxElements - shownAdded.size(), 0));
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "snapshotId", current.getSnapshotId());
        JsonElementBuildersKt.put(builder$iv2, "base", base.getSnapshotId());
        JsonElementBuildersKt.put(builder$iv2, ScreenFamily.APP_PLACE, current.getPort().getPackageName());
        JsonElementBuildersKt.put(builder$iv2, "full", (Boolean) false);
        INSTANCE.flags(builder$iv2, current);
        builder$iv2.put("added", new JsonArray(shownAdded));
        builder$iv2.put(UsageReportBuilder.REMOVED_INSTANCE, new JsonArray(removed));
        builder$iv2.put("changed", new JsonArray(shownChanged));
        JsonElementBuildersKt.put(builder$iv2, "unchanged", Integer.valueOf((all.size() - added.size()) - changed.size()));
        if (shownAdded.size() + shownChanged.size() < added.size() + changed.size()) {
            JsonElementBuildersKt.put(builder$iv2, "truncated", (Boolean) true);
        }
        if (treeChanges != null) {
            builder$iv2.put("treeChanges", treeChanges);
        }
        return builder$iv2.build();
    }

    private static final JsonObject between$full(ModelSnapshot $current, JsonArray all, int $maxElements) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "snapshotId", $current.getSnapshotId());
        JsonElementBuildersKt.put(builder$iv, ScreenFamily.APP_PLACE, $current.getPort().getPackageName());
        JsonElementBuildersKt.put(builder$iv, "full", (Boolean) true);
        INSTANCE.flags(builder$iv, $current);
        builder$iv.put("elements", new JsonArray(CollectionsKt.take(all, $maxElements)));
        JsonElementBuildersKt.put(builder$iv, "truncated", Boolean.valueOf(all.size() > $maxElements));
        if (!$current.getScreen().getWindows().isEmpty()) {
            builder$iv.put("tree", UiTreeJson.INSTANCE.windows($current.getScreen()));
        }
        return builder$iv.build();
    }

    private final void flags(JsonObjectBuilder $this$flags, ModelSnapshot s) {
        if (s.getPort().getChangedDuringRead()) {
            JsonElementBuildersKt.put($this$flags, "screenChangedDuringRead", (Boolean) true);
        }
    }

    private final String ref(JsonElement e) {
        Intrinsics.checkNotNull(e, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        Object obj = ((JsonObject) e).get((Object) "ref");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
        return ((JsonPrimitive) obj).getContent();
    }
}
