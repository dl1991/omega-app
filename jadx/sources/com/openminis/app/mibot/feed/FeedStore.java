package com.openminis.app.mibot.feed;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: FeedStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J8\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001cJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0015J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\u0012J$\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00152\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0$H\u0002J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010'\u001a\u00020\u0003H\u0002J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0016\u0010)\u001a\u00020\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006+"}, d2 = {"Lcom/openminis/app/mibot/feed/FeedStore;", "", "dir", "Ljava/io/File;", "maxEntries", "", "<init>", "(Ljava/io/File;I)V", "lock", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/feed/FeedEntry;", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "refresh", "", "add", "kind", "", ChatSearchUnits.TITLE, ChatSearchUnits.BODY, "sourceRef", MainScreenWatch.KEY_NOW, "", "setLiked", "", "id", "liked", "toggleLike", "delete", "clear", "mutate", "f", "Lkotlin/Function1;", "cap", "list", "file", "read", "write", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeedStore {
    public static final int DEFAULT_MAX = 300;
    public static final String FILE_NAME = "feed.json";
    public static final int MAX_BODY = 4000;
    public static final int MAX_TITLE = 120;
    private final MutableStateFlow<List<FeedEntry>> _entries;
    private final File dir;
    private final StateFlow<List<FeedEntry>> entries;
    private final Object lock;
    private final int maxEntries;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.mibot.feed.FeedStore$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeedStore.JSON$lambda$15((JsonBuilder) obj);
        }
    }, 1, null);

    public FeedStore(File dir, int maxEntries) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.maxEntries = maxEntries;
        this.lock = new Object();
        this._entries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.entries = FlowKt.asStateFlow(this._entries);
        refresh();
    }

    public /* synthetic */ FeedStore(File file, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 300 : i);
    }

    public final StateFlow<List<FeedEntry>> getEntries() {
        return this.entries;
    }

    public final void refresh() {
        synchronized (this.lock) {
            this._entries.setValue(INSTANCE.sorted(read()));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final FeedEntry add(String kind, String title, String body, String sourceRef, long now) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        String t = StringsKt.take(StringsKt.trim((CharSequence) title).toString(), 120);
        if (t.length() == 0) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.trim((CharSequence) kind).toString();
        if (string2.length() == 0) {
            string2 = FeedKind.PLUGIN_EVENT;
        }
        FeedEntry e = new FeedEntry(string, string2, t, StringsKt.take(StringsKt.trim((CharSequence) body).toString(), 4000), now, false, sourceRef != null ? StringsKt.take(sourceRef, 200) : null, 32, (DefaultConstructorMarker) null);
        synchronized (this.lock) {
            write(cap(CollectionsKt.plus((Collection<? extends FeedEntry>) read(), e)));
            Unit unit = Unit.INSTANCE;
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FeedEntry setLiked$lambda$3(boolean $liked, FeedEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((95 & 1) != 0 ? it.id : null, (95 & 2) != 0 ? it.kind : null, (95 & 4) != 0 ? it.title : null, (95 & 8) != 0 ? it.body : null, (95 & 16) != 0 ? it.ts : 0L, (95 & 32) != 0 ? it.liked : $liked, (95 & 64) != 0 ? it.sourceRef : null);
    }

    public final boolean setLiked(String id, final boolean liked) {
        Intrinsics.checkNotNullParameter(id, "id");
        return mutate(id, new Function1() { // from class: com.openminis.app.mibot.feed.FeedStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedStore.setLiked$lambda$3(liked, (FeedEntry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FeedEntry toggleLike$lambda$4(FeedEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((95 & 1) != 0 ? it.id : null, (95 & 2) != 0 ? it.kind : null, (95 & 4) != 0 ? it.title : null, (95 & 8) != 0 ? it.body : null, (95 & 16) != 0 ? it.ts : 0L, (95 & 32) != 0 ? it.liked : !it.getLiked(), (95 & 64) != 0 ? it.sourceRef : null);
    }

    public final boolean toggleLike(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return mutate(id, new Function1() { // from class: com.openminis.app.mibot.feed.FeedStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedStore.toggleLike$lambda$4((FeedEntry) obj);
            }
        });
    }

    public final boolean delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            List<FeedEntry> list = read();
            List<FeedEntry> $this$filterNot$iv = list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                FeedEntry it = (FeedEntry) element$iv$iv;
                if (!Intrinsics.areEqual(it.getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List next = (List) destination$iv$iv;
            if (next.size() == list.size()) {
                return false;
            }
            write(next);
            return true;
        }
    }

    public final void clear() {
        synchronized (this.lock) {
            write(CollectionsKt.emptyList());
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean mutate(String id, Function1<? super FeedEntry, FeedEntry> f) throws Throwable {
        boolean z;
        synchronized (this.lock) {
            try {
                Iterable iterable = read();
                Iterable $this$none$iv = iterable;
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            if (Intrinsics.areEqual(((FeedEntry) element$iv).getId(), id)) {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = true;
                }
                if (z) {
                    return false;
                }
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    FeedEntry it2 = (FeedEntry) item$iv$iv;
                    if (Intrinsics.areEqual(it2.getId(), id)) {
                        try {
                            it2 = f.invoke(it2);
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    destination$iv$iv.add(it2);
                }
                write((List) destination$iv$iv);
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
            throw th;
        }
    }

    private final List<FeedEntry> cap(List<FeedEntry> list) {
        if (list.size() <= this.maxEntries) {
            return list;
        }
        int excess = list.size() - this.maxEntries;
        HashSet drop = new HashSet();
        List<FeedEntry> $this$sortedBy$iv = list;
        for (FeedEntry e : CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.mibot.feed.FeedStore$cap$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FeedEntry it = (FeedEntry) t;
                FeedEntry it2 = (FeedEntry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getTs()), Long.valueOf(it2.getTs()));
            }
        })) {
            if (excess == 0) {
                break;
            }
            if (!e.getLiked()) {
                drop.add(e.getId());
                excess--;
            }
        }
        List<FeedEntry> $this$sortedBy$iv2 = list;
        for (FeedEntry e2 : CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.openminis.app.mibot.feed.FeedStore$cap$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FeedEntry it = (FeedEntry) t;
                FeedEntry it2 = (FeedEntry) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getTs()), Long.valueOf(it2.getTs()));
            }
        })) {
            if (excess == 0) {
                break;
            }
            if (!drop.contains(e2.getId())) {
                drop.add(e2.getId());
                excess--;
            }
        }
        List<FeedEntry> $this$filterNot$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            FeedEntry it = (FeedEntry) element$iv$iv;
            if (!drop.contains(it.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    private final File file() {
        return new File(this.dir, FILE_NAME);
    }

    private final List<FeedEntry> read() {
        Object objM13175constructorimpl;
        File f = file();
        if (!f.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FeedStore feedStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl(((FeedFile) JSON.decodeFromString(FeedFile.INSTANCE.serializer(), FilesKt.readText$default(f, null, 1, null))).getEntries());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        return (List) objM13175constructorimpl;
    }

    private final void write(List<FeedEntry> list) {
        this.dir.mkdirs();
        File target = file();
        File tmp = new File(this.dir, "feed.json.tmp");
        FilesKt.writeText$default(tmp, JSON.encodeToString(FeedFile.INSTANCE.serializer(), new FeedFile(0, INSTANCE.sorted(list), 1, (DefaultConstructorMarker) null)), null, 2, null);
        if (!tmp.renameTo(target)) {
            target.delete();
            if (!tmp.renameTo(target)) {
                throw new IllegalStateException("could not write feed.json".toString());
            }
        }
        this._entries.setValue(INSTANCE.sorted(list));
    }

    /* JADX INFO: compiled from: FeedStore.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u001e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mibot/feed/FeedStore$Companion;", "", "<init>", "()V", "FILE_NAME", "", "DEFAULT_MAX", "", "MAX_TITLE", "MAX_BODY", "JSON", "Lkotlinx/serialization/json/Json;", "getJSON", "()Lkotlinx/serialization/json/Json;", "sorted", "", "Lcom/openminis/app/mibot/feed/FeedEntry;", "l", "relativeTime", "ts", "", MainScreenWatch.KEY_NOW, "zh", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json getJSON() {
            return FeedStore.JSON;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<FeedEntry> sorted(List<FeedEntry> l) {
            List<FeedEntry> $this$sortedByDescending$iv = l;
            return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.mibot.feed.FeedStore$Companion$sorted$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    FeedEntry it = (FeedEntry) t2;
                    FeedEntry it2 = (FeedEntry) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getTs()), Long.valueOf(it2.getTs()));
                }
            });
        }

        public final String relativeTime(long ts, long now, boolean zh) {
            StringBuilder sb;
            StringBuilder sbAppend;
            String str;
            StringBuilder sb2;
            StringBuilder sbAppend2;
            String str2;
            long d = RangesKt.coerceAtLeast(now - ts, 0L);
            long min = d / ((long) 60000);
            if (min < 1) {
                return zh ? "刚刚" : "just now";
            }
            if (min < 60) {
                if (zh) {
                    sb2 = new StringBuilder();
                    sbAppend2 = sb2.append(min);
                    str2 = " 分钟前";
                } else {
                    sb2 = new StringBuilder();
                    sbAppend2 = sb2.append(min);
                    str2 = "m ago";
                }
                return sbAppend2.append(str2).toString();
            }
            if (min >= 1440) {
                if (min < 2880) {
                    return zh ? "昨天" : "yesterday";
                }
                String str3 = new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(ts));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            }
            long j = min / ((long) 60);
            if (zh) {
                sb = new StringBuilder();
                sbAppend = sb.append(j);
                str = " 小时前";
            } else {
                sb = new StringBuilder();
                sbAppend = sb.append(j);
                str = "h ago";
            }
            return sbAppend.append(str).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$15(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
