package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WheelMath.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u000b\u001a\u00020\nJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\u0015\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\nJ\u001b\u0010\u0018\u001a\u0004\u0018\u00010\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0002\u0010\u001aJ%\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001dJ+\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010!J\u001b\u0010\"\u001a\u0004\u0018\u00010\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0002\u0010\u001aJ+\u0010$\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u0010'\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nJ\"\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u0010-\u001a\u00020\rJ+\u0010.\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010'\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010(JA\u0010/\u001a\u0004\u0018\u00010\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\u00162\n\b\u0002\u00101\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u00102J$\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u00104\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u00105\u001a\u00020\rJ$\u00106\u001a\u00020\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rJ\u001d\u0010:\u001a\u0004\u0018\u00010\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0002\u0010<R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/mibot/core/cap/phone/WheelMath;", "", "<init>", "()V", "ONLY_NUMBER", "Lkotlin/text/Regex;", "LEADING_NUMBER", "DIGITS", "SEPARATORS", "normalize", "", "s", "number", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "segments", "", "clean", "label", "numericTarget", "target", "matches", "", "shown", "modulus", "visible", "(Ljava/util/List;)Ljava/lang/Integer;", "distance", "current", "(IILjava/lang/Integer;)I", "moved", "before", "after", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "itemHeight", "centers", "selectedIndex", "items", "Lcom/mibot/core/cap/phone/WheelMath$Item;", "centerY", "(Ljava/util/List;ILjava/lang/Integer;)I", "between", "above", "below", "column", "anchor", UiStates.SELECTED, "stepsTo", "increasingForward", "knownModulus", "(Ljava/util/List;ILjava/lang/String;ZLjava/lang/Integer;)Ljava/lang/Integer;", "drags", "steps", "maxDrag", "looksLikeWheel", "left", "right", "MAX_ITEM_CHARS", "calibrated", "dragged", "(II)Ljava/lang/Integer;", "Item", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WheelMath {
    private static final int MAX_ITEM_CHARS = 8;
    public static final WheelMath INSTANCE = new WheelMath();
    private static final Regex ONLY_NUMBER = new Regex("^-?\\d{1,6}$");
    private static final Regex LEADING_NUMBER = new Regex("^\\D{0,3}?(\\d{1,6})(?!\\d)");
    private static final Regex DIGITS = new Regex("(?<!\\d)\\d{1,6}(?!\\d)");
    private static final Regex SEPARATORS = new Regex("[,，、:：;；|/()（）\\[\\]【】<>《》·•]+");

    private WheelMath() {
    }

    public final String normalize(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder $this$normalize_u24lambda_u240 = new StringBuilder();
        String string = StringsKt.trim((CharSequence) s).toString();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char c = string.charAt(i);
            if (CharsKt.isWhitespace(c)) {
                Unit unit = Unit.INSTANCE;
            } else if (65296 <= c && c < 65306) {
                $this$normalize_u24lambda_u240.append((char) ((c - 65296) + 48));
            } else {
                $this$normalize_u24lambda_u240.append(Character.toLowerCase(c));
            }
        }
        return $this$normalize_u24lambda_u240.toString();
    }

    public final Integer number(String s) {
        String p0;
        List<String> groupValues;
        String str;
        if (s != null && (p0 = normalize(s)) != null) {
            String str2 = p0;
            if (str2.length() == 0) {
                str2 = null;
            }
            String t = str2;
            if (t != null) {
                if (ONLY_NUMBER.matches(t)) {
                    return StringsKt.toIntOrNull(t);
                }
                MatchResult it = (MatchResult) CollectionsKt.singleOrNull(SequencesKt.toList(Regex.findAll$default(DIGITS, t, 0, 2, null)));
                if (it != null) {
                    return StringsKt.toIntOrNull(it.getValue());
                }
                MatchResult matchResultFind$default = Regex.find$default(LEADING_NUMBER, t, 0, 2, null);
                if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
                    return null;
                }
                return StringsKt.toIntOrNull(str);
            }
        }
        return null;
    }

    public final List<String> segments(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$filter$iv = SEPARATORS.split(normalize(s), 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fd A[LOOP:3: B:35:0x00ca->B:52:0x00fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x00fb A[SYNTHETIC] */
    public final String clean(String label) {
        String string;
        String t;
        boolean z;
        char it;
        if (label != null && (string = StringsKt.trim((CharSequence) label).toString()) != null) {
            String str = string;
            int i = 0;
            if (str.length() == 0) {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                String t2 = str2;
                Iterable $this$map$iv = SEPARATORS.split(t2, 0);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it2 = (String) item$iv$iv;
                    destination$iv$iv.add(StringsKt.trim((CharSequence) it2).toString());
                }
                Iterable $this$filter$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it3 = (String) element$iv$iv;
                    if (it3.length() > 0) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                List parts = (List) destination$iv$iv2;
                if (parts.size() < 2) {
                    return t2;
                }
                List $this$filter$iv2 = parts;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    CharSequence p = (String) element$iv$iv2;
                    CharSequence $this$any$iv = p;
                    int i2 = i;
                    while (true) {
                        if (i2 >= $this$any$iv.length()) {
                            t = t2;
                            z = false;
                            break;
                        }
                        char element$iv = $this$any$iv.charAt(i2);
                        if (Character.isDigit(element$iv)) {
                            t = t2;
                        } else {
                            t = t2;
                            if (!(65296 <= element$iv && element$iv < 65306)) {
                                it = 0;
                            }
                            if (it != 0) {
                                z = true;
                                break;
                            }
                            i2++;
                            t2 = t;
                        }
                        it = 1;
                        if (it != 0) {
                            z = true;
                            break;
                        }
                        i2++;
                        t2 = t;
                    }
                    if (z) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                    t2 = t;
                    i = 0;
                }
                String t3 = t2;
                String str3 = (String) CollectionsKt.singleOrNull((List) destination$iv$iv3);
                return str3 == null ? t3 : str3;
            }
        }
        return null;
    }

    public final Integer numericTarget(String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        String strNormalize = normalize(target);
        String p0 = strNormalize;
        if (!ONLY_NUMBER.matches(p0)) {
            strNormalize = null;
        }
        if (strNormalize != null) {
            return StringsKt.toIntOrNull(strNormalize);
        }
        return null;
    }

    public final boolean matches(String shown, String target) {
        String p0;
        boolean z;
        Intrinsics.checkNotNullParameter(target, "target");
        if (shown != null && (p0 = normalize(shown)) != null) {
            String str = p0;
            if (str.length() == 0) {
                str = null;
            }
            String s = str;
            if (s != null) {
                String strNormalize = normalize(target);
                if (strNormalize.length() == 0) {
                    return false;
                }
                String t = strNormalize;
                Integer numNumericTarget = numericTarget(target);
                if (numNumericTarget != null) {
                    int it = numNumericTarget.intValue();
                    Integer numNumber = INSTANCE.number(s);
                    return numNumber != null && numNumber.intValue() == it;
                }
                if (!matches$affix(t, s)) {
                    Iterable $this$any$iv = segments(s);
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it2 = $this$any$iv.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv = it2.next();
                            if (matches$affix(t, (String) element$iv)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static final boolean matches$affix(String t, String x) {
        return Intrinsics.areEqual(x, t) || StringsKt.startsWith$default(x, t, false, 2, (Object) null) || StringsKt.endsWith$default(x, t, false, 2, (Object) null);
    }

    public final Integer modulus(List<String> visible) {
        Intrinsics.checkNotNullParameter(visible, "visible");
        List<String> $this$map$iv = visible;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Integer numNumber = INSTANCE.number((String) item$iv$iv);
            if (numNumber == null) {
                return null;
            }
            destination$iv$iv.add(Integer.valueOf(numNumber.intValue()));
        }
        List n = (List) destination$iv$iv;
        if (n.size() < 2) {
            return null;
        }
        Iterable $this$filter$iv = RangesKt.until(1, n.size());
        Collection destination$iv$iv2 = new ArrayList();
        Iterator<Integer> it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Integer next = it.next();
            int it2 = next.intValue();
            if (((Number) n.get(it2)).intValue() < ((Number) n.get(it2 + (-1))).intValue()) {
                destination$iv$iv2.add(next);
            }
        }
        List drops = (List) destination$iv$iv2;
        if (drops.size() != 1) {
            return null;
        }
        int i = ((Number) CollectionsKt.single(drops)).intValue();
        Integer numValueOf = Integer.valueOf((((Number) CollectionsKt.maxOrThrow((Iterable<Double>) n.subList(0, i))).intValue() - ((Number) CollectionsKt.minOrThrow((Iterable<Double>) n.subList(i, n.size()))).intValue()) + 1);
        if (numValueOf.intValue() >= 2) {
            return numValueOf;
        }
        return null;
    }

    public final int distance(int current, int target, Integer modulus) {
        int d = target - current;
        if (modulus == null || modulus.intValue() < 2) {
            return d;
        }
        int m = ((d % modulus.intValue()) + modulus.intValue()) % modulus.intValue();
        return m <= modulus.intValue() / 2 ? m : m - modulus.intValue();
    }

    public final Integer moved(String before, String after, Integer modulus) {
        Integer numNumber = number(before);
        if (numNumber == null) {
            return null;
        }
        int b = numNumber.intValue();
        Integer numNumber2 = number(after);
        if (numNumber2 == null) {
            return null;
        }
        int a = numNumber2.intValue();
        return Integer.valueOf(distance(b, a, modulus));
    }

    public final Integer itemHeight(List<Integer> centers) {
        Intrinsics.checkNotNullParameter(centers, "centers");
        List sorted = CollectionsKt.sorted(centers);
        Iterable $this$map$iv = RangesKt.until(1, sorted.size());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(Integer.valueOf(((Number) sorted.get(item$iv$iv)).intValue() - ((Number) sorted.get(item$iv$iv - 1)).intValue()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            int it2 = ((Number) element$iv$iv).intValue();
            if (it2 > 2) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List gaps = (List) destination$iv$iv2;
        if (gaps.isEmpty()) {
            return null;
        }
        return (Integer) CollectionsKt.sorted(gaps).get(gaps.size() / 2);
    }

    public final int selectedIndex(List<Item> items, int centerY, Integer itemHeight) {
        boolean z;
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterable $this$filter$iv = CollectionsKt.getIndices(items);
        Collection destination$iv$iv = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int it = num.intValue();
            if (items.get(it).getSelected()) {
                destination$iv$iv.add(num);
            }
        }
        Integer num2 = (Integer) CollectionsKt.singleOrNull((List) destination$iv$iv);
        if (num2 != null) {
            int it2 = num2.intValue();
            return it2;
        }
        if (!items.isEmpty()) {
            List<Item> $this$all$iv = items;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it3 = $this$all$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it3.next();
                    Item it4 = (Item) element$iv;
                    if (!(it4.getHeight() > 0)) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                Iterable $this$filter$iv2 = CollectionsKt.getIndices(items);
                Collection destination$iv$iv2 = new ArrayList();
                for (Integer num3 : $this$filter$iv2) {
                    int it5 = num3.intValue();
                    int it6 = Math.abs(items.get(it5).getCenterY() - centerY) * 2 <= items.get(it5).getHeight() ? 1 : 0;
                    if (it6 != 0) {
                        destination$iv$iv2.add(num3);
                    }
                }
                Iterable $this$minByOrNull$iv = (List) destination$iv$iv2;
                Iterator iterator$iv = $this$minByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    minElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        int it7 = ((Number) minElem$iv).intValue();
                        int minValue$iv = Math.abs(items.get(it7).getCenterY() - centerY);
                        do {
                            Object e$iv = iterator$iv.next();
                            int it8 = ((Number) e$iv).intValue();
                            int v$iv = Math.abs(items.get(it8).getCenterY() - centerY);
                            if (minValue$iv > v$iv) {
                                minElem$iv = e$iv;
                                minValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                } else {
                    minElem$iv = null;
                }
                Integer num4 = (Integer) minElem$iv;
                if (num4 != null) {
                    return num4.intValue();
                }
                return -1;
            }
        }
        List<Item> $this$map$iv = items;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Item it9 = (Item) item$iv$iv;
            destination$iv$iv3.add(Integer.valueOf(it9.getCenterY()));
        }
        return selected((List) destination$iv$iv3, centerY, itemHeight);
    }

    public final String between(String above, String below) {
        int mid;
        MatchResult matchResultFind$default;
        String token;
        boolean z;
        Intrinsics.checkNotNullParameter(above, "above");
        Intrinsics.checkNotNullParameter(below, "below");
        Integer numNumber = number(above);
        if (numNumber == null) {
            return null;
        }
        int a = numNumber.intValue();
        Integer numNumber2 = number(below);
        if (numNumber2 == null) {
            return null;
        }
        int b = numNumber2.intValue();
        int i = 1;
        if (Math.abs(b - a) == 2) {
            mid = (a + b) / 2;
        } else if ((a == 11 && b == 1) || (a == 1 && b == 11)) {
            mid = 12;
        } else if (b < a && b <= 2) {
            mid = b >= 1 ? b - 1 : a + 1;
        } else {
            if (a >= b || a > 2) {
                return null;
            }
            mid = a >= 1 ? a - 1 : b + 1;
        }
        if (mid < 0 || (matchResultFind$default = Regex.find$default(DIGITS, StringsKt.trim((CharSequence) above).toString(), 0, 2, null)) == null || (token = matchResultFind$default.getValue()) == null) {
            return null;
        }
        MatchResult matchResultFind$default2 = Regex.find$default(DIGITS, StringsKt.trim((CharSequence) below).toString(), 0, 2, null);
        String other = matchResultFind$default2 != null ? matchResultFind$default2.getValue() : null;
        if (other == null) {
            other = "";
        }
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{token, other});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (it2.length() > i && StringsKt.startsWith$default((CharSequence) it2, '0', false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    i = 1;
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        boolean padded = z;
        String string = StringsKt.trim((CharSequence) above).toString();
        String strValueOf = String.valueOf(mid);
        if (padded) {
            strValueOf = StringsKt.padStart(strValueOf, token.length(), '0');
        }
        return StringsKt.replaceFirst$default(string, token, strValueOf, false, 4, (Object) null);
    }

    public final List<Item> column(List<Item> items, int anchor) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.size() >= 3) {
            if (anchor >= 0 && anchor < items.size()) {
                Integer[] numArr = new Integer[2];
                Item it = (Item) CollectionsKt.getOrNull(items, anchor - 1);
                numArr[0] = it != null ? Integer.valueOf(items.get(anchor).getCenterY() - it.getCenterY()) : null;
                Item it2 = (Item) CollectionsKt.getOrNull(items, anchor + 1);
                numArr[1] = it2 != null ? Integer.valueOf(it2.getCenterY() - items.get(anchor).getCenterY()) : null;
                Iterable $this$filter$iv = CollectionsKt.listOfNotNull((Object[]) numArr);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    if ((((Number) element$iv$iv).intValue() > 2 ? 1 : 0) != 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List near = (List) destination$iv$iv;
                Integer num = (Integer) CollectionsKt.minOrNull((Iterable) near);
                if (num == null) {
                    return items;
                }
                int h = num.intValue();
                int lo = anchor;
                int hi = anchor;
                while (lo > 0 && column$even(h, items.get(lo).getCenterY() - items.get(lo - 1).getCenterY())) {
                    lo--;
                }
                while (hi < CollectionsKt.getLastIndex(items) && column$even(h, items.get(hi + 1).getCenterY() - items.get(hi).getCenterY())) {
                    hi++;
                }
                return items.subList(lo, hi + 1);
            }
        }
        return items;
    }

    private static final boolean column$even(int h, int gap) {
        return ((double) gap) > ((double) h) * 0.4d && ((double) gap) < ((double) h) * 1.8d;
    }

    public final int selected(List<Integer> centers, int centerY, Integer itemHeight) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(centers, "centers");
        Iterable $this$minByOrNull$iv = CollectionsKt.getIndices(centers);
        Iterator<Integer> it = $this$minByOrNull$iv.iterator();
        if (it.hasNext()) {
            minElem$iv = it.next();
            if (it.hasNext()) {
                int it2 = ((Number) minElem$iv).intValue();
                int minValue$iv = Math.abs(centers.get(it2).intValue() - centerY);
                do {
                    Object e$iv = it.next();
                    int it3 = ((Number) e$iv).intValue();
                    int v$iv = Math.abs(centers.get(it3).intValue() - centerY);
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (it.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Integer num = (Integer) minElem$iv;
        if (num == null) {
            return -1;
        }
        int best = num.intValue();
        if (itemHeight == null || Math.abs(centers.get(best).intValue() - centerY) <= ((double) itemHeight.intValue()) * 0.75d) {
            return best;
        }
        return -1;
    }

    public static /* synthetic */ Integer stepsTo$default(WheelMath wheelMath, List list, int i, String str, boolean z, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            num = null;
        }
        return wheelMath.stepsTo(list, i, str, z2, num);
    }

    public final Integer stepsTo(List<String> visible, int selectedIndex, String target, boolean increasingForward, Integer knownModulus) {
        Intrinsics.checkNotNullParameter(visible, "visible");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!(selectedIndex >= 0 && selectedIndex < visible.size())) {
            return null;
        }
        int index$iv = 0;
        Iterator<String> it = visible.iterator();
        while (true) {
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            String it2 = (String) item$iv;
            if (INSTANCE.matches(it2, target)) {
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(index$iv);
        int it3 = numValueOf.intValue();
        if (!(it3 >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int it4 = numValueOf.intValue();
            return Integer.valueOf(it4 - selectedIndex);
        }
        Integer numNumericTarget = numericTarget(target);
        if (numNumericTarget == null) {
            return null;
        }
        int t = numNumericTarget.intValue();
        Integer numNumber = number(visible.get(selectedIndex));
        if (numNumber == null) {
            return null;
        }
        int cur = numNumber.intValue();
        Integer numModulus = modulus(visible);
        if (numModulus == null) {
            numModulus = knownModulus;
        }
        int d = distance(cur, t, numModulus);
        return increasingForward ? Integer.valueOf(d) : Integer.valueOf(-d);
    }

    public final List<Integer> drags(int steps, int itemHeight, int maxDrag) {
        if (steps == 0 || itemHeight <= 0) {
            return CollectionsKt.emptyList();
        }
        int perDrag = RangesKt.coerceAtLeast(maxDrag / itemHeight, 1);
        int sign = steps <= 0 ? -1 : 1;
        List out = new ArrayList();
        int left = Math.abs(steps);
        while (left > 0) {
            int n = Math.min(left, perDrag);
            out.add(Integer.valueOf(sign * n * itemHeight));
            left -= n;
        }
        return out;
    }

    /* JADX INFO: compiled from: WheelMath.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/cap/phone/WheelMath$Item;", "", "text", "", "centerX", "", "centerY", UiStates.SELECTED, "", "height", "<init>", "(Ljava/lang/String;IIZI)V", "getText", "()Ljava/lang/String;", "getCenterX", "()I", "getCenterY", "getSelected", "()Z", "getHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        private final int centerX;
        private final int centerY;
        private final int height;
        private final boolean selected;
        private final String text;

        public static /* synthetic */ Item copy$default(Item item, String str, int i, int i2, boolean z, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = item.text;
            }
            if ((i4 & 2) != 0) {
                i = item.centerX;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = item.centerY;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                z = item.selected;
            }
            boolean z2 = z;
            if ((i4 & 16) != 0) {
                i3 = item.height;
            }
            return item.copy(str, i5, i6, z2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCenterX() {
            return this.centerX;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCenterY() {
            return this.centerY;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final Item copy(String text, int centerX, int centerY, boolean selected, int height) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Item(text, centerX, centerY, selected, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.text, item.text) && this.centerX == item.centerX && this.centerY == item.centerY && this.selected == item.selected && this.height == item.height;
        }

        public int hashCode() {
            return (((((((this.text.hashCode() * 31) + Integer.hashCode(this.centerX)) * 31) + Integer.hashCode(this.centerY)) * 31) + Boolean.hashCode(this.selected)) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            return "Item(text=" + this.text + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", selected=" + this.selected + ", height=" + this.height + ")";
        }

        public Item(String text, int centerX, int centerY, boolean selected, int height) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.centerX = centerX;
            this.centerY = centerY;
            this.selected = selected;
            this.height = height;
        }

        public /* synthetic */ Item(String str, int i, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? 0 : i3);
        }

        public final int getCenterX() {
            return this.centerX;
        }

        public final int getCenterY() {
            return this.centerY;
        }

        public final int getHeight() {
            return this.height;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final boolean looksLikeWheel(List<Item> items, int left, int right) {
        boolean z;
        boolean z2;
        boolean z3;
        List result$iv;
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size();
        if (!(3 <= size && size < 10) || right <= left) {
            return false;
        }
        List<Item> $this$map$iv = items;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(INSTANCE.normalize(((Item) item$iv$iv).getText()));
        }
        List texts = (List) destination$iv$iv;
        List $this$any$iv = texts;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if ((it2.length() == 0) || it2.length() > 8) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z || CollectionsKt.toSet(texts).size() != texts.size()) {
            return false;
        }
        double mid = ((double) (left + right)) / 2.0d;
        List<Item> $this$any$iv2 = items;
        if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv2 = it3.next();
                double mid2 = mid;
                if (Math.abs(((double) ((Item) element$iv2).getCenterX()) - mid) > ((double) (right - left)) * 0.15d) {
                    z2 = true;
                    break;
                }
                mid = mid2;
            }
        }
        if (z2) {
            return false;
        }
        List<Item> $this$map$iv2 = items;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv2.add(Integer.valueOf(((Item) item$iv$iv2).getCenterY()));
        }
        Iterable ys = (List) destination$iv$iv2;
        Iterable $this$any$iv3 = CollectionsKt.zipWithNext(ys);
        if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
            Iterator it4 = $this$any$iv3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z3 = false;
                    break;
                }
                Object element$iv3 = it4.next();
                Pair pair = (Pair) element$iv3;
                int a = ((Number) pair.component1()).intValue();
                int b = ((Number) pair.component2()).intValue();
                int b2 = b <= a ? 1 : 0;
                if (b2 != 0) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
        }
        if (z3) {
            return false;
        }
        Iterator iterator$iv = ys.iterator();
        if (iterator$iv.hasNext()) {
            result$iv = new ArrayList();
            Object current$iv = iterator$iv.next();
            while (iterator$iv.hasNext()) {
                Object next$iv = iterator$iv.next();
                int b3 = ((Number) next$iv).intValue();
                int a2 = ((Number) current$iv).intValue();
                result$iv.add(Integer.valueOf(b3 - a2));
                current$iv = next$iv;
            }
        } else {
            result$iv = CollectionsKt.emptyList();
        }
        Iterable $this$zipWithNext$iv = result$iv;
        return ((double) ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) $this$zipWithNext$iv)).intValue()) < ((Number) CollectionsKt.minOrThrow((Iterable<Double>) $this$zipWithNext$iv)).doubleValue() * 1.5d;
    }

    public final Integer calibrated(int dragged, int moved) {
        if (moved == 0) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(Math.abs(MathKt.roundToInt(((double) dragged) / ((double) moved))));
        int it = numValueOf.intValue();
        if (it > 2) {
            return numValueOf;
        }
        return null;
    }
}
