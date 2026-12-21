package com.openminis.app.browser;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserHistory.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u0011\u001a\u00020\fJ\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u0013J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000fJ\u0006\u0010\u0015\u001a\u00020\nJ\b\u0010\u0016\u001a\u00020\nH\u0002J\b\u0010\u0017\u001a\u00020\nH\u0002J\b\u0010\u0018\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/browser/BrowserHistoryStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "entries", "", "Lcom/openminis/app/browser/BrowserHistoryStore$Entry;", "record", "", ImagesContract.URL, "", ChatSearchUnits.TITLE, "getEntries", "", "search", SearchIntents.EXTRA_QUERY, "groupedByDay", "", "uniqueDomains", "clear", "pruneOld", "save", "load", "Companion", "Entry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserHistoryStore {
    private static final String FILENAME = "browser_history.json";
    private static final long MAX_AGE_MS = 604800000;
    private static final String TAG = "BrowserHistory";
    private static volatile BrowserHistoryStore instance;
    private final Context context;
    private final List<Entry> entries;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ BrowserHistoryStore(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private BrowserHistoryStore(Context context) {
        this.context = context;
        this.entries = new ArrayList();
        load();
    }

    /* JADX INFO: compiled from: BrowserHistory.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/browser/BrowserHistoryStore$Companion;", "", "<init>", "()V", "TAG", "", "MAX_AGE_MS", "", "FILENAME", "instance", "Lcom/openminis/app/browser/BrowserHistoryStore;", "getInstance", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BrowserHistoryStore getInstance(Context context) {
            BrowserHistoryStore it;
            Intrinsics.checkNotNullParameter(context, "context");
            BrowserHistoryStore browserHistoryStore = BrowserHistoryStore.instance;
            if (browserHistoryStore != null) {
                return browserHistoryStore;
            }
            synchronized (this) {
                it = BrowserHistoryStore.instance;
                if (it == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    it = new BrowserHistoryStore(applicationContext, null);
                    Companion companion = BrowserHistoryStore.INSTANCE;
                    BrowserHistoryStore.instance = it;
                }
            }
            return it;
        }
    }

    /* JADX INFO: compiled from: BrowserHistory.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/browser/BrowserHistoryStore$Entry;", "", "id", "", ImagesContract.URL, ChatSearchUnits.TITLE, "timestamp", "", "domain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "getTitle", "getTimestamp", "()J", "getDomain", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final String domain;
        private final String id;
        private final long timestamp;
        private final String title;
        private final String url;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, String str3, long j, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.id;
            }
            if ((i & 2) != 0) {
                str2 = entry.url;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = entry.title;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                j = entry.timestamp;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                str4 = entry.domain;
            }
            return entry.copy(str, str5, str6, j2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        public final Entry copy(String id, String url, String title, long timestamp, String domain) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(domain, "domain");
            return new Entry(id, url, title, timestamp, domain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.id, entry.id) && Intrinsics.areEqual(this.url, entry.url) && Intrinsics.areEqual(this.title, entry.title) && this.timestamp == entry.timestamp && Intrinsics.areEqual(this.domain, entry.domain);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.url.hashCode()) * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.domain.hashCode();
        }

        public String toString() {
            return "Entry(id=" + this.id + ", url=" + this.url + ", title=" + this.title + ", timestamp=" + this.timestamp + ", domain=" + this.domain + ")";
        }

        public Entry(String id, String url, String title, long timestamp, String domain) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(domain, "domain");
            this.id = id;
            this.url = url;
            this.title = title;
            this.timestamp = timestamp;
            this.domain = domain;
        }

        public /* synthetic */ Entry(String str, String str2, String str3, long j, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, (i & 8) != 0 ? System.currentTimeMillis() : j, (i & 16) != 0 ? BrowserHistoryKt.extractDomain(str2) : str4);
        }

        public final String getId() {
            return this.id;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getTitle() {
            return this.title;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getDomain() {
            return this.domain;
        }
    }

    public final void record(String url, String title) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        if (url.length() == 0) {
            return;
        }
        Entry entry = (Entry) CollectionsKt.lastOrNull((List) this.entries);
        if (Intrinsics.areEqual(entry != null ? entry.getUrl() : null, url)) {
            return;
        }
        this.entries.add(new Entry(null, url, title, 0L, null, 25, null));
        pruneOld();
        save();
    }

    public final List<Entry> getEntries() {
        Iterable $this$sortedByDescending$iv = this.entries;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.browser.BrowserHistoryStore$getEntries$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                BrowserHistoryStore.Entry it = (BrowserHistoryStore.Entry) t2;
                BrowserHistoryStore.Entry it2 = (BrowserHistoryStore.Entry) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.getTimestamp()), Long.valueOf(it2.getTimestamp()));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0075  */
    public final List<Entry> search(String query) {
        boolean z;
        Intrinsics.checkNotNullParameter(query, "query");
        if (StringsKt.isBlank(query)) {
            return getEntries();
        }
        String q = query.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        Iterable $this$filter$iv = this.entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Entry it = (Entry) element$iv$iv;
            String lowerCase = it.getTitle().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                String lowerCase2 = it.getUrl().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                z = StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null);
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.browser.BrowserHistoryStore$search$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                BrowserHistoryStore.Entry it2 = (BrowserHistoryStore.Entry) t2;
                BrowserHistoryStore.Entry it3 = (BrowserHistoryStore.Entry) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getTimestamp()), Long.valueOf(it3.getTimestamp()));
            }
        });
    }

    public final Map<String, List<Entry>> groupedByDay() {
        String str;
        Object answer$iv$iv$iv;
        Calendar cal = Calendar.getInstance();
        Calendar today = Calendar.getInstance();
        Calendar yesterday = Calendar.getInstance();
        int i = 6;
        yesterday.add(6, -1);
        Iterable $this$groupBy$iv = getEntries();
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            Entry entry = (Entry) element$iv$iv;
            cal.setTimeInMillis(entry.getTimestamp());
            if (cal.get(1) == today.get(1) && cal.get(i) == today.get(i)) {
                str = "Today";
            } else if (cal.get(1) == yesterday.get(1) && cal.get(i) == yesterday.get(i)) {
                str = "Yesterday";
            } else {
                int month = cal.get(2) + 1;
                int day = cal.get(5);
                str = month + "/" + day;
            }
            String str2 = str;
            Object value$iv$iv$iv = destination$iv$iv.get(str2);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(str2, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
            i = 6;
        }
        return destination$iv$iv;
    }

    public final List<String> uniqueDomains() {
        Iterable $this$map$iv = this.entries;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Entry it = (Entry) item$iv$iv;
            destination$iv$iv.add(it.getDomain());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.sorted(CollectionsKt.distinct((List) destination$iv$iv2));
    }

    public final void clear() {
        this.entries.clear();
        save();
    }

    private final void pruneOld() {
        final long cutoff = System.currentTimeMillis() - 604800000;
        CollectionsKt.removeAll((List) this.entries, new Function1() { // from class: com.openminis.app.browser.BrowserHistoryStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrowserHistoryStore.pruneOld$lambda$7(cutoff, (BrowserHistoryStore.Entry) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pruneOld$lambda$7(long $cutoff, Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTimestamp() < $cutoff;
    }

    private final void save() {
        try {
            File file = new File(this.context.getFilesDir(), FILENAME);
            JSONArray array = new JSONArray();
            for (Entry entry : this.entries) {
                JSONObject obj = new JSONObject();
                obj.put("id", entry.getId());
                obj.put(ImagesContract.URL, entry.getUrl());
                obj.put(ChatSearchUnits.TITLE, entry.getTitle());
                obj.put("timestamp", entry.getTimestamp());
                obj.put("domain", entry.getDomain());
                array.put(obj);
            }
            String string = array.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, null, 2, null);
        } catch (Exception e) {
            Log.w(TAG, "Failed to save history: " + e.getMessage());
        }
    }

    private final void load() {
        String str = "";
        try {
            File file = new File(this.context.getFilesDir(), FILENAME);
            if (file.exists()) {
                JSONArray array = new JSONArray(FilesKt.readText$default(file, null, 1, null));
                int i = 0;
                int length = array.length();
                while (i < length) {
                    JSONObject obj = array.getJSONObject(i);
                    List<Entry> list = this.entries;
                    String strOptString = obj.optString("id", UUID.randomUUID().toString());
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = obj.optString(ImagesContract.URL, str);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = obj.optString(ChatSearchUnits.TITLE, str);
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    long jOptLong = obj.optLong("timestamp", 0L);
                    String strOptString4 = obj.optString("domain", str);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    list.add(new Entry(strOptString, strOptString2, strOptString3, jOptLong, strOptString4));
                    i++;
                    str = str;
                }
                pruneOld();
            }
        } catch (Exception e) {
            Log.w(TAG, "Failed to load history: " + e.getMessage());
        }
    }
}
