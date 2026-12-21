package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.IntPredicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ReplyLanguage.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003123B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0016H\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010'\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/mibot/core/agent/ReplyLanguage;", "", "<init>", "()V", "MIN_USER_UNITS", "", "MIN_ANSWER_UNITS", "MISMATCH_SHARE", "", "NAME_UNITS", "KANA_SHARE", "CHINESE", "Lcom/mibot/core/agent/ReplyLanguage$Family;", "getCHINESE", "()Lcom/mibot/core/agent/ReplyLanguage$Family;", "JAPANESE", "getJAPANESE", "KOREAN", "getKOREAN", "mismatch", "Lcom/mibot/core/agent/ReplyLanguage$Mismatch;", "user", "", "answer", "units", "", "text", "skipNames", "", "stripQuoted", "runsOf", "", "Lcom/mibot/core/agent/ReplyLanguage$Run;", "cell", "countsAsWord", "word", "", "keyOf", "cp", ReplyLanguage.HAN, ReplyLanguage.KANA, "CELL", "Lkotlin/text/Regex;", "FENCE", "INLINE_CODE", "URL", "TAG", "QUOTES", "PARENS", "Family", "Mismatch", "Run", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplyLanguage {
    private static final String HAN = "HAN";
    private static final String KANA = "KANA";
    public static final double KANA_SHARE = 0.1d;
    public static final int MIN_ANSWER_UNITS = 20;
    public static final int MIN_USER_UNITS = 3;
    public static final double MISMATCH_SHARE = 0.6d;
    public static final int NAME_UNITS = 6;
    public static final ReplyLanguage INSTANCE = new ReplyLanguage();
    private static final Family CHINESE = new Family("Chinese");
    private static final Family JAPANESE = new Family("Japanese");
    private static final Family KOREAN = new Family("Korean");
    private static final Regex CELL = new Regex("[\\n|、]");
    private static final Regex FENCE = new Regex("```[\\s\\S]*?```");
    private static final Regex INLINE_CODE = new Regex("`[^`\\n]*`");
    private static final Regex URL = new Regex("(?i)\\b(?:https?://|www\\.)\\S+");
    private static final Regex TAG = new Regex("<[^<>\\n]*>");
    private static final Regex QUOTES = new Regex("「[^」\\n]*」|『[^』\\n]*』|“[^”\\n]*”|\"[^\"\\n]*\"|《[^》\\n]*》");
    private static final Regex PARENS = new Regex("[(（][^()（）\\n]*[)）]");

    /* JADX INFO: compiled from: ReplyLanguage.kt */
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReplyLanguage() {
    }

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/agent/ReplyLanguage$Family;", "", "display", "", "<init>", "(Ljava/lang/String;)V", "getDisplay", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Family {
        private final String display;

        public static /* synthetic */ Family copy$default(Family family, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = family.display;
            }
            return family.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplay() {
            return this.display;
        }

        public final Family copy(String display) {
            Intrinsics.checkNotNullParameter(display, "display");
            return new Family(display);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Family) && Intrinsics.areEqual(this.display, ((Family) other).display);
        }

        public int hashCode() {
            return this.display.hashCode();
        }

        public String toString() {
            return "Family(display=" + this.display + ")";
        }

        public Family(String display) {
            Intrinsics.checkNotNullParameter(display, "display");
            this.display = display;
        }

        public final String getDisplay() {
            return this.display;
        }
    }

    public final Family getCHINESE() {
        return CHINESE;
    }

    public final Family getJAPANESE() {
        return JAPANESE;
    }

    public final Family getKOREAN() {
        return KOREAN;
    }

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/agent/ReplyLanguage$Mismatch;", "", "answer", "Lcom/mibot/core/agent/ReplyLanguage$Family;", "user", "<init>", "(Lcom/mibot/core/agent/ReplyLanguage$Family;Lcom/mibot/core/agent/ReplyLanguage$Family;)V", "getAnswer", "()Lcom/mibot/core/agent/ReplyLanguage$Family;", "getUser", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Mismatch {
        private final Family answer;
        private final Family user;

        public static /* synthetic */ Mismatch copy$default(Mismatch mismatch, Family family, Family family2, int i, Object obj) {
            if ((i & 1) != 0) {
                family = mismatch.answer;
            }
            if ((i & 2) != 0) {
                family2 = mismatch.user;
            }
            return mismatch.copy(family, family2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Family getAnswer() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Family getUser() {
            return this.user;
        }

        public final Mismatch copy(Family answer, Family user) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(user, "user");
            return new Mismatch(answer, user);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mismatch)) {
                return false;
            }
            Mismatch mismatch = (Mismatch) other;
            return Intrinsics.areEqual(this.answer, mismatch.answer) && Intrinsics.areEqual(this.user, mismatch.user);
        }

        public int hashCode() {
            return (this.answer.hashCode() * 31) + this.user.hashCode();
        }

        public String toString() {
            return "Mismatch(answer=" + this.answer + ", user=" + this.user + ")";
        }

        public Mismatch(Family answer, Family user) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(user, "user");
            this.answer = answer;
            this.user = user;
        }

        public final Family getAnswer() {
            return this.answer;
        }

        public final Family getUser() {
            return this.user;
        }
    }

    public final Mismatch mismatch(String user, String answer) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Map<Family, Integer> mapUnits = units(user, false);
        Map<Family, Integer> mapUnits2 = units(stripQuoted(answer), true);
        int uTotal = CollectionsKt.sumOfInt(mapUnits.values());
        int aTotal = CollectionsKt.sumOfInt(mapUnits2.values());
        if (uTotal < 3 || aTotal < 20) {
            return null;
        }
        Iterator<T> it = mapUnits.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            Map.Entry it2 = (Map.Entry) next;
            int iIntValue = ((Number) it2.getValue()).intValue();
            do {
                Object next2 = it.next();
                Map.Entry it3 = (Map.Entry) next2;
                int iIntValue2 = ((Number) it3.getValue()).intValue();
                if (iIntValue < iIntValue2) {
                    next = next2;
                    iIntValue = iIntValue2;
                }
            } while (it.hasNext());
        }
        Family userFamily = (Family) ((Map.Entry) next).getKey();
        Iterator<T> it4 = mapUnits2.entrySet().iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it4.next();
        if (it4.hasNext()) {
            Map.Entry it5 = (Map.Entry) next3;
            int iIntValue3 = ((Number) it5.getValue()).intValue();
            do {
                Object next4 = it4.next();
                Map.Entry it6 = (Map.Entry) next4;
                int iIntValue4 = ((Number) it6.getValue()).intValue();
                if (iIntValue3 < iIntValue4) {
                    next3 = next4;
                    iIntValue3 = iIntValue4;
                }
            } while (it4.hasNext());
        }
        Map.Entry entry = (Map.Entry) next3;
        Family answerFamily = (Family) entry.getKey();
        int count = ((Number) entry.getValue()).intValue();
        if (count < ((double) aTotal) * 0.6d || Intrinsics.areEqual(answerFamily, userFamily)) {
            return null;
        }
        return new Mismatch(answerFamily, userFamily);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01da  */
    /* JADX WARN: Code duplicated, block: B:80:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x0203  */
    public final Map<Family, Integer> units(String text, boolean skipNames) {
        Collection destination$iv$iv;
        boolean z;
        int i;
        Family family;
        Intrinsics.checkNotNullParameter(text, "text");
        Iterable $this$map$iv = CELL.split(text, 0);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String cell = (String) item$iv$iv;
            Iterable $this$filter$iv = INSTANCE.runsOf(cell);
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Run it = (Run) element$iv$iv;
                if (it.getUnits() > 0) {
                    destination$iv$iv3.add(element$iv$iv);
                }
            }
            destination$iv$iv2.add((List) destination$iv$iv3);
        }
        Collection cells = (List) destination$iv$iv2;
        if (skipNames) {
            Collection $this$filterNot$iv = cells;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterNot$iv) {
                List it2 = (List) element$iv$iv2;
                if (!(it2.size() == 1 && ((Run) it2.get(0)).getUnits() <= 6)) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
            }
            destination$iv$iv = (List) destination$iv$iv4;
        } else {
            destination$iv$iv = cells;
        }
        List<Run> counted = CollectionsKt.flatten(destination$iv$iv);
        List $this$filter$iv2 = counted;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            Run it3 = (Run) element$iv$iv3;
            if (Intrinsics.areEqual(it3.getKey(), HAN)) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        int units = 0;
        for (Run it4 : (List) destination$iv$iv5) {
            units += it4.getUnits();
        }
        int han = units;
        List $this$filter$iv3 = counted;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv4 : $this$filter$iv3) {
            Run it5 = (Run) element$iv$iv4;
            if (Intrinsics.areEqual(it5.getKey(), KANA)) {
                destination$iv$iv6.add(element$iv$iv4);
            }
        }
        int units2 = 0;
        for (Run it6 : (List) destination$iv$iv6) {
            units2 += it6.getUnits();
        }
        int kana = units2;
        Family cjk = (kana <= 0 || ((double) kana) < ((double) (han + kana)) * 0.1d) ? CHINESE : JAPANESE;
        LinkedHashMap out = new LinkedHashMap();
        for (Run r : counted) {
            switch (r.getKey()) {
                case "HAN":
                case "KANA":
                    family = cjk;
                    i = 0;
                    break;
                case "HANGUL":
                    family = KOREAN;
                    i = 0;
                    break;
                default:
                    String lowerCase = r.getKey().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 0;
                        char p0 = lowerCase.charAt(0);
                        char upperCase = Character.toUpperCase(p0);
                        String strSubstring = lowerCase.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        lowerCase = upperCase + strSubstring;
                    } else {
                        i = 0;
                    }
                    family = new Family(lowerCase + " script");
                    break;
            }
            LinkedHashMap linkedHashMap = out;
            Integer num = (Integer) out.get(family);
            linkedHashMap.put(family, Integer.valueOf((num != null ? num.intValue() : i) + r.getUnits()));
        }
        return out;
    }

    public final String stripQuoted(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String s = FENCE.replace(text, StringUtils.SPACE);
        for (Regex r : CollectionsKt.listOf((Object[]) new Regex[]{INLINE_CODE, URL, TAG, QUOTES})) {
            s = r.replace(s, StringUtils.SPACE);
        }
        while (true) {
            String next = PARENS.replace(s, StringUtils.SPACE);
            if (Intrinsics.areEqual(next, s)) {
                return s;
            }
            s = next;
        }
    }

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/agent/ReplyLanguage$Run;", "", "key", "", "units", "", "<init>", "(Ljava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getUnits", "()I", "setUnits", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Run {
        private final String key;
        private int units;

        public static /* synthetic */ Run copy$default(Run run, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = run.key;
            }
            if ((i2 & 2) != 0) {
                i = run.units;
            }
            return run.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUnits() {
            return this.units;
        }

        public final Run copy(String key, int units) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new Run(key, units);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Run)) {
                return false;
            }
            Run run = (Run) other;
            return Intrinsics.areEqual(this.key, run.key) && this.units == run.units;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + Integer.hashCode(this.units);
        }

        public String toString() {
            return "Run(key=" + this.key + ", units=" + this.units + ")";
        }

        public Run(String key, int units) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.units = units;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getUnits() {
            return this.units;
        }

        public final void setUnits(int i) {
            this.units = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, com.mibot.core.agent.ReplyLanguage$Run, java.lang.Object] */
    private final List<Run> runsOf(String cell) {
        List out = new ArrayList();
        Ref.ObjectRef current = new Ref.ObjectRef();
        StringBuilder word = new StringBuilder();
        int i = 0;
        while (i < cell.length()) {
            int cp = cell.codePointAt(i);
            i += Character.charCount(cp);
            int type = Character.getType(cp);
            switch (type) {
                case 6:
                case 8:
                    break;
                case 7:
                default:
                    if (Character.isLetter(cp)) {
                        Character.UnicodeScript it = Character.UnicodeScript.of(cp);
                        if (it == Character.UnicodeScript.COMMON || it == Character.UnicodeScript.INHERITED) {
                            break;
                        }
                    }
                    if (Character.isLetter(cp)) {
                        String key = keyOf(cp);
                        Run run = (Run) current.element;
                        if (!Intrinsics.areEqual(run != null ? run.getKey() : null, key)) {
                            runsOf$endWord(current, word);
                            ?? run2 = new Run(key, 0);
                            out.add(run2);
                            current.element = run2;
                        }
                        if (Intrinsics.areEqual(key, HAN) || Intrinsics.areEqual(key, KANA)) {
                            T t = current.element;
                            Intrinsics.checkNotNull(t);
                            Run run3 = (Run) t;
                            run3.setUnits(run3.getUnits() + 1);
                        } else {
                            word.appendCodePoint(cp);
                        }
                    } else if (cp == 32 || cp == 45 || cp == 39 || cp == 8217) {
                        runsOf$endWord(current, word);
                    } else {
                        runsOf$endWord(current, word);
                        current.element = null;
                    }
                    break;
            }
        }
        runsOf$endWord(current, word);
        return out;
    }

    private static final void runsOf$endWord(Ref.ObjectRef<Run> objectRef, StringBuilder word) {
        Run r = objectRef.element;
        if ((word.length() > 0) && r != null && INSTANCE.countsAsWord(word)) {
            r.setUnits(r.getUnits() + 1);
        }
        StringsKt.clear(word);
    }

    private final boolean countsAsWord(CharSequence word) {
        Character.UnicodeScript script = Character.UnicodeScript.of(Character.codePointAt(word, 0));
        if (script == Character.UnicodeScript.LATIN || script == Character.UnicodeScript.CYRILLIC) {
            return word.codePoints().anyMatch(new IntPredicate() { // from class: com.mibot.core.agent.ReplyLanguage$$ExternalSyntheticLambda0
                @Override // java.util.function.IntPredicate
                public final boolean test(int i) {
                    return Character.isLowerCase(i);
                }
            });
        }
        return true;
    }

    private final String keyOf(int cp) {
        Character.UnicodeScript s = Character.UnicodeScript.of(cp);
        switch (s == null ? -1 : WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                return HAN;
            case 2:
            case 3:
                return KANA;
            default:
                return s.name();
        }
    }
}
