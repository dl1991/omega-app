package com.openminis.app.speech.correction;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\fJ$\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0002J6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\u0014J<\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00160\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\u0014H\u0002¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionDiff;", "", "<init>", "()V", "charChangeRatio", "", MainScreenWatch.KEY_FROM, "", "to", "editUnits", "", "text", "editUnits$app_githubDebug", "levenshtein", "", "a", "b", "tokenPairs", "Lcom/openminis/app/speech/correction/VoiceCorrectionDiff$Pair;", "tokenize", "Lkotlin/Function1;", "wordSpans", "Lkotlin/Pair;", "Pair", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCorrectionDiff {
    public static final int $stable = 0;
    public static final VoiceCorrectionDiff INSTANCE = new VoiceCorrectionDiff();

    private VoiceCorrectionDiff() {
    }

    /* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionDiff$Pair;", "", MainScreenWatch.KEY_FROM, "", "to", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFrom", "()Ljava/lang/String;", "getTo", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pair {
        public static final int $stable = 0;
        private final String from;
        private final String to;

        public static /* synthetic */ Pair copy$default(Pair pair, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pair.from;
            }
            if ((i & 2) != 0) {
                str2 = pair.to;
            }
            return pair.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTo() {
            return this.to;
        }

        public final Pair copy(String from, String to) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            return new Pair(from, to);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pair)) {
                return false;
            }
            Pair pair = (Pair) other;
            return Intrinsics.areEqual(this.from, pair.from) && Intrinsics.areEqual(this.to, pair.to);
        }

        public int hashCode() {
            return (this.from.hashCode() * 31) + this.to.hashCode();
        }

        public String toString() {
            return "Pair(from=" + this.from + ", to=" + this.to + ")";
        }

        public Pair(String from, String to) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            this.from = from;
            this.to = to;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getTo() {
            return this.to;
        }
    }

    public final double charChangeRatio(String from, String to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        List<String> listEditUnits$app_githubDebug = editUnits$app_githubDebug(from);
        List<String> listEditUnits$app_githubDebug2 = editUnits$app_githubDebug(to);
        if (listEditUnits$app_githubDebug.isEmpty() && listEditUnits$app_githubDebug2.isEmpty()) {
            return 0.0d;
        }
        return ((double) levenshtein(listEditUnits$app_githubDebug, listEditUnits$app_githubDebug2)) / ((double) Math.max(listEditUnits$app_githubDebug.size(), Math.max(listEditUnits$app_githubDebug2.size(), 1)));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    public final List<String> editUnits$app_githubDebug(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List units = new ArrayList();
        StringBuilder word = new StringBuilder();
        int length = text.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char c = text.charAt(i);
            if ('a' <= c && c < '{') {
                word.append(c);
            } else {
                if ('A' <= c && c < '[') {
                    word.append(c);
                } else {
                    if ('0' <= c && c < ':') {
                        word.append(c);
                    } else {
                        if (word.length() > 0) {
                            String string = word.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            units.add(string);
                            word.setLength(0);
                        }
                        units.add(String.valueOf(c));
                    }
                }
            }
            i++;
        }
        if (word.length() > 0) {
            String string2 = word.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            units.add(string2);
        }
        return units;
    }

    private final int levenshtein(List<String> a, List<String> b) {
        if (a.isEmpty()) {
            return b.size();
        }
        if (b.isEmpty()) {
            return a.size();
        }
        int size = b.size() + 1;
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        int[] iArr2 = iArr;
        int[] iArr3 = new int[b.size() + 1];
        int i2 = 1;
        int size2 = a.size();
        if (1 <= size2) {
            while (true) {
                iArr3[0] = i2;
                int i3 = 1;
                int size3 = b.size();
                if (1 <= size3) {
                    while (true) {
                        iArr3[i3] = Math.min(iArr2[i3] + 1, Math.min(iArr3[i3 - 1] + 1, iArr2[i3 - 1] + (!Intrinsics.areEqual(a.get(i2 + (-1)), b.get(i3 + (-1))) ? 1 : 0)));
                        if (i3 == size3) {
                            break;
                        }
                        i3++;
                    }
                }
                int[] iArr4 = iArr2;
                iArr2 = iArr3;
                iArr3 = iArr4;
                if (i2 == size2) {
                    break;
                }
                i2++;
            }
        }
        return iArr2[b.size()];
    }

    public final List<Pair> tokenPairs(String from, String to, Function1<? super String, ? extends List<String>> tokenize) {
        int lo;
        int hi;
        kotlin.Pair<Integer, Integer> pair;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(tokenize, "tokenize");
        if (!(from.length() == 0)) {
            if (!(to.length() == 0) && !Intrinsics.areEqual(from, to)) {
                String $this$map$iv = from;
                Collection destination$iv$iv = new ArrayList($this$map$iv.length());
                for (int i = 0; i < $this$map$iv.length(); i++) {
                    char item$iv$iv = $this$map$iv.charAt(i);
                    destination$iv$iv.add(String.valueOf(item$iv$iv));
                }
                List a = (List) destination$iv$iv;
                String $this$map$iv2 = to;
                Collection destination$iv$iv2 = new ArrayList($this$map$iv2.length());
                for (int i2 = 0; i2 < $this$map$iv2.length(); i2++) {
                    char item$iv$iv2 = $this$map$iv2.charAt(i2);
                    destination$iv$iv2.add(String.valueOf(item$iv$iv2));
                }
                List b = (List) destination$iv$iv2;
                List<kotlin.Pair<Integer, Integer>> listWordSpans = wordSpans(from, tokenize);
                List out = new ArrayList();
                int ai = 0;
                int bi = 0;
                for (LcsDiff.Op op : LcsDiff.INSTANCE.diff(a, b)) {
                    if (op instanceof LcsDiff.Op.Equal) {
                        ai += ((LcsDiff.Op.Equal) op).getItems().size();
                        bi += ((LcsDiff.Op.Equal) op).getItems().size();
                    } else if (op instanceof LcsDiff.Op.Insert) {
                        bi += ((LcsDiff.Op.Insert) op).getItems().size();
                    } else if (op instanceof LcsDiff.Op.Delete) {
                        ai += ((LcsDiff.Op.Delete) op).getItems().size();
                    } else {
                        if (!(op instanceof LcsDiff.Op.Replace)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        int oldStart = ai;
                        int oldEnd = ((LcsDiff.Op.Replace) op).getOld().size() + ai;
                        int newStart = bi;
                        int newEnd = bi + ((LcsDiff.Op.Replace) op).getNew().size();
                        kotlin.Pair<Integer, Integer> pair2 = tokenPairs$wordContaining(listWordSpans, oldStart);
                        if (pair2 != null) {
                            int lo2 = Math.min(oldStart, pair2.getFirst().intValue());
                            lo = lo2;
                        } else {
                            lo = oldStart;
                        }
                        if (oldEnd <= oldStart || (pair = tokenPairs$wordContaining(listWordSpans, oldEnd - 1)) == null) {
                            hi = oldEnd;
                        } else {
                            int hi2 = Math.max(oldEnd, pair.getSecond().intValue());
                            hi = hi2;
                        }
                        int padLeft = oldStart - lo;
                        int padRight = hi - oldEnd;
                        int nLo = Math.max(0, newStart - padLeft);
                        int nHi = Math.min(b.size(), newEnd + padRight);
                        String was = CollectionsKt.joinToString$default(a.subList(lo, Math.min(hi, a.size())), "", null, null, 0, null, null, 62, null);
                        List a2 = a;
                        String became = CollectionsKt.joinToString$default(b.subList(Math.min(nLo, b.size()), nHi), "", null, null, 0, null, null, 62, null);
                        ai = oldEnd;
                        bi = newEnd;
                        if (!(was.length() == 0)) {
                            if (!(became.length() == 0) && !Intrinsics.areEqual(was, became)) {
                                int length = was.length();
                                int nHi2 = became.length();
                                double dMax = Math.max(length, nHi2);
                                int length2 = was.length();
                                int nLo2 = became.length();
                                double ratio = dMax / ((double) Math.max(1, Math.min(length2, nLo2)));
                                if (ratio <= 2.0d) {
                                    out.add(new Pair(was, became));
                                }
                            }
                        }
                        a = a2;
                    }
                }
                return out;
            }
        }
        return CollectionsKt.emptyList();
    }

    private static final kotlin.Pair<Integer, Integer> tokenPairs$wordContaining(List<kotlin.Pair<Integer, Integer>> list, int index) {
        Object element$iv;
        List<kotlin.Pair<Integer, Integer>> $this$firstOrNull$iv = list;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            kotlin.Pair it2 = (kotlin.Pair) element$iv;
            if (index >= ((Number) it2.getFirst()).intValue() && index < ((Number) it2.getSecond()).intValue()) {
                return (kotlin.Pair) element$iv;
            }
        }
        element$iv = null;
        return (kotlin.Pair) element$iv;
    }

    private final List<kotlin.Pair<Integer, Integer>> wordSpans(String text, Function1<? super String, ? extends List<String>> tokenize) {
        Object objM13175constructorimpl;
        int idx;
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionDiff voiceCorrectionDiff = this;
            objM13175constructorimpl = Result.m13175constructorimpl(tokenize.invoke(text));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = CollectionsKt.emptyList();
        }
        List<String> tokens = (List) objM13175constructorimpl;
        List spans = new ArrayList();
        int cursor = 0;
        for (String t : tokens) {
            if (!(t.length() == 0) && (idx = StringsKt.indexOf$default((CharSequence) text, t, cursor, false, 4, (Object) null)) >= 0) {
                spans.add(TuplesKt.to(Integer.valueOf(idx), Integer.valueOf(t.length() + idx)));
                cursor = idx + t.length();
            }
        }
        return spans;
    }
}
