package com.mibot.core.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScreenMap.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ$\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/uistate/ScreenMap;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/JsonObject;", "screen", "Lcom/mibot/core/uistate/ScreenSnapshot;", OptionalModuleUtils.OCR, "", "Lcom/mibot/core/uistate/VisibleTextLine;", "containsMost", "", "box", "", "line", "area", "", "bounds", "isAncestor", "parent", "", "child", "PositionedNode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenMap {
    public static final ScreenMap INSTANCE = new ScreenMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ScreenMap.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/uistate/ScreenMap$PositionedNode;", "", "path", "", "node", "Lcom/mibot/core/uistate/UiTreeNode;", "layer", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/uistate/UiTreeNode;I)V", "getPath", "()Ljava/lang/String;", "getNode", "()Lcom/mibot/core/uistate/UiTreeNode;", "getLayer", "()I", "area", "", "getArea", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class PositionedNode {
        private final int layer;
        private final UiTreeNode node;
        private final String path;

        public static /* synthetic */ PositionedNode copy$default(PositionedNode positionedNode, String str, UiTreeNode uiTreeNode, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = positionedNode.path;
            }
            if ((i2 & 2) != 0) {
                uiTreeNode = positionedNode.node;
            }
            if ((i2 & 4) != 0) {
                i = positionedNode.layer;
            }
            return positionedNode.copy(str, uiTreeNode, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UiTreeNode getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLayer() {
            return this.layer;
        }

        public final PositionedNode copy(String path, UiTreeNode node, int layer) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(node, "node");
            return new PositionedNode(path, node, layer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PositionedNode)) {
                return false;
            }
            PositionedNode positionedNode = (PositionedNode) other;
            return Intrinsics.areEqual(this.path, positionedNode.path) && Intrinsics.areEqual(this.node, positionedNode.node) && this.layer == positionedNode.layer;
        }

        public int hashCode() {
            return (((this.path.hashCode() * 31) + this.node.hashCode()) * 31) + Integer.hashCode(this.layer);
        }

        public String toString() {
            return "PositionedNode(path=" + this.path + ", node=" + this.node + ", layer=" + this.layer + ")";
        }

        public PositionedNode(String path, UiTreeNode node, int layer) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(node, "node");
            this.path = path;
            this.node = node;
            this.layer = layer;
        }

        public final int getLayer() {
            return this.layer;
        }

        public final UiTreeNode getNode() {
            return this.node;
        }

        public final String getPath() {
            return this.path;
        }

        public final long getArea() {
            return ScreenMap.INSTANCE.area(this.node.getBounds());
        }
    }

    private ScreenMap() {
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e2  */
    public final JsonObject json(ScreenSnapshot screen, List<VisibleTextLine> ocr) {
        Integer numValueOf;
        List nodes;
        List controls;
        Iterable $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        Iterator it;
        boolean z;
        Object answer$iv;
        List nodes2;
        List controls2;
        boolean z2;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(ocr, "ocr");
        if (screen.getWeb() != null || screen.getWindows().isEmpty() || ocr.isEmpty()) {
            return null;
        }
        List $this$json_u24lambda_u243 = CollectionsKt.createListBuilder();
        int i = 0;
        Iterable $this$forEach$iv = screen.getWindows();
        for (Object element$iv : $this$forEach$iv) {
            UiWindowTree window = (UiWindowTree) element$iv;
            int index$iv = 0;
            for (Object item$iv : window.getNodes()) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UiTreeNode node = (UiTreeNode) item$iv;
                json$lambda$3$visit($this$json_u24lambda_u243, "w" + window.getId() + "/" + index$iv, node, window.getLayer());
                index$iv = index$iv2;
                i = i;
                $this$forEach$iv = $this$forEach$iv;
            }
        }
        List nodes3 = CollectionsKt.build($this$json_u24lambda_u243);
        List $this$filter$iv = nodes3;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PositionedNode it2 = (PositionedNode) element$iv$iv;
            if (!it2.getNode().getSecret() && it2.getNode().getEnabled() && (it2.getNode().getClickable() || it2.getNode().getEditable() || it2.getNode().getCheckable())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List controls3 = (List) destination$iv$iv;
        if (controls3.isEmpty()) {
            return null;
        }
        LinkedHashMap linked = new LinkedHashMap();
        List<VisibleTextLine> $this$forEachIndexed$iv2 = ocr;
        int $i$f$forEachIndexed2 = 0;
        int index$iv3 = 0;
        Iterator it3 = $this$forEachIndexed$iv2.iterator();
        while (it3.hasNext()) {
            Object item$iv2 = it3.next();
            int index$iv4 = index$iv3 + 1;
            if (index$iv3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final VisibleTextLine line = (VisibleTextLine) item$iv2;
            Iterator it4 = SequencesKt.filter(CollectionsKt.asSequence(nodes3), new Function1() { // from class: com.mibot.core.uistate.ScreenMap$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ScreenMap.json$lambda$13$lambda$5(line, (ScreenMap.PositionedNode) obj));
                }
            }).iterator();
            if (it4.hasNext()) {
                numValueOf = Integer.valueOf(((PositionedNode) it4.next()).getLayer());
                while (it4.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((PositionedNode) it4.next()).getLayer());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            Integer num = numValueOf;
            if (num != null) {
                int topLayer = num.intValue();
                Iterable $this$filter$iv2 = controls3;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    PositionedNode it5 = (PositionedNode) element$iv$iv2;
                    if (it5.getLayer() == topLayer) {
                        nodes2 = nodes3;
                        controls2 = controls3;
                        z2 = INSTANCE.containsMost(it5.getNode().getBounds(), line.getBounds());
                        if (z2) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        controls3 = controls2;
                        nodes3 = nodes2;
                    } else {
                        nodes2 = nodes3;
                        controls2 = controls3;
                    }
                    if (z2) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                    controls3 = controls2;
                    nodes3 = nodes2;
                }
                nodes = nodes3;
                controls = controls3;
                final Comparator comparator = new Comparator() { // from class: com.mibot.core.uistate.ScreenMap$json$lambda$13$$inlined$compareBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        ScreenMap.PositionedNode it6 = (ScreenMap.PositionedNode) t;
                        Long lValueOf = Long.valueOf(it6.getArea());
                        ScreenMap.PositionedNode it7 = (ScreenMap.PositionedNode) t2;
                        return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it7.getArea()));
                    }
                };
                List candidates = CollectionsKt.sortedWith((List) destination$iv$iv2, new Comparator() { // from class: com.mibot.core.uistate.ScreenMap$json$lambda$13$$inlined$thenByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int previousCompare = comparator.compare(t, t2);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        ScreenMap.PositionedNode it6 = (ScreenMap.PositionedNode) t2;
                        CharSequence $this$count$iv = it6.getPath();
                        int count$iv = 0;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= $this$count$iv.length()) {
                                break;
                            }
                            char element$iv2 = $this$count$iv.charAt(i2);
                            if (element$iv2 == '/') {
                                count$iv++;
                            }
                            i2++;
                        }
                        Integer numValueOf3 = Integer.valueOf(count$iv);
                        ScreenMap.PositionedNode it7 = (ScreenMap.PositionedNode) t;
                        CharSequence $this$count$iv2 = it7.getPath();
                        int count$iv2 = 0;
                        for (int i3 = 0; i3 < $this$count$iv2.length(); i3++) {
                            char element$iv3 = $this$count$iv2.charAt(i3);
                            char c = element$iv3 == '/' ? (char) 1 : (char) 0;
                            if (c != 0) {
                                count$iv2++;
                            }
                        }
                        return ComparisonsKt.compareValues(numValueOf3, Integer.valueOf(count$iv2));
                    }
                });
                PositionedNode best = (PositionedNode) CollectionsKt.firstOrNull(candidates);
                if (best == null) {
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    it = it3;
                } else {
                    Iterable $this$any$iv = CollectionsKt.drop(candidates, 1);
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        $i$f$forEachIndexed = $i$f$forEachIndexed2;
                        it = it3;
                        z = false;
                    } else {
                        Iterator it6 = $this$any$iv.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                it = it3;
                                z = false;
                                break;
                            }
                            Object element$iv2 = it6.next();
                            PositionedNode other = (PositionedNode) element$iv2;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            it = it3;
                            Object item$iv3 = item$iv2;
                            if ((other.getArea() > (best.getArea() * ((long) 12)) / ((long) 10) || INSTANCE.isAncestor(other.getPath(), best.getPath()) || INSTANCE.isAncestor(best.getPath(), other.getPath())) ? false : true) {
                                z = true;
                                break;
                            }
                            it3 = it;
                            item$iv2 = item$iv3;
                            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                        }
                    }
                    if (!z) {
                        LinkedHashMap $this$getOrPut$iv = linked;
                        String path = best.getPath();
                        Object value$iv = $this$getOrPut$iv.get(path);
                        if (value$iv == null) {
                            answer$iv = TuplesKt.to(best, new ArrayList());
                            $this$getOrPut$iv.put(path, answer$iv);
                        } else {
                            answer$iv = value$iv;
                        }
                        ((Collection) ((Pair) answer$iv).getSecond()).add(Integer.valueOf(index$iv3));
                    }
                }
            } else {
                nodes = nodes3;
                controls = controls3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                it = it3;
            }
            it3 = it;
            index$iv3 = index$iv4;
            controls3 = controls;
            nodes3 = nodes;
            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            $i$f$forEachIndexed2 = $i$f$forEachIndexed;
        }
        if (linked.isEmpty()) {
            return null;
        }
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i2 = 0;
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv2 = new JsonArrayBuilder();
        int i3 = 0;
        Iterable $this$forEach$iv2 = linked.values();
        Intrinsics.checkNotNullExpressionValue($this$forEach$iv2, "<get-values>(...)");
        for (Object element$iv3 : $this$forEach$iv2) {
            Pair pair = (Pair) element$iv3;
            PositionedNode control = (PositionedNode) pair.component1();
            Iterable indexes = (List) pair.component2();
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
            LinkedHashMap linked2 = linked;
            int i4 = i2;
            JsonElementBuildersKt.put(builder$iv3, "treePath", control.getPath());
            String it7 = control.getNode().getRef();
            if (it7 != null) {
                JsonElementBuildersKt.put(builder$iv3, "ref", it7);
            }
            Iterable $this$map$iv = control.getNode().getBounds();
            int $i$f$buildJsonArray2 = $i$f$buildJsonArray;
            int i5 = i3;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Number p0 = (Number) item$iv$iv;
                destination$iv$iv3.add(JsonElementKt.JsonPrimitive(p0));
                $this$map$iv = $this$map$iv;
            }
            builder$iv3.put("bounds", new JsonArray((List) destination$iv$iv3));
            Iterable $this$map$iv2 = indexes;
            int $i$f$map = CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10);
            Collection destination$iv$iv4 = new ArrayList($i$f$map);
            for (Object item$iv$iv2 : $this$map$iv2) {
                Number p1 = (Number) item$iv$iv2;
                destination$iv$iv4.add(JsonElementKt.JsonPrimitive(p1));
            }
            builder$iv3.put("ocrIndexes", new JsonArray((List) destination$iv$iv4));
            builder$iv2.add(builder$iv3.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject2;
            linked = linked2;
            i2 = i4;
            $i$f$buildJsonArray = $i$f$buildJsonArray2;
            i3 = i5;
        }
        Unit unit = Unit.INSTANCE;
        builder$iv.put("ocrToControl", builder$iv2.build());
        return builder$iv.build();
    }

    private static final void json$lambda$3$visit(List<PositionedNode> list, String path, UiTreeNode node, int layer) {
        if (INSTANCE.area(node.getBounds()) > 0) {
            list.add(new PositionedNode(path, node, layer));
        }
        Iterable $this$forEachIndexed$iv = node.getChildren();
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiTreeNode child = (UiTreeNode) item$iv;
            json$lambda$3$visit(list, path + "/" + i, child, layer);
            i = index$iv;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean json$lambda$13$lambda$5(VisibleTextLine $line, PositionedNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.containsMost(it.getNode().getBounds(), $line.getBounds());
    }

    private final boolean containsMost(List<Integer> box, List<Integer> line) {
        if (area(box) == 0 || area(line) == 0) {
            return false;
        }
        int width = RangesKt.coerceAtLeast(Math.min(box.get(2).intValue(), line.get(2).intValue()) - Math.max(box.get(0).intValue(), line.get(0).intValue()), 0);
        int height = RangesKt.coerceAtLeast(Math.min(box.get(3).intValue(), line.get(3).intValue()) - Math.max(box.get(1).intValue(), line.get(1).intValue()), 0);
        return (((long) width) * ((long) height)) * ((long) 10) >= area(line) * ((long) 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long area(List<Integer> bounds) {
        if (bounds.size() != 4) {
            return 0L;
        }
        return ((long) RangesKt.coerceAtLeast(bounds.get(3).intValue() - bounds.get(1).intValue(), 0)) * ((long) RangesKt.coerceAtLeast(bounds.get(2).intValue() - bounds.get(0).intValue(), 0));
    }

    private final boolean isAncestor(String parent, String child) {
        return StringsKt.startsWith$default(child, parent + "/", false, 2, (Object) null);
    }
}
