package com.openminis.app.ui.chat;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.FolderMemberTitle;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: FolderOfferFormat.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJH\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0014J*\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/FolderOfferFormat;", "", "<init>", "()V", "TITLES_PER_FOLDER", "", "FETCH_PER_FOLDER", "TITLE_LIMIT", "MAX_TITLED_FOLDERS", "EXAMPLES_NOTE", "", "clean", ChatSearchUnits.TITLE, "sample", "", "titles", "lines", "Lkotlin/Pair;", "ids", "recent", "", "Lcom/openminis/app/ui/chat/FolderOfferFormat$Recent;", "group", "rows", "Lcom/openminis/app/data/db/FolderMemberTitle;", "perFolder", "Recent", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderOfferFormat {
    public static final int $stable = 0;
    public static final String EXAMPLES_NOTE = "The quoted titles after \"e.g.\" are recent chats already in that group; they only show the group's topic and are not titles for this conversation. ";
    public static final int FETCH_PER_FOLDER = 8;
    public static final FolderOfferFormat INSTANCE = new FolderOfferFormat();
    public static final int MAX_TITLED_FOLDERS = 20;
    public static final int TITLES_PER_FOLDER = 3;
    public static final int TITLE_LIMIT = 40;

    private FolderOfferFormat() {
    }

    /* JADX INFO: compiled from: FolderOfferFormat.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/FolderOfferFormat$Recent;", "", MainScreenWatch.KEY_ACTIVITY, "", "titles", "", "", "<init>", "(JLjava/util/List;)V", "getActivity", "()J", "getTitles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Recent {
        public static final int $stable = 8;
        private final long activity;
        private final List<String> titles;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Recent copy$default(Recent recent, long j, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                j = recent.activity;
            }
            if ((i & 2) != 0) {
                list = recent.titles;
            }
            return recent.copy(j, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getActivity() {
            return this.activity;
        }

        public final List<String> component2() {
            return this.titles;
        }

        public final Recent copy(long activity, List<String> titles) {
            Intrinsics.checkNotNullParameter(titles, "titles");
            return new Recent(activity, titles);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recent)) {
                return false;
            }
            Recent recent = (Recent) other;
            return this.activity == recent.activity && Intrinsics.areEqual(this.titles, recent.titles);
        }

        public int hashCode() {
            return (Long.hashCode(this.activity) * 31) + this.titles.hashCode();
        }

        public String toString() {
            return "Recent(activity=" + this.activity + ", titles=" + this.titles + ")";
        }

        public Recent(long activity, List<String> titles) {
            Intrinsics.checkNotNullParameter(titles, "titles");
            this.activity = activity;
            this.titles = titles;
        }

        public final long getActivity() {
            return this.activity;
        }

        public final List<String> getTitles() {
            return this.titles;
        }
    }

    public final String clean(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        String flat = StringsKt.trim((CharSequence) new Regex("[\\s\\u2028\\u2029\\u00A0]+").replace(new Regex("\\p{Cf}").replace(new Regex("[{}\\\\]").replace(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(new Regex("[\"\\u201C\\u201D]").replace(title, "'"), AbstractJsonLexerKt.BEGIN_LIST, '(', false, 4, (Object) null), AbstractJsonLexerKt.END_LIST, ')', false, 4, (Object) null), ';', AbstractJsonLexerKt.COMMA, false, 4, (Object) null), StringUtils.SPACE), ""), StringUtils.SPACE)).toString();
        if (flat.codePointCount(0, flat.length()) <= 40) {
            return flat;
        }
        String strSubstring = flat.substring(0, flat.offsetByCodePoints(0, 39));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + ToolTextTail.ELLIPSIS;
    }

    public final List<String> sample(List<String> titles) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        List out = new ArrayList();
        Set seen = new LinkedHashSet();
        for (String t : titles) {
            String c = clean(t);
            if (!(c.length() == 0) && seen.add(c)) {
                out.add(c);
                if (out.size() == 3) {
                    break;
                }
            }
        }
        return out;
    }

    public final Pair<List<String>, Integer> lines(List<String> ids, List<String> lines, Map<String, Recent> recent) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Iterable $this$mapNotNull$iv = CollectionsKt.withIndex(ids);
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            IndexedValue indexedValue = (IndexedValue) element$iv$iv$iv;
            int i = indexedValue.getIndex();
            String id = (String) indexedValue.component2();
            Recent it = recent.get(id);
            Triple triple = it != null ? new Triple(Integer.valueOf(i), id, Long.valueOf(it.getActivity())) : null;
            if (triple != null) {
                destination$iv$iv.add(triple);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.ui.chat.FolderOfferFormat$lines$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Triple it2 = (Triple) t2;
                Comparable comparable = (Comparable) it2.getThird();
                Triple it3 = (Triple) t;
                return ComparisonsKt.compareValues(comparable, (Comparable) it3.getThird());
            }
        };
        Iterable $this$map$iv = CollectionsKt.take(CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.openminis.app.ui.chat.FolderOfferFormat$lines$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it2 = (Triple) t;
                Comparable comparable = (Comparable) it2.getFirst();
                Triple it3 = (Triple) t2;
                return ComparisonsKt.compareValues(comparable, (Comparable) it3.getFirst());
            }
        }), 20);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add((String) ((Triple) item$iv$iv).getSecond());
        }
        Set titled = CollectionsKt.toSet((List) destination$iv$iv2);
        int withTitles = 0;
        Iterable $this$map$iv2 = CollectionsKt.zip(ids, lines);
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair pair = (Pair) item$iv$iv2;
            String id2 = (String) pair.component1();
            String line = (String) pair.component2();
            Recent r = recent.get(id2);
            if (r != null) {
                if (!titled.contains(id2)) {
                    r = null;
                }
                if (r != null) {
                    List<String> listSample = INSTANCE.sample(r.getTitles());
                    if (!listSample.isEmpty()) {
                        withTitles++;
                        line = line + " (e.g. " + CollectionsKt.joinToString$default(listSample, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.FolderOfferFormat$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FolderOfferFormat.lines$lambda$7$lambda$6((String) obj);
                            }
                        }, 30, null) + ")";
                    }
                }
            }
            destination$iv$iv3.add(line);
        }
        List out = (List) destination$iv$iv3;
        return TuplesKt.to(out, Integer.valueOf(withTitles));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence lines$lambda$7$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\"" + it + "\"";
    }

    public static /* synthetic */ Map group$default(FolderOfferFormat folderOfferFormat, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        return folderOfferFormat.group(list, i);
    }

    public final Map<String, Recent> group(List<FolderMemberTitle> rows, int perFolder) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        LinkedHashMap out = new LinkedHashMap();
        for (FolderMemberTitle row : rows) {
            Recent r = (Recent) out.get(row.getFolderId());
            if (r == null) {
                out.put(row.getFolderId(), new Recent(row.getUpdatedAt(), CollectionsKt.listOf(row.getTitle())));
            } else if (r.getTitles().size() < perFolder) {
                out.put(row.getFolderId(), Recent.copy$default(r, 0L, CollectionsKt.plus((Collection<? extends String>) r.getTitles(), row.getTitle()), 1, null));
            }
        }
        return out;
    }
}
