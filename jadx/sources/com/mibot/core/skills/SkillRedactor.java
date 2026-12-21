package com.mibot.core.skills;

import com.mibot.core.memory.NumberText;
import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillRedactor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u001c\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011J\u001c\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/skills/SkillRedactor;", "", "<init>", "()V", "PLACEHOLDER", "", "QUOTED", "", "Lkotlin/text/Regex;", "AMOUNT", "DIGITS", "ONLY_DIGITS", "PIECE_SPLIT", "KEEP_LINES", "norm", "s", "literals", "", "goal", "criteria", "textLiterals", "texts", "redact", "md", "scrubNumbers", "keepDigits", "numbers", "Lkotlin/sequences/Sequence;", "t", "keep", "values", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillRedactor {
    private static final Regex AMOUNT;
    private static final Regex DIGITS;
    public static final SkillRedactor INSTANCE = new SkillRedactor();
    private static final Regex KEEP_LINES;
    private static final Regex ONLY_DIGITS;
    private static final Regex PIECE_SPLIT;
    public static final String PLACEHOLDER = "<参数>";
    private static final List<Regex> QUOTED;

    private SkillRedactor() {
    }

    static {
        int i = 0;
        Iterable $this$map$iv = CollectionsKt.chunked(CollectionsKt.listOf((Object[]) new String[]{"「", "」", "『", "』", "“", "”", "\"", "\"", "‘", "’", "《", "》"}), 2);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            List list = (List) item$iv$iv;
            String open = (String) list.get(i);
            String close = (String) list.get(1);
            destination$iv$iv.add(new Regex(Regex.INSTANCE.escape(open) + "([^" + Regex.INSTANCE.escape(close) + "\\n]+)" + Regex.INSTANCE.escape(close)));
            i = 0;
        }
        QUOTED = (List) destination$iv$iv;
        AMOUNT = new Regex("[¥$]\\s*\\d+(?:\\.\\d+)?|\\d+(?:\\.\\d+)?\\s*(?:元|块钱|块|万元|万|美元)");
        DIGITS = new Regex("\\d{2,}");
        ONLY_DIGITS = new Regex("\\d+");
        PIECE_SPLIT = new Regex("[\\s,.:;!?、。·]+");
        KEEP_LINES = new Regex("^(?:name|apps|packages|domains|learned_from|source):");
    }

    public final String norm(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return NumberText.INSTANCE.collapse(s);
    }

    public final Set<String> literals(String goal, List<String> criteria) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        LinkedHashSet out = new LinkedHashSet();
        String g = norm(goal);
        literals$quoted(out, g);
        CollectionsKt.addAll(out, numbers(g));
        List<String> $this$map$iv = criteria;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(norm(p0));
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            String p1 = (String) element$iv;
            literals$quoted(out, p1);
        }
        return keep(out);
    }

    private static final void literals$quoted(LinkedHashSet<String> linkedHashSet, String t) {
        Iterable $this$forEach$iv = QUOTED;
        for (Object element$iv : $this$forEach$iv) {
            Regex re = (Regex) element$iv;
            Sequence $this$forEach$iv2 = Regex.findAll$default(re, t, 0, 2, null);
            for (Object element$iv2 : $this$forEach$iv2) {
                MatchResult it = (MatchResult) element$iv2;
                linkedHashSet.add(StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString());
            }
        }
    }

    public final Set<String> textLiterals(List<String> texts) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> $this$map$iv = texts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(norm(p0));
        }
        Iterable $this$flatMap$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            String t = (String) element$iv$iv;
            Iterable list$iv$iv = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(StringsKt.trim((CharSequence) t).toString()), (Sequence) INSTANCE.numbers(t)), (Iterable) PIECE_SPLIT.split(t, 0));
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        return keep((List) destination$iv$iv2);
    }

    public final String redact(String md, Set<String> literals) {
        Intrinsics.checkNotNullParameter(md, "md");
        Intrinsics.checkNotNullParameter(literals, "literals");
        String out = norm(md);
        Set<String> $this$map$iv = literals;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(norm(p0));
        }
        Iterable $this$sortedByDescending$iv = keep((List) destination$iv$iv);
        for (String lit : CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.skills.SkillRedactor$redact$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String it = (String) t2;
                String it2 = (String) t;
                return ComparisonsKt.compareValues(Integer.valueOf(it.length()), Integer.valueOf(it2.length()));
            }
        })) {
            out = ONLY_DIGITS.matches(lit) ? new Regex("(?<!\\d)" + lit + "(?!\\d)").replace(out, PLACEHOLDER) : StringsKt.replace$default(out, lit, PLACEHOLDER, false, 4, (Object) null);
        }
        return out;
    }

    public final String scrubNumbers(String md, final Set<String> keepDigits) {
        List<String> list;
        String strReplace;
        Intrinsics.checkNotNullParameter(md, "md");
        Intrinsics.checkNotNullParameter(keepDigits, "keepDigits");
        List<String> listLines = StringsKt.lines(norm(md));
        String str = (String) CollectionsKt.firstOrNull((List) listLines);
        Object obj = null;
        int iIntValue = -1;
        int i = 1;
        if (Intrinsics.areEqual(str != null ? StringsKt.trimEnd((CharSequence) str).toString() : null, "---")) {
            Iterable $this$firstOrNull$iv = RangesKt.until(1, listLines.size());
            for (Object element$iv : $this$firstOrNull$iv) {
                int it = ((Number) element$iv).intValue();
                if (Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) listLines.get(it)).toString(), "---")) {
                    obj = element$iv;
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        int frontEnd = iIntValue;
        List<String> $this$mapIndexed$iv = listLines;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String line = (String) item$iv$iv;
            int i2 = 0;
            if (i <= index$iv$iv && index$iv$iv < frontEnd) {
                i2 = i;
            }
            if (i2 != 0) {
                list = listLines;
                if (KEEP_LINES.containsMatchIn(line)) {
                    strReplace = line;
                }
                destination$iv$iv.add(strReplace);
                index$iv$iv = index$iv$iv2;
                listLines = list;
                frontEnd = frontEnd;
                i = 1;
            } else {
                list = listLines;
            }
            strReplace = DIGITS.replace(AMOUNT.replace(line, new Function1() { // from class: com.mibot.core.skills.SkillRedactor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SkillRedactor.scrubNumbers$lambda$12$lambda$10(keepDigits, (MatchResult) obj2);
                }
            }), new Function1() { // from class: com.mibot.core.skills.SkillRedactor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SkillRedactor.scrubNumbers$lambda$12$lambda$11(keepDigits, (MatchResult) obj2);
                }
            });
            destination$iv$iv.add(strReplace);
            index$iv$iv = index$iv$iv2;
            listLines = list;
            frontEnd = frontEnd;
            i = 1;
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scrubNumbers$lambda$12$lambda$10(Set $keepDigits, MatchResult m) throws IOException {
        Intrinsics.checkNotNullParameter(m, "m");
        CharSequence $this$filter$iv = m.getValue();
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filter$iv2 = ((StringBuilder) destination$iv$iv).toString();
        return $keepDigits.contains($this$filter$iv2) ? m.getValue() : PLACEHOLDER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scrubNumbers$lambda$12$lambda$11(Set $keepDigits, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return $keepDigits.contains(m.getValue()) ? m.getValue() : PLACEHOLDER;
    }

    private final Sequence<String> numbers(String t) {
        return SequencesKt.plus(SequencesKt.map(Regex.findAll$default(AMOUNT, t, 0, 2, null), new Function1() { // from class: com.mibot.core.skills.SkillRedactor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRedactor.numbers$lambda$13((MatchResult) obj);
            }
        }), SequencesKt.map(Regex.findAll$default(DIGITS, t, 0, 2, null), new Function1() { // from class: com.mibot.core.skills.SkillRedactor$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRedactor.numbers$lambda$14((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String numbers$lambda$13(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it.getValue()).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String numbers$lambda$14(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    private final Set<String> keep(Iterable<String> values) {
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(values, 10));
        for (Object item$iv$iv : values) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            boolean z = true;
            if (!(it.length() > 0) || (it.length() < 2 && !ONLY_DIGITS.matches(it))) {
                z = false;
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv2);
    }
}
