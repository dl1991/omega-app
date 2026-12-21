package com.openminis.app.sandbox;

import com.openminis.app.data.MountedFoldersStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: MountedFolderCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f0\u000e2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/sandbox/MountedFolderCoordinator;", "", "<init>", "()V", "MOUNTS_PREFIX", "", "requireWritable", "", "linuxPath", "store", "Lcom/openminis/app/data/MountedFoldersStore;", "isLinuxPathUnderReadOnlyMount", "", "bindMountSpecs", "", "Lkotlin/Pair;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MountedFolderCoordinator {
    public static final int $stable = 0;
    public static final MountedFolderCoordinator INSTANCE = new MountedFolderCoordinator();
    private static final String MOUNTS_PREFIX = "/var/minis/mounts/";

    private MountedFolderCoordinator() {
    }

    public final void requireWritable(String linuxPath, MountedFoldersStore store) throws ReadOnlyMountException {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Intrinsics.checkNotNullParameter(store, "store");
        if (isLinuxPathUnderReadOnlyMount(linuxPath, store)) {
            throw new ReadOnlyMountException(linuxPath);
        }
    }

    public final boolean isLinuxPathUnderReadOnlyMount(String linuxPath, MountedFoldersStore store) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Intrinsics.checkNotNullParameter(store, "store");
        Object obj = null;
        if (!StringsKt.startsWith$default(linuxPath, MOUNTS_PREFIX, false, 2, (Object) null)) {
            return false;
        }
        String tail = linuxPath.substring(18);
        Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
        String name = StringsKt.substringBefore$default(tail, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (name.length() == 0) {
            return false;
        }
        Iterable $this$firstOrNull$iv = store.getEntries().getValue();
        for (Object element$iv : $this$firstOrNull$iv) {
            MountedFoldersStore.Entry it = (MountedFoldersStore.Entry) element$iv;
            if (Intrinsics.areEqual(it.getName(), name)) {
                obj = element$iv;
                break;
            }
        }
        MountedFoldersStore.Entry entry = (MountedFoldersStore.Entry) obj;
        if (entry == null) {
            return false;
        }
        return !entry.getEffectiveWritable();
    }

    public final List<Pair<String, String>> bindMountSpecs(MountedFoldersStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        Iterable $this$mapNotNull$iv = store.getEntries().getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            MountedFoldersStore.Entry e = (MountedFoldersStore.Entry) element$iv$iv$iv;
            String host = e.getResolvedHostPath();
            Pair pair = host == null ? null : TuplesKt.to(MOUNTS_PREFIX + e.getName(), host);
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv;
    }
}
