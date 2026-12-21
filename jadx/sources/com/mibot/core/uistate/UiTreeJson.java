package com.mibot.core.uistate;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: UiTreeJson.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J2\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b0\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b`\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/uistate/UiTreeJson;", "", "<init>", "()V", "windows", "Lkotlinx/serialization/json/JsonArray;", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "node", "Lkotlinx/serialization/json/JsonObject;", "n", "Lcom/mibot/core/uistate/UiTreeNode;", "shallow", "changes", "before", "current", "sameWindows", "", "a", "b", "index", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "", "Lcom/mibot/core/uistate/UiWindowTree;", "parent", "path", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UiTreeJson {
    public static final UiTreeJson INSTANCE = new UiTreeJson();

    private UiTreeJson() {
    }

    public final JsonArray windows(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        for (UiWindowTree w : s.getWindows()) {
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "id", Integer.valueOf(w.getId()));
            JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, w.getType());
            JsonElementBuildersKt.put(builder$iv2, "layer", Integer.valueOf(w.getLayer()));
            String it = w.getTitle();
            if (it != null) {
                JsonElementBuildersKt.put(builder$iv2, ChatSearchUnits.TITLE, it);
            }
            String it2 = w.getPackageName();
            if (it2 != null) {
                JsonElementBuildersKt.put(builder$iv2, "packageName", it2);
            }
            if (w.getActive()) {
                JsonElementBuildersKt.put(builder$iv2, "active", (Boolean) true);
            }
            if (w.getFocused()) {
                JsonElementBuildersKt.put(builder$iv2, "focused", (Boolean) true);
            }
            Iterable $this$map$iv = w.getNodes();
            UiTreeJson uiTreeJson = INSTANCE;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int $i$f$buildJsonArray2 = $i$f$buildJsonArray;
                UiTreeNode p0 = (UiTreeNode) item$iv$iv;
                destination$iv$iv.add(uiTreeJson.node(p0));
                $i$f$buildJsonArray = $i$f$buildJsonArray2;
            }
            builder$iv2.put("nodes", new JsonArray((List) destination$iv$iv));
            builder$iv.add(builder$iv2.build());
            $i$f$buildJsonArray = $i$f$buildJsonArray;
        }
        return builder$iv.build();
    }

    private final JsonObject node(UiTreeNode n) {
        Map mapMapOf;
        JsonObject jsonObjectShallow = shallow(n);
        if (n.getChildren().isEmpty()) {
            mapMapOf = MapsKt.emptyMap();
        } else {
            Iterable $this$map$iv = n.getChildren();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UiTreeNode p0 = (UiTreeNode) item$iv$iv;
                destination$iv$iv.add(node(p0));
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.to("children", new JsonArray((List) destination$iv$iv)));
        }
        return new JsonObject(MapsKt.plus(jsonObjectShallow, mapMapOf));
    }

    private final JsonObject shallow(UiTreeNode n) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, n.getRole());
        String it = n.getRef();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "ref", it);
        }
        String it2 = n.getText();
        if (it2 != null) {
            JsonElementBuildersKt.put(builder$iv, "text", it2);
        }
        String it3 = n.getDescription();
        if (it3 != null) {
            JsonElementBuildersKt.put(builder$iv, "description", it3);
        }
        String it4 = n.getHintText();
        if (it4 != null) {
            JsonElementBuildersKt.put(builder$iv, "hintText", it4);
        }
        String it5 = n.getResourceId();
        if (it5 != null) {
            JsonElementBuildersKt.put(builder$iv, "resourceId", it5);
        }
        Iterable $this$map$iv = n.getBounds();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Number p0 = (Number) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
        }
        builder$iv.put("bounds", new JsonArray((List) destination$iv$iv));
        if (n.getClickable()) {
            JsonElementBuildersKt.put(builder$iv, "clickable", (Boolean) true);
        }
        if (n.getEditable()) {
            JsonElementBuildersKt.put(builder$iv, "editable", (Boolean) true);
        }
        if (n.getScrollable()) {
            JsonElementBuildersKt.put(builder$iv, "scrollable", (Boolean) true);
        }
        if (n.getCheckable()) {
            JsonElementBuildersKt.put(builder$iv, UiStates.CHECKED, Boolean.valueOf(n.getChecked()));
        }
        if (n.getSelected()) {
            JsonElementBuildersKt.put(builder$iv, UiStates.SELECTED, (Boolean) true);
        }
        if (!n.getEnabled()) {
            JsonElementBuildersKt.put(builder$iv, "enabled", (Boolean) false);
        }
        if (n.getFocused()) {
            JsonElementBuildersKt.put(builder$iv, "focused", (Boolean) true);
        }
        if (n.getSecret()) {
            JsonElementBuildersKt.put(builder$iv, "secret", (Boolean) true);
        }
        if (n.getWheel()) {
            JsonElementBuildersKt.put(builder$iv, "wheel", (Boolean) true);
        }
        return builder$iv.build();
    }

    public final JsonObject changes(ScreenSnapshot before, ScreenSnapshot current) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(current, "current");
        LinkedHashMap<String, UiTreeNode> linkedHashMapIndex = index(before.getWindows());
        LinkedHashMap<String, UiTreeNode> linkedHashMapIndex2 = index(current.getWindows());
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        for (Map.Entry<String, UiTreeNode> entry : linkedHashMapIndex2.entrySet()) {
            String path = entry.getKey();
            UiTreeNode n = entry.getValue();
            UiTreeNode previous = linkedHashMapIndex.get(path);
            if (previous != null || !linkedHashMapIndex2.containsKey(INSTANCE.parent(path)) || linkedHashMapIndex.containsKey(INSTANCE.parent(path))) {
                if (previous == null || !Intrinsics.areEqual(INSTANCE.shallow(previous), INSTANCE.shallow(n))) {
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv2, "path", path);
                    UiTreeJson uiTreeJson = INSTANCE;
                    builder$iv2.put("node", previous == null ? uiTreeJson.node(n) : uiTreeJson.shallow(n));
                    builder$iv.add(builder$iv2.build());
                }
            }
        }
        JsonArray updated = builder$iv.build();
        Iterable iterableKeySet = linkedHashMapIndex.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$filterTo$iv = iterableKeySet;
        Collection destination$iv = new LinkedHashSet();
        for (Object element$iv : $this$filterTo$iv) {
            String it = (String) element$iv;
            if (!linkedHashMapIndex2.containsKey(it)) {
                destination$iv.add(element$iv);
            }
        }
        LinkedHashSet gone = (LinkedHashSet) destination$iv;
        JsonArrayBuilder builder$iv3 = new JsonArrayBuilder();
        Iterator it2 = gone.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String path2 = (String) next;
            if (!gone.contains(INSTANCE.parent(path2))) {
                builder$iv3.add(JsonElementKt.JsonPrimitive(path2));
            }
        }
        JsonArray removed = builder$iv3.build();
        JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
        builder$iv4.put("updated", updated);
        builder$iv4.put(UsageReportBuilder.REMOVED_INSTANCE, removed);
        return builder$iv4.build();
    }

    public final boolean sameWindows(ScreenSnapshot a, ScreenSnapshot b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Iterable $this$map$iv = a.getWindows();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiWindowTree it = (UiWindowTree) item$iv$iv;
            destination$iv$iv.add(CollectionsKt.listOf(Integer.valueOf(it.getId()), it.getType(), Integer.valueOf(it.getLayer()), it.getTitle(), it.getPackageName(), Boolean.valueOf(it.getActive()), Boolean.valueOf(it.getFocused())));
        }
        Collection destination$iv$iv2 = (List) destination$iv$iv;
        Iterable $this$map$iv2 = b.getWindows();
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            UiWindowTree it2 = (UiWindowTree) item$iv$iv2;
            destination$iv$iv3.add(CollectionsKt.listOf(Integer.valueOf(it2.getId()), it2.getType(), Integer.valueOf(it2.getLayer()), it2.getTitle(), it2.getPackageName(), Boolean.valueOf(it2.getActive()), Boolean.valueOf(it2.getFocused())));
        }
        return Intrinsics.areEqual(destination$iv$iv2, (List) destination$iv$iv3);
    }

    private final LinkedHashMap<String, UiTreeNode> index(List<UiWindowTree> windows) {
        LinkedHashMap<String, UiTreeNode> linkedHashMap = new LinkedHashMap<>();
        List<UiWindowTree> $this$forEach$iv = windows;
        for (Object element$iv : $this$forEach$iv) {
            UiWindowTree it = (UiWindowTree) element$iv;
            index$lambda$21$walk(linkedHashMap, "w" + it.getId(), it.getNodes());
        }
        return linkedHashMap;
    }

    private static final void index$lambda$21$walk(LinkedHashMap<String, UiTreeNode> linkedHashMap, String prefix, List<UiTreeNode> list) {
        List<UiTreeNode> $this$forEachIndexed$iv = list;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiTreeNode node = (UiTreeNode) item$iv;
            String path = prefix + "/" + i;
            linkedHashMap.put(path, node);
            index$lambda$21$walk(linkedHashMap, path, node.getChildren());
            i = index$iv;
        }
    }

    private final String parent(String path) {
        return StringsKt.substringBeforeLast(path, IOUtils.DIR_SEPARATOR_UNIX, "");
    }
}
