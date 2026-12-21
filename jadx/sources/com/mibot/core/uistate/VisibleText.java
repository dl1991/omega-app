package com.mibot.core.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VisibleText.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J$\u0010\u001f\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mibot/core/uistate/VisibleText;", "", "<init>", "()V", "MIN_CONFIDENCE", "", "FRAGMENT", "", "legible", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "lines", "noise", "", "line", "cjkScreen", "cjk", "c", "", "missing", "screen", "Lcom/mibot/core/uistate/ScreenSnapshot;", "recognized", "json", "Lkotlinx/serialization/json/JsonArray;", "key", "", "text", "same", "a", "b", "overlap", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisibleText {
    private static final int FRAGMENT = 4;
    public static final VisibleText INSTANCE = new VisibleText();
    private static final float MIN_CONFIDENCE = 0.4f;

    /* JADX INFO: compiled from: VisibleText.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Character.UnicodeScript.values().length];
            try {
                iArr[Character.UnicodeScript.HAN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Character.UnicodeScript.HIRAGANA.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Character.UnicodeScript.KATAKANA.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Character.UnicodeScript.HANGUL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VisibleText() {
    }

    public final List<VisibleTextLine> legible(List<VisibleTextLine> lines) {
        int count$iv;
        Intrinsics.checkNotNullParameter(lines, "lines");
        List<VisibleTextLine> list$iv$iv = lines;
        Collection destination$iv$iv = new ArrayList();
        for (VisibleTextLine line : list$iv$iv) {
            CharSequence $this$filter$iv = line.getText();
            CharSequence $this$filterTo$iv$iv = $this$filter$iv;
            Appendable destination$iv$iv2 = new StringBuilder();
            int index$iv$iv = 0;
            Iterable $this$flatMap$iv = list$iv$iv;
            int length = $this$filterTo$iv$iv.length();
            while (index$iv$iv < length) {
                int i = length;
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isLetter(element$iv$iv)) {
                    destination$iv$iv2.append(element$iv$iv);
                }
                index$iv$iv++;
                length = i;
            }
            CollectionsKt.addAll(destination$iv$iv, StringsKt.toList(((StringBuilder) destination$iv$iv2).toString()));
            list$iv$iv = $this$flatMap$iv;
        }
        List letters = (List) destination$iv$iv;
        boolean z = false;
        if (!letters.isEmpty()) {
            List $this$count$iv = letters;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    char p0 = ((Character) element$iv).charValue();
                    if (cjk(p0) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (count$iv * 2 >= letters.size()) {
                z = true;
            }
        }
        boolean cjkScreen = z;
        List<VisibleTextLine> $this$filterNot$iv = lines;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            VisibleTextLine it = (VisibleTextLine) element$iv$iv2;
            if (!INSTANCE.noise(it, cjkScreen)) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv3;
    }

    private final boolean noise(VisibleTextLine line, boolean cjkScreen) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        if (line.getConfidence() != null && line.getConfidence().floatValue() < 0.4f) {
            return true;
        }
        CharSequence $this$filterNotTo$iv$iv = line.getText();
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String $this$filterTo$iv$iv = $this$filterNot$iv;
        Appendable destination$iv$iv2 = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv2 = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv2)) {
                destination$iv$iv2.append(element$iv$iv2);
            }
        }
        String $this$filter$iv = ((StringBuilder) destination$iv$iv2).toString();
        if (($this$filter$iv.length() == 0) || $this$filterNot$iv.length() - $this$filter$iv.length() > $this$filter$iv.length()) {
            return true;
        }
        if (cjkScreen) {
            String $this$any$iv = $this$filter$iv;
            int i2 = 0;
            while (true) {
                if (i2 >= $this$any$iv.length()) {
                    z = false;
                    break;
                }
                char element$iv = $this$any$iv.charAt(i2);
                if (cjk(element$iv)) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (!z) {
                String $this$all$iv = $this$filter$iv;
                int i3 = 0;
                while (true) {
                    if (i3 >= $this$all$iv.length()) {
                        z2 = true;
                        break;
                    }
                    char element$iv2 = $this$all$iv.charAt(i3);
                    if (!Character.isDigit(element$iv2)) {
                        z2 = false;
                        break;
                    }
                    i3++;
                }
                if (!z2) {
                    if ($this$filter$iv.length() == 1) {
                        return true;
                    }
                    if ($this$filter$iv.length() <= 4) {
                        String $this$any$iv2 = $this$filter$iv;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= $this$any$iv2.length()) {
                                z3 = false;
                                break;
                            }
                            char element$iv3 = $this$any$iv2.charAt(i4);
                            if (Character.isDigit(element$iv3)) {
                                z3 = true;
                                break;
                            }
                            i4++;
                        }
                        if (z3 || $this$filterNot$iv.length() > $this$filter$iv.length()) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return false;
    }

    private final boolean cjk(char c) {
        Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(c);
        switch (unicodeScriptOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unicodeScriptOf.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            default:
                return false;
        }
    }

    public final List<VisibleTextLine> missing(ScreenSnapshot screen, List<VisibleTextLine> recognized) throws IOException {
        int i;
        int i2;
        List secret;
        boolean z;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(recognized, "recognized");
        Iterable $this$filter$iv = screen.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((UiElement) element$iv$iv).getSecret()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((UiElement) item$iv$iv).getBounds());
        }
        Collection collection = (List) destination$iv$iv2;
        Iterable<UiWindowTree> $this$flatMap$iv = screen.getWindows();
        Collection destination$iv$iv3 = new ArrayList();
        for (UiWindowTree window : $this$flatMap$iv) {
            List out = new ArrayList();
            Iterable $this$forEach$iv = window.getNodes();
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$flatMap$iv2 = $this$flatMap$iv;
                UiTreeNode p0 = (UiTreeNode) element$iv;
                missing$lambda$12$visit(out, p0);
                $this$flatMap$iv = $this$flatMap$iv2;
            }
            Iterable $this$flatMap$iv3 = $this$flatMap$iv;
            List list$iv$iv = out;
            CollectionsKt.addAll(destination$iv$iv3, list$iv$iv);
            $this$flatMap$iv = $this$flatMap$iv3;
        }
        List secret2 = CollectionsKt.plus(collection, destination$iv$iv3);
        Iterable $this$filter$iv2 = screen.getElements();
        Collection destination$iv$iv4 = new ArrayList();
        Iterator it = $this$filter$iv2.iterator();
        while (true) {
            i = 1;
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv2 = it.next();
            UiElement it2 = (UiElement) element$iv$iv2;
            if (((it2.getSecret() || StringsKt.isBlank(it2.getName())) ? 0 : 1) != 0) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        Iterable known = (List) destination$iv$iv4;
        List unique = new ArrayList();
        int i3 = 2;
        for (VisibleTextLine line : CollectionsKt.sortedWith(recognized, ComparisonsKt.compareBy(new Function1() { // from class: com.mibot.core.uistate.VisibleText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VisibleText.missing$lambda$15((VisibleTextLine) obj);
            }
        }, new Function1() { // from class: com.mibot.core.uistate.VisibleText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VisibleText.missing$lambda$17((VisibleTextLine) obj);
            }
        }))) {
            String value = key(line.getText());
            if ((value.length() == 0 ? i : i2) != 0 || line.getBounds().size() != 4 || line.getBounds().get(i3).intValue() <= line.getBounds().get(i2).intValue()) {
                i3 = 2;
                i = 1;
                i2 = 0;
            } else if (line.getBounds().get(3).intValue() > line.getBounds().get(i).intValue()) {
                List $this$any$iv = secret2;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it3 = $this$any$iv.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            i2 = 0;
                            break;
                        }
                        Object element$iv2 = it3.next();
                        if (INSTANCE.overlap(line.getBounds(), (List) element$iv2) >= 0.3d) {
                            i2 = 1;
                            break;
                        }
                    }
                }
                if (i2 == 0) {
                    Iterable $this$any$iv2 = known;
                    if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                        secret = secret2;
                        z = false;
                    } else {
                        Iterator it4 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                secret = secret2;
                                z = false;
                                break;
                            }
                            Object element$iv3 = it4.next();
                            UiElement it5 = (UiElement) element$iv3;
                            secret = secret2;
                            if (INSTANCE.overlap(line.getBounds(), it5.getBounds()) >= 0.5d && INSTANCE.same(value, INSTANCE.key(it5.getName()))) {
                                z = true;
                                break;
                            }
                            secret2 = secret;
                        }
                    }
                    if (z) {
                        secret2 = secret;
                        i3 = 2;
                        i = 1;
                        i2 = 0;
                    } else {
                        List $this$indexOfFirst$iv = unique;
                        int index$iv = 0;
                        Iterator it6 = $this$indexOfFirst$iv.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                index$iv = -1;
                                break;
                            }
                            Object item$iv = it6.next();
                            VisibleTextLine it7 = (VisibleTextLine) item$iv;
                            List $this$indexOfFirst$iv2 = $this$indexOfFirst$iv;
                            if (INSTANCE.overlap(line.getBounds(), it7.getBounds()) >= 0.65d && INSTANCE.same(value, INSTANCE.key(it7.getText()))) {
                                break;
                            }
                            index$iv++;
                            $this$indexOfFirst$iv = $this$indexOfFirst$iv2;
                        }
                        int duplicate = index$iv;
                        if (duplicate >= 0) {
                            if (value.length() > key(((VisibleTextLine) unique.get(duplicate)).getText()).length()) {
                                unique.set(duplicate, line);
                            }
                            secret2 = secret;
                            i3 = 2;
                            i = 1;
                            i2 = 0;
                        } else {
                            unique.add(line);
                            secret2 = secret;
                            i3 = 2;
                            i = 1;
                            i2 = 0;
                        }
                    }
                } else {
                    i3 = 2;
                    i = 1;
                    i2 = 0;
                }
            }
        }
        return unique;
    }

    private static final void missing$lambda$12$visit(List<List<Integer>> list, UiTreeNode node) {
        if (node.getSecret()) {
            list.add(node.getBounds());
        }
        Iterable $this$forEach$iv = node.getChildren();
        for (Object element$iv : $this$forEach$iv) {
            UiTreeNode p0 = (UiTreeNode) element$iv;
            missing$lambda$12$visit(list, p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable missing$lambda$15(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Integer> bounds = it.getBounds();
        return 1 < bounds.size() ? bounds.get(1) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable missing$lambda$17(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Integer> bounds = it.getBounds();
        return bounds.size() > 0 ? bounds.get(0) : 0;
    }

    public final JsonArray json(List<VisibleTextLine> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        for (VisibleTextLine line : lines) {
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "text", line.getText());
            Iterable $this$map$iv = line.getBounds();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Number p0 = (Number) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
                $i$f$buildJsonArray = $i$f$buildJsonArray;
            }
            builder$iv2.put("bounds", new JsonArray((List) destination$iv$iv));
            builder$iv2.put("center", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive(Integer.valueOf((line.getBounds().get(0).intValue() + line.getBounds().get(2).intValue()) / 2)), JsonElementKt.JsonPrimitive(Integer.valueOf((line.getBounds().get(1).intValue() + line.getBounds().get(3).intValue()) / 2))})));
            JsonElementBuildersKt.put(builder$iv2, "source", OptionalModuleUtils.OCR);
            builder$iv.add(builder$iv2.build());
            $i$f$buildJsonArray = $i$f$buildJsonArray;
        }
        return builder$iv.build();
    }

    private final String key(String text) throws IOException {
        CharSequence $this$filter$iv = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filter$iv, "toLowerCase(...)");
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        return ((StringBuilder) destination$iv$iv).toString();
    }

    private final boolean same(String a, String b) {
        return Intrinsics.areEqual(a, b) || (a.length() >= 3 && StringsKt.contains$default((CharSequence) b, (CharSequence) a, false, 2, (Object) null)) || (b.length() >= 3 && StringsKt.contains$default((CharSequence) a, (CharSequence) b, false, 2, (Object) null));
    }

    private final double overlap(List<Integer> a, List<Integer> b) {
        if (b.size() != 4) {
            return 0.0d;
        }
        int width = RangesKt.coerceAtLeast(Math.min(a.get(2).intValue(), b.get(2).intValue()) - Math.max(a.get(0).intValue(), b.get(0).intValue()), 0);
        int height = RangesKt.coerceAtLeast(Math.min(a.get(3).intValue(), b.get(3).intValue()) - Math.max(a.get(1).intValue(), b.get(1).intValue()), 0);
        long area = ((long) (a.get(2).intValue() - a.get(0).intValue())) * ((long) (a.get(3).intValue() - a.get(1).intValue()));
        if (area > 0) {
            return (((long) width) * ((long) height)) / area;
        }
        return 0.0d;
    }
}
