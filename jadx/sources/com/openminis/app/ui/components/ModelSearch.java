package com.openminis.app.ui.components;

import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.data.model.ModelEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelSearch.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002&'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001c\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\u0006\u0010\u0010\u001a\u00020\u000fJX\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H 0\u001f\"\u0004\b\u0000\u0010 2\u001e\u0010!\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00130\"0\u00132\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H \u0012\u0004\u0012\u00020\u000f0$2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010%\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/openminis/app/ui/components/ModelSearch;", "", "<init>", "()V", "EXACT", "", "PREFIX", "TOKEN_PREFIX", "SUBSTRING", "SUBSEQUENCE", "DEBOUNCE_MS", "", "MAX_RESULTS", "score", "text", "", SearchIntents.EXTRA_QUERY, "bestScore", "texts", "", "normalize", "raw", "lengthBonus", "target", "tokenHasPrefix", "", "isSubsequence", "rank", "Lcom/openminis/app/data/model/ModelEntry;", "entries", "search", "Lcom/openminis/app/ui/components/ModelSearch$Result;", "K", "sections", "Lkotlin/Pair;", "label", "Lkotlin/Function1;", "maxResults", "Section", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelSearch {
    public static final int $stable = 0;
    public static final long DEBOUNCE_MS = 120;
    public static final int EXACT = 1000;
    public static final ModelSearch INSTANCE = new ModelSearch();
    public static final int MAX_RESULTS = 150;
    public static final int PREFIX = 900;
    public static final int SUBSEQUENCE = 100;
    public static final int SUBSTRING = 700;
    public static final int TOKEN_PREFIX = 800;

    private ModelSearch() {
    }

    public final int score(String text, String query) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.length() == 0) {
            return 1000;
        }
        String target = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(target, "toLowerCase(...)");
        if (Intrinsics.areEqual(target, query)) {
            return 1000;
        }
        if (StringsKt.startsWith$default(target, query, false, 2, (Object) null)) {
            return lengthBonus(target) + 900;
        }
        if (tokenHasPrefix(target, query)) {
            return lengthBonus(target) + 800;
        }
        if (StringsKt.contains$default((CharSequence) target, (CharSequence) query, false, 2, (Object) null)) {
            return lengthBonus(target) + SUBSTRING;
        }
        return isSubsequence(query, target) ? 100 : 0;
    }

    public final int bestScore(List<String> texts, String query) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(query, "query");
        int best = 0;
        for (String t : texts) {
            int s = score(t, query);
            if (s > best) {
                best = s;
            }
            if (best >= 1000) {
                break;
            }
        }
        return best;
    }

    public final String normalize(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String lowerCase = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final int lengthBonus(String target) {
        return Math.max(0, 99 - Math.min(99, target.length()));
    }

    private final boolean tokenHasPrefix(String target, String query) {
        boolean atBoundary = true;
        int i = 0;
        int length = target.length();
        while (true) {
            boolean z = false;
            if (i >= length) {
                return false;
            }
            if (atBoundary && StringsKt.startsWith$default(target, query, i, false, 4, (Object) null)) {
                return true;
            }
            char ch = target.charAt(i);
            if (ch == '-' || ch == '/' || ch == '.' || ch == '_' || ch == ':' || ch == ' ') {
                z = true;
            }
            atBoundary = z;
            i++;
        }
    }

    private final boolean isSubsequence(String query, String target) {
        int idx = 0;
        int length = query.length();
        for (int i = 0; i < length; i++) {
            char ch = query.charAt(i);
            int found = StringsKt.indexOf$default((CharSequence) target, ch, idx, false, 4, (Object) null);
            if (found < 0) {
                return false;
            }
            idx = found + 1;
        }
        return true;
    }

    public final List<ModelEntry> rank(List<ModelEntry> entries, String query) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.length() == 0) {
            return entries;
        }
        Iterable scored = new ArrayList();
        for (ModelEntry e : entries) {
            int s = bestScore(CollectionsKt.listOf((Object[]) new String[]{e.getModel().getDisplayName(), e.getModel().getId()}), query);
            if (s > 0) {
                ((Collection) scored).add(TuplesKt.to(e, Integer.valueOf(s)));
            }
        }
        Iterable $this$sortedByDescending$iv = scored;
        Iterable $this$map$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.ui.components.ModelSearch$rank$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t2;
                Integer num = (Integer) it.getSecond();
                Pair it2 = (Pair) t;
                return ComparisonsKt.compareValues(num, (Integer) it2.getSecond());
            }
        });
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add((ModelEntry) it.getFirst());
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: ModelSearch.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/components/ModelSearch$Section;", "K", "", "key", "entries", "", "Lcom/openminis/app/data/model/ModelEntry;", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/openminis/app/ui/components/ModelSearch$Section;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Section<K> {
        public static final int $stable = 8;
        private final List<ModelEntry> entries;
        private final K key;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Section copy$default(Section section, Object obj, List list, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = section.key;
            }
            if ((i & 2) != 0) {
                list = section.entries;
            }
            return section.copy(obj, list);
        }

        public final K component1() {
            return this.key;
        }

        public final List<ModelEntry> component2() {
            return this.entries;
        }

        public final Section<K> copy(K key, List<ModelEntry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Section<>(key, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.areEqual(this.key, section.key) && Intrinsics.areEqual(this.entries, section.entries);
        }

        public int hashCode() {
            return ((this.key == null ? 0 : this.key.hashCode()) * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "Section(key=" + this.key + ", entries=" + this.entries + ")";
        }

        public Section(K k, List<ModelEntry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.key = k;
            this.entries = entries;
        }

        public final List<ModelEntry> getEntries() {
            return this.entries;
        }

        public final K getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: ModelSearch.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J/\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/components/ModelSearch$Result;", "K", "", "sections", "", "Lcom/openminis/app/ui/components/ModelSearch$Section;", "totalMatches", "", "<init>", "(Ljava/util/List;I)V", "getSections", "()Ljava/util/List;", "getTotalMatches", "()I", "shown", "getShown", "truncated", "", "getTruncated", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result<K> {
        public static final int $stable = 8;
        private final List<Section<K>> sections;
        private final int totalMatches;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = result.sections;
            }
            if ((i2 & 2) != 0) {
                i = result.totalMatches;
            }
            return result.copy(list, i);
        }

        public final List<Section<K>> component1() {
            return this.sections;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotalMatches() {
            return this.totalMatches;
        }

        public final Result<K> copy(List<Section<K>> sections, int totalMatches) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            return new Result<>(sections, totalMatches);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.sections, result.sections) && this.totalMatches == result.totalMatches;
        }

        public int hashCode() {
            return (this.sections.hashCode() * 31) + Integer.hashCode(this.totalMatches);
        }

        public String toString() {
            return "Result(sections=" + this.sections + ", totalMatches=" + this.totalMatches + ")";
        }

        public Result(List<Section<K>> sections, int totalMatches) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            this.sections = sections;
            this.totalMatches = totalMatches;
        }

        public final List<Section<K>> getSections() {
            return this.sections;
        }

        public final int getTotalMatches() {
            return this.totalMatches;
        }

        public final int getShown() {
            Iterator<T> it = this.sections.iterator();
            int size = 0;
            while (it.hasNext()) {
                Section it2 = (Section) it.next();
                size += it2.getEntries().size();
            }
            return size;
        }

        public final boolean getTruncated() {
            return this.totalMatches > getShown();
        }
    }

    public static /* synthetic */ Result search$default(ModelSearch modelSearch, List list, Function1 function1, String str, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 150;
        }
        return modelSearch.search(list, function1, str, i);
    }

    public final <K> Result<K> search(List<? extends Pair<? extends K, ? extends List<ModelEntry>>> sections, Function1<? super K, String> label, String query, int maxResults) {
        Function1<? super K, String> label2 = label;
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(label2, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.length() == 0) {
            List<? extends Pair<? extends K, ? extends List<ModelEntry>>> $this$filter$iv = sections;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Pair it = (Pair) element$iv$iv;
                if (!((Collection) it.getSecond()).isEmpty()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Pair it2 = (Pair) item$iv$iv;
                destination$iv$iv2.add(new Section(it2.getFirst(), (List) it2.getSecond()));
            }
            List<Section> all = (List) destination$iv$iv2;
            int size = 0;
            for (Section it3 : all) {
                size += it3.getEntries().size();
            }
            return new Result<>(all, size);
        }
        List<? extends Pair<? extends K, ? extends List<ModelEntry>>> $this$mapNotNull$iv = sections;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Pair pair = (Pair) element$iv$iv$iv;
            Object key = pair.component1();
            List<ModelEntry> list = (List) pair.component2();
            List<ModelEntry> listRank = INSTANCE.score(label2.invoke(key), query) > 0 ? list : INSTANCE.rank(list, query);
            Section section = listRank.isEmpty() ? null : new Section(key, listRank);
            if (section != null) {
                destination$iv$iv3.add(section);
            }
            label2 = label;
        }
        List<Section> matched = (List) destination$iv$iv3;
        int size2 = 0;
        for (Section it4 : matched) {
            size2 += it4.getEntries().size();
        }
        int total = size2;
        int remaining = maxResults;
        ArrayList capped = new ArrayList();
        for (Section s : matched) {
            if (remaining <= 0) {
                break;
            }
            if (s.getEntries().size() <= remaining) {
                capped.add(s);
                remaining -= s.getEntries().size();
            } else {
                capped.add(new Section(s.getKey(), CollectionsKt.take(s.getEntries(), remaining)));
                remaining = 0;
            }
        }
        return new Result<>(capped, total);
    }
}
