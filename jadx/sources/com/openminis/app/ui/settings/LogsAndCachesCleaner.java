package com.openminis.app.ui.settings;

import android.content.Context;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StorageManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\tJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/settings/LogsAndCachesCleaner;", "", "<init>", "()V", "REGENERABLE", "", "", "TRANSIENT", "TRANSIENT_MIN_AGE_MS", "", "transientEntries", "Ljava/io/File;", "cacheDir", MainScreenWatch.KEY_NOW, "cachesSize", "clearCaches", "", "size", "context", "Landroid/content/Context;", "clear", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LogsAndCachesCleaner {
    private static final long TRANSIENT_MIN_AGE_MS = 3600000;
    public static final LogsAndCachesCleaner INSTANCE = new LogsAndCachesCleaner();
    private static final List<String> REGENERABLE = CollectionsKt.listOf((Object[]) new String[]{"models-cache", "models-dev-cache"});
    private static final List<String> TRANSIENT = CollectionsKt.listOf((Object[]) new String[]{"share", WebAppShortcutRepository.SCOPE_SHARED, "export-staging", "large-messages"});
    public static final int $stable = 8;

    private LogsAndCachesCleaner() {
    }

    private final List<File> transientEntries(File cacheDir, long now) {
        Iterable $this$flatMap$iv;
        long cutoff = now - 3600000;
        Iterable list$iv$iv = TRANSIENT;
        int $i$f$flatMap = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : list$iv$iv) {
            String name = (String) element$iv$iv;
            File[] fileArrListFiles = new File(cacheDir, name).listFiles();
            if (fileArrListFiles != null) {
                Collection destination$iv$iv2 = new ArrayList();
                int length = fileArrListFiles.length;
                int $i$f$flatMap2 = 0;
                while ($i$f$flatMap2 < length) {
                    int i = length;
                    File file = fileArrListFiles[$i$f$flatMap2];
                    if (file.lastModified() < cutoff) {
                        destination$iv$iv2.add(file);
                    }
                    $i$f$flatMap2++;
                    length = i;
                }
                $this$flatMap$iv = (List) destination$iv$iv2;
            } else {
                $this$flatMap$iv = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(destination$iv$iv, $this$flatMap$iv);
            list$iv$iv = list$iv$iv;
            $i$f$flatMap = $i$f$flatMap;
        }
        return (List) destination$iv$iv;
    }

    public static /* synthetic */ long cachesSize$default(LogsAndCachesCleaner logsAndCachesCleaner, File file, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return logsAndCachesCleaner.cachesSize(file, j);
    }

    public final long cachesSize(File cacheDir, long now) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Iterator<T> it = REGENERABLE.iterator();
        long jDirectorySize = 0;
        long jDirectorySize2 = 0;
        while (it.hasNext()) {
            jDirectorySize2 += StorageManagementScreenKt.directorySize(new File(cacheDir, (String) it.next()));
        }
        for (File it2 : transientEntries(cacheDir, now)) {
            jDirectorySize += it2.isDirectory() ? StorageManagementScreenKt.directorySize(it2) : it2.length();
        }
        return jDirectorySize2 + jDirectorySize;
    }

    public static /* synthetic */ void clearCaches$default(LogsAndCachesCleaner logsAndCachesCleaner, File file, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        logsAndCachesCleaner.clearCaches(file, j);
    }

    public final void clearCaches(File cacheDir, long now) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Iterable $this$forEach$iv = REGENERABLE;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            FilesKt.deleteRecursively(new File(cacheDir, it));
        }
        Iterable $this$forEach$iv2 = transientEntries(cacheDir, now);
        for (Object element$iv2 : $this$forEach$iv2) {
            File it2 = (File) element$iv2;
            FilesKt.deleteRecursively(it2);
        }
    }

    public final long size(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long j = AppLogger.INSTANCE.totalSize();
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        return j + cachesSize$default(this, cacheDir, 0L, 2, null);
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppLogger.INSTANCE.clearLogs();
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        clearCaches$default(this, cacheDir, 0L, 2, null);
    }
}
