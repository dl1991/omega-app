package com.openminis.app.ui.settings;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StorageUsageViewModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"databaseSize", "", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StorageUsageViewModelKt {
    public static final long databaseSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File dbFile = context.getDatabasePath("minis.db");
        long size = dbFile.exists() ? dbFile.length() : 0L;
        File wal = new File(dbFile.getPath() + "-wal");
        File shm = new File(dbFile.getPath() + "-shm");
        if (wal.exists()) {
            size += wal.length();
        }
        return shm.exists() ? size + shm.length() : size;
    }
}
