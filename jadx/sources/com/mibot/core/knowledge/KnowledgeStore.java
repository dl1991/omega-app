package com.mibot.core.knowledge;

import com.mibot.core.prompt.Feedback;
import com.mibot.core.remote.RunRecordExport;
import java.io.File;
import java.io.FileFilter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KnowledgeStore.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0007J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0007J:\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001a0\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00020\u0007J-\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002¢\u0006\u0002\u0010 J(\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002J\f\u0010%\u001a\u00020\"*\u00020&H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/mibot/core/knowledge/KnowledgeStore;", "", "bundled", "", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "notes", "", "", "learnedNotes", "Lcom/mibot/core/knowledge/LearnedNote;", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "entries", "builtIn", "name", "pick", "c", "byPackage", "pkg", "byDomain", "host", "matchTask", "text", "limit", "", "installed", "Lkotlin/Pair;", "packageFor", "nameOrAlias", "score", "e", "followers", "(Lcom/mibot/core/knowledge/KnowledgeEntry;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "containsTerm", "", "term", "others", "isAsciiAlnum", "", "Companion", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class KnowledgeStore {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NOTES_HEADER = "## The user's own notes (written by the user; when they differ from the text above or the current screen, the current screen takes precedence)";
    private final List<KnowledgeEntry> bundled;
    private final List<KnowledgeEntry> entries;

    public KnowledgeStore(List<KnowledgeEntry> list, Map<String, String> map, Map<String, LearnedNote> map2) {
        boolean z;
        String str;
        KnowledgeEntry knowledgeEntryCopy;
        Map<String, String> map3 = map;
        Map<String, LearnedNote> map4 = map2;
        Intrinsics.checkNotNullParameter(list, "bundled");
        Intrinsics.checkNotNullParameter(map3, "notes");
        Intrinsics.checkNotNullParameter(map4, "learnedNotes");
        this.bundled = list;
        Iterable $this$map$iv = this.bundled;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            KnowledgeEntry e = (KnowledgeEntry) item$iv$iv;
            String personal = map3.get(e.getName());
            LearnedNote learned = map4.get(e.getName());
            if (personal == null && learned == null) {
                knowledgeEntryCopy = e;
            } else {
                String[] strArr = new String[3];
                strArr[0] = e.getBody();
                strArr[1] = personal != null ? "## The user's own notes (written by the user; when they differ from the text above or the current screen, the current screen takes precedence)\n" + personal : null;
                if (learned != null) {
                    z = false;
                    str = Feedback.INSTANCE.format(learned.getTrial() ? "knowledge.learned_trial" : "knowledge.learned", new Pair[]{TuplesKt.to("notes", learned.getText())});
                } else {
                    z = false;
                    str = null;
                }
                strArr[2] = str;
                knowledgeEntryCopy = e.copy((7935 & 1) != 0 ? e.name : null, (7935 & 2) != 0 ? e.display : null, (7935 & 4) != 0 ? e.surface : null, (7935 & 8) != 0 ? e.packages : null, (7935 & 16) != 0 ? e.domains : null, (7935 & 32) != 0 ? e.aliases : null, (7935 & 64) != 0 ? e.open : null, (7935 & 128) != 0 ? e.description : null, (7935 & 256) != 0 ? e.body : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (7935 & 512) != 0 ? e.packageAliases : null, (7935 & 1024) != 0 ? e.links : null, (7935 & 2048) != 0 ? e.related : null, (7935 & 4096) != 0 ? e.commands : null, (7935 & 8192) != 0 ? e.trial : (learned == null || !learned.getTrial()) ? z : true);
            }
            destination$iv$iv.add(knowledgeEntryCopy);
            map3 = map;
            map4 = map2;
        }
        this.entries = (List) destination$iv$iv;
    }

    public /* synthetic */ KnowledgeStore(List list, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final String builtIn(String name) {
        Object element$iv;
        KnowledgeEntry it;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable $this$firstOrNull$iv = this.bundled;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (KnowledgeEntry) element$iv;
        } while (!(Intrinsics.areEqual(it.getName(), name) && it.getBody() != null));
        KnowledgeEntry knowledgeEntry = (KnowledgeEntry) element$iv;
        if (knowledgeEntry != null) {
            return knowledgeEntry.getBody();
        }
        return null;
    }

    private final KnowledgeEntry pick(List<KnowledgeEntry> c) {
        Object element$iv;
        KnowledgeEntry it;
        List<KnowledgeEntry> $this$firstOrNull$iv = c;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (KnowledgeEntry) element$iv;
        } while (!(it.getBody() != null));
        KnowledgeEntry knowledgeEntry = (KnowledgeEntry) element$iv;
        return knowledgeEntry == null ? (KnowledgeEntry) CollectionsKt.firstOrNull(c) : knowledgeEntry;
    }

    public final KnowledgeEntry byPackage(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Iterable $this$filter$iv = this.entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            KnowledgeEntry it = (KnowledgeEntry) element$iv$iv;
            if (it.getPackages().contains(pkg)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return pick((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List byDomain$lambda$6(KnowledgeEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDomains();
    }

    public final KnowledgeEntry byDomain(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return pick(SiteMatch.INSTANCE.best(host, this.entries, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeStore$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return KnowledgeStore.byDomain$lambda$6((KnowledgeEntry) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List matchTask$default(KnowledgeStore knowledgeStore, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return knowledgeStore.matchTask(str, i, list);
    }

    public final List<KnowledgeEntry> matchTask(String text, int limit, List<Pair<String, String>> installed) {
        Pair pair;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(installed, "installed");
        String t = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(t, "toLowerCase(...)");
        List<Pair<String, String>> $this$map$iv = installed;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add((String) it.getFirst());
        }
        final Set packages = CollectionsKt.toSet((List) destination$iv$iv);
        List list = KnowledgeStoreKt.APP_KINDS;
        List<Pair<String, String>> $this$map$iv2 = installed;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair it2 = (Pair) item$iv$iv2;
            String lowerCase = StringsKt.trim((String) it2.getSecond()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv2.add(lowerCase);
        }
        Iterable $this$filter$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (it3.length() >= 2) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        List<String> listDistinct = CollectionsKt.distinct(CollectionsKt.plus(list, (List) destination$iv$iv3));
        Iterable $this$mapNotNull$iv = this.entries;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            KnowledgeEntry e = (KnowledgeEntry) element$iv$iv$iv;
            Integer numScore = score(e, t, listDistinct);
            if (numScore != null) {
                int it4 = numScore.intValue();
                pair = TuplesKt.to(e, Integer.valueOf(it4));
            } else {
                pair = null;
            }
            if (pair != null) {
                destination$iv$iv4.add(pair);
            }
        }
        Iterable $this$map$iv3 = CollectionsKt.sortedWith((List) destination$iv$iv4, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.mibot.core.knowledge.KnowledgeStore$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return KnowledgeStore.matchTask$lambda$12(packages, (Pair) obj);
            }
        }, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeStore$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return KnowledgeStore.matchTask$lambda$13((Pair) obj);
            }
        }, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeStore$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return KnowledgeStore.matchTask$lambda$14((Pair) obj);
            }
        }}));
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            Pair it5 = (Pair) item$iv$iv3;
            destination$iv$iv5.add((KnowledgeEntry) it5.getFirst());
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv5;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            KnowledgeEntry it6 = (KnowledgeEntry) e$iv;
            if (set$iv.add(it6.getService())) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        return CollectionsKt.take($this$distinctBy$iv2, limit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable matchTask$lambda$12(Set $packages, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Iterable $this$none$iv = ((KnowledgeEntry) it.getFirst()).getPackages();
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                String p0 = (String) element$iv;
                if ($packages.contains(p0)) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable matchTask$lambda$13(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((KnowledgeEntry) it.getFirst()).getBody() == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable matchTask$lambda$14(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(-((Number) it.getSecond()).intValue());
    }

    public final String packageFor(String nameOrAlias) {
        Object element$iv;
        Object obj;
        String str;
        KnowledgeEntry it;
        boolean z;
        Intrinsics.checkNotNullParameter(nameOrAlias, "nameOrAlias");
        String q = StringsKt.trim(nameOrAlias).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        char c = 1;
        char c2 = 0;
        if (q.length() == 0) {
            return null;
        }
        Iterable $this$filter$iv = this.entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            KnowledgeEntry it2 = (KnowledgeEntry) element$iv$iv;
            if (!it2.getPackages().isEmpty()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            KnowledgeEntry e = (KnowledgeEntry) element$iv$iv2;
            String[] strArr = new String[2];
            strArr[c2] = e.getName();
            strArr[c] = e.getDisplay();
            Iterable $this$any$iv = CollectionsKt.plus(CollectionsKt.listOf(strArr), e.getAliases());
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    String it4 = (String) element$iv2;
                    String lowerCase = it4.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase, q)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv2);
            }
            c = 1;
            c2 = 0;
        }
        List c3 = (List) destination$iv$iv2;
        List $this$firstOrNull$iv = c3;
        Iterator it5 = $this$firstOrNull$iv.iterator();
        do {
            if (!it5.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it5.next();
            it = (KnowledgeEntry) element$iv;
        } while (!(it.getBody() != null));
        KnowledgeEntry knowledgeEntry = (KnowledgeEntry) element$iv;
        if (knowledgeEntry == null) {
            knowledgeEntry = (KnowledgeEntry) CollectionsKt.firstOrNull(c3);
        }
        if (knowledgeEntry == null) {
            return null;
        }
        KnowledgeEntry e2 = knowledgeEntry;
        Iterable $this$firstOrNull$iv2 = e2.getPackageAliases().entrySet();
        Iterator it6 = $this$firstOrNull$iv2.iterator();
        while (true) {
            if (!it6.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv3 = it6.next();
            Map.Entry it7 = (Map.Entry) element$iv3;
            String lowerCase2 = ((String) it7.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase2, q)) {
                obj = element$iv3;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (str = (String) entry.getValue()) == null) {
            str = (String) CollectionsKt.first(e2.getPackages());
        }
        return str;
    }

    private final Integer score(KnowledgeEntry e, String text, List<String> followers) {
        Iterator it;
        List terms;
        boolean z;
        boolean hit;
        int best;
        Iterable $this$filter$iv;
        int best2;
        int best3 = -1;
        Iterable $this$map$iv = CollectionsKt.plus(CollectionsKt.listOf(new String[]{e.getDisplay(), e.getName()}), e.getAliases());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            String lowerCase = StringsKt.trim(it2).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        List terms2 = (List) destination$iv$iv;
        List<String> $this$filter$iv2 = followers;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            String f = (String) element$iv$iv;
            List $this$none$iv = terms2;
            if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                best = best3;
                $this$filter$iv = $this$filter$iv2;
                best2 = 1;
            } else {
                Iterator it3 = $this$none$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        best = best3;
                        $this$filter$iv = $this$filter$iv2;
                        best2 = 1;
                        break;
                    }
                    Object element$iv = it3.next();
                    String it4 = (String) element$iv;
                    best = best3;
                    Iterable $this$none$iv2 = $this$none$iv;
                    $this$filter$iv = $this$filter$iv2;
                    if (StringsKt.endsWith$default(it4, f, false, 2, (Object) null)) {
                        best2 = 0;
                        break;
                    }
                    best3 = best;
                    $this$none$iv = $this$none$iv2;
                    $this$filter$iv2 = $this$filter$iv;
                }
            }
            if (best2 != 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
            best3 = best;
            $this$filter$iv2 = $this$filter$iv;
        }
        int best4 = best3;
        List others = (List) destination$iv$iv2;
        Iterator it5 = terms2.iterator();
        int best5 = best4;
        while (it5.hasNext()) {
            String x = (String) it5.next();
            if (x.length() < 2 || KnowledgeStoreKt.GENERIC.contains(x)) {
                it = it5;
                terms = terms2;
                it5 = it;
                terms2 = terms;
            } else {
                String $this$all$iv = x;
                int i = 0;
                while (true) {
                    if (i >= $this$all$iv.length()) {
                        z = true;
                        break;
                    }
                    char element$iv2 = $this$all$iv.charAt(i);
                    if (!Character.isDigit(element$iv2)) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z || x.length() >= 3) {
                    if (KnowledgeStoreKt.GENERIC_ZH.contains(x)) {
                        Iterable $this$any$iv = KnowledgeStoreKt.NAMING_PREFIXES;
                        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                            it = it5;
                            terms = terms2;
                            hit = false;
                        } else {
                            Iterator it6 = $this$any$iv.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    it = it5;
                                    terms = terms2;
                                    hit = false;
                                    break;
                                }
                                Object element$iv3 = it6.next();
                                String it7 = (String) element$iv3;
                                it = it5;
                                terms = terms2;
                                if (StringsKt.contains$default(text, it7 + x, false, 2, (Object) null)) {
                                    hit = true;
                                    break;
                                }
                                it5 = it;
                                terms2 = terms;
                            }
                        }
                    } else {
                        it = it5;
                        terms = terms2;
                        hit = containsTerm(text, x, others);
                    }
                    if (hit) {
                        best5 = Math.max(best5, x.length());
                        it5 = it;
                        terms2 = terms;
                    }
                } else {
                    it = it5;
                    terms = terms2;
                }
                it5 = it;
                terms2 = terms;
            }
        }
        for (String d : e.getDomains()) {
            String x2 = StringsKt.trim(d).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(x2, "toLowerCase(...)");
            if (x2.length() >= 3 && StringsKt.contains$default(text, x2, false, 2, (Object) null)) {
                best5 = Math.max(best5, x2.length());
            }
        }
        Integer numValueOf = Integer.valueOf(best5);
        int it8 = numValueOf.intValue();
        int it9 = it8 >= 0 ? 1 : 0;
        if (it9 != 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean containsTerm$default(KnowledgeStore knowledgeStore, String str, String str2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return knowledgeStore.containsTerm(str, str2, list);
    }

    private final boolean containsTerm(String text, String term, List<String> others) {
        int from = 0;
        while (true) {
            int i = StringsKt.indexOf$default(text, term, from, false, 4, (Object) null);
            boolean z = false;
            if (i < 0) {
                return false;
            }
            Character before = StringsKt.getOrNull(text, i - 1);
            Character after = StringsKt.getOrNull(text, term.length() + i);
            boolean leftOk = (isAsciiAlnum(StringsKt.first(term)) && before != null && isAsciiAlnum(before.charValue())) ? false : true;
            boolean rightOk = (isAsciiAlnum(StringsKt.last(term)) && after != null && isAsciiAlnum(after.charValue())) ? false : true;
            List<String> $this$any$iv = others;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    String it = (String) element$iv;
                    if (StringsKt.startsWith$default(text, it, i + term.length(), false, 4, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            }
            boolean namesOther = z;
            if (leftOk && rightOk && !namesOther) {
                return true;
            }
            from = i + 1;
        }
    }

    private final boolean isAsciiAlnum(char $this$isAsciiAlnum) {
        if ('a' <= $this$isAsciiAlnum && $this$isAsciiAlnum < '{') {
            return true;
        }
        return '0' <= $this$isAsciiAlnum && $this$isAsciiAlnum < ':';
    }

    /* JADX INFO: compiled from: KnowledgeStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nJ\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/knowledge/KnowledgeStore$Companion;", "", "<init>", "()V", "NOTES_HEADER", "", "loadBundled", "", "Lcom/mibot/core/knowledge/KnowledgeEntry;", "loader", "Ljava/lang/ClassLoader;", "loadNotes", "", "dir", "Ljava/io/File;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ List loadBundled$default(Companion companion, ClassLoader classLoader, int i, Object obj) {
            if ((i & 1) != 0) {
                classLoader = KnowledgeStore.class.getClassLoader();
            }
            return companion.loadBundled(classLoader);
        }

        public final List<KnowledgeEntry> loadBundled(ClassLoader loader) {
            String string;
            Intrinsics.checkNotNullParameter(loader, "loader");
            GuideCatalog catalog = GuideCatalog.INSTANCE.loadBundled(loader);
            Iterable $this$associateBy$iv = catalog.getItems();
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                GuideInfo it = (GuideInfo) element$iv$iv;
                destination$iv$iv.put(TuplesKt.to(it.getKind(), it.getName()), element$iv$iv);
            }
            Map infos = destination$iv$iv;
            Iterable $this$filter$iv = catalog.getRows$core();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                IndexEntry it2 = (IndexEntry) element$iv$iv2;
                if (Intrinsics.areEqual(it2.getKind(), KnowledgeIndex.APP) || Intrinsics.areEqual(it2.getKind(), KnowledgeIndex.SITE)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv2;
            int $i$f$map = 0;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                IndexEntry e = (IndexEntry) item$iv$iv;
                boolean app = Intrinsics.areEqual(e.getKind(), KnowledgeIndex.APP);
                String name = e.getName();
                String display = e.getDisplay();
                Surface surface = app ? Surface.Android : Surface.Web;
                List<String> packages = e.getPackages();
                List<String> domains = e.getDomains();
                List<String> aliases = e.getAliases();
                String open = e.getOpen();
                String description = e.getDescription();
                String strFullText = catalog.fullText((GuideInfo) MapsKt.getValue(infos, TuplesKt.to(e.getKind(), e.getName())));
                String str = null;
                if (strFullText != null && (string = StringsKt.trim(strFullText).toString()) != null) {
                    String str2 = string;
                    if (!(str2.length() == 0)) {
                        str = str2;
                    }
                    str = str;
                }
                String str3 = str;
                Map<String, String> packageAliases = e.getPackageAliases();
                Iterable $this$map$iv2 = e.getLinks();
                GuideCatalog catalog2 = catalog;
                Map infos2 = infos;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv2;
                int $i$f$mapTo = 0;
                for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                    String raw = (String) item$iv$iv2;
                    Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                    int $i$f$mapTo2 = $i$f$mapTo;
                    Iterable $this$map$iv3 = StringsKt.split$default(raw, new char[]{'|'}, false, 0, 6, (Object) null);
                    Iterable $this$map$iv4 = $this$map$iv;
                    Iterable $this$map$iv5 = $this$map$iv2;
                    Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    for (Object item$iv$iv3 : $this$map$iv3) {
                        String p0 = (String) item$iv$iv3;
                        destination$iv$iv5.add(StringsKt.trim(p0).toString());
                    }
                    List it3 = (List) destination$iv$iv5;
                    destination$iv$iv4.add(new Link((String) it3.get(0), (String) it3.get(1), (String) CollectionsKt.getOrNull(it3, 2)));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                    $i$f$mapTo = $i$f$mapTo2;
                    $this$map$iv2 = $this$map$iv5;
                    $this$map$iv = $this$map$iv4;
                    $i$f$map = $i$f$map;
                }
                Iterable $this$map$iv6 = $this$map$iv;
                int $i$f$map2 = $i$f$map;
                destination$iv$iv3.add(new KnowledgeEntry(name, display, surface, packages, domains, aliases, open, description, str3, packageAliases, (List) destination$iv$iv4, app ? e.getSites() : e.getApps(), e.getCommands(), false, 8192, null));
                catalog = catalog2;
                infos = infos2;
                $this$map$iv = $this$map$iv6;
                $i$f$map = $i$f$map2;
            }
            return (List) destination$iv$iv3;
        }

        public final Map<String, String> loadNotes(File dir) {
            String text$default;
            String it;
            File file = dir;
            Intrinsics.checkNotNullParameter(file, "dir");
            int i = 0;
            Iterable $this$flatMap$iv = CollectionsKt.listOf(new String[]{"apps", "sites"});
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$flatMap$iv) {
                String sub = (String) element$iv$iv;
                Object[] $this$orEmpty$iv = new File(file, sub).listFiles(new FileFilter() { // from class: com.mibot.core.knowledge.KnowledgeStore$Companion$$ExternalSyntheticLambda0
                    @Override // java.io.FileFilter
                    public final boolean accept(File file2) {
                        return file2.isDirectory();
                    }
                });
                if ($this$orEmpty$iv == null) {
                    $this$orEmpty$iv = new File[i];
                }
                Iterable $this$mapNotNull$iv = ArraysKt.sortedWith($this$orEmpty$iv, new Comparator() { // from class: com.mibot.core.knowledge.KnowledgeStore$Companion$loadNotes$lambda$12$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        File it2 = (File) t;
                        File it3 = (File) t2;
                        return ComparisonsKt.compareValues(it2.getName(), it3.getName());
                    }
                });
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    File d = (File) element$iv$iv$iv;
                    File it2 = new File(d, "NOTES.md");
                    Iterable $this$flatMap$iv2 = $this$flatMap$iv;
                    Pair pair = null;
                    if (!it2.isFile()) {
                        it2 = null;
                    }
                    if (it2 != null && (text$default = FilesKt.readText$default(it2, (Charset) null, 1, (Object) null)) != null && (it = StringsKt.trim(text$default).toString()) != null) {
                        if (!(it.length() > 0)) {
                            it = null;
                        }
                        if (it != null) {
                            pair = TuplesKt.to(d.getName(), it);
                        }
                    }
                    if (pair != null) {
                        destination$iv$iv2.add(pair);
                    }
                    $this$flatMap$iv = $this$flatMap$iv2;
                }
                Iterable list$iv$iv = (List) destination$iv$iv2;
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                file = dir;
                i = 0;
            }
            return MapsKt.toMap((List) destination$iv$iv);
        }
    }
}
