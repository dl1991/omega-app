package com.openminis.app.data.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DatabaseVersionGuard.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/data/db/DatabaseVersionGuard;", "", "<init>", "()V", "TAG", "", "CODE_DB_VERSION", "", "DB_NAME", "readOnDiskVersion", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Integer;", "isFromNewerBuild", "", "isHandledDowngrade", "onDiskVersion", "evaluate", "Lcom/openminis/app/data/db/DatabaseVersionGuard$Decision;", "Decision", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DatabaseVersionGuard {
    public static final int $stable = 0;
    public static final int CODE_DB_VERSION = 14;
    private static final String DB_NAME = "minis.db";
    public static final DatabaseVersionGuard INSTANCE = new DatabaseVersionGuard();
    private static final String TAG = "DbVersionGuard";

    private DatabaseVersionGuard() {
    }

    public final Integer readOnDiskVersion(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        File file = context.getDatabasePath(DB_NAME);
        Object obj = null;
        if (!file.exists()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DatabaseVersionGuard databaseVersionGuard = this;
            SQLiteDatabase it = SQLiteDatabase.openDatabase(file.getPath(), null, 1);
            try {
                int version = it.getVersion();
                CloseableKt.closeFinally(it, null);
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(version));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(it, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it2 == null) {
            obj = objM13175constructorimpl;
        } else {
            AppLogger.INSTANCE.warning(TAG, "could not probe db version: " + it2.getClass().getSimpleName());
        }
        return (Integer) obj;
    }

    public final boolean isFromNewerBuild(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer onDiskVersion = readOnDiskVersion(context);
        if (onDiskVersion == null) {
            return false;
        }
        int onDisk = onDiskVersion.intValue();
        boolean newer = onDisk > 14;
        if (newer) {
            AppLogger.INSTANCE.warning(TAG, "database is from a newer build: onDisk=" + onDisk + " code=14");
        }
        return newer;
    }

    public final boolean isHandledDowngrade(int onDiskVersion) {
        return false;
    }

    /* JADX INFO: compiled from: DatabaseVersionGuard.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/data/db/DatabaseVersionGuard$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "PROCEED", "SHOW_NEWER_DB_GUIDANCE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Decision {
        PROCEED,
        SHOW_NEWER_DB_GUIDANCE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }
    }

    public final Decision evaluate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer onDiskVersion = readOnDiskVersion(context);
        if (onDiskVersion == null) {
            return Decision.PROCEED;
        }
        int onDisk = onDiskVersion.intValue();
        if (onDisk > 14 && !isHandledDowngrade(onDisk)) {
            return Decision.SHOW_NEWER_DB_GUIDANCE;
        }
        return Decision.PROCEED;
    }
}
