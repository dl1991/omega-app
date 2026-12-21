package com.mibot.core.uistate;

import com.mibot.core.replay.Anchors;
import com.mibot.core.replay.RouteAnchors;
import com.mibot.core.replay.Selector;
import com.mibot.core.tool.ArgsKt;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.vision.Point;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: GateView.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ\"\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0005J\u001e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/mibot/core/uistate/GateView;", "", "<init>", "()V", "snapshotFor", "Lcom/mibot/core/uistate/ScreenSnapshot;", "session", "Lcom/mibot/core/uistate/ScreenSession;", "args", "Lkotlinx/serialization/json/JsonObject;", "portRecord", "gateArgs", "verb", "Lcom/mibot/core/tool/Verb;", "visionSourced", "", "confirmedSeen", "", "locatedRef", "Lkotlin/Pair;", "capture", "Lcom/mibot/core/uistate/GateView$Capture;", "getCapture", "()Lcom/mibot/core/uistate/GateView$Capture;", "setCapture", "(Lcom/mibot/core/uistate/GateView$Capture;)V", "anchorsAfter", "Lcom/mibot/core/replay/Anchors;", "after", "captureTarget", "o", "Capture", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GateView {
    private Capture capture;

    public final ScreenSnapshot snapshotFor(ScreenSession session, JsonObject args) {
        Object element$iv;
        ModelSnapshot it;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        String id = EvidenceLogKt.argStr(args, "snapshotId");
        String ref = EvidenceLogKt.argStr(args, "ref");
        RefStabilizer stabilizer = session.getStabilizer();
        if (stabilizer != null && id != null && ref != null && !ArgsKt.getLOCATED_REF().matches(ref)) {
            Resolved r = stabilizer.resolve(ref, id);
            if ((r instanceof Resolved.Current) && ((Resolved.Current) r).getRelocated() && (it = stabilizer.getLatest()) != null) {
                ScreenSnapshot screen = it.getScreen();
                return screen.copy((7162 & 1) != 0 ? screen.snapshotId : id, (7162 & 2) != 0 ? screen.packageName : null, (7162 & 4) != 0 ? screen.elements : null, (7162 & 8) != 0 ? screen.width : 0, (7162 & 16) != 0 ? screen.height : 0, (7162 & 32) != 0 ? screen.changedDuringRead : false, (7162 & 64) != 0 ? screen.protected : false, (7162 & AppCopies.FLAG_QUIET_MODE) != 0 ? screen.hasWindow : false, (7162 & AppCopies.FLAG_EPHEMERAL) != 0 ? screen.web : null, (7162 & AppCopies.FLAG_DEMO) != 0 ? screen.unreadableApp : null, (7162 & 1024) != 0 ? screen.windows : null, (7162 & 2048) != 0 ? screen.opened : null, (7162 & 4096) != 0 ? screen.captureError : null);
            }
        }
        if (id == null) {
            return session.getLastSnapshot();
        }
        List $this$lastOrNull$iv = session.getRecentSnapshots();
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        while (iterator$iv.hasPrevious()) {
            element$iv = iterator$iv.previous();
            if (Intrinsics.areEqual(((ScreenSnapshot) element$iv).getSnapshotId(), id)) {
                return (ScreenSnapshot) element$iv;
            }
        }
        element$iv = null;
        return (ScreenSnapshot) element$iv;
    }

    public final JsonObject portRecord(ScreenSession session, JsonObject args) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        RefStabilizer st = session.getStabilizer();
        if (st == null) {
            return new JsonObject(MapsKt.emptyMap());
        }
        String ref = EvidenceLogKt.argStr(args, "ref");
        String id = EvidenceLogKt.argStr(args, "snapshotId");
        if (ref == null || id == null || ArgsKt.getLOCATED_REF().matches(ref)) {
            return new JsonObject(MapsKt.emptyMap());
        }
        Resolved resolvedResolve = st.resolve(ref, id);
        Resolved.Current r = resolvedResolve instanceof Resolved.Current ? (Resolved.Current) resolvedResolve : null;
        if (r == null) {
            return new JsonObject(MapsKt.emptyMap());
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "portRef", r.getPortRef());
        JsonElementBuildersKt.put(builder$iv, "portSnapshotId", r.getPortSnapshotId());
        return builder$iv.build();
    }

    public final JsonObject gateArgs(ScreenSession session, Verb verb, JsonObject args) {
        Pair pair;
        String it;
        String it2;
        String it3;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        Pair<String, String> pairLocatedRef = locatedRef(verb, args);
        if (pairLocatedRef == null || (pair = session.getLocated().get((String) pairLocatedRef.getFirst(), (String) pairLocatedRef.getSecond())) == null) {
            return args;
        }
        Point p = (Point) pair.component1();
        Located info = session.getLocatedInfo().get(pairLocatedRef.getFirst());
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        if (verb != Verb.Tap) {
            Map $this$forEach$iv = (Map) args;
            for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                String k = (String) element$iv.getKey();
                JsonElement v = (JsonElement) element$iv.getValue();
                if (!Intrinsics.areEqual(k, "ref") && !Intrinsics.areEqual(k, "snapshotId")) {
                    builder$iv.put(k, v);
                }
            }
        }
        JsonElementBuildersKt.put(builder$iv, "x", Integer.valueOf(p.getX()));
        JsonElementBuildersKt.put(builder$iv, "y", Integer.valueOf(p.getY()));
        if (info == null || (it = info.getTarget()) == null) {
            Object obj = args.get("target");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            it = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        }
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "target", it);
        }
        if (info != null && (it3 = info.getText()) != null) {
            JsonElementBuildersKt.put(builder$iv, "text", it3);
        }
        if (info != null && (it2 = info.getSeen()) != null) {
            JsonElementBuildersKt.put(builder$iv, "seen", it2);
        }
        return builder$iv.build();
    }

    public final boolean visionSourced(ScreenSession session, Verb verb, JsonObject args) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        if (verb != Verb.Tap) {
            return false;
        }
        Pair<String, String> pairLocatedRef = locatedRef(verb, args);
        if (pairLocatedRef != null) {
            return session.getLocated().get((String) pairLocatedRef.getFirst(), (String) pairLocatedRef.getSecond()) != null;
        }
        String target = EvidenceLogKt.argStr(args, "target");
        if (!session.getDescribed() || args.get("ref") != null || args.get("x") == null) {
            return false;
        }
        String str = target;
        return !(str == null || StringsKt.isBlank(str));
    }

    public final String confirmedSeen(ScreenSession session, Verb verb, JsonObject args) {
        Located located;
        String it;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        Pair<String, String> pairLocatedRef = locatedRef(verb, args);
        if (pairLocatedRef == null || session.getLocated().get((String) pairLocatedRef.getFirst(), (String) pairLocatedRef.getSecond()) == null || (located = session.getLocatedInfo().get(pairLocatedRef.getFirst())) == null || (it = located.getSeen()) == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    private final Pair<String, String> locatedRef(Verb verb, JsonObject args) {
        String ref;
        String sid;
        if ((verb == Verb.Tap || verb == Verb.TypeText || verb == Verb.ClearText) && (ref = EvidenceLogKt.argStr(args, "ref")) != null) {
            String p0 = ref;
            if (!ArgsKt.getLOCATED_REF().matches(p0)) {
                ref = null;
            }
            if (ref == null || (sid = EvidenceLogKt.argStr(args, "snapshotId")) == null) {
                return null;
            }
            return TuplesKt.to(ref, sid);
        }
        return null;
    }

    /* JADX INFO: compiled from: GateView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/uistate/GateView$Capture;", "", "target", "Lcom/mibot/core/replay/Selector;", "before", "Lcom/mibot/core/replay/Anchors;", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "<init>", "(Lcom/mibot/core/replay/Selector;Lcom/mibot/core/replay/Anchors;Lcom/mibot/core/uistate/ScreenSnapshot;)V", "getTarget", "()Lcom/mibot/core/replay/Selector;", "getBefore", "()Lcom/mibot/core/replay/Anchors;", "getSnapshot", "()Lcom/mibot/core/uistate/ScreenSnapshot;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Capture {
        private final Anchors before;
        private final ScreenSnapshot snapshot;
        private final Selector target;

        public Capture(Selector target, Anchors before, ScreenSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(before, "before");
            this.target = target;
            this.before = before;
            this.snapshot = snapshot;
        }

        public final Anchors getBefore() {
            return this.before;
        }

        public final ScreenSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final Selector getTarget() {
            return this.target;
        }
    }

    public final Capture getCapture() {
        return this.capture;
    }

    public final void setCapture(Capture capture) {
        this.capture = capture;
    }

    public final Anchors anchorsAfter(ScreenSnapshot after) {
        Intrinsics.checkNotNullParameter(after, "after");
        Capture it = this.capture;
        if (it != null) {
            return RouteAnchors.INSTANCE.after(it.getSnapshot(), after);
        }
        return null;
    }

    public final Capture captureTarget(ScreenSession session, Verb verb, JsonObject o) {
        UiElement uiElementElementAt;
        Iterable elements;
        Object element$iv;
        UiElement it;
        Selector selector;
        Iterable elements2;
        Object element$iv2;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(o, "o");
        JsonObject checked = gateArgs(session, verb, o);
        String ref = EvidenceLogKt.argStr(checked, "ref");
        ScreenSnapshot own = snapshotFor(session, checked);
        ScreenSnapshot s = own == null ? session.getLastSnapshot() : own;
        Integer x = captureTarget$coord(checked, "x");
        Integer y = captureTarget$coord(checked, "y");
        if (ref != null) {
            if (own == null || (elements2 = own.getElements()) == null) {
                uiElementElementAt = null;
            } else {
                Iterable $this$firstOrNull$iv = elements2;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it2.next();
                } while (!Intrinsics.areEqual(((UiElement) element$iv2).getRef(), ref));
                uiElementElementAt = (UiElement) element$iv2;
            }
        } else if (verb == Verb.Tap && x != null && y != null) {
            uiElementElementAt = s != null ? RouteAnchors.INSTANCE.elementAt(s, x.intValue(), y.intValue()) : null;
        } else if ((verb != Verb.TypeText && verb != Verb.ClearText) || s == null || (elements = s.getElements()) == null) {
            uiElementElementAt = null;
        } else {
            Iterable $this$firstOrNull$iv2 = elements;
            Iterator it3 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it3.next();
                it = (UiElement) element$iv;
            } while (!(it.getFocused() && it.getEditable()));
            uiElementElementAt = (UiElement) element$iv;
        }
        UiElement el = uiElementElementAt;
        if (el != null) {
            RouteAnchors routeAnchors = RouteAnchors.INSTANCE;
            Intrinsics.checkNotNull(s);
            selector = routeAnchors.selector(s, el);
        } else {
            selector = null;
        }
        return new Capture(selector, RouteAnchors.INSTANCE.before(s, el), s);
    }

    private static final Integer captureTarget$coord(JsonObject checked, String k) {
        String content;
        JsonPrimitive jsonPrimitive = (JsonElement) checked.get(k);
        if (jsonPrimitive instanceof JsonPrimitive) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(jsonPrimitive.getContent());
            if (doubleOrNull != null) {
                return Integer.valueOf(MathKt.roundToInt(doubleOrNull.doubleValue()));
            }
            return null;
        }
        if (!(jsonPrimitive instanceof JsonArray)) {
            return null;
        }
        Iterable $this$mapNotNull$iv = (Iterable) jsonPrimitive;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            JsonPrimitive jsonPrimitive2 = (JsonElement) element$iv$iv$iv;
            JsonPrimitive jsonPrimitive3 = jsonPrimitive2 instanceof JsonPrimitive ? jsonPrimitive2 : null;
            Double doubleOrNull2 = (jsonPrimitive3 == null || (content = jsonPrimitive3.getContent()) == null) ? null : StringsKt.toDoubleOrNull(content);
            if (doubleOrNull2 != null) {
                destination$iv$iv.add(doubleOrNull2);
            }
        }
        List it = (List) destination$iv$iv;
        if (!(it.size() == 2)) {
            it = null;
        }
        if (it != null) {
            return Integer.valueOf(MathKt.roundToInt(CollectionsKt.averageOfDouble(it)));
        }
        return null;
    }
}
