package com.openminis.app.speech.correction;

import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: VocabularyFilter.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\f\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r0\fJh\u0010\u000e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00062$\u0010\n\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00120\u000f0\f2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f0\fJ\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0002J\f\u0010\u0017\u001a\u00020\u0015*\u00020\u0016H\u0002J\f\u0010\u0018\u001a\u00020\u0015*\u00020\u0016H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/speech/correction/VocabularyFilter;", "", "<init>", "()V", "PROPER_NOUN_TAGS", "", "", "evaluate", "Lcom/openminis/app/speech/correction/VocabularyFilter$Decision;", "term", "posTag", "rank", "Lkotlin/Function1;", "", "candidates", "", "Lkotlin/Triple;", "text", "Lkotlin/Pair;", "segment", "isAsciiLetter", "", "", "isAsciiDigit", "isPunctuationLike", "ScoreBreakdown", "Decision", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VocabularyFilter {
    public static final VocabularyFilter INSTANCE = new VocabularyFilter();
    private static final Set<String> PROPER_NOUN_TAGS = SetsKt.setOf((Object[]) new String[]{"nr", "ns", "nz", "nt"});
    public static final int $stable = 8;

    private VocabularyFilter() {
    }

    /* JADX INFO: compiled from: VocabularyFilter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\n¨\u0006 "}, d2 = {"Lcom/openminis/app/speech/correction/VocabularyFilter$ScoreBreakdown;", "", "backgroundRank", "", "posTag", "hasLatinOrDigit", "lengthOk", "<init>", "(IIII)V", "getBackgroundRank", "()I", "setBackgroundRank", "(I)V", "getPosTag", "setPosTag", "getHasLatinOrDigit", "setHasLatinOrDigit", "getLengthOk", "setLengthOk", "total", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ScoreBreakdown {
        public static final int $stable = 8;
        private int backgroundRank;
        private int hasLatinOrDigit;
        private int lengthOk;
        private int posTag;

        public ScoreBreakdown() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ ScoreBreakdown copy$default(ScoreBreakdown scoreBreakdown, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = scoreBreakdown.backgroundRank;
            }
            if ((i5 & 2) != 0) {
                i2 = scoreBreakdown.posTag;
            }
            if ((i5 & 4) != 0) {
                i3 = scoreBreakdown.hasLatinOrDigit;
            }
            if ((i5 & 8) != 0) {
                i4 = scoreBreakdown.lengthOk;
            }
            return scoreBreakdown.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBackgroundRank() {
            return this.backgroundRank;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPosTag() {
            return this.posTag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHasLatinOrDigit() {
            return this.hasLatinOrDigit;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getLengthOk() {
            return this.lengthOk;
        }

        public final ScoreBreakdown copy(int backgroundRank, int posTag, int hasLatinOrDigit, int lengthOk) {
            return new ScoreBreakdown(backgroundRank, posTag, hasLatinOrDigit, lengthOk);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScoreBreakdown)) {
                return false;
            }
            ScoreBreakdown scoreBreakdown = (ScoreBreakdown) other;
            return this.backgroundRank == scoreBreakdown.backgroundRank && this.posTag == scoreBreakdown.posTag && this.hasLatinOrDigit == scoreBreakdown.hasLatinOrDigit && this.lengthOk == scoreBreakdown.lengthOk;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.backgroundRank) * 31) + Integer.hashCode(this.posTag)) * 31) + Integer.hashCode(this.hasLatinOrDigit)) * 31) + Integer.hashCode(this.lengthOk);
        }

        public String toString() {
            return "ScoreBreakdown(backgroundRank=" + this.backgroundRank + ", posTag=" + this.posTag + ", hasLatinOrDigit=" + this.hasLatinOrDigit + ", lengthOk=" + this.lengthOk + ")";
        }

        public ScoreBreakdown(int backgroundRank, int posTag, int hasLatinOrDigit, int lengthOk) {
            this.backgroundRank = backgroundRank;
            this.posTag = posTag;
            this.hasLatinOrDigit = hasLatinOrDigit;
            this.lengthOk = lengthOk;
        }

        public /* synthetic */ ScoreBreakdown(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }

        public final int getBackgroundRank() {
            return this.backgroundRank;
        }

        public final void setBackgroundRank(int i) {
            this.backgroundRank = i;
        }

        public final int getPosTag() {
            return this.posTag;
        }

        public final void setPosTag(int i) {
            this.posTag = i;
        }

        public final int getHasLatinOrDigit() {
            return this.hasLatinOrDigit;
        }

        public final void setHasLatinOrDigit(int i) {
            this.hasLatinOrDigit = i;
        }

        public final int getLengthOk() {
            return this.lengthOk;
        }

        public final void setLengthOk(int i) {
            this.lengthOk = i;
        }

        public final int getTotal() {
            return this.backgroundRank + this.posTag + this.hasLatinOrDigit + this.lengthOk;
        }
    }

    /* JADX INFO: compiled from: VocabularyFilter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/speech/correction/VocabularyFilter$Decision;", "", "Accepted", "Rejected", "Lcom/openminis/app/speech/correction/VocabularyFilter$Decision$Accepted;", "Lcom/openminis/app/speech/correction/VocabularyFilter$Decision$Rejected;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Decision {

        /* JADX INFO: compiled from: VocabularyFilter.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/correction/VocabularyFilter$Decision$Accepted;", "Lcom/openminis/app/speech/correction/VocabularyFilter$Decision;", "score", "", "breakdown", "Lcom/openminis/app/speech/correction/VocabularyFilter$ScoreBreakdown;", "<init>", "(ILcom/openminis/app/speech/correction/VocabularyFilter$ScoreBreakdown;)V", "getScore", "()I", "getBreakdown", "()Lcom/openminis/app/speech/correction/VocabularyFilter$ScoreBreakdown;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Accepted implements Decision {
            public static final int $stable = 8;
            private final ScoreBreakdown breakdown;
            private final int score;

            public static /* synthetic */ Accepted copy$default(Accepted accepted, int i, ScoreBreakdown scoreBreakdown, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = accepted.score;
                }
                if ((i2 & 2) != 0) {
                    scoreBreakdown = accepted.breakdown;
                }
                return accepted.copy(i, scoreBreakdown);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getScore() {
                return this.score;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ScoreBreakdown getBreakdown() {
                return this.breakdown;
            }

            public final Accepted copy(int score, ScoreBreakdown breakdown) {
                Intrinsics.checkNotNullParameter(breakdown, "breakdown");
                return new Accepted(score, breakdown);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Accepted)) {
                    return false;
                }
                Accepted accepted = (Accepted) other;
                return this.score == accepted.score && Intrinsics.areEqual(this.breakdown, accepted.breakdown);
            }

            public int hashCode() {
                return (Integer.hashCode(this.score) * 31) + this.breakdown.hashCode();
            }

            public String toString() {
                return "Accepted(score=" + this.score + ", breakdown=" + this.breakdown + ")";
            }

            public Accepted(int score, ScoreBreakdown breakdown) {
                Intrinsics.checkNotNullParameter(breakdown, "breakdown");
                this.score = score;
                this.breakdown = breakdown;
            }

            public final ScoreBreakdown getBreakdown() {
                return this.breakdown;
            }

            public final int getScore() {
                return this.score;
            }
        }

        /* JADX INFO: compiled from: VocabularyFilter.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/speech/correction/VocabularyFilter$Decision$Rejected;", "Lcom/openminis/app/speech/correction/VocabularyFilter$Decision;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Rejected implements Decision {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = rejected.reason;
                }
                return rejected.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Rejected copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Rejected(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Rejected) && Intrinsics.areEqual(this.reason, ((Rejected) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Rejected(reason=" + this.reason + ")";
            }

            public Rejected(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public final Decision evaluate(String term, String posTag, Function1<? super String, Integer> rank) {
        boolean z;
        boolean hasLatin;
        boolean hasDigit;
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(rank, "rank");
        if (StopWords.INSTANCE.contains(term)) {
            return new Decision.Rejected("stopword_blacklist");
        }
        if (term.length() < 2) {
            return new Decision.Rejected("too_short");
        }
        if (term.length() > 12) {
            return new Decision.Rejected("too_long");
        }
        String $this$all$iv = term;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i < $this$all$iv.length()) {
                char element$iv = $this$all$iv.charAt(i);
                char it = (INSTANCE.isAsciiDigit(element$iv) || INSTANCE.isPunctuationLike(element$iv) || CharsKt.isWhitespace(element$iv)) ? (char) 1 : (char) 0;
                if (it == 0) {
                    z = false;
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            return new Decision.Rejected("no_lexical_content");
        }
        ScoreBreakdown b = new ScoreBreakdown(0, 0, 0, 0, 15, null);
        Integer r = rank.invoke(term);
        if (r == null || r.intValue() > 3000) {
            b.setBackgroundRank(2);
        }
        if (posTag != null && PROPER_NOUN_TAGS.contains(posTag)) {
            b.setPosTag(2);
        }
        String $this$any$iv = term;
        int i2 = 0;
        while (true) {
            if (i2 < $this$any$iv.length()) {
                char element$iv2 = $this$any$iv.charAt(i2);
                if (INSTANCE.isAsciiLetter(element$iv2)) {
                    hasLatin = true;
                    break;
                }
                i2++;
            } else {
                hasLatin = false;
                break;
            }
        }
        String $this$any$iv2 = term;
        int i3 = 0;
        while (true) {
            if (i3 < $this$any$iv2.length()) {
                char element$iv3 = $this$any$iv2.charAt(i3);
                if (INSTANCE.isAsciiDigit(element$iv3)) {
                    hasDigit = true;
                    break;
                }
                i3++;
            } else {
                hasDigit = false;
                break;
            }
        }
        if (hasLatin || hasDigit) {
            b.setHasLatinOrDigit(1);
        }
        int length = term.length();
        if (2 <= length && length < 7) {
            z2 = true;
        }
        if (z2) {
            b.setLengthOk(1);
        }
        if (b.getTotal() >= 2) {
            return new Decision.Accepted(b.getTotal(), b);
        }
        return new Decision.Rejected("low_score(" + b.getTotal() + ")");
    }

    public final List<Triple<String, Integer, String>> candidates(String text, Function1<? super String, ? extends List<Pair<String, String>>> posTag, Function1<? super String, ? extends List<String>> segment) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(posTag, "posTag");
        Intrinsics.checkNotNullParameter(segment, "segment");
        try {
            Result.Companion companion = Result.INSTANCE;
            VocabularyFilter vocabularyFilter = this;
            objM13175constructorimpl = Result.m13175constructorimpl(posTag.invoke(text));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = CollectionsKt.emptyList();
        }
        List<Pair> tagged = (List) objM13175constructorimpl;
        if (!tagged.isEmpty()) {
            LinkedHashMap counts = new LinkedHashMap();
            HashMap tags = new HashMap();
            for (Pair pair : tagged) {
                String token = (String) pair.component1();
                String tag = (String) pair.component2();
                LinkedHashMap linkedHashMap = counts;
                Integer num = (Integer) counts.get(token);
                linkedHashMap.put(token, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                tags.put(token, tag);
            }
            LinkedHashMap $this$map$iv = counts;
            Collection destination$iv$iv = new ArrayList($this$map$iv.size());
            for (Map.Entry item$iv$iv : $this$map$iv.entrySet()) {
                String t = (String) item$iv$iv.getKey();
                int n = ((Number) item$iv$iv.getValue()).intValue();
                destination$iv$iv.add(new Triple(t, Integer.valueOf(n), tags.get(t)));
                counts = counts;
                tagged = tagged;
            }
            return (List) destination$iv$iv;
        }
        LinkedHashMap counts2 = new LinkedHashMap();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            VocabularyFilter vocabularyFilter2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(segment.invoke(text));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl2) != null) {
            objM13175constructorimpl2 = CollectionsKt.emptyList();
        }
        for (String token2 : (List) objM13175constructorimpl2) {
            LinkedHashMap linkedHashMap2 = counts2;
            Integer num2 = (Integer) counts2.get(token2);
            linkedHashMap2.put(token2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
        }
        LinkedHashMap $this$map$iv2 = counts2;
        Collection destination$iv$iv2 = new ArrayList($this$map$iv2.size());
        for (Map.Entry item$iv$iv2 : $this$map$iv2.entrySet()) {
            String t2 = (String) item$iv$iv2.getKey();
            int n2 = ((Number) item$iv$iv2.getValue()).intValue();
            destination$iv$iv2.add(new Triple(t2, Integer.valueOf(n2), null));
        }
        return (List) destination$iv$iv2;
    }

    private final boolean isAsciiLetter(char $this$isAsciiLetter) {
        if ('a' <= $this$isAsciiLetter && $this$isAsciiLetter < '{') {
            return true;
        }
        return 'A' <= $this$isAsciiLetter && $this$isAsciiLetter < '[';
    }

    private final boolean isAsciiDigit(char $this$isAsciiDigit) {
        return '0' <= $this$isAsciiDigit && $this$isAsciiDigit < ':';
    }

    private final boolean isPunctuationLike(char $this$isPunctuationLike) {
        return (Character.isLetterOrDigit($this$isPunctuationLike) || CharsKt.isWhitespace($this$isPunctuationLike)) ? false : true;
    }
}
