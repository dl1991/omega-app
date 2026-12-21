package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: RefStabilizer.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020#0&2\u0006\u0010'\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000fX\u0082\u000e¢\u0006\u0002\n\u0000RZ\u0010\u0010\u001aN\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00120\u000f0\u0011j&\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00120\u000f`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006(²\u0006\n\u0010)\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"Lcom/mibot/core/uistate/RefStabilizer;", "", "prefix", "", "<init>", "(Ljava/lang/String;)V", "nextRef", "", "count", "value", "Lcom/mibot/core/uistate/ModelSnapshot;", Pack200.Packer.LATEST, "getLatest", "()Lcom/mibot/core/uistate/ModelSnapshot;", "born", "", "centers", "Ljava/util/LinkedHashMap;", "Lkotlin/Pair;", "Lkotlin/collections/LinkedHashMap;", HelperHandoff.KEY_NEXT, "port", "Lcom/mibot/core/uistate/ScreenSnapshot;", "resolve", "Lcom/mibot/core/uistate/Resolved;", "ref", "snapshotId", "identifiable", "", "e", "Lcom/mibot/core/uistate/UiElement;", "key", "shift", "", "a", "Lcom/mibot/core/uistate/ElementLocator;", "b", "locators", "", "s", ObservationKt.CORE_SOURCE, "still"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefStabilizer {
    private Map<String, Integer> born;
    private final LinkedHashMap<Integer, Map<String, Pair<Integer, Integer>>> centers;
    private int count;
    private ModelSnapshot latest;
    private int nextRef;
    private final String prefix;

    /* JADX WARN: Multi-variable type inference failed */
    public RefStabilizer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public RefStabilizer(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.prefix = prefix;
        this.nextRef = 1;
        this.born = MapsKt.emptyMap();
        this.centers = new LinkedHashMap<>();
    }

    public /* synthetic */ RefStabilizer(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "s" : str);
    }

    public final ModelSnapshot getLatest() {
        return this.latest;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0226  */
    /* JADX WARN: Code duplicated, block: B:84:0x022b  */
    public final ModelSnapshot next(ScreenSnapshot port) {
        LinkedHashMap destination$iv$iv;
        Map prevByKey;
        Map newCount;
        int $i$f$mapIndexed;
        UiElement old;
        String ref;
        Integer num;
        int iIntValue;
        IndexedValue indexedValue;
        int j;
        List<UiElement> elements;
        Iterable $this$groupBy$iv;
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(port, "port");
        this.count++;
        int n = this.count;
        ModelSnapshot prev = this.latest;
        if (prev == null || !Intrinsics.areEqual(prev.getPort().getPackageName(), port.getPackageName())) {
            prev = null;
        }
        final int shortSide = Math.min(port.getWidth(), port.getHeight());
        final List<ElementLocator> listLocators = prev != null ? locators(prev.getScreen()) : null;
        if (listLocators == null) {
            listLocators = CollectionsKt.emptyList();
        }
        final List<ElementLocator> listLocators2 = locators(port);
        Lazy still$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.RefStabilizer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RefStabilizer.next$lambda$2(listLocators, listLocators2, shortSide));
            }
        });
        if (prev == null || (elements = prev.getElements()) == null || ($this$groupBy$iv = CollectionsKt.withIndex(elements)) == null) {
            destination$iv$iv = null;
        } else {
            destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupBy$iv) {
                String strKey = key((UiElement) ((IndexedValue) element$iv$iv).getValue());
                ModelSnapshot prev2 = prev;
                Object value$iv$iv$iv = destination$iv$iv.get(strKey);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(strKey, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv);
                prev = prev2;
                $this$groupBy$iv = $this$groupBy$iv;
            }
        }
        if (destination$iv$iv == null) {
            destination$iv$iv = MapsKt.emptyMap();
        }
        Map prevByKey2 = destination$iv$iv;
        final Iterable $this$groupingBy$iv = port.getElements();
        Map newCount2 = GroupingKt.eachCount(new Grouping<UiElement, String>() { // from class: com.mibot.core.uistate.RefStabilizer$next$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<UiElement> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(UiElement element) {
                UiElement p0 = element;
                return this.key(p0);
            }
        });
        LinkedHashMap toPort = new LinkedHashMap();
        HashMap bornNow = new HashMap();
        Iterable $this$mapIndexed$iv = port.getElements();
        int $i$f$mapIndexed2 = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiElement e = (UiElement) item$iv$iv;
            Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
            String k = key(e);
            List list = (List) prevByKey2.get(k);
            if (list == null || (indexedValue = (IndexedValue) CollectionsKt.singleOrNull(list)) == null) {
                prevByKey = prevByKey2;
                newCount = newCount2;
                $i$f$mapIndexed = $i$f$mapIndexed2;
            } else {
                prevByKey = prevByKey2;
                int j2 = indexedValue.getIndex();
                if (identifiable(e)) {
                    Integer num2 = (Integer) newCount2.get(k);
                    newCount = newCount2;
                    if (num2 != null && num2.intValue() == 1) {
                        $i$f$mapIndexed = $i$f$mapIndexed2;
                        int $i$f$mapIndexed3 = index$iv$iv;
                        if (Intrinsics.areEqual(AccuracyKt.relocate(listLocators.get(j2), listLocators, listLocators2, shortSide), new Relocation.Found($i$f$mapIndexed3)) && ((!listLocators.get(j2).getInList() && !listLocators2.get($i$f$mapIndexed3).getInList()) || (next$lambda$3(still$delegate) && shift(listLocators.get(j2), listLocators2.get($i$f$mapIndexed3)) <= ((double) shortSide) * 0.02d))) {
                            j = 1;
                        }
                        if (j == 0) {
                            indexedValue = null;
                        }
                        old = indexedValue != null ? (UiElement) indexedValue.getValue() : null;
                        if (old != null || (ref = old.getRef()) == null) {
                            int i = this.nextRef;
                            this.nextRef = i + 1;
                            ref = "@e" + i;
                        }
                        String ref2 = ref;
                        HashMap map = bornNow;
                        num = this.born.get(ref2);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = n;
                        }
                        map.put(ref2, Integer.valueOf(iIntValue));
                        toPort.put(ref2, e.getRef());
                        destination$iv$iv2.add(e.copy((130941 & 1) != 0 ? e.ref : ref2, (130941 & 2) != 0 ? e.role : null, (130941 & 4) != 0 ? e.name : null, (130941 & 8) != 0 ? e.centerX : 0, (130941 & 16) != 0 ? e.centerY : 0, (130941 & 32) != 0 ? e.bounds : null, (130941 & 64) != 0 ? e.resourceId : null, (130941 & 128) != 0 ? e.clickable : false, (130941 & 256) != 0 ? e.editable : false, (130941 & 512) != 0 ? e.scrollable : false, (130941 & 1024) != 0 ? e.hint : false, (130941 & 2048) != 0 ? e.focused : false, (130941 & 4096) != 0 ? e.keyShortcuts : null, (130941 & 8192) != 0 ? e.secret : false, (130941 & 16384) != 0 ? e.placeholder : null, (130941 & 32768) != 0 ? e.searchField : false, (130941 & 65536) != 0 ? e.states : null));
                        index$iv$iv = index$iv$iv2;
                        $this$mapIndexed$iv = $this$mapIndexed$iv2;
                        prevByKey2 = prevByKey;
                        newCount2 = newCount;
                        $i$f$mapIndexed2 = $i$f$mapIndexed;
                    } else {
                        $i$f$mapIndexed = $i$f$mapIndexed2;
                    }
                } else {
                    newCount = newCount2;
                    $i$f$mapIndexed = $i$f$mapIndexed2;
                }
                j = 0;
                if (j == 0) {
                    indexedValue = null;
                }
                if (indexedValue != null) {
                }
                if (old != null) {
                    int i2 = this.nextRef;
                    this.nextRef = i2 + 1;
                    ref = "@e" + i2;
                } else {
                    int i3 = this.nextRef;
                    this.nextRef = i3 + 1;
                    ref = "@e" + i3;
                }
                String ref3 = ref;
                HashMap map2 = bornNow;
                num = this.born.get(ref3);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = n;
                }
                map2.put(ref3, Integer.valueOf(iIntValue));
                toPort.put(ref3, e.getRef());
                destination$iv$iv2.add(e.copy((130941 & 1) != 0 ? e.ref : ref3, (130941 & 2) != 0 ? e.role : null, (130941 & 4) != 0 ? e.name : null, (130941 & 8) != 0 ? e.centerX : 0, (130941 & 16) != 0 ? e.centerY : 0, (130941 & 32) != 0 ? e.bounds : null, (130941 & 64) != 0 ? e.resourceId : null, (130941 & 128) != 0 ? e.clickable : false, (130941 & 256) != 0 ? e.editable : false, (130941 & 512) != 0 ? e.scrollable : false, (130941 & 1024) != 0 ? e.hint : false, (130941 & 2048) != 0 ? e.focused : false, (130941 & 4096) != 0 ? e.keyShortcuts : null, (130941 & 8192) != 0 ? e.secret : false, (130941 & 16384) != 0 ? e.placeholder : null, (130941 & 32768) != 0 ? e.searchField : false, (130941 & 65536) != 0 ? e.states : null));
                index$iv$iv = index$iv$iv2;
                $this$mapIndexed$iv = $this$mapIndexed$iv2;
                prevByKey2 = prevByKey;
                newCount2 = newCount;
                $i$f$mapIndexed2 = $i$f$mapIndexed;
            }
            if (old != null) {
                int i4 = this.nextRef;
                this.nextRef = i4 + 1;
                ref = "@e" + i4;
            } else {
                int i5 = this.nextRef;
                this.nextRef = i5 + 1;
                ref = "@e" + i5;
            }
            String ref4 = ref;
            HashMap map3 = bornNow;
            num = this.born.get(ref4);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = n;
            }
            map3.put(ref4, Integer.valueOf(iIntValue));
            toPort.put(ref4, e.getRef());
            destination$iv$iv2.add(e.copy((130941 & 1) != 0 ? e.ref : ref4, (130941 & 2) != 0 ? e.role : null, (130941 & 4) != 0 ? e.name : null, (130941 & 8) != 0 ? e.centerX : 0, (130941 & 16) != 0 ? e.centerY : 0, (130941 & 32) != 0 ? e.bounds : null, (130941 & 64) != 0 ? e.resourceId : null, (130941 & 128) != 0 ? e.clickable : false, (130941 & 256) != 0 ? e.editable : false, (130941 & 512) != 0 ? e.scrollable : false, (130941 & 1024) != 0 ? e.hint : false, (130941 & 2048) != 0 ? e.focused : false, (130941 & 4096) != 0 ? e.keyShortcuts : null, (130941 & 8192) != 0 ? e.secret : false, (130941 & 16384) != 0 ? e.placeholder : null, (130941 & 32768) != 0 ? e.searchField : false, (130941 & 65536) != 0 ? e.states : null));
            index$iv$iv = index$iv$iv2;
            $this$mapIndexed$iv = $this$mapIndexed$iv2;
            prevByKey2 = prevByKey;
            newCount2 = newCount;
            $i$f$mapIndexed2 = $i$f$mapIndexed;
        }
        List elements2 = (List) destination$iv$iv2;
        this.born = bornNow;
        LinkedHashMap<Integer, Map<String, Pair<Integer, Integer>>> linkedHashMap = this.centers;
        Integer numValueOf = Integer.valueOf(n);
        List<UiElement> $this$associate$iv = elements2;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(capacity$iv);
        for (UiElement it : $this$associate$iv) {
            int shortSide2 = shortSide;
            Pair pair = TuplesKt.to(it.getRef(), TuplesKt.to(Integer.valueOf(it.getCenterX()), Integer.valueOf(it.getCenterY())));
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
            shortSide = shortSide2;
            listLocators = listLocators;
            listLocators2 = listLocators2;
        }
        linkedHashMap.put(numValueOf, linkedHashMap2);
        while (this.centers.size() > 20) {
            LinkedHashMap<Integer, Map<String, Pair<Integer, Integer>>> linkedHashMap3 = this.centers;
            Set<Integer> setKeySet = this.centers.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap3.remove(CollectionsKt.first(setKeySet));
        }
        ModelSnapshot it2 = new ModelSnapshot(this.prefix + n, port, elements2, toPort);
        this.latest = it2;
        return it2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean next$lambda$2(List $before, List $after, int $shortSide) {
        return AccuracyKt.stationary($before, $after, ((double) $shortSide) * 0.02d);
    }

    private static final boolean next$lambda$3(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    public final Resolved resolve(String ref, String snapshotId) {
        Integer intOrNull;
        Pair<Integer, Integer> pair;
        Pair<Integer, Integer> pair2;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        ModelSnapshot cur = this.latest;
        if (cur == null) {
            return new Resolved.Stale(StaleCause.SnapshotUnknown);
        }
        String strRemovePrefix = StringsKt.removePrefix(snapshotId, (CharSequence) this.prefix);
        if (!StringsKt.startsWith$default(snapshotId, this.prefix, false, 2, (Object) null)) {
            strRemovePrefix = null;
        }
        if (strRemovePrefix == null || (intOrNull = StringsKt.toIntOrNull(strRemovePrefix)) == null) {
            return new Resolved.Stale(StaleCause.SnapshotUnknown);
        }
        int n = intOrNull.intValue();
        if (n < 1 || n > this.count) {
            return new Resolved.Stale(StaleCause.SnapshotUnknown);
        }
        if (n != this.count) {
            if (!this.centers.containsKey(Integer.valueOf(n))) {
                return new Resolved.Stale(StaleCause.SnapshotUnknown);
            }
        }
        Integer num = this.born.get(ref);
        if (num == null) {
            return new Resolved.Stale(StaleCause.RefRetired);
        }
        int from = num.intValue();
        if (from > n) {
            return new Resolved.Stale(StaleCause.RefNotInSnapshot);
        }
        String portRef = cur.getToPort().get(ref);
        if (portRef == null) {
            return new Resolved.Stale(StaleCause.RefRetired);
        }
        if (n != this.count) {
            Map<String, Pair<Integer, Integer>> map = this.centers.get(Integer.valueOf(n));
            if (map == null || (pair = map.get(ref)) == null) {
                return new Resolved.Stale(StaleCause.SnapshotUnknown);
            }
            Map<String, Pair<Integer, Integer>> map2 = this.centers.get(Integer.valueOf(this.count));
            if (map2 == null || (pair2 = map2.get(ref)) == null) {
                return new Resolved.Stale(StaleCause.SnapshotUnknown);
            }
            double limit = ((double) Math.min(cur.getPort().getWidth(), cur.getPort().getHeight())) * 0.15d;
            if (Math.hypot(pair.getFirst().intValue() - pair2.getFirst().intValue(), pair.getSecond().intValue() - pair2.getSecond().intValue()) > limit) {
                return new Resolved.Stale(StaleCause.ElementMoved);
            }
        }
        return new Resolved.Current(portRef, cur.getPort().getSnapshotId(), n != this.count);
    }

    private final boolean identifiable(UiElement e) {
        if (!StringsKt.isBlank(e.getName())) {
            return true;
        }
        String resourceId = e.getResourceId();
        return !(resourceId == null || StringsKt.isBlank(resourceId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(UiElement e) {
        String role = e.getRole();
        String name = e.getName();
        String resourceId = e.getResourceId();
        if (resourceId == null) {
            resourceId = "";
        }
        return role + "\u0000" + name + "\u0000" + resourceId;
    }

    private final double shift(ElementLocator a, ElementLocator b) {
        return Math.hypot(a.getCenterX() - b.getCenterX(), a.getCenterY() - b.getCenterY());
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0111 A[LOOP:2: B:22:0x00a2->B:43:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x010e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<ElementLocator> locators(ScreenSnapshot s) {
        int i;
        List panes;
        Iterable $this$map$iv;
        boolean z;
        boolean z2;
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            UiElement it2 = (UiElement) element$iv$iv;
            if (it2.getScrollable() && it2.getBounds().size() == 4) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List panes2 = (List) destination$iv$iv;
        String name = null;
        Iterable $this$map$iv2 = s.getElements();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            UiElement e = (UiElement) item$iv$iv;
            int x = ScreenPortKt.normalize(e.getCenterX(), s.getWidth());
            int y = ScreenPortKt.normalize(e.getCenterY(), s.getHeight());
            List $this$any$iv = panes2;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv = it3.next();
                        UiElement p = (UiElement) element$iv;
                        if (p != e) {
                            panes = panes2;
                            $this$map$iv = $this$map$iv2;
                            if (x <= p.getBounds().get(2).intValue() && p.getBounds().get(i).intValue() <= x) {
                                z2 = y <= p.getBounds().get(3).intValue() && p.getBounds().get(1).intValue() <= y;
                            }
                            if (z2) {
                                z = 1;
                                break;
                            }
                            panes2 = panes;
                            $this$map$iv2 = $this$map$iv;
                            i = 0;
                        } else {
                            panes = panes2;
                            $this$map$iv = $this$map$iv2;
                        }
                        if (z2) {
                            z = 1;
                            break;
                        }
                        panes2 = panes;
                        $this$map$iv2 = $this$map$iv;
                        i = 0;
                    } else {
                        panes = panes2;
                        $this$map$iv = $this$map$iv2;
                        z = 0;
                        break;
                    }
                }
            } else {
                panes = panes2;
                $this$map$iv = $this$map$iv2;
                z = i;
            }
            ElementLocator elementLocator = new ElementLocator(e.getRole(), e.getName(), e.getResourceId(), e.getCenterX(), e.getCenterY(), name, e.getHint(), z);
            if (!StringsKt.isBlank(e.getName())) {
                name = e.getName();
            }
            destination$iv$iv2.add(elementLocator);
            panes2 = panes;
            $this$map$iv2 = $this$map$iv;
            i = 0;
        }
        return (List) destination$iv$iv2;
    }
}
