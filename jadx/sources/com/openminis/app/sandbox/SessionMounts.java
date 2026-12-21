package com.openminis.app.sandbox;

import android.content.Context;
import android.util.Log;
import com.openminis.app.data.MountedFoldersStore;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SessionMounts.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J4\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00160\u0007J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001cJ\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000fH\u0000¢\u0006\u0002\b J\u001a\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00160\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/openminis/app/sandbox/SessionMounts;", "", "<init>", "()V", "TAG", "", "SESSION_SUBDIRS", "", "getSESSION_SUBDIRS", "()Ljava/util/List;", "GLOBAL_SUBDIRS", "getGLOBAL_SUBDIRS", "ARGV_WARN_BYTES", "", "sessionDir", "Ljava/io/File;", "filesDir", "sessionId", "subdir", "build", "Lcom/openminis/app/sandbox/SessionMounts$Built;", "externalMounts", "Lkotlin/Pair;", "forContext", "context", "Landroid/content/Context;", "toProotArgs", "mounts", "", "ensureDir", "", "dir", "ensureDir$app_githubDebug", "externalMountsSnapshot", "Built", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionMounts {
    public static final int ARGV_WARN_BYTES = 65536;
    private static final String TAG = "SessionMounts";
    public static final SessionMounts INSTANCE = new SessionMounts();
    private static final List<String> SESSION_SUBDIRS = CollectionsKt.listOf((Object[]) new String[]{"attachments", "offloads", "workspace", "browser"});
    private static final List<String> GLOBAL_SUBDIRS = CollectionsKt.listOf((Object[]) new String[]{Routes.MEMORY, Routes.SKILLS, WebAppShortcutRepository.SCOPE_SHARED, "mcp-servers"});
    public static final int $stable = 8;

    private SessionMounts() {
    }

    public final List<String> getSESSION_SUBDIRS() {
        return SESSION_SUBDIRS;
    }

    public final List<String> getGLOBAL_SUBDIRS() {
        return GLOBAL_SUBDIRS;
    }

    /* JADX INFO: compiled from: SessionMounts.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/SessionMounts$Built;", "", "mounts", "", "", "skipped", "", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getMounts", "()Ljava/util/Map;", "getSkipped", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Built {
        public static final int $stable = 8;
        private final Map<String, String> mounts;
        private final List<String> skipped;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Built copy$default(Built built, Map map, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                map = built.mounts;
            }
            if ((i & 2) != 0) {
                list = built.skipped;
            }
            return built.copy(map, list);
        }

        public final Map<String, String> component1() {
            return this.mounts;
        }

        public final List<String> component2() {
            return this.skipped;
        }

        public final Built copy(Map<String, String> mounts, List<String> skipped) {
            Intrinsics.checkNotNullParameter(mounts, "mounts");
            Intrinsics.checkNotNullParameter(skipped, "skipped");
            return new Built(mounts, skipped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Built)) {
                return false;
            }
            Built built = (Built) other;
            return Intrinsics.areEqual(this.mounts, built.mounts) && Intrinsics.areEqual(this.skipped, built.skipped);
        }

        public int hashCode() {
            return (this.mounts.hashCode() * 31) + this.skipped.hashCode();
        }

        public String toString() {
            return "Built(mounts=" + this.mounts + ", skipped=" + this.skipped + ")";
        }

        public Built(Map<String, String> mounts, List<String> skipped) {
            Intrinsics.checkNotNullParameter(mounts, "mounts");
            Intrinsics.checkNotNullParameter(skipped, "skipped");
            this.mounts = mounts;
            this.skipped = skipped;
        }

        public final Map<String, String> getMounts() {
            return this.mounts;
        }

        public final List<String> getSkipped() {
            return this.skipped;
        }
    }

    public final File sessionDir(File filesDir, String sessionId, String subdir) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(subdir, "subdir");
        return new File(filesDir, "minis-sessions/" + sessionId + "/" + subdir);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Built build$default(SessionMounts sessionMounts, File file, String str, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return sessionMounts.build(file, str, list);
    }

    public final Built build(File filesDir, String sessionId, List<Pair<String, String>> externalMounts) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(externalMounts, "externalMounts");
        LinkedHashMap candidates = new LinkedHashMap();
        if (sessionId != null) {
            for (String sub : SESSION_SUBDIRS) {
                candidates.put("/var/minis/" + sub, sessionDir(filesDir, sessionId, sub));
            }
        }
        File globalBase = new File(filesDir, "minis-global");
        for (String sub2 : GLOBAL_SUBDIRS) {
            candidates.put("/var/minis/" + sub2, new File(globalBase, sub2));
        }
        LinkedHashMap mounts = new LinkedHashMap();
        List skipped = new ArrayList();
        for (Map.Entry entry : candidates.entrySet()) {
            String linux = (String) entry.getKey();
            File dir = (File) entry.getValue();
            if (ensureDir$app_githubDebug(dir)) {
                mounts.put(linux, dir.getAbsolutePath());
            } else {
                skipped.add(linux);
            }
        }
        for (Pair<String, String> pair : externalMounts) {
            String linux2 = pair.component1();
            String host = pair.component2();
            mounts.put(linux2, host);
            if (!new File(host).isDirectory()) {
                Log.w(TAG, "external mount " + linux2 + " -> " + host + " is not visible as a directory");
            }
        }
        if (!skipped.isEmpty()) {
            Log.e(TAG, "session=" + (sessionId == null ? "<global>" : sessionId) + " skipped " + skipped.size() + " bind mount(s) whose host dir is missing or cannot be created: " + skipped + " — the guest will see the rootfs placeholder there");
        }
        return new Built(mounts, skipped);
    }

    public final Built forContext(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        return build(filesDir, sessionId, externalMountsSnapshot());
    }

    public final List<String> toProotArgs(Map<String, String> mounts) {
        Intrinsics.checkNotNullParameter(mounts, "mounts");
        ArrayList args = new ArrayList(mounts.size() * 2);
        int bytes = 0;
        for (Map.Entry<String, String> entry : mounts.entrySet()) {
            String linux = entry.getKey();
            String host = entry.getValue();
            String spec = host + ":" + linux;
            args.add("-b");
            args.add(spec);
            bytes += spec.length() + 4;
        }
        if (bytes > 65536) {
            Log.w(TAG, "bind-mount argv is " + bytes + " bytes (> 65536) across " + mounts.size() + " mounts");
        }
        return args;
    }

    public final boolean ensureDir$app_githubDebug(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.isDirectory()) {
            return true;
        }
        dir.mkdirs();
        return dir.isDirectory();
    }

    private final List<Pair<String, String>> externalMountsSnapshot() {
        StateFlow<List<MountedFoldersStore.Entry>> entries;
        MountedFoldersStore mountedFoldersStore = PRootKernel.INSTANCE.getMountedFoldersStore();
        Iterable iterableEmptyList = (mountedFoldersStore == null || (entries = mountedFoldersStore.getEntries()) == null) ? null : (List) entries.getValue();
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = iterableEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) element$iv$iv$iv;
            String host = entry.getResolvedHostPath();
            Pair pair = host == null ? null : TuplesKt.to("/var/minis/mounts/" + entry.getName(), host);
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv;
    }
}
