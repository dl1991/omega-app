package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LaunchChooser.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/uistate/LaunchChooser;", "", "<init>", "()V", "options", "", "Lcom/mibot/core/uistate/ChoiceOption;", "appLabel", "", "elements", "Lcom/mibot/core/uistate/UiElement;", "profiles", "optionIndices", "", "key", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LaunchChooser {
    public static final LaunchChooser INSTANCE = new LaunchChooser();

    private LaunchChooser() {
    }

    public final List<ChoiceOption> options(String appLabel, List<UiElement> elements, List<String> profiles) throws IOException {
        List picked;
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        String label = key(appLabel);
        Iterable iterableOptionIndices = optionIndices(appLabel, elements);
        if (iterableOptionIndices == null) {
            return null;
        }
        Iterable $this$map$iv = iterableOptionIndices;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            int it = ((Number) item$iv$iv).intValue();
            destination$iv$iv.add(elements.get(it));
        }
        List picked2 = (List) destination$iv$iv;
        List<String> $this$map$iv2 = profiles;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String p0 = (String) item$iv$iv2;
            destination$iv$iv2.add(key(p0));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        Iterable others = (List) destination$iv$iv3;
        final List $this$groupingBy$iv = picked2;
        Map counts = GroupingKt.eachCount(new Grouping<UiElement, String>() { // from class: com.mibot.core.uistate.LaunchChooser$options$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<UiElement> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(UiElement element) {
                UiElement it3 = element;
                return LaunchChooser.INSTANCE.key(it3.getName());
            }
        });
        List $this$map$iv3 = picked2;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            UiElement e = (UiElement) item$iv$iv3;
            String name = INSTANCE.key(e.getName());
            Iterable $this$any$iv = others;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                picked = picked2;
                z = false;
            } else {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        picked = picked2;
                        z = false;
                        break;
                    }
                    Object element$iv = it3.next();
                    String it4 = (String) element$iv;
                    Iterator it5 = it3;
                    picked = picked2;
                    if (StringsKt.contains$default((CharSequence) name, (CharSequence) it4, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    it3 = it5;
                    picked2 = picked;
                }
            }
            if (z) {
                bool = true;
            } else if (((Number) MapsKt.getValue(counts, name)).intValue() > 1) {
                bool = null;
            } else {
                bool = Intrinsics.areEqual(name, label) ? false : null;
            }
            Boolean clone = bool;
            destination$iv$iv4.add(new ChoiceOption(StringsKt.trim((CharSequence) StringsKt.replace$default(e.getName(), '\n', ' ', false, 4, (Object) null)).toString(), clone));
            picked2 = picked;
        }
        return (List) destination$iv$iv4;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final List<Integer> optionIndices(String appLabel, List<UiElement> elements) throws IOException {
        String label;
        String label2;
        ?? r0;
        List<UiElement> elements2 = elements;
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(elements2, "elements");
        String label3 = key(appLabel);
        ArrayList arrayList = null;
        if (label3.length() == 0) {
            return null;
        }
        Iterable $this$filter$iv = CollectionsKt.getIndices(elements2);
        Collection destination$iv$iv = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int it = num.intValue();
            UiElement e = elements2.get(it);
            if (!e.getClickable() || StringsKt.isBlank(e.getName())) {
                label = label3;
                label2 = null;
            } else {
                String str = label3;
                label = label3;
                label2 = null;
                if (StringsKt.contains$default((CharSequence) INSTANCE.key(e.getName()), (CharSequence) str, false, 2, (Object) null)) {
                    r0 = 1;
                }
                if (r0 != 0) {
                    destination$iv$iv.add(num);
                }
                elements2 = elements;
                label3 = label;
            }
            r0 = label2;
            if (r0 != 0) {
                destination$iv$iv.add(num);
            }
            elements2 = elements;
            label3 = label;
        }
        ArrayList arrayList2 = (List) destination$iv$iv;
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(String s) throws IOException {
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
