package com.openminis.app.speech.correction;

import android.util.Log;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.shared.SentenceSplitter;
import com.openminis.app.ui.chat.ToolTextTail;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CorrectionContextBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fJ0\u0010\u000f\u001a\u0004\u0018\u00010\u00052$\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u00120\u0011H\u0002J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionContextBuilder;", "", "<init>", "()V", "TAG", "", "build", "Lcom/openminis/app/speech/correction/ConversationContext;", "messages", "", "Lcom/openminis/app/speech/correction/CorrectionSourceMessage;", "segment", "Lkotlin/Function1;", "rank", "", "buildDigest", "rareTerms", "", "Lkotlin/Triple;", "buildExcerpts", "scannedMessages", "Lcom/openminis/app/speech/correction/CorrectionContextBuilder$ScannedMessage;", "ScoredSentence", "ScannedMessage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CorrectionContextBuilder {
    public static final int $stable = 0;
    public static final CorrectionContextBuilder INSTANCE = new CorrectionContextBuilder();
    private static final String TAG = "CorrectionContext";

    private CorrectionContextBuilder() {
    }

    /* JADX INFO: compiled from: CorrectionContextBuilder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionContextBuilder$ScoredSentence;", "", "text", "", "strongScore", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getStrongScore", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ScoredSentence {
        private final int strongScore;
        private final String text;

        public static /* synthetic */ ScoredSentence copy$default(ScoredSentence scoredSentence, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scoredSentence.text;
            }
            if ((i2 & 2) != 0) {
                i = scoredSentence.strongScore;
            }
            return scoredSentence.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStrongScore() {
            return this.strongScore;
        }

        public final ScoredSentence copy(String text, int strongScore) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new ScoredSentence(text, strongScore);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScoredSentence)) {
                return false;
            }
            ScoredSentence scoredSentence = (ScoredSentence) other;
            return Intrinsics.areEqual(this.text, scoredSentence.text) && this.strongScore == scoredSentence.strongScore;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Integer.hashCode(this.strongScore);
        }

        public String toString() {
            return "ScoredSentence(text=" + this.text + ", strongScore=" + this.strongScore + ")";
        }

        public ScoredSentence(String text, int strongScore) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.strongScore = strongScore;
        }

        public final int getStrongScore() {
            return this.strongScore;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: CorrectionContextBuilder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionContextBuilder$ScannedMessage;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;", "newestIndex", "", "sentences", "", "Lcom/openminis/app/speech/correction/CorrectionContextBuilder$ScoredSentence;", "<init>", "(Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;ILjava/util/List;)V", "getRole", "()Lcom/openminis/app/speech/correction/CorrectionSourceMessage$Role;", "getNewestIndex", "()I", "getSentences", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ScannedMessage {
        private final int newestIndex;
        private final CorrectionSourceMessage.Role role;
        private final List<ScoredSentence> sentences;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ScannedMessage copy$default(ScannedMessage scannedMessage, CorrectionSourceMessage.Role role, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                role = scannedMessage.role;
            }
            if ((i2 & 2) != 0) {
                i = scannedMessage.newestIndex;
            }
            if ((i2 & 4) != 0) {
                list = scannedMessage.sentences;
            }
            return scannedMessage.copy(role, i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CorrectionSourceMessage.Role getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getNewestIndex() {
            return this.newestIndex;
        }

        public final List<ScoredSentence> component3() {
            return this.sentences;
        }

        public final ScannedMessage copy(CorrectionSourceMessage.Role role, int newestIndex, List<ScoredSentence> sentences) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(sentences, "sentences");
            return new ScannedMessage(role, newestIndex, sentences);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScannedMessage)) {
                return false;
            }
            ScannedMessage scannedMessage = (ScannedMessage) other;
            return this.role == scannedMessage.role && this.newestIndex == scannedMessage.newestIndex && Intrinsics.areEqual(this.sentences, scannedMessage.sentences);
        }

        public int hashCode() {
            return (((this.role.hashCode() * 31) + Integer.hashCode(this.newestIndex)) * 31) + this.sentences.hashCode();
        }

        public String toString() {
            return "ScannedMessage(role=" + this.role + ", newestIndex=" + this.newestIndex + ", sentences=" + this.sentences + ")";
        }

        public ScannedMessage(CorrectionSourceMessage.Role role, int newestIndex, List<ScoredSentence> sentences) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(sentences, "sentences");
            this.role = role;
            this.newestIndex = newestIndex;
            this.sentences = sentences;
        }

        public final CorrectionSourceMessage.Role getRole() {
            return this.role;
        }

        public final int getNewestIndex() {
            return this.newestIndex;
        }

        public final List<ScoredSentence> getSentences() {
            return this.sentences;
        }
    }

    public final ConversationContext build(List<CorrectionSourceMessage> messages, Function1<? super String, ? extends List<String>> segment, Function1<? super String, Integer> rank) throws IOException {
        Object objM13175constructorimpl;
        boolean z;
        String str;
        segment = segment;
        rank = rank;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(rank, "rank");
        if (messages.isEmpty()) {
            return ConversationContext.INSTANCE.getEMPTY();
        }
        long started = System.currentTimeMillis();
        List scanned = CollectionsKt.reversed(CollectionsKt.takeLast(messages, 12));
        HashMap rareTerms = new HashMap();
        List scannedMessages = new ArrayList();
        HashMap plainLatin = new HashMap();
        int cjkTermCount = 0;
        int plainLatinTotal = 0;
        Iterator it = scanned.iterator();
        int i = 0;
        while (it.hasNext()) {
            int idx = i;
            i++;
            CorrectionSourceMessage m = (CorrectionSourceMessage) it.next();
            String stripped = StringsKt.trim((CharSequence) m.getText()).toString();
            if (!(stripped.length() == 0)) {
                String capped = StringsKt.take(stripped, 2000);
                List scanned2 = scanned;
                Iterable $this$map$iv = SentenceSplitter.INSTANCE.split(capped);
                Iterator it2 = it;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                int plainLatinTotal2 = plainLatinTotal;
                int cjkTermCount2 = cjkTermCount;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    Iterable $this$map$iv2 = $this$map$iv;
                    String sentence = (String) item$iv$iv;
                    CorrectionContextBuilder correctionContextBuilder = INSTANCE;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(segment.invoke(sentence));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                        objM13175constructorimpl = CollectionsKt.emptyList();
                    }
                    Iterator it3 = ((List) objM13175constructorimpl).iterator();
                    int strongest = 0;
                    while (it3.hasNext()) {
                        it3 = it3;
                        String term = (String) it3.next();
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                        String $this$any$iv = term;
                        stripped = stripped;
                        int i2 = 0;
                        while (true) {
                            i = i;
                            if (i2 >= $this$any$iv.length()) {
                                z = false;
                                break;
                            }
                            char it4 = $this$any$iv.charAt(i2);
                            CharSequence $this$any$iv2 = $this$any$iv;
                            if (RareContentScorer.INSTANCE.isCjk(it4)) {
                                z = true;
                                break;
                            }
                            i2++;
                            i = i;
                            $this$any$iv = $this$any$iv2;
                        }
                        if (z) {
                            cjkTermCount2++;
                        }
                        int s = RareContentScorer.INSTANCE.score(term, rank);
                        if (s == 20) {
                            plainLatinTotal2++;
                            if (!StopWords.INSTANCE.contains(term)) {
                                String key = term.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
                                Pair prev = (Pair) plainLatin.get(key);
                                plainLatin.put(key, TuplesKt.to(Integer.valueOf((prev != null ? ((Number) prev.getFirst()).intValue() : 0) + 1), (prev == null || (str = (String) prev.getSecond()) == null) ? term : str));
                            }
                            cjkTermCount2 = cjkTermCount2;
                        } else {
                            int cjkTermCount3 = cjkTermCount2;
                            if (s >= 40) {
                                String key2 = term.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(key2, "toLowerCase(...)");
                                Triple prev2 = (Triple) rareTerms.get(key2);
                                rareTerms.put(key2, prev2 == null ? new Triple(Integer.valueOf(s), 1, term) : new Triple(Integer.valueOf(Math.max(((Number) prev2.getFirst()).intValue(), s)), Integer.valueOf(((Number) prev2.getSecond()).intValue() + 1), prev2.getThird()));
                            } else {
                                started = started;
                            }
                            if (s >= 60) {
                                strongest = Math.max(strongest, s);
                                cjkTermCount2 = cjkTermCount3;
                                started = started;
                            } else {
                                cjkTermCount2 = cjkTermCount3;
                                started = started;
                            }
                        }
                    }
                    destination$iv$iv.add(new ScoredSentence(sentence, strongest));
                    segment = segment;
                    rank = rank;
                    $this$map$iv = $this$map$iv2;
                }
                List sentences = (List) destination$iv$iv;
                scannedMessages.add(new ScannedMessage(m.getRole(), idx, sentences));
                cjkTermCount = cjkTermCount2;
                scanned = scanned2;
                it = it2;
                plainLatinTotal = plainLatinTotal2;
            }
        }
        long started2 = started;
        int promotedLatin = 0;
        if (cjkTermCount > plainLatinTotal) {
            for (Map.Entry entry : plainLatin.entrySet()) {
                String key3 = (String) entry.getKey();
                Pair entry2 = (Pair) entry.getValue();
                if (((Number) entry2.getFirst()).intValue() >= 3 && rareTerms.get(key3) == null) {
                    rareTerms.put(key3, new Triple(50, entry2.getFirst(), entry2.getSecond()));
                    promotedLatin++;
                }
            }
        }
        String digest = buildDigest(rareTerms);
        List<String> listBuildExcerpts = buildExcerpts(scannedMessages);
        int size = scannedMessages.size();
        int size2 = messages.size();
        int length = 0;
        for (String it5 : listBuildExcerpts) {
            length += it5.length();
        }
        Log.i(TAG, "[Context] messages=" + size + "/" + size2 + " excerptChars=" + length + "/4800 digestChars=" + (digest != null ? digest.length() : 0) + "/200 recurringLatin=" + promotedLatin + " durationMs=" + (System.currentTimeMillis() - started2));
        return new ConversationContext(digest, listBuildExcerpts, null, 4, null);
    }

    private final String buildDigest(Map<String, Triple<Integer, Integer, String>> rareTerms) {
        Collection<Triple<Integer, Integer, String>> collectionValues = rareTerms.values();
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.speech.correction.CorrectionContextBuilder$buildDigest$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Triple it = (Triple) t2;
                Comparable comparable = (Comparable) it.getFirst();
                Triple it2 = (Triple) t;
                return ComparisonsKt.compareValues(comparable, (Comparable) it2.getFirst());
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.speech.correction.CorrectionContextBuilder$buildDigest$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it = (Triple) t2;
                Comparable comparable = (Comparable) it.getSecond();
                Triple it2 = (Triple) t;
                return ComparisonsKt.compareValues(comparable, (Comparable) it2.getSecond());
            }
        };
        List<Triple> listSortedWith = CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.openminis.app.speech.correction.CorrectionContextBuilder$buildDigest$$inlined$thenByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it = (Triple) t2;
                Integer numValueOf = Integer.valueOf(((String) it.getThird()).length());
                Triple it2 = (Triple) t;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((String) it2.getThird()).length()));
            }
        });
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Triple triple : listSortedWith) {
            int length = ((String) triple.getThird()).length() + (!arrayList.isEmpty() ? 1 : 0);
            if (i + length <= 200) {
                arrayList.add(triple.getThird());
                i += length;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(arrayList, "、", null, null, 0, null, null, 62, null);
    }

    private final List<String> buildExcerpts(List<ScannedMessage> scannedMessages) {
        int budget = CorrectionContextBudget.MESSAGE_EXCERPTS;
        List rendered = new ArrayList();
        for (ScannedMessage m : scannedMessages) {
            if (budget <= 80) {
                break;
            }
            boolean isGrounding = m.getNewestIndex() < 2;
            int perMessageCap = Math.min(isGrounding ? 500 : 600, budget);
            List picked = new ArrayList();
            Ref.IntRef used = new Ref.IntRef();
            if (!isGrounding) {
                for (ScoredSentence s : m.getSentences()) {
                    if (s.getStrongScore() > 0 && !buildExcerpts$take(perMessageCap, used, picked, s.getText())) {
                        break;
                    }
                }
            } else {
                Iterator<ScoredSentence> it = m.getSentences().iterator();
                while (it.hasNext() && buildExcerpts$take(perMessageCap, used, picked, it.next().getText())) {
                }
            }
            if (!picked.isEmpty()) {
                String position = m.getNewestIndex() == 0 ? "最新" : "前第" + (m.getNewestIndex() + 1) + "条";
                String line = "【" + m.getRole().getLabel() + "·" + position + "】" + CollectionsKt.joinToString$default(picked, "", null, null, 0, null, null, 62, null);
                if (line.length() <= budget) {
                    rendered.add(TuplesKt.to(Integer.valueOf(m.getNewestIndex()), line));
                    budget -= line.length();
                }
            }
        }
        List $this$sortedByDescending$iv = rendered;
        Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.speech.correction.CorrectionContextBuilder$buildExcerpts$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it2 = (Pair) t2;
                Integer num = (Integer) it2.getFirst();
                Pair it3 = (Pair) t;
                return ComparisonsKt.compareValues(num, (Integer) it3.getFirst());
            }
        });
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it2 = (Pair) item$iv$iv;
            destination$iv$iv.add((String) it2.getSecond());
        }
        return (List) destination$iv$iv;
    }

    private static final boolean buildExcerpts$take(int perMessageCap, Ref.IntRef used, List<String> list, String sentence) {
        String s = sentence;
        if (s.length() > perMessageCap - used.element) {
            if (!list.isEmpty()) {
                return false;
            }
            s = StringsKt.take(s, Math.max(0, (perMessageCap - used.element) - 1)) + ToolTextTail.ELLIPSIS;
        }
        if (s.length() == 0) {
            return false;
        }
        list.add(s);
        used.element += s.length();
        return used.element < perMessageCap;
    }
}
