package com.mibot.cap.web;

import com.mibot.core.cap.web.WebUrlPolicy;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SiteRegistry.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\n\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u0013J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fJ\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002J\b\u0010)\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/mibot/cap/web/SiteRegistry;", "", "dir", "Ljava/io/File;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "file", "sites", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/cap/web/SiteEntry;", "Lkotlin/collections/LinkedHashMap;", "corrupt", "", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "visited", "", "host", "loginObserved", "state", "Lcom/mibot/cap/web/LoginState;", "challenged", "kind", "challengedSites", "", "markLoggedIn", "list", "remove", "clear", "sorted", "publish", "load", "save", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteRegistry {
    public static final long CHALLENGE_REFRESH_MS = 600000;
    public static final long CHALLENGE_TTL_MS = 604800000;
    private static final String FILE = "sites.json";
    private final MutableStateFlow<List<SiteEntry>> _entries;
    private final Function0<Long> clock;
    private boolean corrupt;
    private final File dir;
    private final StateFlow<List<SiteEntry>> entries;
    private final File file;
    private final LinkedHashMap<String, SiteEntry> sites;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> CHALLENGE_KINDS = SetsKt.setOf((Object[]) new String[]{"captcha", "access_blocked"});

    /* JADX INFO: compiled from: SiteRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginState.values().length];
            try {
                iArr[LoginState.SignedIn.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[LoginState.SignedOut.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[LoginState.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mibot.cap.web.SiteRegistry$1, reason: invalid class name */
    /* JADX INFO: compiled from: SiteRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public SiteRegistry(File dir, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.dir = dir;
        this.clock = clock;
        this.file = new File(this.dir, FILE);
        this.sites = new LinkedHashMap<>();
        this._entries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.entries = FlowKt.asStateFlow(this._entries);
        load();
        publish();
    }

    public /* synthetic */ SiteRegistry(File file, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final StateFlow<List<SiteEntry>> getEntries() {
        return this.entries;
    }

    public final synchronized void visited(String host) {
        SiteEntry siteEntry;
        Intrinsics.checkNotNullParameter(host, "host");
        String h = INSTANCE.normalize(host);
        if (h == null) {
            return;
        }
        LinkedHashMap<String, SiteEntry> linkedHashMap = this.sites;
        SiteEntry siteEntry2 = this.sites.get(h);
        if (siteEntry2 == null || (siteEntry = SiteEntry.copy$default(siteEntry2, null, this.clock.invoke().longValue(), false, null, null, 29, null)) == null) {
            siteEntry = new SiteEntry(h, this.clock.invoke().longValue(), false, null, null, 24, null);
        }
        linkedHashMap.put(h, siteEntry);
        save();
    }

    public final synchronized boolean loginObserved(String host, LoginState state) {
        boolean z;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        String h = INSTANCE.normalize(host);
        if (h == null) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
                z = true;
                break;
            case 2:
                z = false;
                break;
            case 3:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
        boolean want = z;
        SiteEntry cur = this.sites.get(h);
        if ((cur != null ? cur.getLoggedInByUser() : false) == want) {
            return false;
        }
        this.sites.put(h, SiteEntry.copy$default(cur == null ? new SiteEntry(h, this.clock.invoke().longValue(), false, null, null, 24, null) : cur, null, 0L, want, null, null, 27, null));
        save();
        return true;
    }

    public final synchronized void challenged(String host, String kind) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(kind, "kind");
        String h = INSTANCE.normalize(host);
        if (h == null) {
            return;
        }
        SiteEntry cur = this.sites.get(h);
        if (Intrinsics.areEqual(cur != null ? cur.getChallenge() : null, kind)) {
            Long challengedAtMs = cur.getChallengedAtMs();
            boolean z = false;
            if (challengedAtMs != null) {
                long it = challengedAtMs.longValue();
                if ((this.clock.invoke().longValue() - it < 600000 ? 1 : 0) == 1) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
        }
        this.sites.put(h, SiteEntry.copy$default(cur == null ? new SiteEntry(h, this.clock.invoke().longValue(), false, null, null, 24, null) : cur, null, 0L, false, this.clock.invoke(), kind, 7, null));
        save();
    }

    public final synchronized Set<String> challengedSites() {
        Collection destination$iv$iv;
        long now = this.clock.invoke().longValue();
        Iterable iterableValues = this.sites.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SiteEntry it = (SiteEntry) element$iv$iv;
            if (it.challenged(now)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SiteEntry it2 = (SiteEntry) item$iv$iv;
            destination$iv$iv.add(it2.getHost());
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    public final synchronized void markLoggedIn(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String h = INSTANCE.normalize(host);
        if (h == null) {
            return;
        }
        LinkedHashMap<String, SiteEntry> linkedHashMap = this.sites;
        SiteEntry siteEntry = this.sites.get(h);
        if (siteEntry == null) {
            siteEntry = new SiteEntry(h, this.clock.invoke().longValue(), false, null, null, 24, null);
        }
        linkedHashMap.put(h, SiteEntry.copy$default(siteEntry, null, 0L, true, null, null, 27, null));
        save();
    }

    public final synchronized List<SiteEntry> list() {
        return sorted();
    }

    public final synchronized void remove(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String h = INSTANCE.normalize(host);
        if (h == null) {
            return;
        }
        if (this.sites.remove(h) != null) {
            save();
        }
    }

    public final synchronized void clear() {
        this.sites.clear();
        save();
    }

    private final List<SiteEntry> sorted() {
        Collection<SiteEntry> collectionValues = this.sites.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        final Comparator comparator = new Comparator() { // from class: com.mibot.cap.web.SiteRegistry$sorted$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SiteEntry it = (SiteEntry) t2;
                Boolean boolValueOf = Boolean.valueOf(it.getLoggedInByUser());
                SiteEntry it2 = (SiteEntry) t;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it2.getLoggedInByUser()));
            }
        };
        return CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.mibot.cap.web.SiteRegistry$sorted$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                SiteEntry it = (SiteEntry) t2;
                Long lValueOf = Long.valueOf(it.getLastVisitMs());
                SiteEntry it2 = (SiteEntry) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it2.getLastVisitMs()));
            }
        });
    }

    private final void publish() {
        this._entries.setValue(sorted());
    }

    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    private final void load() {
        List list;
        Iterable $this$mapNotNull$iv;
        SiteEntry siteEntry;
        String p0;
        String host;
        String content;
        Long longOrNull;
        if (this.file.isFile()) {
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
                Iterable iterable = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
                if (iterable != null) {
                    Iterable $this$mapNotNull$iv2 = iterable;
                    int $i$f$mapNotNull = 0;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                        JsonElement e = (JsonElement) element$iv$iv$iv;
                        JsonObject o = e instanceof JsonObject ? (JsonObject) e : null;
                        if (o == null) {
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            $i$f$mapNotNull = $i$f$mapNotNull;
                            siteEntry = null;
                        } else {
                            Object obj = o.get((Object) "host");
                            $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            JsonPrimitive it = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                            if (it == null) {
                                siteEntry = null;
                            } else {
                                if (!it.getIsString()) {
                                    it = null;
                                }
                                if (it == null || (p0 = it.getContent()) == null || (host = INSTANCE.normalize(p0)) == null) {
                                    siteEntry = null;
                                } else {
                                    Object obj2 = o.get((Object) "lastVisitMs");
                                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                    long jLongValue = (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) ? 0L : longOrNull.longValue();
                                    Object obj3 = o.get((Object) "loggedIn");
                                    JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                    boolean zAreEqual = jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true) : false;
                                    Object obj4 = o.get((Object) "challengedAt");
                                    JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                    Long longOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getLongOrNull(jsonPrimitive3) : null;
                                    Object obj5 = o.get((Object) "challenge");
                                    JsonPrimitive it2 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                    if (it2 == null) {
                                        content = null;
                                    } else {
                                        if (!it2.getIsString()) {
                                            it2 = null;
                                        }
                                        if (it2 != null) {
                                            content = it2.getContent();
                                        } else {
                                            content = null;
                                        }
                                    }
                                    siteEntry = new SiteEntry(host, jLongValue, zAreEqual, longOrNull2, content);
                                }
                            }
                        }
                        if (siteEntry != null) {
                            destination$iv$iv.add(siteEntry);
                        }
                        $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                        $i$f$mapNotNull = $i$f$mapNotNull;
                    }
                    list = (List) destination$iv$iv;
                } else {
                    list = null;
                }
            } catch (SerializationException e2) {
                list = null;
            }
            List parsed = list;
            if (parsed == null) {
                this.corrupt = true;
                return;
            }
            List $this$forEach$iv = parsed;
            for (Object element$iv : $this$forEach$iv) {
                SiteEntry it3 = (SiteEntry) element$iv;
                this.sites.put(it3.getHost(), it3);
            }
        }
    }

    private final void save() {
        this.dir.mkdirs();
        if (this.corrupt) {
            this.file.renameTo(new File(this.dir, "sites.json.corrupt-" + this.clock.invoke()));
            this.corrupt = false;
        }
        Iterable iterableValues = this.sites.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$map$iv = iterableValues;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SiteEntry it = (SiteEntry) item$iv$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "host", it.getHost());
            JsonElementBuildersKt.put(builder$iv, "lastVisitMs", Long.valueOf(it.getLastVisitMs()));
            JsonElementBuildersKt.put(builder$iv, "loggedIn", Boolean.valueOf(it.getLoggedInByUser()));
            Long challengedAtMs = it.getChallengedAtMs();
            if (challengedAtMs != null) {
                long t = challengedAtMs.longValue();
                JsonElementBuildersKt.put(builder$iv, "challengedAt", Long.valueOf(t));
            }
            String k = it.getChallenge();
            if (k != null) {
                JsonElementBuildersKt.put(builder$iv, "challenge", k);
            }
            destination$iv$iv.add(builder$iv.build());
            $i$f$map = $i$f$map;
            $this$map$iv = $this$map$iv;
        }
        String json = new JsonArray((List) destination$iv$iv).toString();
        File tmp = new File(this.dir, "sites.json.tmp");
        FilesKt.writeText$default(tmp, json, null, 2, null);
        if (!tmp.renameTo(this.file)) {
            FilesKt.writeText$default(this.file, json, null, 2, null);
            tmp.delete();
        }
        publish();
    }

    /* JADX INFO: compiled from: SiteRegistry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/web/SiteRegistry$Companion;", "", "<init>", "()V", "CHALLENGE_TTL_MS", "", "CHALLENGE_REFRESH_MS", "CHALLENGE_KINDS", "", "", "getCHALLENGE_KINDS", "()Ljava/util/Set;", "FILE", "normalize", "raw", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getCHALLENGE_KINDS() {
            return SiteRegistry.CHALLENGE_KINDS;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String normalize(String raw) {
            String s = StringsKt.trim((CharSequence) raw).toString();
            boolean z = true;
            if (s.length() == 0) {
                return null;
            }
            String h = WebUrlPolicy.INSTANCE.host(StringsKt.contains$default((CharSequence) s, (CharSequence) "://", false, 2, (Object) null) ? s : "https://" + s);
            if (h == null) {
                return null;
            }
            String $this$none$iv = h;
            for (int i = 0; i < $this$none$iv.length(); i++) {
                char element$iv = $this$none$iv.charAt(i);
                if (CharsKt.isWhitespace(element$iv)) {
                    z = false;
                    break;
                }
            }
            if (z) {
                return h;
            }
            return null;
        }
    }
}
