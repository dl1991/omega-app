package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.skills.PersonalSkill;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.skills.SkillStatus;
import com.mibot.core.teach.TeachSkill;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: GuideCatalog.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 =2\u00020\u0001:\u0002<=BA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bJF\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\u0006\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001fJ\u001e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0002J6\u0010#\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u000b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001fJ\u0018\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u000bH\u0002J\u0010\u0010*\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\u0011J\u001a\u0010+\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u000bH\u0002J\u000e\u0010,\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0011J\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020/0.J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fJ\u0006\u00101\u001a\u00020\u0015J\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00052\u0006\u00104\u001a\u00020\u000bJ\u0010\u00105\u001a\u0004\u0018\u00010\u000b2\u0006\u00104\u001a\u00020\u000bJ\u0010\u00106\u001a\u0004\u0018\u00010\u000b2\u0006\u00107\u001a\u00020\u000bJ\u0012\u00108\u001a\u0004\u0018\u00010/2\u0006\u00109\u001a\u00020\u000bH\u0002J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006>"}, d2 = {"Lcom/mibot/core/knowledge/GuideCatalog;", "", "loader", "Ljava/lang/ClassLoader;", "rows", "", "Lcom/mibot/core/knowledge/IndexEntry;", GuideCatalogKt.PERSONAL_KIND, "Lcom/mibot/core/skills/PersonalSkills;", "rewrite", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/ClassLoader;Ljava/util/List;Lcom/mibot/core/skills/PersonalSkills;Lkotlin/jvm/functions/Function1;)V", "getRows$core", "()Ljava/util/List;", "bundledItems", "Lcom/mibot/core/knowledge/GuideInfo;", "items", "getItems", "hasRoute", "", HintConstants.AUTOFILL_HINT_NAME, "route", "find", SearchIntents.EXTRA_QUERY, "kind", "limit", "", "minScore", "among", "", "score", "s", "tokens", "view", "Lcom/mibot/core/knowledge/GuideView;", "file", AppsAfterTask.KEY_NOTE, "viewPersonal", "info", "path", "fullText", "read", "scriptSource", "scriptFiles", "", "", "runnableScripts", "hasSiteCommands", "siteCommands", "Lcom/mibot/core/knowledge/SiteCommand;", "host", "sitePace", "appPace", "packageName", "resource", "rel", "personalEntries", "Lcom/mibot/core/knowledge/GuideCatalog$PersonalEntry;", "PersonalEntry", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuideCatalog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<GuideInfo> bundledItems;
    private final ClassLoader loader;
    private final PersonalSkills personal;
    private final Function1<String, String> rewrite;
    private final List<IndexEntry> rows;

    public /* synthetic */ GuideCatalog(ClassLoader classLoader, List list, PersonalSkills personalSkills, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, list, personalSkills, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private GuideCatalog(ClassLoader loader, List<IndexEntry> list, PersonalSkills personal, Function1<? super String, String> function1) {
        this.loader = loader;
        this.rows = list;
        this.personal = personal;
        this.rewrite = function1;
        Iterable $this$map$iv = this.rows;
        Companion companion = INSTANCE;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            IndexEntry p0 = (IndexEntry) item$iv$iv;
            destination$iv$iv.add(companion.info(p0));
        }
        this.bundledItems = (List) destination$iv$iv;
    }

    /* synthetic */ GuideCatalog(ClassLoader classLoader, List list, PersonalSkills personalSkills, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, list, (i & 4) != 0 ? null : personalSkills, (i & 8) != 0 ? new Function1() { // from class: com.mibot.core.knowledge.GuideCatalog$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GuideCatalog._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    public final List<IndexEntry> getRows$core() {
        return this.rows;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public final List<GuideInfo> getItems() {
        Iterable $this$map$iv = personalEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PersonalEntry it = (PersonalEntry) item$iv$iv;
            destination$iv$iv.add(it.getInfo());
        }
        Iterable mine = (List) destination$iv$iv;
        Iterable $this$map$iv2 = mine;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            GuideInfo it2 = (GuideInfo) item$iv$iv2;
            destination$iv$iv2.add(it2.getName());
        }
        Set names = CollectionsKt.toSet((List) destination$iv$iv2);
        ArrayList arrayList = (Collection) mine;
        Iterable $this$filter$iv = this.bundledItems;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            GuideInfo it3 = (GuideInfo) element$iv$iv;
            if (!names.contains(it3.getName())) {
                destination$iv$iv3.add(element$iv$iv);
            }
        }
        return CollectionsKt.plus((Collection) arrayList, destination$iv$iv3);
    }

    public final boolean hasRoute(String name, String route) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(route, "route");
        if (!Intrinsics.areEqual(route, SystemPickers.SYSTEM_PACKAGE)) {
            if (!Intrinsics.areEqual(route, "browser")) {
                return false;
            }
            Iterable $this$any$iv = this.bundledItems;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                GuideInfo it = (GuideInfo) element$iv;
                if (Intrinsics.areEqual(it.getName(), name) && (Intrinsics.areEqual(it.getKind(), KnowledgeIndex.SITE) || (Intrinsics.areEqual(it.getKind(), KnowledgeIndex.APP) && !it.getSites().isEmpty()))) {
                    return true;
                }
            }
            return false;
        }
        Iterable $this$any$iv2 = this.bundledItems;
        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
            return false;
        }
        for (Object element$iv2 : $this$any$iv2) {
            GuideInfo it2 = (GuideInfo) element$iv2;
            if (Intrinsics.areEqual(it2.getKind(), KnowledgeIndex.APP) && Intrinsics.areEqual(it2.getName(), name)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List find$default(GuideCatalog guideCatalog, String str, String str2, int i, int i2, Set set, int i3, Object obj) {
        String str3 = (i3 & 2) != 0 ? null : str2;
        if ((i3 & 4) != 0) {
            i = 10;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return guideCatalog.find(str, str3, i4, i2, (i3 & 16) != 0 ? null : set);
    }

    public final List<GuideInfo> find(String query, String kind, int limit, int minScore, Set<String> among) {
        Intrinsics.checkNotNullParameter(query, "query");
        String lowerCase = query.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Iterable $this$filter$iv = new Regex("\\s+").split(lowerCase, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List tokens = (List) destination$iv$iv;
        if (tokens.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv2 = getItems();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            GuideInfo it = (GuideInfo) element$iv$iv2;
            if ((kind == null || Intrinsics.areEqual(it.getKind(), kind)) && (among == null || among.contains(it.getKind()))) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            GuideInfo s = (GuideInfo) element$iv$iv$iv;
            Integer numValueOf = Integer.valueOf(score(s, tokens));
            int it2 = numValueOf.intValue();
            if (((it2 <= 0 || it2 < minScore) ? 0 : 1) == 0) {
                numValueOf = null;
            }
            Pair pair = numValueOf != null ? TuplesKt.to(s, Integer.valueOf(numValueOf.intValue())) : null;
            if (pair != null) {
                destination$iv$iv3.add(pair);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv3;
        Iterable $this$map$iv = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.knowledge.GuideCatalog$find$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it3 = (Pair) t2;
                Integer num = (Integer) it3.getSecond();
                Pair it4 = (Pair) t;
                return ComparisonsKt.compareValues(num, (Integer) it4.getSecond());
            }
        }), limit);
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv4.add((GuideInfo) ((Pair) item$iv$iv).getFirst());
        }
        return (List) destination$iv$iv4;
    }

    private final int score(GuideInfo s, List<String> tokens) {
        boolean z;
        List names;
        Iterable $this$map$iv;
        boolean z2;
        boolean z3;
        List terms;
        boolean z4;
        char c;
        boolean z5;
        int i;
        boolean z6 = false;
        Iterable $this$map$iv2 = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{s.getName(), s.getDisplay()}), (Iterable) s.getAliases());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            String lowerCase = ((String) item$iv$iv).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        List names2 = (List) destination$iv$iv;
        Iterable $this$map$iv3 = s.getTerms();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv2 : $this$map$iv3) {
            String lowerCase2 = ((String) item$iv$iv2).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            destination$iv$iv2.add(lowerCase2);
        }
        List terms2 = (List) destination$iv$iv2;
        String desc = s.getDescription().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(desc, "toLowerCase(...)");
        List<String> $this$map$iv4 = tokens;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv3 : $this$map$iv4) {
            String t = (String) item$iv$iv3;
            List $this$any$iv = names2;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (Intrinsics.areEqual((String) element$iv, t)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = z6;
                        break;
                    }
                }
            } else {
                z = z6;
            }
            if (z) {
                i = 100;
                names = names2;
                terms = terms2;
                z5 = z6;
                $this$map$iv = $this$map$iv4;
                c = 2;
            } else {
                List $this$any$iv2 = names2;
                int $i$f$any = 0;
                if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                    names = names2;
                    $this$map$iv = $this$map$iv4;
                    z2 = false;
                } else {
                    Iterator it2 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            names = names2;
                            $this$map$iv = $this$map$iv4;
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        String it3 = (String) element$iv2;
                        Iterable $this$any$iv3 = $this$any$iv2;
                        names = names2;
                        int $i$f$any2 = $i$f$any;
                        $this$map$iv = $this$map$iv4;
                        if (StringsKt.contains$default((CharSequence) it3, (CharSequence) t, false, 2, (Object) null) || (it3.length() >= 2 && StringsKt.contains$default((CharSequence) t, (CharSequence) it3, false, 2, (Object) null))) {
                            z2 = true;
                            break;
                        }
                        $this$any$iv2 = $this$any$iv3;
                        names2 = names;
                        $i$f$any = $i$f$any2;
                        $this$map$iv4 = $this$map$iv;
                    }
                }
                if (z2) {
                    i = 60;
                    terms = terms2;
                    c = 2;
                    z5 = false;
                } else {
                    List $this$any$iv4 = terms2;
                    if (!($this$any$iv4 instanceof Collection) || !$this$any$iv4.isEmpty()) {
                        Iterator it4 = $this$any$iv4.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                Object element$iv3 = it4.next();
                                if (Intrinsics.areEqual((String) element$iv3, t)) {
                                    z3 = true;
                                    break;
                                }
                            } else {
                                z3 = false;
                                break;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i = 50;
                        terms = terms2;
                        c = 2;
                        z5 = false;
                    } else {
                        List $this$any$iv5 = terms2;
                        int $i$f$any3 = 0;
                        if (($this$any$iv5 instanceof Collection) && $this$any$iv5.isEmpty()) {
                            terms = terms2;
                            z4 = false;
                        } else {
                            Iterator it5 = $this$any$iv5.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    terms = terms2;
                                    z4 = false;
                                    break;
                                }
                                Object element$iv4 = it5.next();
                                Iterable $this$any$iv6 = $this$any$iv5;
                                int $i$f$any4 = $i$f$any3;
                                terms = terms2;
                                Iterator it6 = it5;
                                if (StringsKt.contains$default((CharSequence) element$iv4, (CharSequence) t, false, 2, (Object) null)) {
                                    z4 = true;
                                    break;
                                }
                                $this$any$iv5 = $this$any$iv6;
                                $i$f$any3 = $i$f$any4;
                                terms2 = terms;
                                it5 = it6;
                            }
                        }
                        if (z4) {
                            i = 40;
                            c = 2;
                            z5 = false;
                        } else {
                            c = 2;
                            z5 = false;
                            i = StringsKt.contains$default((CharSequence) desc, (CharSequence) t, false, 2, (Object) null) ? 20 : 0;
                        }
                    }
                }
            }
            destination$iv$iv3.add(Integer.valueOf(i));
            z6 = z5;
            terms2 = terms;
            names2 = names;
            $this$map$iv4 = $this$map$iv;
        }
        return CollectionsKt.sumOfInt((List) destination$iv$iv3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuideView view$default(GuideCatalog guideCatalog, String str, String str2, String str3, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = GuideCatalogKt.UNAVAILABLE_TOOLS_NOTE;
        }
        if ((i & 8) != 0) {
            set = null;
        }
        return guideCatalog.view(str, str2, str3, set);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    public final GuideView view(String name, String file, String note, Set<String> among) {
        String str;
        String it;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(note, "note");
        String n = StringsKt.trim((CharSequence) name).toString();
        String prefixed = StringsKt.substringBefore(n, AbstractJsonLexerKt.COLON, "");
        if (!(KnowledgeIndex.INSTANCE.getKINDS().contains(prefixed) || Intrinsics.areEqual(prefixed, GuideCatalogKt.PERSONAL_KIND))) {
            prefixed = null;
        }
        String id = prefixed != null ? StringsKt.substringAfter$default(n, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null) : n;
        Iterable $this$filter$iv = getItems();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            GuideInfo it2 = (GuideInfo) element$iv$iv;
            if (Intrinsics.areEqual(it2.getName(), id) && (prefixed == null || Intrinsics.areEqual(it2.getKind(), prefixed))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable named = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = named;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            GuideInfo it3 = (GuideInfo) element$iv$iv2;
            if (among == null || among.contains(it3.getKind())) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List hits = (List) destination$iv$iv2;
        boolean knowledge = Intrinsics.areEqual(among, GuideCatalogKt.getKNOWLEDGE_KINDS());
        switch (hits.size()) {
            case 0:
                String str2 = knowledge ? "knowledge_not_found" : "skill_not_found";
                if (!((Collection) named).isEmpty() && knowledge) {
                    str = "'" + n + "' is a skill, not App or website knowledge; read it with skill_read.";
                } else if (((Collection) named).isEmpty()) {
                    str = knowledge ? "No App or website knowledge named '" + n + "'. Use knowledge_search to find it." : "No skill named '" + n + "'. Use skill_search to find it.";
                } else {
                    str = "'" + n + "' is App or website knowledge, not a skill; read it with knowledge_read.";
                }
                return new GuideView.Failed(str2, str);
            case 1:
                GuideInfo info = (GuideInfo) CollectionsKt.single(hits);
                String main = (String) CollectionsKt.first((List) info.getFiles());
                if (file == null || (it = StringsKt.trim((CharSequence) file).toString()) == null) {
                    it = main;
                } else {
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it == null) {
                        it = main;
                    }
                }
                String path = StringsKt.removePrefix(it, (CharSequence) "./");
                if (Intrinsics.areEqual(info.getKind(), GuideCatalogKt.PERSONAL_KIND)) {
                    return viewPersonal(info, path);
                }
                if (!info.getFiles().contains(path)) {
                    return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "No file '" + path + "' in " + info.getKind() + ":" + info.getName() + ". Available: " + CollectionsKt.joinToString$default(info.getFiles(), null, null, null, 0, null, null, 63, null) + ".");
                }
                String text = Intrinsics.areEqual(path, main) ? fullText(info) : read(info, path);
                if (text == null) {
                    return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "File '" + path + "' could not be read.");
                }
                boolean cut = text.length() > 12000;
                return new GuideView.Found(info, path, note + StringUtils.LF + (cut ? StringsKt.take(text, 12000) + "\n…(truncated; use file_path to view the other files)" : text), cut, text.length());
            default:
                return new GuideView.Failed(knowledge ? "ambiguous_name" : "ambiguous_skill", "'" + n + "' exists as " + CollectionsKt.joinToString$default(hits, null, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.GuideCatalog$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GuideCatalog.view$lambda$23((GuideInfo) obj);
                    }
                }, 31, null) + "; use " + CollectionsKt.joinToString$default(hits, " or ", null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.GuideCatalog$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GuideCatalog.view$lambda$24((GuideInfo) obj);
                    }
                }, 30, null) + ".");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence view$lambda$23(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence view$lambda$24(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKind() + ":" + it.getName();
    }

    private final GuideView viewPersonal(GuideInfo info, String path) {
        Object next;
        String body;
        PersonalEntry it;
        if (!Intrinsics.areEqual(path, "SKILL.md")) {
            return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "Personal skill " + info.getName() + " has only SKILL.md.");
        }
        Iterator<T> it2 = personalEntries().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (PersonalEntry) next;
        } while (!Intrinsics.areEqual(it.getInfo().getName(), info.getName()));
        PersonalEntry personalEntry = (PersonalEntry) next;
        if (personalEntry == null || (body = personalEntry.getBody()) == null) {
            return new GuideView.Failed("personal_skill_invalid", "The user's personal skill '" + info.getName() + "' is damaged and cannot be read; do not rely on it. The user can fix or delete it in Memory & skills.");
        }
        boolean cut = body.length() > 12000;
        return new GuideView.Found(info, "SKILL.md", cut ? StringsKt.take(body, 12000) + "\n…(truncated)" : body, cut, body.length());
    }

    public final String fullText(GuideInfo info) {
        Object next;
        PersonalEntry it;
        Intrinsics.checkNotNullParameter(info, "info");
        if (Intrinsics.areEqual(info.getKind(), GuideCatalogKt.PERSONAL_KIND)) {
            Iterator<T> it2 = personalEntries().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                it = (PersonalEntry) next;
            } while (!Intrinsics.areEqual(it.getInfo().getName(), info.getName()));
            PersonalEntry personalEntry = (PersonalEntry) next;
            if (personalEntry != null) {
                return personalEntry.getBody();
            }
            return null;
        }
        return read(info, KnowledgeIndex.INSTANCE.fileOf(info.getKind()));
    }

    private final String read(GuideInfo info, String file) {
        byte[] it = resource(KnowledgeIndex.INSTANCE.dirOf(info.getKind()) + "/" + info.getName() + "/" + file);
        if (it != null) {
            return FrontMatter.INSTANCE.parse(new String(it, Charsets.UTF_8)).getSecond();
        }
        return null;
    }

    public final String scriptSource(GuideInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return StringsKt.substringAfterLast$default(KnowledgeIndex.INSTANCE.dirOf(info.getKind()), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) + "/" + info.getName();
    }

    public final Map<String, byte[]> scriptFiles() {
        SortedMap out = MapsKt.sortedMapOf(new Pair[0]);
        for (GuideInfo info : this.bundledItems) {
            String src = KnowledgeIndex.INSTANCE.dirOf(info.getKind()) + "/" + info.getName();
            byte[] manifest = resource(src + "/scripts/manifest.json");
            if (manifest != null) {
                String dir = scriptSource(info);
                out.put(dir + "/scripts/manifest.json", manifest);
                for (ScriptEntry e : ScriptManifest.INSTANCE.parse(new String(manifest, Charsets.UTF_8))) {
                    byte[] it = resource(src + "/" + e.getFile());
                    if (it != null) {
                        out.put(dir + "/" + e.getFile(), it);
                    }
                }
            }
        }
        return out;
    }

    public final Set<String> runnableScripts() {
        TreeSet out = SetsKt.sortedSetOf(new String[0]);
        for (GuideInfo info : this.bundledItems) {
            byte[] manifest = resource(KnowledgeIndex.INSTANCE.dirOf(info.getKind()) + "/" + info.getName() + "/scripts/manifest.json");
            if (manifest != null) {
                for (ScriptEntry e : ScriptManifest.INSTANCE.parse(new String(manifest, Charsets.UTF_8))) {
                    if (e.getRunnable() && ScriptManifest.INSTANCE.interpreterFor(e.getFile()) != null) {
                        out.add(scriptSource(info) + "/" + e.getFile());
                    }
                }
            }
        }
        return out;
    }

    public final boolean hasSiteCommands() {
        Iterable $this$any$iv = this.rows;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            IndexEntry it = (IndexEntry) element$iv;
            if (Intrinsics.areEqual(it.getKind(), KnowledgeIndex.SITE) && !it.getCommands().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List siteCommands$lambda$32(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDomains();
    }

    public final List<SiteCommand> siteCommands(String host) {
        SiteCommand siteCommand;
        GuideCatalog guideCatalog = this;
        Intrinsics.checkNotNullParameter(host, "host");
        SiteMatch siteMatch = SiteMatch.INSTANCE;
        Iterable $this$filter$iv = guideCatalog.rows;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            IndexEntry it = (IndexEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getKind(), KnowledgeIndex.SITE)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        IndexEntry site = (IndexEntry) CollectionsKt.firstOrNull(siteMatch.best(host, (List) destination$iv$iv, new Function1() { // from class: com.mibot.core.knowledge.GuideCatalog$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GuideCatalog.siteCommands$lambda$32((IndexEntry) obj);
            }
        }));
        if (site == null) {
            return CollectionsKt.emptyList();
        }
        String dir = KnowledgeIndex.INSTANCE.dirOf(KnowledgeIndex.SITE) + "/" + site.getName();
        Iterable $this$mapNotNull$iv = site.getCommands();
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            SiteCommandDecl d = (SiteCommandDecl) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            byte[] bArrResource = guideCatalog.resource(dir + "/" + d.getFile());
            if (bArrResource != null) {
                String it2 = new String(bArrResource, Charsets.UTF_8);
                String dir2 = site.getName();
                siteCommand = new SiteCommand(dir2, d, SiteCommandFile.INSTANCE.parse(d.getFile(), it2).getBody());
            } else {
                siteCommand = null;
            }
            if (siteCommand != null) {
                destination$iv$iv2.add(siteCommand);
            }
            guideCatalog = this;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            dir = dir;
            site = site;
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List sitePace$lambda$36(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDomains();
    }

    public final String sitePace(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        SiteMatch siteMatch = SiteMatch.INSTANCE;
        Iterable $this$filter$iv = this.rows;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            IndexEntry it = (IndexEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getKind(), KnowledgeIndex.SITE)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        IndexEntry indexEntry = (IndexEntry) CollectionsKt.firstOrNull(siteMatch.best(host, (List) destination$iv$iv, new Function1() { // from class: com.mibot.core.knowledge.GuideCatalog$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GuideCatalog.sitePace$lambda$36((IndexEntry) obj);
            }
        }));
        if (indexEntry != null) {
            return indexEntry.getPace();
        }
        return null;
    }

    public final String appPace(String packageName) {
        Object element$iv;
        IndexEntry it;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterable $this$firstOrNull$iv = this.rows;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (IndexEntry) element$iv;
        } while (!(Intrinsics.areEqual(it.getKind(), KnowledgeIndex.APP) && it.getPackages().contains(packageName)));
        IndexEntry indexEntry = (IndexEntry) element$iv;
        if (indexEntry != null) {
            return indexEntry.getPace();
        }
        return null;
    }

    private final byte[] resource(String rel) {
        InputStream resourceAsStream = this.loader.getResourceAsStream(rel);
        if (resourceAsStream == null) {
            return null;
        }
        InputStream inputStream = resourceAsStream;
        try {
            InputStream it = inputStream;
            byte[] bytes = ByteStreamsKt.readBytes(it);
            CloseableKt.closeFinally(inputStream, null);
            return bytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: GuideCatalog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/knowledge/GuideCatalog$PersonalEntry;", "", "info", "Lcom/mibot/core/knowledge/GuideInfo;", ChatSearchUnits.BODY, "", "<init>", "(Lcom/mibot/core/knowledge/GuideInfo;Ljava/lang/String;)V", "getInfo", "()Lcom/mibot/core/knowledge/GuideInfo;", "getBody", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PersonalEntry {
        private final String body;
        private final GuideInfo info;

        public PersonalEntry(GuideInfo info, String body) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.info = info;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final GuideInfo getInfo() {
            return this.info;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    private final List<PersonalEntry> personalEntries() {
        GuideCatalog guideCatalog = this;
        PersonalSkills personalSkills = guideCatalog.personal;
        Iterable list = personalSkills != null ? personalSkills.list() : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PersonalSkill it = (PersonalSkill) element$iv$iv;
            if (it.getStatus() == SkillStatus.active || it.getStatus() == SkillStatus.trial) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            PersonalSkill s = (PersonalSkill) item$iv$iv;
            Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(s.getMarkdown());
            Map<String, Object> mapComponent1 = pair.component1();
            String b = pair.component2();
            Pair pair2 = TuplesKt.to(mapComponent1, guideCatalog.rewrite.invoke(b));
            Map meta = (Map) pair2.component1();
            String body = (String) pair2.component2();
            boolean valid = Intrinsics.areEqual(personalEntries$lambda$45$one(meta, HintConstants.AUTOFILL_HINT_NAME), s.getName()) && !StringsKt.isBlank(body);
            boolean demonstrated = TeachSkill.INSTANCE.isDemonstrated(s);
            String trialNote = s.getStatus() == SkillStatus.trial ? "[Unverified personal skill draft: use it only as a trial; the result must be checked.]\n" : "";
            String demoNote = demonstrated ? "[Demonstrated, not trial-run. Omega has not successfully replayed this. Apply it only when the current screen matches the entrance and preconditions written below. If they do not match, stop using this skill and explore or ask. An entrance that was not used in the demonstration is not evidence that it does not exist.]\n" : "";
            String name = s.getName();
            String it2 = personalEntries$lambda$45$one(meta, "display");
            if (it2 == null) {
                it2 = s.getName();
            } else {
                if (!(it2.length() > 0)) {
                    it2 = null;
                }
                if (it2 == null) {
                    it2 = s.getName();
                }
            }
            String str = it2;
            Iterable $this$map$iv2 = $this$map$iv;
            String str2 = s.getStatus() == SkillStatus.trial ? "[unverified: check the result when trying it] " : "";
            String str3 = demonstrated ? TeachSkill.INDEX_NOTE : "";
            int $i$f$map2 = $i$f$map;
            String strPersonalEntries$lambda$45$one = personalEntries$lambda$45$one(meta, "description");
            if (strPersonalEntries$lambda$45$one == null) {
                strPersonalEntries$lambda$45$one = "";
            }
            Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            GuideInfo guideInfo = new GuideInfo(GuideCatalogKt.PERSONAL_KIND, name, str, str2 + str3 + strPersonalEntries$lambda$45$one, personalEntries$lambda$45$many(meta, "aliases"), CollectionsKt.plus((Collection) personalEntries$lambda$45$many(meta, "apps"), (Iterable) personalEntries$lambda$45$many(meta, "domains")), CollectionsKt.listOf("SKILL.md"), personalEntries$lambda$45$many(meta, "apps"), CollectionsKt.plus((Collection) personalEntries$lambda$45$many(meta, "sites"), (Iterable) personalEntries$lambda$45$many(meta, "domains")));
            String it3 = valid ? body : null;
            destination$iv$iv2.add(new PersonalEntry(guideInfo, it3 != null ? demoNote + trialNote + it3 : null));
            guideCatalog = this;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            $this$map$iv = $this$map$iv2;
            $i$f$map = $i$f$map2;
        }
        return (List) destination$iv$iv2;
    }

    private static final String personalEntries$lambda$45$one(Map<String, ? extends Object> map, String k) {
        Object obj = map.get(k);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private static final List<String> personalEntries$lambda$45$many(Map<String, ? extends Object> map, String k) {
        Object obj = map.get(k);
        String str = null;
        Iterable iterable = obj instanceof List ? (List) obj : null;
        if (iterable == null) {
            String it = personalEntries$lambda$45$one(map, k);
            if (it != null) {
                if (it.length() > 0) {
                    str = it;
                }
            }
            return CollectionsKt.listOfNotNull(str);
        }
        Iterable $this$filterIsInstance$iv = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof String) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: GuideCatalog.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J,\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/knowledge/GuideCatalog$Companion;", "", "<init>", "()V", "loadBundled", "Lcom/mibot/core/knowledge/GuideCatalog;", "loader", "Ljava/lang/ClassLoader;", "withPersonal", "bundled", GuideCatalogKt.PERSONAL_KIND, "Lcom/mibot/core/skills/PersonalSkills;", "rewrite", "Lkotlin/Function1;", "", "info", "Lcom/mibot/core/knowledge/GuideInfo;", "e", "Lcom/mibot/core/knowledge/IndexEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ GuideCatalog loadBundled$default(Companion companion, ClassLoader classLoader, int i, Object obj) {
            if ((i & 1) != 0) {
                classLoader = GuideCatalog.class.getClassLoader();
            }
            return companion.loadBundled(classLoader);
        }

        public final GuideCatalog loadBundled(ClassLoader loader) {
            Intrinsics.checkNotNullParameter(loader, "loader");
            InputStream resourceAsStream = loader.getResourceAsStream(KnowledgeIndex.RESOURCE);
            List<IndexEntry> list = null;
            if (resourceAsStream != null) {
                InputStream inputStream = resourceAsStream;
                try {
                    InputStream it = inputStream;
                    List<IndexEntry> listDecode = KnowledgeIndex.INSTANCE.decode(new String(ByteStreamsKt.readBytes(it), Charsets.UTF_8));
                    CloseableKt.closeFinally(inputStream, null);
                    list = listDecode;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            List<IndexEntry> list2 = list;
            return new GuideCatalog(loader, list2 == null ? CollectionsKt.emptyList() : list2, null, null, 12, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GuideCatalog withPersonal$default(Companion companion, GuideCatalog guideCatalog, PersonalSkills personalSkills, Function1 function1, int i, Object obj) {
            if ((i & 4) != 0) {
                function1 = new Function1() { // from class: com.mibot.core.knowledge.GuideCatalog$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GuideCatalog.Companion.withPersonal$lambda$1((String) obj2);
                    }
                };
            }
            return companion.withPersonal(guideCatalog, personalSkills, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String withPersonal$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        public final GuideCatalog withPersonal(GuideCatalog bundled, PersonalSkills personal, Function1<? super String, String> rewrite) {
            Intrinsics.checkNotNullParameter(bundled, "bundled");
            Intrinsics.checkNotNullParameter(personal, "personal");
            Intrinsics.checkNotNullParameter(rewrite, "rewrite");
            return new GuideCatalog(bundled.loader, bundled.getRows$core(), personal, rewrite, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GuideInfo info(IndexEntry e) {
            return new GuideInfo(e.getKind(), e.getName(), e.getDisplay(), e.getDescription(), e.getAliases(), e.getTerms(), CollectionsKt.plus((Collection) CollectionsKt.listOf(KnowledgeIndex.INSTANCE.fileOf(e.getKind())), (Iterable) e.getFiles()), e.getApps(), e.getSites());
        }
    }
}
