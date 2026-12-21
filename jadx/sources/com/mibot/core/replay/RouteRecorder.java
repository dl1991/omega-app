package com.mibot.core.replay;

import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolInfo;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RouteRecorder.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/replay/RouteRecorder;", "", "<init>", "()V", "NO_ROUTE_VERBS", "", "Lcom/mibot/core/tool/Verb;", "WAITING_STATES", "", "PROTECTED", "Lkotlin/text/Regex;", "NOT_SECRET", "MIN_SLOT", "", "record", "Lcom/mibot/core/replay/Route;", "goal", "events", "", "Lcom/mibot/core/record/RunEvent;", "nowMs", "", "tools", "Lcom/mibot/core/tool/ToolIndex;", "occurrences", "s", "v", "spoils", "", "e", "barred", "tool", "parse", "Lkotlinx/serialization/json/JsonObject;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteRecorder {
    private static final int MIN_SLOT = 2;
    public static final RouteRecorder INSTANCE = new RouteRecorder();
    private static final Set<Verb> NO_ROUTE_VERBS = SetsKt.setOf(new Verb[]{Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser});
    private static final Set<String> WAITING_STATES = SetsKt.setOf(new String[]{"waiting_input", "waiting_takeover", "no_answer"});
    private static final Regex PROTECTED = new Regex("\"protected\"\\s*:\\s*true|\"state\"\\s*:\\s*\"protected\"");
    private static final Regex NOT_SECRET = new Regex("\"secret\"\\s*:\\s*false");

    private RouteRecorder() {
    }

    /* JADX WARN: Code duplicated, block: B:222:0x04f7 A[LOOP:14: B:209:0x04a4->B:222:0x04f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:332:0x04f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0121  */
    public final Route record(String goal, List<? extends RunEvent> events, long nowMs, ToolIndex tools) {
        Route route;
        Object element$iv;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int $i$f$any;
        Iterator it;
        boolean z5;
        int j;
        String contentOrNull;
        JsonObject jsonObject;
        JsonPrimitive jsonPrimitive;
        Selector selectorCopy$default;
        boolean z6;
        String text;
        String id;
        Object element$iv2;
        boolean z7;
        RunEvent it2;
        String str = goal;
        ToolIndex toolIndex = tools;
        Intrinsics.checkNotNullParameter(str, "goal");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(toolIndex, "tools");
        ListIterator<? extends RunEvent> listIterator = events.listIterator(events.size());
        do {
            route = null;
            if (!listIterator.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = listIterator.previous();
            it2 = (RunEvent) element$iv;
        } while (!(it2 instanceof RunEvent.TaskEnded));
        RunEvent.TaskEnded taskEnded = (RunEvent) element$iv;
        if (!Intrinsics.areEqual(taskEnded != null ? taskEnded.getOutcome() : null, "succeeded")) {
            return null;
        }
        List<? extends RunEvent> $this$any$iv = events;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it3 = $this$any$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv3 = it3.next();
                RunEvent it4 = (RunEvent) element$iv3;
                if (INSTANCE.spoils(it4, toolIndex)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        List<? extends RunEvent> $this$any$iv2 = events;
        if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
            Iterator it5 = $this$any$iv2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv4 = it5.next();
                RunEvent.ActionTarget actionTarget = (RunEvent) element$iv4;
                if ((actionTarget instanceof RunEvent.ActionTarget) && actionTarget.getIncomplete()) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return null;
        }
        List<? extends RunEvent> $this$filterIsInstance$iv = events;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof RunEvent.ActionTarget) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            RunEvent.ActionTarget it6 = (RunEvent.ActionTarget) element$iv$iv2;
            if (it6.getEffective()) {
                ToolInfo toolInfo = toolIndex.get(it6.getTool());
                if (toolInfo != null && toolInfo.getRoutable()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                z7 = false;
            }
            if (z7) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List acts = (List) destination$iv$iv2;
        if (acts.isEmpty() || acts.size() > 60) {
            return null;
        }
        List $this$any$iv3 = acts;
        if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
            Iterator it7 = $this$any$iv3.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    z3 = false;
                    break;
                }
                Object element$iv5 = it7.next();
                RunEvent.ActionTarget it8 = (RunEvent.ActionTarget) element$iv5;
                if (it8.getProtected()) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
        }
        if (z3) {
            return null;
        }
        List<? extends RunEvent> $this$filterIsInstance$iv2 = events;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv3 : $this$filterIsInstance$iv2) {
            if (element$iv$iv3 instanceof RunEvent.ToolResult) {
                destination$iv$iv3.add(element$iv$iv3);
            }
        }
        List results = (List) destination$iv$iv3;
        List slots = new ArrayList();
        List args = new ArrayList();
        List targets = new ArrayList();
        Iterator it9 = acts.iterator();
        while (it9.hasNext()) {
            RunEvent.ActionTarget a = (RunEvent.ActionTarget) it9.next();
            Map map = parse(a.getArgsJson());
            if (map == null) {
                return route;
            }
            Map $this$filterKeys$iv = map;
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry entry$iv : $this$filterKeys$iv.entrySet()) {
                String it10 = (String) entry$iv.getKey();
                if ((Intrinsics.areEqual(it10, "ref") || Intrinsics.areEqual(it10, "snapshotId") || Intrinsics.areEqual(it10, "target")) ? false : true) {
                    result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                }
            }
            LinkedHashMap cleaned = result$iv;
            if (toolIndex.verb(a.getTool()) == Verb.TypeText) {
                Object obj = map.get("text");
                JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive2 != null && (text = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && !Intrinsics.areEqual(text, "***") && (id = a.getCallId()) != null) {
                    List $this$lastOrNull$iv = results;
                    ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                    while (true) {
                        if (!iterator$iv.hasPrevious()) {
                            element$iv2 = null;
                            break;
                        }
                        element$iv2 = iterator$iv.previous();
                        RunEvent.ToolResult it11 = (RunEvent.ToolResult) element$iv2;
                        ListIterator iterator$iv2 = iterator$iv;
                        if (Intrinsics.areEqual(it11.getCallId(), id)) {
                            break;
                        }
                        iterator$iv = iterator$iv2;
                    }
                    RunEvent.ToolResult r = (RunEvent.ToolResult) element$iv2;
                    if (r == null || !NOT_SECRET.containsMatchIn(r.getResultJson()) || !record$bind(slots, str, text)) {
                        return null;
                    }
                    cleaned = MapsKt.plus(cleaned, TuplesKt.to("text", JsonElementKt.JsonPrimitive("{" + (slots.indexOf(text) + 1) + "}")));
                }
                return null;
            }
            args.add(new JsonObject(cleaned));
            List list = targets;
            Selector t = a.getTarget();
            if (t != null) {
                String n = t.getName();
                if (!(n.length() == 0)) {
                    if (!StringsKt.contains$default(str, n, false, 2, (Object) null)) {
                        List $this$any$iv4 = slots;
                        int $i$f$any2 = 0;
                        if (($this$any$iv4 instanceof Collection) && $this$any$iv4.isEmpty()) {
                            z6 = false;
                        } else {
                            Iterator it12 = $this$any$iv4.iterator();
                            while (true) {
                                if (!it12.hasNext()) {
                                    z6 = false;
                                    break;
                                }
                                Object element$iv6 = it12.next();
                                String it13 = (String) element$iv6;
                                Iterable $this$any$iv5 = $this$any$iv4;
                                int $i$f$any3 = $i$f$any2;
                                String n2 = n;
                                Iterator it14 = it12;
                                if (StringsKt.contains$default(n, it13, false, 2, (Object) null)) {
                                    z6 = true;
                                    break;
                                }
                                $this$any$iv4 = $this$any$iv5;
                                $i$f$any2 = $i$f$any3;
                                n = n2;
                                it12 = it14;
                            }
                        }
                        if (z6) {
                            selectorCopy$default = Selector.copy$default(t, null, "", null, null, 0, false, 29, null);
                        }
                    } else {
                        if (!record$bind(slots, str, n)) {
                            return null;
                        }
                        selectorCopy$default = Selector.copy$default(t, null, "{" + (slots.indexOf(n) + 1) + "}", null, null, 0, false, 61, null);
                    }
                }
                selectorCopy$default = t;
            } else {
                selectorCopy$default = null;
            }
            list.add(selectorCopy$default);
            results = results;
            it9 = it9;
            route = null;
        }
        List $this$map$iv = slots;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String v = (String) item$iv$iv;
            int it15 = StringsKt.indexOf$default(str, v, 0, false, 6, (Object) null);
            destination$iv$iv4.add(RangesKt.until(it15, it15 + v.length()));
            str = goal;
        }
        List ranges = (List) destination$iv$iv4;
        Iterable $this$any$iv6 = CollectionsKt.getIndices(ranges);
        int $i$f$any4 = 0;
        if (($this$any$iv6 instanceof Collection) && ((Collection) $this$any$iv6).isEmpty()) {
            z4 = false;
        } else {
            Iterator it16 = $this$any$iv6.iterator();
            while (true) {
                if (!it16.hasNext()) {
                    z4 = false;
                    break;
                }
                int element$iv7 = ((IntIterator) it16).nextInt();
                Iterable $this$any$iv7 = CollectionsKt.getIndices(ranges);
                Iterable $this$any$iv8 = $this$any$iv6;
                if (($this$any$iv7 instanceof Collection) && ((Collection) $this$any$iv7).isEmpty()) {
                    $i$f$any = $i$f$any4;
                    it = it16;
                    z5 = false;
                } else {
                    Iterator it17 = $this$any$iv7.iterator();
                    while (true) {
                        if (!it17.hasNext()) {
                            $i$f$any = $i$f$any4;
                            it = it16;
                            z5 = false;
                            break;
                        }
                        int element$iv8 = ((IntIterator) it17).nextInt();
                        Iterator it18 = it17;
                        if (element$iv7 < element$iv8) {
                            $i$f$any = $i$f$any4;
                            int $i$f$any5 = ((IntRange) ranges.get(element$iv7)).getFirst();
                            it = it16;
                            if ($i$f$any5 <= ((IntRange) ranges.get(element$iv8)).getLast() && ((IntRange) ranges.get(element$iv8)).getFirst() <= ((IntRange) ranges.get(element$iv7)).getLast()) {
                                j = 1;
                            }
                            if (j != 0) {
                                z5 = true;
                                break;
                            }
                            it17 = it18;
                            $i$f$any4 = $i$f$any;
                            it16 = it;
                        } else {
                            $i$f$any = $i$f$any4;
                            it = it16;
                        }
                        j = 0;
                        if (j != 0) {
                            z5 = true;
                            break;
                        }
                        it17 = it18;
                        $i$f$any4 = $i$f$any;
                        it16 = it;
                    }
                }
                if (z5) {
                    z4 = true;
                    break;
                }
                $this$any$iv6 = $this$any$iv8;
                $i$f$any4 = $i$f$any;
                it16 = it;
            }
        }
        if (z4) {
            return null;
        }
        String string = goal;
        Iterable $this$sortedByDescending$iv = CollectionsKt.withIndex(ranges);
        Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.replay.RouteRecorder$record$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                IndexedValue it19 = (IndexedValue) t3;
                IndexedValue it20 = (IndexedValue) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(((IntRange) it19.getValue()).getFirst()), Integer.valueOf(((IntRange) it20.getValue()).getFirst()));
            }
        });
        for (Object element$iv9 : $this$forEach$iv) {
            IndexedValue indexedValue = (IndexedValue) element$iv9;
            int i = indexedValue.component1();
            string = StringsKt.replaceRange(string, (IntRange) indexedValue.component2(), "{" + (i + 1) + "}").toString();
            ranges = ranges;
            $this$forEach$iv = $this$forEach$iv;
        }
        List $this$mapIndexed$iv = acts;
        int $i$f$mapIndexed = 0;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
        int index$iv$iv = 0;
        for (Object item$iv$iv2 : $this$mapIndexedTo$iv$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RunEvent.ActionTarget a2 = (RunEvent.ActionTarget) item$iv$iv2;
            destination$iv$iv5.add(new RouteStep(a2.getTool(), ((JsonObject) args.get(index$iv$iv)).toString(), (Selector) targets.get(index$iv$iv), record$anchors(slots, a2.getBefore(), a2.getTarget()), record$anchors(slots, a2.getAfter(), null)));
            index$iv$iv = index$iv$iv2;
            $this$mapIndexed$iv = $this$mapIndexed$iv;
            $i$f$mapIndexed = $i$f$mapIndexed;
            $this$mapIndexedTo$iv$iv = $this$mapIndexedTo$iv$iv;
        }
        List steps = (List) destination$iv$iv5;
        List $this$mapNotNull$iv = acts;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            RunEvent.ActionTarget a3 = (RunEvent.ActionTarget) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            if (toolIndex.verb(a3.getTool()) != Verb.LaunchApp || (jsonObject = INSTANCE.parse(a3.getArgsJson())) == null || (jsonPrimitive = (JsonElement) jsonObject.get("package")) == null) {
                contentOrNull = null;
            } else {
                JsonPrimitive jsonPrimitive3 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
                contentOrNull = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
            }
            if (contentOrNull != null) {
                destination$iv$iv6.add(contentOrNull);
            }
            toolIndex = tools;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        ArrayList arrayList = (List) destination$iv$iv6;
        List<RunEvent.ActionTarget> $this$flatMap$iv = acts;
        Collection destination$iv$iv7 = new ArrayList();
        for (RunEvent.ActionTarget it19 : $this$flatMap$iv) {
            List acts2 = acts;
            Iterable list$iv$iv = CollectionsKt.listOfNotNull(new String[]{it19.getBefore().getPackageName(), it19.getAfter().getPackageName()});
            CollectionsKt.addAll(destination$iv$iv7, list$iv$iv);
            acts = acts2;
            $this$flatMap$iv = $this$flatMap$iv;
        }
        List packages = CollectionsKt.distinct(CollectionsKt.plus(arrayList, (List) destination$iv$iv7));
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Route route2 = new Route(string2, string, slots.size(), packages, MapsKt.emptyMap(), steps, 0, 0, (Integer) null, false, nowMs, 960, (DefaultConstructorMarker) null);
        byte[] bytes = RouteCodec.INSTANCE.encode(route2).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length <= 65536) {
            return route2;
        }
        return null;
    }

    private static final boolean record$bind(List<String> list, String $goal, String v) {
        if (list.contains(v)) {
            return true;
        }
        if (StringsKt.trim(v).toString().length() < 2 || INSTANCE.occurrences($goal, v) != 1) {
            return false;
        }
        list.add(v);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    private static final Anchors record$anchors(List<String> list, Anchors a, Selector target) {
        Iterable $this$filter$iv;
        int $i$f$filter;
        boolean z;
        String name;
        String packageName = a.getPackageName();
        Iterable $this$map$iv = a.getTexts();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim(p0).toString());
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv;
        int $i$f$filter2 = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            String s = (String) element$iv$iv;
            boolean z2 = false;
            if (!RouteAnchors.INSTANCE.stable(s)) {
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
            } else if (Intrinsics.areEqual(s, (target == null || (name = target.getName()) == null) ? null : StringsKt.trim(name).toString())) {
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
            } else {
                List<String> $this$none$iv = list;
                if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter2;
                    z = true;
                } else {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            $this$filter$iv = $this$filter$iv2;
                            $i$f$filter = $i$f$filter2;
                            z = true;
                            break;
                        }
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        $this$filter$iv = $this$filter$iv2;
                        $i$f$filter = $i$f$filter2;
                        if (StringsKt.contains$default(s, StringsKt.trim(it2).toString(), false, 2, (Object) null)) {
                            z = false;
                            break;
                        }
                        $i$f$filter2 = $i$f$filter;
                        $this$filter$iv2 = $this$filter$iv;
                    }
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $i$f$filter2 = $i$f$filter;
            $this$filter$iv2 = $this$filter$iv;
        }
        return new Anchors(packageName, CollectionsKt.take(CollectionsKt.distinct((List) destination$iv$iv2), 3));
    }

    private final int occurrences(String s, String v) {
        int n = 0;
        int i = StringsKt.indexOf$default(s, v, 0, false, 6, (Object) null);
        while (i >= 0) {
            n++;
            i = StringsKt.indexOf$default(s, v, i + 1, false, 4, (Object) null);
        }
        return n;
    }

    private final boolean spoils(RunEvent e, ToolIndex tools) {
        if ((e instanceof RunEvent.Takeover) || (e instanceof RunEvent.Confirmation)) {
            return true;
        }
        if (e instanceof RunEvent.State) {
            return WAITING_STATES.contains(((RunEvent.State) e).getName());
        }
        if (e instanceof RunEvent.Barrier) {
            return Intrinsics.areEqual(((RunEvent.Barrier) e).getKind(), "payment");
        }
        if (e instanceof RunEvent.ModelReply) {
            String it = ((RunEvent.ModelReply) e).getTool();
            return it != null && INSTANCE.barred(it, tools);
        }
        if (e instanceof RunEvent.ToolResult) {
            return barred(((RunEvent.ToolResult) e).getTool(), tools) || PROTECTED.containsMatchIn(((RunEvent.ToolResult) e).getResultJson());
        }
        if (e instanceof RunEvent.ActionTarget) {
            return barred(((RunEvent.ActionTarget) e).getTool(), tools);
        }
        return false;
    }

    private final boolean barred(String tool, ToolIndex tools) {
        ToolInfo t = tools.get(tool);
        if (t == null) {
            return false;
        }
        if (NO_ROUTE_VERBS.contains(t.getVerb())) {
            return true;
        }
        Iterable $this$mapNotNull$iv = tools.getNames();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            ToolInfo i = tools.get(it);
            String capability = null;
            if (i != null) {
                if (!i.getRoutable()) {
                    i = null;
                }
                if (i != null) {
                    capability = i.getCapability();
                }
            }
            if (capability != null) {
                destination$iv$iv.add(capability);
            }
        }
        Set routed = CollectionsKt.toSet((List) destination$iv$iv);
        return (t.getCapability() == null || CollectionsKt.contains(routed, t.getCapability())) ? false : true;
    }

    private final JsonObject parse(String s) {
        try {
            JsonObject toJsonElement = Json.Default.parseToJsonElement(s);
            if (toJsonElement instanceof JsonObject) {
                return toJsonElement;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
