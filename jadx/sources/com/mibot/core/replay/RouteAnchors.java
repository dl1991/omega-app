package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.UiElement;
import com.openminis.app.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011J\u0018\u0010\u001b\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u0017J\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/replay/RouteAnchors;", "", "<init>", "()V", "MAX", "", "MAX_LEN", "VOLATILE", "Lkotlin/text/Regex;", "LIST_ROLES", "", "", BuildConfig.UPDATE_CHANNEL, "", "text", "container", "e", "Lcom/mibot/core/uistate/UiElement;", "inside", "c", "texts", "", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "before", "Lcom/mibot/core/replay/Anchors;", "target", "after", "storedName", "selector", "Lcom/mibot/core/replay/Selector;", "elementAt", "x", "y", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteAnchors {
    public static final int MAX = 3;
    private static final int MAX_LEN = 12;
    public static final RouteAnchors INSTANCE = new RouteAnchors();
    private static final Regex VOLATILE = new Regex("[0-9０-９¥￥$€£%]");
    private static final Set<String> LIST_ROLES = SetsKt.setOf((Object[]) new String[]{"list", "grid", "recycler", "scroll"});

    private RouteAnchors() {
    }

    public final boolean stable(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String t = StringsKt.trim((CharSequence) text).toString();
        int length = t.length();
        return (1 <= length && length < 13) && !VOLATILE.containsMatchIn(t);
    }

    private final boolean container(UiElement e) {
        if (!e.getScrollable()) {
            Set<String> set = LIST_ROLES;
            String lowerCase = e.getRole().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!set.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    private final boolean inside(UiElement e, UiElement c) {
        return e != c && e.getBounds().size() == 4 && c.getBounds().size() == 4 && e.getBounds().get(0).intValue() >= c.getBounds().get(0).intValue() && e.getBounds().get(1).intValue() >= c.getBounds().get(1).intValue() && e.getBounds().get(2).intValue() <= c.getBounds().get(2).intValue() && e.getBounds().get(3).intValue() <= c.getBounds().get(3).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4 A[SYNTHETIC] */
    public final List<String> texts(ScreenSnapshot s) {
        List boxes;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement p0 = (UiElement) element$iv$iv;
            if (container(p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List boxes2 = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = s.getElements();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            UiElement e = (UiElement) element$iv$iv2;
            if (e.getEditable() || INSTANCE.container(e)) {
                boxes = boxes2;
            } else {
                List $this$none$iv = boxes2;
                if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                    boxes = boxes2;
                    z2 = true;
                } else {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            boxes = boxes2;
                            z2 = true;
                            break;
                        }
                        Object element$iv = it.next();
                        UiElement it2 = (UiElement) element$iv;
                        boxes = boxes2;
                        if (INSTANCE.inside(e, it2)) {
                            z2 = false;
                            break;
                        }
                        boxes2 = boxes;
                    }
                }
                if (z2 && INSTANCE.stable(e.getName())) {
                    z = true;
                }
                if (z) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                boxes2 = boxes;
            }
            z = false;
            if (z) {
                destination$iv$iv2.add(element$iv$iv2);
            }
            boxes2 = boxes;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.replay.RouteAnchors$texts$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UiElement it3 = (UiElement) t;
                UiElement it4 = (UiElement) t2;
                return ComparisonsKt.compareValues(Boolean.valueOf(it3.getResourceId() == null), Boolean.valueOf(it4.getResourceId() == null));
            }
        });
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiElement it3 = (UiElement) item$iv$iv;
            destination$iv$iv3.add(StringsKt.trim((CharSequence) it3.getName()).toString());
        }
        return CollectionsKt.distinct((List) destination$iv$iv3);
    }

    public final Anchors before(ScreenSnapshot s, UiElement target) {
        String name;
        String self = null;
        if (s == null) {
            return new Anchors(null, CollectionsKt.emptyList());
        }
        if (target != null && (name = target.getName()) != null) {
            self = StringsKt.trim((CharSequence) name).toString();
        }
        String packageName = s.getPackageName();
        Iterable $this$filter$iv = texts(s);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!Intrinsics.areEqual(it, self)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return new Anchors(packageName, CollectionsKt.take((List) destination$iv$iv, 3));
    }

    public final Anchors after(ScreenSnapshot before, ScreenSnapshot after) {
        List<String> listTexts;
        Intrinsics.checkNotNullParameter(after, "after");
        Set old = (before == null || (listTexts = texts(before)) == null) ? null : CollectionsKt.toSet(listTexts);
        if (old == null) {
            old = SetsKt.emptySet();
        }
        String packageName = after.getPackageName();
        Iterable $this$filter$iv = texts(after);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!old.contains(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return new Anchors(packageName, CollectionsKt.take((List) destination$iv$iv, 3));
    }

    public final String storedName(UiElement e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getEditable()) {
            return (e.getHint() && stable(e.getName())) ? StringsKt.trim((CharSequence) e.getName()).toString() : "";
        }
        return stable(e.getName()) ? StringsKt.trim((CharSequence) e.getName()).toString() : "";
    }

    public final Selector selector(ScreenSnapshot s, UiElement e) {
        int ordinal;
        int count$iv;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(e, "e");
        String name = storedName(e);
        Iterable $this$takeWhile$iv = s.getElements();
        ArrayList list$iv = new ArrayList();
        Iterator it = $this$takeWhile$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object item$iv = it.next();
            UiElement it2 = (UiElement) item$iv;
            if (!(it2 != e)) {
                break;
            }
            list$iv.add(item$iv);
        }
        ArrayList $this$takeWhile$iv2 = list$iv;
        ArrayList $this$count$iv = $this$takeWhile$iv2;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            ordinal = 0;
        } else {
            int count$iv2 = 0;
            for (Object element$iv : $this$count$iv) {
                UiElement p0 = (UiElement) element$iv;
                if (selector$same(e, name, p0) && (count$iv2 = count$iv2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            ordinal = count$iv2;
        }
        String role = e.getRole();
        String resourceId = e.getResourceId();
        List<Integer> bounds = e.getBounds();
        Iterable $this$count$iv2 = s.getElements();
        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv2 : $this$count$iv2) {
                UiElement p1 = (UiElement) element$iv2;
                if (selector$same(e, name, p1) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return new Selector(role, name, resourceId, bounds, ordinal, count$iv == 1);
    }

    private static final boolean selector$same(UiElement $e, String name, UiElement x) {
        if (Intrinsics.areEqual(x.getRole(), $e.getRole()) && Intrinsics.areEqual(x.getResourceId(), $e.getResourceId())) {
            return (name.length() == 0) || Intrinsics.areEqual(StringsKt.trim((CharSequence) x.getName()).toString(), StringsKt.trim((CharSequence) $e.getName()).toString());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    public final UiElement elementAt(ScreenSnapshot s, int x, int y) {
        boolean z;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if (it.getBounds().size() != 4) {
                z = false;
            } else if (!(x <= it.getBounds().get(2).intValue() && it.getBounds().get(0).intValue() <= x)) {
                z = false;
            } else if (y <= it.getBounds().get(3).intValue() && it.getBounds().get(1).intValue() <= y) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.mibot.core.replay.RouteAnchors$elementAt$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UiElement it2 = (UiElement) t;
                Long lValueOf = Long.valueOf(((long) (it2.getBounds().get(2).intValue() - it2.getBounds().get(0).intValue())) * ((long) (it2.getBounds().get(3).intValue() - it2.getBounds().get(1).intValue())));
                UiElement it3 = (UiElement) t2;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(((long) (it3.getBounds().get(2).intValue() - it3.getBounds().get(0).intValue())) * ((long) (it3.getBounds().get(3).intValue() - it3.getBounds().get(1).intValue()))));
            }
        };
        return (UiElement) CollectionsKt.minWithOrNull((List) destination$iv$iv, new Comparator() { // from class: com.mibot.core.replay.RouteAnchors$elementAt$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                UiElement it2 = (UiElement) t;
                Boolean boolValueOf = Boolean.valueOf(!it2.getClickable());
                UiElement it3 = (UiElement) t2;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(!it3.getClickable()));
            }
        });
    }
}
