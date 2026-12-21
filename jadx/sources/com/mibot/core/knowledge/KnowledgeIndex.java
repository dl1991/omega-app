package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.mlkit.common.sdkinternal.Constants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: KnowledgeIndex.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0014\u0010\u001f\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\rJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r2\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'JJ\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010)\u001a\u00020'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010+2\u0006\u0010,\u001a\u00020\u00052\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020/0.H\u0002J2\u00100\u001a\b\u0012\u0004\u0012\u0002010\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010)\u001a\u00020'2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020/0.H\u0002JF\u00102\u001a\u00020/2\u0006\u0010&\u001a\u00020'2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\r2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050+2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020/0.H\u0002J\u001b\u00104\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000506H\u0007¢\u0006\u0002\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/mibot/core/knowledge/KnowledgeIndex;", "", "<init>", "()V", "RESOURCE", "", "BODY_LIMIT", "", "DESCRIPTION_LIMIT", "APP", "SITE", "SKILL", "KINDS", "", "getKINDS", "()Ljava/util/List;", "dirOf", "kind", "fileOf", "json", "Lkotlinx/serialization/json/Json;", "DOMAIN", "Lkotlin/text/Regex;", "REF", "KEYS", "", "getKEYS", "()Ljava/util/Set;", "PACES", "getPACES", "ENTRY_REF", "encode", "entries", "Lcom/mibot/core/knowledge/IndexEntry;", "decode", "text", "build", "Lcom/mibot/core/knowledge/KnowledgeIndex$Result;", "root", "Ljava/io/File;", "parse", "dir", "m", "", ChatSearchUnits.BODY, NotificationCompat.CATEGORY_ERROR, "Lkotlin/Function1;", "", RootControl.KEY_COMMANDS, "Lcom/mibot/core/knowledge/SiteCommandDecl;", "crossCheck", "bodies", "main", "args", "", "([Ljava/lang/String;)V", "Result", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KnowledgeIndex {
    public static final int BODY_LIMIT = 2500;
    public static final int DESCRIPTION_LIMIT = 60;
    public static final String RESOURCE = "knowledge/index.json";
    public static final KnowledgeIndex INSTANCE = new KnowledgeIndex();
    public static final String APP = "app";
    public static final String SITE = "site";
    public static final String SKILL = "skill";
    private static final List<String> KINDS = CollectionsKt.listOf((Object[]) new String[]{APP, SITE, SKILL});
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return KnowledgeIndex.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Regex DOMAIN = new Regex("[a-z0-9]+(?:-[a-z0-9]+)*(?:\\.[a-z0-9]+(?:-[a-z0-9]+)*)+");
    private static final Regex REF = new Regex("references/[A-Za-z0-9_./-]*[A-Za-z0-9_/-]");
    private static final Set<String> KEYS = SetsKt.setOf((Object[]) new String[]{HintConstants.AUTOFILL_HINT_NAME, "display", "description", "packages", "domains", "aliases", "terms", "apps", "sites", AbstractCircuitBreaker.PROPERTY_NAME, "mode", "pace", "links", "package_aliases", "assistant", "assistant_entries", "assistant_wait_ms"});
    private static final Set<String> PACES = SetsKt.setOf("careful");
    private static final Regex ENTRY_REF = new Regex("\\b(app|site|skill):([a-z0-9](?:[a-z0-9.-]*[a-z0-9])?)");

    private KnowledgeIndex() {
    }

    public final List<String> getKINDS() {
        return KINDS;
    }

    public final String dirOf(String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (Intrinsics.areEqual(kind, APP)) {
            return "knowledge/apps";
        }
        return Intrinsics.areEqual(kind, SITE) ? "knowledge/sites" : Routes.SKILLS;
    }

    public final String fileOf(String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (Intrinsics.areEqual(kind, APP)) {
            return "APP.md";
        }
        return Intrinsics.areEqual(kind, SITE) ? "SITE.md" : "SKILL.md";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(false);
        Json.setPrettyPrint(true);
        Json.setPrettyPrintIndent(StringUtils.SPACE);
        return Unit.INSTANCE;
    }

    public final Set<String> getKEYS() {
        return KEYS;
    }

    public final Set<String> getPACES() {
        return PACES;
    }

    public final String encode(List<IndexEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        StringFormat $this$encodeToString$iv = json;
        $this$encodeToString$iv.getSerializersModule();
        return $this$encodeToString$iv.encodeToString(new ArrayListSerializer(IndexEntry.INSTANCE.serializer()), entries) + StringUtils.LF;
    }

    public final List<IndexEntry> decode(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Json this_$iv = json;
        this_$iv.getSerializersModule();
        return (List) this_$iv.decodeFromString(new ArrayListSerializer(IndexEntry.INSTANCE.serializer()), text);
    }

    /* JADX INFO: compiled from: KnowledgeIndex.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/mibot/core/knowledge/KnowledgeIndex$Result;", "", "entries", "", "Lcom/mibot/core/knowledge/IndexEntry;", "errors", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getEntries", "()Ljava/util/List;", "getErrors", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final List<IndexEntry> entries;
        private final List<String> errors;

        public Result(List<IndexEntry> entries, List<String> errors) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.entries = entries;
            this.errors = errors;
        }

        public final List<IndexEntry> getEntries() {
            return this.entries;
        }

        public final List<String> getErrors() {
            return this.errors;
        }
    }

    public final Result build(File root) {
        Object[] objArr;
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        final List errors = new ArrayList();
        List entries = new ArrayList();
        Map bodies = new LinkedHashMap();
        Iterator<String> it = KINDS.iterator();
        while (true) {
            objArr = null;
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            final String kind = it.next();
            File dir = new File(root, dirOf(kind));
            Object[] $this$orEmpty$iv = dir.listFiles(new FileFilter() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda10
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if ($this$orEmpty$iv == null) {
                $this$orEmpty$iv = new File[0];
            }
            for (File sub : ArraysKt.sortedWith($this$orEmpty$iv, new Comparator() { // from class: com.mibot.core.knowledge.KnowledgeIndex$build$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    File it2 = (File) t;
                    File it3 = (File) t2;
                    return ComparisonsKt.compareValues(it2.getName(), it3.getName());
                }
            })) {
                final String where = dirOf(kind) + "/" + sub.getName();
                File f = new File(sub, fileOf(kind));
                if (f.isFile()) {
                    Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(FilesKt.readText$default(f, null, 1, null));
                    Map<String, ? extends Object> map = (Map) pair.component1();
                    String body = pair.component2();
                    Intrinsics.checkNotNull(sub);
                    IndexEntry e = parse(kind, sub, map, body, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KnowledgeIndex.build$lambda$3(errors, where, kind, (String) obj);
                        }
                    });
                    if (e != null) {
                        entries.add(e);
                        bodies.put(e, body);
                    }
                } else {
                    errors.add(where + ": 缺少 " + fileOf(kind));
                }
            }
        }
        crossCheck(root, entries, bodies, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.build$lambda$4(errors, (String) obj);
            }
        });
        Iterator<String> it2 = KINDS.iterator();
        while (it2.hasNext()) {
            String kind2 = it2.next();
            File[] fileArrListFiles = new File(root, dirOf(kind2)).listFiles(new FileFilter() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda13
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[i];
            }
            int $i$f$forEach = 0;
            int length = fileArrListFiles.length;
            int i2 = i;
            while (i2 < length) {
                File file = fileArrListFiles[i2];
                Intrinsics.checkNotNull(file);
                Sequence $this$forEach$iv = SequencesKt.filter(FilesKt.walkTopDown(file), new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(KnowledgeIndex.build$lambda$8$lambda$6((File) obj));
                    }
                });
                int $i$f$forEach2 = 0;
                for (Object element$iv : $this$forEach$iv) {
                    File file2 = (File) element$iv;
                    Iterator<String> it3 = it2;
                    Sequence $this$forEach$iv2 = $this$forEach$iv;
                    String text = FilesKt.readText$default(file2, null, 1, null);
                    String rel = FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(file2, root));
                    String kind3 = kind2;
                    int $i$f$forEach3 = $i$f$forEach2;
                    File[] fileArr = fileArrListFiles;
                    int $i$f$forEach4 = $i$f$forEach;
                    if (StringsKt.contains$default((CharSequence) text, (CharSequence) "/Users/", false, 2, (Object) null)) {
                        errors.add(rel + ": 出现了本机路径");
                    }
                    objArr = null;
                    $this$forEach$iv = $this$forEach$iv2;
                    it2 = it3;
                    fileArrListFiles = fileArr;
                    $i$f$forEach2 = $i$f$forEach3;
                    kind2 = kind3;
                    $i$f$forEach = $i$f$forEach4;
                }
                i2++;
                fileArrListFiles = fileArrListFiles;
            }
            i = 0;
        }
        return new Result(CollectionsKt.sortedWith(entries, ComparisonsKt.compareBy(new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.build$lambda$9((IndexEntry) obj);
            }
        }, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.build$lambda$10((IndexEntry) obj);
            }
        })), errors);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$3(List $errors, String $where, String $kind, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $errors.add($where + "/" + INSTANCE.fileOf($kind) + ": " + it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$4(List $errors, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $errors.add(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean build$lambda$8$lambda$6(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Intrinsics.areEqual(it.getName(), "LICENSE.md");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable build$lambda$10(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable build$lambda$9(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(KINDS.indexOf(it.getKind()));
    }

    private final IndexEntry parse(final String kind, final File dir, Map<String, ? extends Object> m, String body, Function1<? super String, Unit> err) {
        Pair pair;
        boolean z;
        if (m.isEmpty()) {
            err.invoke("缺少头部(--- 包起来的元数据)");
            return null;
        }
        Ref.IntRef bad = new Ref.IntRef();
        Iterable $this$filter$iv = m.keySet();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!KEYS.contains((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        for (Object element$iv : (List) destination$iv$iv) {
            parse$e(bad, err, "头部有不认得的键 " + ((String) element$iv));
        }
        if (!Intrinsics.areEqual(kind, SKILL) && m.containsKey("terms")) {
            parse$e(bad, err, "terms 只有技能能写;App 和网站用 aliases");
        }
        String name = parse$one(m, HintConstants.AUTOFILL_HINT_NAME);
        String str = "";
        if (name == null) {
            parse$e(bad, err, "缺少 name");
            name = "";
        }
        if (!Intrinsics.areEqual(name, dir.getName())) {
            parse$e(bad, err, "name(" + name + ")必须与目录名(" + dir.getName() + ")一致");
        }
        if (Intrinsics.areEqual(kind, SITE)) {
            if (!DOMAIN.matches(name)) {
                parse$e(bad, err, "站点目录名必须是它的主域名(小写)");
            }
        } else if (!PersonalSkills.INSTANCE.getNAME().matches(name)) {
            parse$e(bad, err, "名字只能用小写字母、数字和连字符");
        }
        String str2 = parse$one(m, "description");
        if (str2 == null) {
            parse$e(bad, err, "缺少 description");
        } else {
            str = str2;
        }
        String description = str;
        if (description.codePointCount(0, description.length()) > 60) {
            parse$e(bad, err, "description 超过 60 字");
        }
        if (parse$one(m, "display") == null) {
            parse$e(bad, err, "缺少 display");
        }
        if (StringsKt.isBlank(body)) {
            parse$e(bad, err, "正文为空");
        }
        if (!Intrinsics.areEqual(kind, SKILL) && body.length() > 2500) {
            parse$e(bad, err, "正文 " + body.length() + " 字,超过 2500;大段资料放附件");
        }
        List<String> list = parse$many(m, "packages");
        Iterable $this$map$iv = parse$many(m, "domains");
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Iterable $this$map$iv2 = $this$map$iv;
            String lowerCase = ((String) item$iv$iv).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv2.add(StringsKt.removePrefix(lowerCase, (CharSequence) "www."));
            $this$map$iv = $this$map$iv2;
        }
        List domains = (List) destination$iv$iv2;
        boolean zAreEqual = Intrinsics.areEqual(kind, APP);
        String str3 = AbstractCircuitBreaker.PROPERTY_NAME;
        if (zAreEqual) {
            if (list.isEmpty()) {
                parse$e(bad, err, "缺少 packages");
            }
            if (parse$one(m, AbstractCircuitBreaker.PROPERTY_NAME) == null) {
                parse$e(bad, err, "缺少 open");
            }
        } else if (Intrinsics.areEqual(kind, SITE)) {
            if (domains.isEmpty()) {
                parse$e(bad, err, "缺少 domains");
            }
            if (!domains.contains(name)) {
                parse$e(bad, err, "目录名(" + name + ")要在 domains 里");
            }
            if (!CollectionsKt.contains(SetsKt.setOf((Object[]) new String[]{"desktop", "mobile"}), parse$one(m, "mode"))) {
                parse$e(bad, err, "mode 只能是 desktop/mobile");
            }
        }
        String str4 = "pace";
        if (m.containsKey("pace")) {
            if (Intrinsics.areEqual(kind, SKILL)) {
                parse$e(bad, err, "pace 只有 App 和网站能写");
            } else if (!CollectionsKt.contains(PACES, parse$one(m, "pace"))) {
                parse$e(bad, err, "pace 只能是 " + CollectionsKt.joinToString$default(PACES, "/", null, null, 0, null, null, 62, null));
            }
        }
        List<String> list2 = parse$many(m, "links");
        List<String> $this$forEach$iv = list2;
        int $i$f$forEach = 0;
        Iterator it = $this$forEach$iv.iterator();
        while (it.hasNext()) {
            Object element$iv2 = it.next();
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            String raw = (String) element$iv2;
            String name2 = name;
            int $i$f$forEach2 = $i$f$forEach;
            Iterable $this$map$iv3 = StringsKt.split$default((CharSequence) raw, new char[]{'|'}, false, 0, 6, (Object) null);
            Iterator it2 = it;
            String str5 = str4;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv2 : $this$map$iv3) {
                String p0 = (String) item$iv$iv2;
                destination$iv$iv3.add(StringsKt.trim((CharSequence) p0).toString());
                $this$map$iv3 = $this$map$iv3;
            }
            List p = (List) destination$iv$iv3;
            int size = p.size();
            if (2 <= size && size < 4) {
                List $this$any$iv = p;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it3 = $this$any$iv.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv3 = it3.next();
                        String p1 = (String) element$iv3;
                        if (p1.length() == 0) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    str3 = str3;
                    String it4 = LinkPolicy.INSTANCE.check(null, (String) p.get(1), (String) CollectionsKt.getOrNull(p, 2));
                    if (it4 != null) {
                        parse$e(bad, err, "links 里的 " + p.get(1) + " 不能用:" + it4);
                    }
                }
                $this$forEach$iv = $this$forEach$iv2;
                it = it2;
                str4 = str5;
                str3 = str3;
                name = name2;
                $i$f$forEach = $i$f$forEach2;
            }
            parse$e(bad, err, "links 每条写作「名称 | uri」或「名称 | uri | 包名」:" + raw);
            $this$forEach$iv = $this$forEach$iv2;
            it = it2;
            str4 = str5;
            str3 = str3;
            name = name2;
            $i$f$forEach = $i$f$forEach2;
        }
        String name3 = name;
        String str6 = str4;
        String str7 = str3;
        Iterable $this$mapNotNull$iv = parse$many(m, "package_aliases");
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv4 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        for (Object element$iv$iv$iv : $this$forEach$iv$iv$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            String raw2 = (String) element$iv$iv$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            Iterable $this$map$iv4 = StringsKt.split$default((CharSequence) raw2, new char[]{'|'}, false, 0, 6, (Object) null);
            int $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            Iterable $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv;
            Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
            for (Object item$iv$iv3 : $this$map$iv4) {
                String p2 = (String) item$iv$iv3;
                destination$iv$iv5.add(StringsKt.trim((CharSequence) p2).toString());
            }
            List p3 = (List) destination$iv$iv5;
            if (p3.size() == 2 && list.contains(p3.get(1))) {
                pair = TuplesKt.to(p3.get(0), p3.get(1));
            } else {
                parse$e(bad, err, "package_aliases 每条写作「别名 | 包名」,包名要在 packages 里:" + raw2);
                pair = null;
            }
            if (pair != null) {
                destination$iv$iv4.add(pair);
            }
            $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
        }
        Map packageAliases = MapsKt.toMap((List) destination$iv$iv4);
        List<SiteCommandDecl> listCommands = commands(kind, dir, new KnowledgeIndex$parse$commands$1(bad, err));
        if (bad.element > 0) {
            return null;
        }
        List files = SequencesKt.toList(SequencesKt.sorted(SequencesKt.map(SequencesKt.filter(FilesKt.walkTopDown(dir), new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(KnowledgeIndex.parse$lambda$25(kind, (File) obj));
            }
        }), new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.parse$lambda$26(dir, (File) obj);
            }
        })));
        String str8 = parse$one(m, "display");
        Intrinsics.checkNotNull(str8);
        return new IndexEntry(kind, name3, str8, description, list, domains, parse$many(m, "aliases"), parse$many(m, "terms"), parse$many(m, "apps"), parse$many(m, "sites"), parse$one(m, str7), parse$one(m, "mode"), parse$one(m, str6), list2, packageAliases, files, listCommands);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void parse$e(Ref.IntRef bad, Function1<? super String, Unit> function1, String msg) {
        bad.element++;
        function1.invoke(msg);
    }

    private static final String parse$one(Map<String, ? extends Object> map, String k) {
        String it;
        Object obj = map.get(k);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (it = StringsKt.trim((CharSequence) str).toString()) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    private static final List<String> parse$many(Map<String, ? extends Object> map, String k) {
        Object v = map.get(k);
        if (!(v instanceof List)) {
            if (!(v instanceof String)) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$filter$iv = CollectionsKt.listOf(StringsKt.trim((CharSequence) v).toString());
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String p0 = (String) element$iv$iv;
                if (p0.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        }
        Iterable $this$filterIsInstance$iv = (Iterable) v;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterIsInstance$iv) {
            if (element$iv$iv2 instanceof String) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p1 = (String) item$iv$iv;
            destination$iv$iv3.add(StringsKt.trim((CharSequence) p1).toString());
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            String p2 = (String) element$iv$iv3;
            if (p2.length() > 0) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        return (List) destination$iv$iv4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parse$lambda$25(String $kind, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Intrinsics.areEqual(it.getName(), INSTANCE.fileOf($kind));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$26(File $dir, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(it, $dir));
    }

    private final List<SiteCommandDecl> commands(String kind, File dir, Function1<? super String, Unit> err) {
        Set sandbox;
        Object answer$iv$iv$iv;
        SiteCommandDecl decl;
        File scripts = new File(dir, "scripts");
        File f = new File(scripts, Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME);
        if (!f.isFile()) {
            f = null;
        }
        if (f != null) {
            Iterable $this$map$iv = ScriptManifest.INSTANCE.parse(FilesKt.readText$default(f, null, 1, null));
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ScriptEntry it = (ScriptEntry) item$iv$iv;
                destination$iv$iv.add(it.getFile());
            }
            sandbox = CollectionsKt.toSet((List) destination$iv$iv);
        } else {
            sandbox = null;
        }
        if (sandbox == null) {
            sandbox = SetsKt.emptySet();
        }
        Object[] $this$orEmpty$iv = scripts.listFiles(new FileFilter() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return KnowledgeIndex.commands$lambda$30(file);
            }
        });
        if ($this$orEmpty$iv == null) {
            $this$orEmpty$iv = new File[0];
        }
        Iterable $this$mapNotNull$iv = ArraysKt.sortedWith($this$orEmpty$iv, new Comparator() { // from class: com.mibot.core.knowledge.KnowledgeIndex$commands$$inlined$sortedBy$1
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
            File f2 = (File) element$iv$iv$iv;
            File scripts2 = scripts;
            String rel = "scripts/" + f2.getName();
            Intrinsics.checkNotNull(f2);
            String text = FilesKt.readText$default(f2, null, 1, null);
            boolean command = SiteCommandFile.INSTANCE.isCommand(text);
            if (sandbox.contains(rel)) {
                if (command) {
                    err.invoke(rel + " 既列在 scripts/manifest.json 里,又写了站点命令头部");
                }
                decl = null;
            } else {
                sandbox = sandbox;
                if (!command) {
                    if (Intrinsics.areEqual(kind, SITE)) {
                        err.invoke(rel + " 不在 scripts/manifest.json 里,也没有站点命令头部(/* mika-command)");
                    }
                    decl = null;
                } else if (Intrinsics.areEqual(kind, SITE)) {
                    SiteCommandFile.Parsed p = SiteCommandFile.INSTANCE.parse(rel, text);
                    Iterable $this$forEach$iv = p.getErrors();
                    for (Object element$iv : $this$forEach$iv) {
                        String it2 = (String) element$iv;
                        err.invoke(rel + ": " + it2);
                        text = text;
                        rel = rel;
                    }
                    decl = p.getDecl();
                } else {
                    err.invoke(rel + ": 站点命令只能写在站点知识里");
                    decl = null;
                }
            }
            if (decl != null) {
                destination$iv$iv2.add(decl);
            }
            scripts = scripts2;
            sandbox = sandbox;
        }
        List list = (List) destination$iv$iv2;
        List $this$groupBy$iv = list;
        Map destination$iv$iv3 = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            SiteCommandDecl it3 = (SiteCommandDecl) element$iv$iv;
            String name = it3.getName();
            Object value$iv$iv$iv = destination$iv$iv3.get(name);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv3.put(name, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : destination$iv$iv3.entrySet()) {
            List it4 = (List) entry$iv.getValue();
            if (it4.size() > 1) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        Iterable $this$forEach$iv2 = $this$filterValues$iv.keySet();
        for (Object element$iv2 : $this$forEach$iv2) {
            String it5 = (String) element$iv2;
            err.invoke("站点命令 " + it5 + " 重复");
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean commands$lambda$30(File f) {
        if (!f.isFile()) {
            return false;
        }
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".js", false, 2, (Object) null);
    }

    private static final String crossCheck$where(IndexEntry e) {
        return INSTANCE.dirOf(e.getKind()) + "/" + e.getName();
    }

    /* JADX WARN: Code duplicated, block: B:231:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:330:0x0a96 A[SYNTHETIC] */
    private final void crossCheck(final File root, List<IndexEntry> entries, Map<IndexEntry, String> bodies, Function1<? super String, Unit> err) {
        Iterator<IndexEntry> it;
        File mf;
        boolean z;
        IndexEntry indexEntry;
        Object answer$iv$iv$iv;
        Object answer$iv$iv$iv2;
        Object answer$iv$iv$iv3;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : entries) {
            String name = ((IndexEntry) element$iv$iv).getName();
            Object value$iv$iv$iv = destination$iv$iv.get(name);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv3 = new ArrayList();
                destination$iv$iv.put(name, answer$iv$iv$iv3);
            } else {
                answer$iv$iv$iv3 = value$iv$iv$iv;
            }
            ((List) answer$iv$iv$iv3).add(element$iv$iv);
        }
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : destination$iv$iv.entrySet()) {
            if (((List) entry$iv.getValue()).size() > 1) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$forEach$iv = result$iv;
        for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
            String n = (String) element$iv.getKey();
            List same = (List) element$iv.getValue();
            err.invoke("名字 " + n + " 重复:" + CollectionsKt.joinToString$default(same, null, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KnowledgeIndex.crossCheck$lambda$42$lambda$41((IndexEntry) obj);
                }
            }, 31, null));
        }
        List<IndexEntry> $this$filter$iv = entries;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            if (Intrinsics.areEqual(((IndexEntry) element$iv$iv2).getKind(), APP)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$associateBy$iv = (List) destination$iv$iv2;
        int i = 10;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv3 : $this$associateBy$iv) {
            destination$iv$iv3.put(((IndexEntry) element$iv$iv3).getName(), element$iv$iv3);
        }
        Map apps = destination$iv$iv3;
        List<IndexEntry> $this$filter$iv2 = entries;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv4 : $this$filter$iv2) {
            if (Intrinsics.areEqual(((IndexEntry) element$iv$iv4).getKind(), SITE)) {
                destination$iv$iv4.add(element$iv$iv4);
            }
        }
        Iterable $this$associateBy$iv2 = (List) destination$iv$iv4;
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
        Map destination$iv$iv5 = new LinkedHashMap(capacity$iv2);
        for (Object element$iv$iv5 : $this$associateBy$iv2) {
            destination$iv$iv5.put(((IndexEntry) element$iv$iv5).getName(), element$iv$iv5);
        }
        Map sites = destination$iv$iv5;
        Iterable<IndexEntry> $this$flatMap$iv = apps.values();
        int $i$f$flatMap = 0;
        Collection destination$iv$iv6 = new ArrayList();
        for (IndexEntry a : $this$flatMap$iv) {
            Iterable $this$map$iv = a.getPackages();
            Iterable $this$flatMap$iv2 = $this$flatMap$iv;
            int $i$f$flatMap2 = $i$f$flatMap;
            int $i$f$flatMap3 = CollectionsKt.collectionSizeOrDefault($this$map$iv, i);
            Collection destination$iv$iv7 = new ArrayList($i$f$flatMap3);
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv7.add(TuplesKt.to((String) item$iv$iv, a));
            }
            CollectionsKt.addAll(destination$iv$iv6, (List) destination$iv$iv7);
            $this$flatMap$iv = $this$flatMap$iv2;
            $i$f$flatMap = $i$f$flatMap2;
            i = 10;
        }
        Iterable $this$groupBy$iv = (List) destination$iv$iv6;
        Map destination$iv$iv8 = new LinkedHashMap();
        for (Object element$iv$iv6 : $this$groupBy$iv) {
            String str = (String) ((Pair) element$iv$iv6).getFirst();
            Object value$iv$iv$iv2 = destination$iv$iv8.get(str);
            if (value$iv$iv$iv2 == null) {
                answer$iv$iv$iv2 = new ArrayList();
                destination$iv$iv8.put(str, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv2;
            }
            ((List) answer$iv$iv$iv2).add((IndexEntry) ((Pair) element$iv$iv6).getSecond());
            $this$groupBy$iv = $this$groupBy$iv;
        }
        LinkedHashMap result$iv2 = new LinkedHashMap();
        for (Map.Entry entry$iv2 : destination$iv$iv8.entrySet()) {
            if (((List) entry$iv2.getValue()).size() > 1) {
                result$iv2.put(entry$iv2.getKey(), entry$iv2.getValue());
            }
        }
        LinkedHashMap $this$forEach$iv2 = result$iv2;
        for (Map.Entry element$iv2 : $this$forEach$iv2.entrySet()) {
            String p = (String) element$iv2.getKey();
            List owners = (List) element$iv2.getValue();
            err.invoke("包名 " + p + " 被多个 App 声明:" + CollectionsKt.joinToString$default(owners, null, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KnowledgeIndex.crossCheck$lambda$53$lambda$52((IndexEntry) obj);
                }
            }, 31, null));
        }
        Iterable list$iv$iv = sites.values();
        int $i$f$flatMap4 = 0;
        Collection destination$iv$iv9 = new ArrayList();
        Iterable<IndexEntry> $this$flatMapTo$iv$iv = list$iv$iv;
        for (IndexEntry s : $this$flatMapTo$iv$iv) {
            Iterable $this$map$iv2 = s.getDomains();
            Iterable $this$flatMap$iv3 = list$iv$iv;
            int $i$f$flatMap5 = $i$f$flatMap4;
            Iterable $this$flatMapTo$iv$iv2 = $this$flatMapTo$iv$iv;
            Collection destination$iv$iv10 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv2;
            for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                destination$iv$iv10.add(TuplesKt.to((String) item$iv$iv2, s));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            CollectionsKt.addAll(destination$iv$iv9, (List) destination$iv$iv10);
            list$iv$iv = $this$flatMap$iv3;
            $i$f$flatMap4 = $i$f$flatMap5;
            $this$flatMapTo$iv$iv = $this$flatMapTo$iv$iv2;
        }
        Iterable $this$groupBy$iv2 = (List) destination$iv$iv9;
        Map destination$iv$iv11 = new LinkedHashMap();
        for (Object element$iv$iv7 : $this$groupBy$iv2) {
            String str2 = (String) ((Pair) element$iv$iv7).getFirst();
            Object value$iv$iv$iv3 = destination$iv$iv11.get(str2);
            if (value$iv$iv$iv3 == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv11.put(str2, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv3;
            }
            ((List) answer$iv$iv$iv).add((IndexEntry) ((Pair) element$iv$iv7).getSecond());
            $this$groupBy$iv2 = $this$groupBy$iv2;
        }
        LinkedHashMap result$iv3 = new LinkedHashMap();
        for (Map.Entry entry$iv3 : destination$iv$iv11.entrySet()) {
            if (((List) entry$iv3.getValue()).size() > 1) {
                result$iv3.put(entry$iv3.getKey(), entry$iv3.getValue());
            }
        }
        LinkedHashMap $this$forEach$iv3 = result$iv3;
        for (Map.Entry element$iv3 : $this$forEach$iv3.entrySet()) {
            String d = (String) element$iv3.getKey();
            List owners2 = (List) element$iv3.getValue();
            err.invoke("域名 " + d + " 被多个站点声明:" + CollectionsKt.joinToString$default(owners2, null, null, null, 0, null, new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KnowledgeIndex.crossCheck$lambda$60$lambda$59((IndexEntry) obj);
                }
            }, 31, null));
        }
        Iterator<IndexEntry> it2 = entries.iterator();
        while (it2.hasNext()) {
            IndexEntry e = it2.next();
            Iterable $this$filter$iv3 = e.getSites();
            Collection destination$iv$iv12 = new ArrayList();
            for (Object element$iv$iv8 : $this$filter$iv3) {
                Iterator<IndexEntry> it3 = it2;
                if (!sites.containsKey((String) element$iv$iv8)) {
                    destination$iv$iv12.add(element$iv$iv8);
                }
                it2 = it3;
            }
            it2 = it2;
            Iterable $this$forEach$iv4 = (List) destination$iv$iv12;
            for (Object element$iv4 : $this$forEach$iv4) {
                err.invoke(crossCheck$where(e) + ": sites 里的 " + ((String) element$iv4) + " 不存在");
            }
            Iterable $this$forEach$iv5 = e.getApps();
            Iterable $this$filter$iv4 = $this$forEach$iv5;
            Collection destination$iv$iv13 = new ArrayList();
            for (Object element$iv$iv9 : $this$filter$iv4) {
                if (!apps.containsKey((String) element$iv$iv9)) {
                    destination$iv$iv13.add(element$iv$iv9);
                }
            }
            Iterable $this$forEach$iv6 = (List) destination$iv$iv13;
            for (Object element$iv5 : $this$forEach$iv6) {
                err.invoke(crossCheck$where(e) + ": apps 里的 " + ((String) element$iv5) + " 不存在");
            }
            if (Intrinsics.areEqual(e.getKind(), APP)) {
                Iterable $this$mapNotNull$iv = e.getSites();
                Collection destination$iv$iv14 = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                    IndexEntry indexEntry2 = (IndexEntry) sites.get((String) element$iv$iv$iv);
                    if (indexEntry2 != null) {
                        destination$iv$iv14.add(indexEntry2);
                    }
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                }
                Iterable $this$filter$iv5 = (List) destination$iv$iv14;
                Collection destination$iv$iv15 = new ArrayList();
                for (Object element$iv$iv10 : $this$filter$iv5) {
                    Map sites2 = sites;
                    Iterable $this$filter$iv6 = $this$filter$iv5;
                    if (!((IndexEntry) element$iv$iv10).getApps().contains(e.getName())) {
                        destination$iv$iv15.add(element$iv$iv10);
                    }
                    sites = sites2;
                    $this$filter$iv5 = $this$filter$iv6;
                }
                sites = sites;
                Iterable $this$forEach$iv7 = (List) destination$iv$iv15;
                int $i$f$forEach = 0;
                for (Object element$iv6 : $this$forEach$iv7) {
                    err.invoke(crossCheck$where((IndexEntry) element$iv6) + ": apps 里缺少 " + e.getName() + "(" + crossCheck$where(e) + " 关联了它)");
                    $this$forEach$iv7 = $this$forEach$iv7;
                    $i$f$forEach = $i$f$forEach;
                }
            } else {
                sites = sites;
            }
            if (Intrinsics.areEqual(e.getKind(), SITE)) {
                Iterable $this$mapNotNull$iv3 = e.getApps();
                Collection destination$iv$iv16 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                    Iterable $this$mapNotNull$iv4 = $this$mapNotNull$iv3;
                    IndexEntry indexEntry3 = (IndexEntry) apps.get((String) element$iv$iv$iv2);
                    if (indexEntry3 != null) {
                        destination$iv$iv16.add(indexEntry3);
                    }
                    $this$mapNotNull$iv3 = $this$mapNotNull$iv4;
                }
                Iterable $this$filter$iv7 = (List) destination$iv$iv16;
                Collection destination$iv$iv17 = new ArrayList();
                for (Object element$iv$iv11 : $this$filter$iv7) {
                    Map apps2 = apps;
                    Iterable $this$filter$iv8 = $this$filter$iv7;
                    if (!((IndexEntry) element$iv$iv11).getSites().contains(e.getName())) {
                        destination$iv$iv17.add(element$iv$iv11);
                    }
                    apps = apps2;
                    $this$filter$iv7 = $this$filter$iv8;
                }
                Map apps3 = apps;
                Iterable $this$forEach$iv8 = (List) destination$iv$iv17;
                for (Object element$iv7 : $this$forEach$iv8) {
                    err.invoke(crossCheck$where((IndexEntry) element$iv7) + ": sites 里缺少 " + e.getName() + "(" + crossCheck$where(e) + " 关联了它)");
                    $this$forEach$iv8 = $this$forEach$iv8;
                }
                apps = apps3;
            }
        }
        List<IndexEntry> $this$associateBy$iv3 = entries;
        int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
        Map destination$iv$iv18 = new LinkedHashMap(capacity$iv3);
        for (Object element$iv$iv12 : $this$associateBy$iv3) {
            IndexEntry it4 = (IndexEntry) element$iv$iv12;
            destination$iv$iv18.put(TuplesKt.to(it4.getKind(), it4.getName()), element$iv$iv12);
        }
        Map byKey = destination$iv$iv18;
        Iterator<IndexEntry> it5 = entries.iterator();
        while (it5.hasNext()) {
            IndexEntry e2 = it5.next();
            File dir = new File(root, crossCheck$where(e2));
            List listListOf = CollectionsKt.listOf(TuplesKt.to(fileOf(e2.getKind()), MapsKt.getValue(bodies, e2)));
            Iterable $this$filter$iv9 = e2.getFiles();
            int $i$f$filter = 0;
            Collection destination$iv$iv19 = new ArrayList();
            Iterable $this$filterTo$iv$iv = $this$filter$iv9;
            Iterator it6 = $this$filterTo$iv$iv.iterator();
            while (true) {
                it = it5;
                if (!it6.hasNext()) {
                    break;
                }
                Object element$iv$iv13 = it6.next();
                Iterable $this$filter$iv10 = $this$filter$iv9;
                int $i$f$filter2 = $i$f$filter;
                Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                if (StringsKt.endsWith$default((String) element$iv$iv13, ".md", false, 2, (Object) null)) {
                    destination$iv$iv19.add(element$iv$iv13);
                }
                it5 = it;
                $this$filter$iv9 = $this$filter$iv10;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
            }
            Iterable $this$map$iv3 = (List) destination$iv$iv19;
            int $i$f$map = 0;
            Collection destination$iv$iv20 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv3 : $this$map$iv3) {
                String it7 = (String) item$iv$iv3;
                destination$iv$iv20.add(TuplesKt.to(it7, FilesKt.readText$default(new File(dir, it7), null, 1, null)));
                $this$map$iv3 = $this$map$iv3;
                $i$f$map = $i$f$map;
            }
            List named = CollectionsKt.plus((Collection) listListOf, destination$iv$iv20);
            Iterator it8 = named.iterator();
            while (it8.hasNext()) {
                Pair pair = (Pair) it8.next();
                String file = (String) pair.component1();
                String text = (String) pair.component2();
                Iterator<String> it9 = StringsKt.lines(text).iterator();
                while (it9.hasNext()) {
                    String line = it9.next();
                    List texts = named;
                    List named2 = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(ENTRY_REF, line, 0, 2, null), new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KnowledgeIndex.crossCheck$lambda$74((MatchResult) obj);
                        }
                    }));
                    List $this$filter$iv11 = named2;
                    Collection destination$iv$iv21 = new ArrayList();
                    for (Object element$iv$iv14 : $this$filter$iv11) {
                        Iterator it10 = it8;
                        String text2 = text;
                        if (!byKey.containsKey((Pair) element$iv$iv14)) {
                            destination$iv$iv21.add(element$iv$iv14);
                        }
                        it8 = it10;
                        text = text2;
                    }
                    Iterator it11 = it8;
                    String text3 = text;
                    Iterable $this$forEach$iv9 = (List) destination$iv$iv21;
                    int $i$f$forEach2 = 0;
                    for (Object element$iv8 : $this$forEach$iv9) {
                        Pair pair2 = (Pair) element$iv8;
                        Iterable $this$forEach$iv10 = $this$forEach$iv9;
                        String k = (String) pair2.component1();
                        String n2 = (String) pair2.component2();
                        err.invoke(crossCheck$where(e2) + "/" + file + ": 提到的 " + k + ":" + n2 + " 不存在");
                        $i$f$forEach2 = $i$f$forEach2;
                        $this$forEach$iv9 = $this$forEach$iv10;
                        it9 = it9;
                    }
                    Iterator<String> it12 = it9;
                    Pair p0 = (Pair) CollectionsKt.singleOrNull(named2);
                    if (p0 == null || (indexEntry = (IndexEntry) byKey.get(p0)) == null) {
                        indexEntry = e2;
                    }
                    final IndexEntry target = indexEntry;
                    Sequence $this$forEach$iv11 = SequencesKt.filter(SequencesKt.map(Regex.findAll$default(REF, line, 0, 2, null), new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KnowledgeIndex.crossCheck$lambda$78((MatchResult) obj);
                        }
                    }), new Function1() { // from class: com.mibot.core.knowledge.KnowledgeIndex$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(KnowledgeIndex.crossCheck$lambda$79(root, target, (String) obj));
                        }
                    });
                    for (Object element$iv9 : $this$forEach$iv11) {
                        err.invoke(crossCheck$where(e2) + "/" + file + ": 附件 " + ((String) element$iv9) + " 不存在于 " + crossCheck$where(target));
                        byKey = byKey;
                    }
                    root = root;
                    named = texts;
                    it8 = it11;
                    text = text3;
                    it9 = it12;
                }
                root = root;
            }
            Map byKey2 = byKey;
            File it13 = new File(dir, "scripts/manifest.json");
            if (!it13.isFile()) {
                it13 = null;
            }
            if (it13 != null) {
                File mf2 = it13;
                Iterable $this$filter$iv12 = ScriptManifest.INSTANCE.parse(FilesKt.readText$default(mf2, null, 1, null));
                Collection destination$iv$iv22 = new ArrayList();
                for (Object element$iv$iv15 : $this$filter$iv12) {
                    ScriptEntry it14 = (ScriptEntry) element$iv$iv15;
                    if (it14.getRunnable()) {
                        mf = mf2;
                        z = new File(dir, it14.getFile()).isFile() ? false : true;
                        if (z) {
                            destination$iv$iv22.add(element$iv$iv15);
                        }
                        mf2 = mf;
                    } else {
                        mf = mf2;
                    }
                    if (z) {
                        destination$iv$iv22.add(element$iv$iv15);
                    }
                    mf2 = mf;
                }
                Iterable $this$forEach$iv12 = (List) destination$iv$iv22;
                for (Object element$iv10 : $this$forEach$iv12) {
                    err.invoke(crossCheck$where(e2) + ": 清单里标为可运行的 " + ((ScriptEntry) element$iv10).getFile() + " 不存在");
                }
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            it5 = it;
            byKey = byKey2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence crossCheck$lambda$42$lambda$41(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return crossCheck$where(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence crossCheck$lambda$53$lambda$52(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return crossCheck$where(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence crossCheck$lambda$60$lambda$59(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return crossCheck$where(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair crossCheck$lambda$74(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(it.getGroupValues().get(1), it.getGroupValues().get(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String crossCheck$lambda$78(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean crossCheck$lambda$79(File $root, IndexEntry $target, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !new File(new File($root, crossCheck$where($target)), it).exists();
    }

    @JvmStatic
    public static final void main(String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Result r = INSTANCE.build(new File(args[0]));
        if (!r.getErrors().isEmpty()) {
            System.err.println("内置知识校验没通过(" + r.getErrors().size() + " 处):");
            Iterable $this$forEach$iv = r.getErrors();
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                System.err.println("  " + it);
            }
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        File $this$main_u24lambda_u2486 = new File(args[1]);
        $this$main_u24lambda_u2486.getParentFile().mkdirs();
        FilesKt.writeText$default($this$main_u24lambda_u2486, INSTANCE.encode(r.getEntries()), null, 2, null);
        final Iterable $this$groupingBy$iv = r.getEntries();
        System.out.println((Object) ("knowledge index: " + GroupingKt.eachCount(new Grouping<IndexEntry, String>() { // from class: com.mibot.core.knowledge.KnowledgeIndex$main$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<IndexEntry> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(IndexEntry element) {
                IndexEntry it2 = element;
                return it2.getKind();
            }
        })));
    }
}
