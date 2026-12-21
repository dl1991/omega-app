package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Described.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fJ\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/uistate/DescribedTarget;", "", "<init>", "()V", "match", "Lcom/mibot/core/uistate/DescribedMatch;", "elements", "", "Lcom/mibot/core/uistate/UiElement;", "q", "Lcom/mibot/core/uistate/ElementQuery;", "usable", "", "e", "field", "neighbour", "", "labels", "norm", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DescribedTarget {
    public static final DescribedTarget INSTANCE = new DescribedTarget();

    private DescribedTarget() {
    }

    public final DescribedMatch match(List<UiElement> elements, ElementQuery q) {
        boolean z;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(q, "q");
        final String want = norm(q.getText());
        int i = 1;
        if (want.length() == 0) {
            return DescribedMatch.None.INSTANCE;
        }
        List<UiElement> $this$filter$iv = elements;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement e = (UiElement) element$iv$iv;
            if ((!q.getField() || e.getEditable()) && (q.getRole() == null || StringsKt.equals(e.getRole(), StringsKt.trim((CharSequence) q.getRole()).toString(), true))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List pool = (List) destination$iv$iv;
        List<Pair> tiers = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(new Function1() { // from class: com.mibot.core.uistate.DescribedTarget$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DescribedTarget.match$lambda$1(want, (String) obj));
            }
        }, false), TuplesKt.to(new Function1() { // from class: com.mibot.core.uistate.DescribedTarget$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DescribedTarget.match$lambda$2(want, (String) obj));
            }
        }, false), TuplesKt.to(new Function1() { // from class: com.mibot.core.uistate.DescribedTarget$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DescribedTarget.match$lambda$3(want, (String) obj));
            }
        }, true)});
        int i2 = 0;
        for (Pair tier : tiers) {
            int i3 = i2;
            i2 += i;
            Function1 test = (Function1) tier.component1();
            boolean actionableOnly = ((Boolean) tier.component2()).booleanValue();
            List $this$filter$iv2 = pool;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                List pool2 = pool;
                UiElement e2 = (UiElement) element$iv$iv2;
                String want2 = want;
                Iterable $this$any$iv = INSTANCE.labels(e2, q.getField());
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    z = false;
                } else {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Iterable $this$any$iv2 = $this$any$iv;
                        Object element$iv = it.next();
                        if (((Boolean) test.invoke(element$iv)).booleanValue()) {
                            z = true;
                            break;
                        }
                        $this$any$iv = $this$any$iv2;
                    }
                }
                if (z && (!actionableOnly || INSTANCE.usable(e2, q.getField()))) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                pool = pool2;
                want = want2;
            }
            List pool3 = pool;
            String want3 = want;
            List hits = (List) destination$iv$iv2;
            if (!hits.isEmpty()) {
                List $this$filter$iv3 = hits;
                int $i$f$filter = 0;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv3) {
                    UiElement it2 = (UiElement) element$iv$iv3;
                    Iterable $this$filter$iv4 = $this$filter$iv3;
                    int $i$f$filter2 = $i$f$filter;
                    if (INSTANCE.usable(it2, q.getField())) {
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                    $this$filter$iv3 = $this$filter$iv4;
                    $i$f$filter = $i$f$filter2;
                }
                List usable = (List) destination$iv$iv3;
                if (usable.size() == 1) {
                    return new DescribedMatch.Found((UiElement) usable.get(0), i3 == 0);
                }
                if (usable.isEmpty()) {
                    if (hits.size() == 1) {
                        return new DescribedMatch.Found((UiElement) hits.get(0), i3 == 0);
                    }
                }
                return new DescribedMatch.Ambiguous(CollectionsKt.plus((Collection) usable, (Iterable) CollectionsKt.minus((Iterable) hits, (Iterable) CollectionsKt.toSet(usable))));
            }
            i = 1;
            pool = pool3;
            want = want3;
        }
        return DescribedMatch.None.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean match$lambda$1(String $want, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return Intrinsics.areEqual(s, $want);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean match$lambda$2(String $want, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.startsWith$default(s, $want, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean match$lambda$3(String $want, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.contains$default((CharSequence) s, (CharSequence) $want, false, 2, (Object) null);
    }

    public final boolean usable(UiElement e, boolean field) {
        boolean editable;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getStates().contains(UiStates.DISABLED)) {
            return false;
        }
        if (field) {
            editable = e.getEditable();
        } else {
            editable = e.getClickable() || e.getEditable();
        }
        return editable;
    }

    public final String neighbour(UiElement e, List<UiElement> elements) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(elements, "elements");
        List<UiElement> $this$filter$iv = elements;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if ((it == e || StringsKt.isBlank(it.getName()) || Intrinsics.areEqual(INSTANCE.norm(it.getName()), INSTANCE.norm(e.getName()))) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                UiElement it2 = (UiElement) minElem$iv;
                double minValue$iv = Math.hypot(it2.getCenterX() - e.getCenterX(), it2.getCenterY() - e.getCenterY());
                do {
                    Object e$iv = iterator$iv.next();
                    UiElement it3 = (UiElement) e$iv;
                    double v$iv = Math.hypot(it3.getCenterX() - e.getCenterX(), it3.getCenterY() - e.getCenterY());
                    if (Double.compare(minValue$iv, v$iv) > 0) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        UiElement uiElement = (UiElement) minElem$iv;
        if (uiElement != null) {
            return uiElement.getName();
        }
        return null;
    }

    private final List<String> labels(UiElement e, boolean field) {
        String[] strArr = new String[2];
        strArr[0] = e.getName();
        String placeholder = e.getPlaceholder();
        if (!(field || e.getEditable())) {
            placeholder = null;
        }
        strArr[1] = placeholder;
        Iterable $this$map$iv = CollectionsKt.listOfNotNull((Object[]) strArr);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(norm(p0));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    private final String norm(String s) throws IOException {
        String $this$filterNotTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String lowerCase = $this$filterNot$iv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
