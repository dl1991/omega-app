package com.openminis.app.backup.remote;

import androidx.autofill.HintConstants;
import com.openminis.app.logging.AppLogger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: RcloneBrowser.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBrowser;", "", "<init>", "()V", "TAG", "", "parseModTime", "", "s", "(Ljava/lang/String;)Ljava/lang/Long;", "TIME_PATTERNS", "", "listDirectories", "Lcom/openminis/app/backup/remote/RcloneBrowser$Entry;", "remote", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "path", "createFolder", "parentPath", HintConstants.AUTOFILL_HINT_NAME, "testConnection", "", "Entry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneBrowser {
    private static final String TAG = "Rclone";
    public static final RcloneBrowser INSTANCE = new RcloneBrowser();
    private static final List<String> TIME_PATTERNS = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSSXXX", "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", "yyyy-MM-dd'T'HH:mm:ssXXX"});
    public static final int $stable = 8;

    private RcloneBrowser() {
    }

    /* JADX INFO: compiled from: RcloneBrowser.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBrowser$Entry;", "", HintConstants.AUTOFILL_HINT_NAME, "", "path", "isDir", "", "modified", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)V", "getName", "()Ljava/lang/String;", "getPath", "()Z", "getModified", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)Lcom/openminis/app/backup/remote/RcloneBrowser$Entry;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        public static final int $stable = 0;
        private final boolean isDir;
        private final Long modified;
        private final String name;
        private final String path;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, boolean z, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.name;
            }
            if ((i & 2) != 0) {
                str2 = entry.path;
            }
            if ((i & 4) != 0) {
                z = entry.isDir;
            }
            if ((i & 8) != 0) {
                l = entry.modified;
            }
            return entry.copy(str, str2, z, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsDir() {
            return this.isDir;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getModified() {
            return this.modified;
        }

        public final Entry copy(String name, String path, boolean isDir, Long modified) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(path, "path");
            return new Entry(name, path, isDir, modified);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.name, entry.name) && Intrinsics.areEqual(this.path, entry.path) && this.isDir == entry.isDir && Intrinsics.areEqual(this.modified, entry.modified);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.isDir)) * 31) + (this.modified == null ? 0 : this.modified.hashCode());
        }

        public String toString() {
            return "Entry(name=" + this.name + ", path=" + this.path + ", isDir=" + this.isDir + ", modified=" + this.modified + ")";
        }

        public Entry(String name, String path, boolean isDir, Long modified) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(path, "path");
            this.name = name;
            this.path = path;
            this.isDir = isDir;
            this.modified = modified;
        }

        public /* synthetic */ Entry(String str, String str2, boolean z, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, z, (i & 8) != 0 ? null : l);
        }

        public final String getName() {
            return this.name;
        }

        public final String getPath() {
            return this.path;
        }

        public final boolean isDir() {
            return this.isDir;
        }

        public final Long getModified() {
            return this.modified;
        }
    }

    public final Long parseModTime(String s) {
        String str = s;
        Long lValueOf = null;
        if ((str == null || str.length() == 0) || StringsKt.startsWith$default(s, "0001-01-01", false, 2, (Object) null)) {
            return null;
        }
        for (String pattern : TIME_PATTERNS) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RcloneBrowser rcloneBrowser = this;
                SimpleDateFormat f = new SimpleDateFormat(pattern, Locale.US);
                f.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date date = f.parse(s);
                if (date != null) {
                    lValueOf = Long.valueOf(date.getTime());
                }
                return lValueOf;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        return lValueOf;
    }

    public final List<Entry> listDirectories(RcloneRemoteStore.Remote remote, String path) {
        JSONObject resp;
        Entry entry;
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject resp2 = RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", path), TuplesKt.to("opt", MapsKt.mapOf(TuplesKt.to("dirsOnly", true)))));
        JSONArray arr = resp2.optJSONArray("list");
        if (arr == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr.optJSONObject(element$iv$iv$iv);
            if (o == null) {
                resp = resp2;
                entry = null;
            } else {
                resp = resp2;
                if (o.optBoolean("IsDir")) {
                    String strOptString = o.optString("Name");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = o.optString("Path");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    entry = new Entry(strOptString, strOptString2, true, INSTANCE.parseModTime(o.optString("ModTime")));
                } else {
                    entry = null;
                }
            }
            if (entry != null) {
                destination$iv$iv.add(entry);
            }
            resp2 = resp;
            arr = arr;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.backup.remote.RcloneBrowser$listDirectories$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                RcloneBrowser.Entry it2 = (RcloneBrowser.Entry) t;
                String lowerCase = it2.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                RcloneBrowser.Entry it3 = (RcloneBrowser.Entry) t2;
                String lowerCase2 = it3.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    public final String createFolder(RcloneRemoteStore.Remote remote, String parentPath, String name) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(parentPath, "parentPath");
        Intrinsics.checkNotNullParameter(name, "name");
        String clean = StringsKt.trim(StringsKt.trim((CharSequence) name).toString(), IOUtils.DIR_SEPARATOR_UNIX);
        if (!(clean.length() > 0)) {
            throw new IllegalArgumentException("Folder name is empty.".toString());
        }
        String full = parentPath.length() == 0 ? clean : StringsKt.trimEnd(parentPath, IOUtils.DIR_SEPARATOR_UNIX) + "/" + clean;
        RcloneBridge.INSTANCE.rpc("operations/mkdir", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", full)));
        AppLogger.INSTANCE.info(TAG, "[Rclone] created folder: " + full + " on " + remote.getName());
        return full;
    }

    public final void testConnection(RcloneRemoteStore.Remote remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        RcloneBridge.INSTANCE.rpc("operations/list", MapsKt.mapOf(TuplesKt.to("fs", remote.getFsSpec()), TuplesKt.to("remote", ""), TuplesKt.to("opt", MapsKt.mapOf(TuplesKt.to("dirsOnly", true)))));
    }
}
