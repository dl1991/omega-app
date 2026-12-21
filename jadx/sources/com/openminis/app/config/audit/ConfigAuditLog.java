package com.openminis.app.config.audit;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.autofill.HintConstants;
import com.openminis.app.config.readable.ReadableSummary;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ConfigAuditLog.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 )2\u00020\u0001:\u0003'()B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0012J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\u0018H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020$H\u0002J\u0016\u0010%\u001a\u0004\u0018\u00010\u0018*\u00020$2\u0006\u0010&\u001a\u00020\nH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditLog;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "helper", "Lcom/openminis/app/config/audit/ConfigAuditLog$Helper;", "_revision", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "revision", "Lkotlinx/coroutines/flow/StateFlow;", "getRevision", "()Lkotlinx/coroutines/flow/StateFlow;", "revCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "bumpRevision", "", "append", "entry", "Lcom/openminis/app/config/audit/ConfigAuditEntry;", "markReverted", ConfigAuditLog.COL_ID, "", "clearAll", "recent", "", "limit", ConfigAuditLog.COL_SCOPE, "get", "usage", "Lcom/openminis/app/config/audit/ConfigAuditLog$Usage;", "selectColumns", "decode", "c", "Landroid/database/Cursor;", "getStringOrNull", "idx", "Usage", "Helper", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigAuditLog {
    public static final String COLUMNS = "id, at, actor, session_id, scope, key, old_value, new_value, confirmed_at, status, revert_of, caption, readable";
    private static final String COL_ACTOR = "actor";
    private static final int COL_ACTOR_IDX = 2;
    private static final String COL_AT = "at";
    private static final int COL_AT_IDX = 1;
    private static final String COL_CAPTION = "caption";
    private static final int COL_CAPTION_IDX = 11;
    private static final String COL_CONFIRMED_AT = "confirmed_at";
    private static final int COL_CONFIRMED_AT_IDX = 8;
    private static final String COL_ID = "id";
    private static final int COL_ID_IDX = 0;
    private static final String COL_KEY = "key";
    private static final int COL_KEY_IDX = 5;
    private static final String COL_NEW_VALUE = "new_value";
    private static final int COL_NEW_VALUE_IDX = 7;
    private static final String COL_OLD_VALUE = "old_value";
    private static final int COL_OLD_VALUE_IDX = 6;
    private static final String COL_READABLE = "readable";
    private static final int COL_READABLE_IDX = 12;
    private static final String COL_REVERT_OF = "revert_of";
    private static final int COL_REVERT_OF_IDX = 10;
    private static final String COL_SCOPE = "scope";
    private static final int COL_SCOPE_IDX = 4;
    private static final String COL_SESSION_ID = "session_id";
    private static final int COL_SESSION_ID_IDX = 3;
    private static final String COL_STATUS = "status";
    private static final int COL_STATUS_IDX = 9;
    private static final String DB_NAME = "minis-config-audit.db";
    private static final int DB_VERSION = 1;
    private static volatile ConfigAuditLog INSTANCE = null;
    private static final String LEGACY_COLUMNS = "id, at, actor, session_id, scope, key, old_value, new_value, confirmed_at, status, revert_of, caption";
    private static final int MAX_ROWS = 1000;
    private static final String TABLE = "config_audit";
    private static final String TAG = "ConfigAuditLog";
    private final MutableStateFlow<Integer> _revision;
    private final Helper helper;
    private final AtomicInteger revCounter;
    private final StateFlow<Integer> revision;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String CREATE_TABLE = "CREATE TABLE config_audit (\n    id            TEXT PRIMARY KEY,\n    at            INTEGER NOT NULL,\n    actor         TEXT NOT NULL,\n    session_id    TEXT,\n    scope         TEXT NOT NULL,\n    key           TEXT NOT NULL,\n    old_value     TEXT NOT NULL,\n    new_value     TEXT NOT NULL,\n    confirmed_at  INTEGER,\n    status        TEXT NOT NULL,\n    revert_of     TEXT,\n    caption       TEXT,\n    readable      TEXT\n)";

    public /* synthetic */ ConfigAuditLog(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private ConfigAuditLog(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.helper = new Helper(applicationContext);
        this._revision = StateFlowKt.MutableStateFlow(0);
        this.revision = FlowKt.asStateFlow(this._revision);
        this.revCounter = new AtomicInteger(0);
    }

    public final StateFlow<Integer> getRevision() {
        return this.revision;
    }

    private final void bumpRevision() {
        this._revision.setValue(Integer.valueOf(this.revCounter.incrementAndGet()));
    }

    public final synchronized void append(ConfigAuditEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        SQLiteDatabase db = this.helper.getWritableDatabase();
        db.beginTransactionNonExclusive();
        try {
            ContentValues cv = new ContentValues();
            cv.put(COL_ID, entry.getId());
            cv.put("at", Long.valueOf(entry.getAt()));
            cv.put(COL_ACTOR, entry.getActor().getRaw());
            if (entry.getSessionId() == null) {
                cv.putNull(COL_SESSION_ID);
            } else {
                try {
                    cv.put(COL_SESSION_ID, entry.getSessionId());
                } catch (Throwable th) {
                    th = th;
                    db.endTransaction();
                    throw th;
                }
            }
            cv.put(COL_SCOPE, entry.getScope());
            cv.put(COL_KEY, entry.getKey());
            cv.put(COL_OLD_VALUE, entry.getOldValueJSON());
            cv.put(COL_NEW_VALUE, entry.getNewValueJSON());
            if (entry.getConfirmedAt() != null) {
                cv.put(COL_CONFIRMED_AT, entry.getConfirmedAt());
            } else {
                cv.putNull(COL_CONFIRMED_AT);
            }
            cv.put("status", entry.getStatus().getRaw());
            if (entry.getRevertOf() != null) {
                cv.put(COL_REVERT_OF, entry.getRevertOf());
            } else {
                cv.putNull(COL_REVERT_OF);
            }
            String caption = entry.getCaption();
            if (caption == null || caption.length() == 0) {
                cv.putNull(COL_CAPTION);
            } else {
                cv.put(COL_CAPTION, entry.getCaption());
            }
            if (this.helper.getReadableColumn()) {
                ReadableSummary readable = entry.getReadable();
                String readable2 = readable != null ? readable.jsonString() : null;
                if (readable2 != null) {
                    cv.put(COL_READABLE, readable2);
                } else {
                    cv.putNull(COL_READABLE);
                }
            }
            db.insertWithOnConflict(TABLE, null, cv, 5);
            db.execSQL("DELETE FROM config_audit WHERE id NOT IN (\n  SELECT id FROM config_audit ORDER BY at DESC LIMIT 1000\n)");
            db.setTransactionSuccessful();
            db.endTransaction();
            bumpRevision();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized void markReverted(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SQLiteDatabase db = this.helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", ConfigAuditStatus.REVERTED.getRaw());
        db.update(TABLE, cv, "id = ?", new String[]{id});
        bumpRevision();
    }

    public final synchronized void clearAll() {
        SQLiteDatabase db = this.helper.getWritableDatabase();
        db.delete(TABLE, null, null);
        bumpRevision();
    }

    public static /* synthetic */ List recent$default(ConfigAuditLog configAuditLog, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 200;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return configAuditLog.recent(i, str);
    }

    public final synchronized List<ConfigAuditEntry> recent(int limit, String scope) {
        ArrayList out;
        try {
            int cap = RangesKt.coerceIn(limit, 1, 1000);
            SQLiteDatabase db = this.helper.getReadableDatabase();
            StringBuilder $this$recent_u24lambda_u242 = new StringBuilder();
            $this$recent_u24lambda_u242.append("SELECT " + selectColumns() + " FROM config_audit");
            if (scope != null) {
                $this$recent_u24lambda_u242.append(" WHERE scope = ?");
            }
            $this$recent_u24lambda_u242.append(" ORDER BY at DESC LIMIT ?");
            String sql = $this$recent_u24lambda_u242.toString();
            String[] args = scope != null ? new String[]{scope, String.valueOf(cap)} : new String[]{String.valueOf(cap)};
            out = new ArrayList();
            Cursor cursorRawQuery = db.rawQuery(sql, args);
            try {
                Cursor c = cursorRawQuery;
                while (c.moveToNext()) {
                    Intrinsics.checkNotNull(c);
                    ConfigAuditEntry p0 = decode(c);
                    if (p0 != null) {
                        out.add(p0);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return out;
    }

    public final synchronized ConfigAuditEntry get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SQLiteDatabase db = this.helper.getReadableDatabase();
        Cursor cursorRawQuery = db.rawQuery("SELECT " + selectColumns() + " FROM config_audit WHERE id = ?", new String[]{id});
        try {
            Cursor c = cursorRawQuery;
            if (!c.moveToNext()) {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery, null);
                return null;
            }
            Intrinsics.checkNotNull(c);
            ConfigAuditEntry configAuditEntryDecode = decode(c);
            CloseableKt.closeFinally(cursorRawQuery, null);
            return configAuditEntryDecode;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    public final synchronized Usage usage() {
        int count;
        SQLiteDatabase db = this.helper.getReadableDatabase();
        count = 0;
        Cursor cursorRawQuery = db.rawQuery("SELECT COUNT(*) FROM config_audit", null);
        Cursor c = cursorRawQuery;
        if (c.moveToNext()) {
            try {
                count = c.getInt(0);
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorRawQuery, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        CloseableKt.closeFinally(cursorRawQuery, null);
        return new Usage(count, 1000);
    }

    /* JADX INFO: compiled from: ConfigAuditLog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditLog$Usage;", "", "count", "", "capacity", "<init>", "(II)V", "getCount", "()I", "getCapacity", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Usage {
        public static final int $stable = 0;
        private final int capacity;
        private final int count;

        public static /* synthetic */ Usage copy$default(Usage usage, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = usage.count;
            }
            if ((i3 & 2) != 0) {
                i2 = usage.capacity;
            }
            return usage.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCapacity() {
            return this.capacity;
        }

        public final Usage copy(int count, int capacity) {
            return new Usage(count, capacity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Usage)) {
                return false;
            }
            Usage usage = (Usage) other;
            return this.count == usage.count && this.capacity == usage.capacity;
        }

        public int hashCode() {
            return (Integer.hashCode(this.count) * 31) + Integer.hashCode(this.capacity);
        }

        public String toString() {
            return "Usage(count=" + this.count + ", capacity=" + this.capacity + ")";
        }

        public Usage(int count, int capacity) {
            this.count = count;
            this.capacity = capacity;
        }

        public final int getCapacity() {
            return this.capacity;
        }

        public final int getCount() {
            return this.count;
        }
    }

    private final String selectColumns() {
        return this.helper.getReadableColumn() ? COLUMNS : LEGACY_COLUMNS;
    }

    private final ConfigAuditEntry decode(Cursor c) {
        ConfigAuditStatus status;
        ReadableSummary readableSummaryDecode;
        String statusRaw = getStringOrNull(c, 9);
        if (statusRaw == null || (status = ConfigAuditStatus.INSTANCE.fromRaw(statusRaw)) == null) {
            return null;
        }
        String string = c.getString(0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        long j = c.getLong(1);
        ConfigAuditActor configAuditActorFromRaw = ConfigAuditActor.INSTANCE.fromRaw(c.getString(2));
        String stringOrNull = getStringOrNull(c, 3);
        String string2 = c.getString(4);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = c.getString(5);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = c.getString(6);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = c.getString(7);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        Long lValueOf = c.isNull(8) ? null : Long.valueOf(c.getLong(8));
        String stringOrNull2 = getStringOrNull(c, 10);
        String stringOrNull3 = getStringOrNull(c, 11);
        if (c.getColumnCount() > 12) {
            readableSummaryDecode = ReadableSummary.INSTANCE.decode(getStringOrNull(c, 12));
        } else {
            readableSummaryDecode = null;
        }
        return new ConfigAuditEntry(string, j, configAuditActorFromRaw, stringOrNull, string2, string3, string4, string5, lValueOf, status, stringOrNull2, stringOrNull3, readableSummaryDecode);
    }

    private final String getStringOrNull(Cursor $this$getStringOrNull, int idx) {
        if ($this$getStringOrNull.isNull(idx)) {
            return null;
        }
        return $this$getStringOrNull.getString(idx);
    }

    /* JADX INFO: compiled from: ConfigAuditLog.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J \u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditLog$Helper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "readableColumn", "", "getReadableColumn", "()Z", "setReadableColumn", "(Z)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "", "newVersion", "onDowngrade", "onOpen", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Helper extends SQLiteOpenHelper {
        private volatile boolean readableColumn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Helper(Context context) {
            super(context, new File(context.getApplicationContext().getFilesDir(), ConfigAuditLog.DB_NAME).getAbsolutePath(), (SQLiteDatabase.CursorFactory) null, 1);
            Intrinsics.checkNotNullParameter(context, "context");
            this.readableColumn = true;
        }

        public final boolean getReadableColumn() {
            return this.readableColumn;
        }

        public final void setReadableColumn(boolean z) {
            this.readableColumn = z;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL(ConfigAuditLog.INSTANCE.getCREATE_TABLE$app_githubDebug());
            db.execSQL("CREATE INDEX idx_audit_at ON config_audit(at DESC)");
            db.execSQL("CREATE INDEX idx_audit_scope ON config_audit(scope, at DESC)");
            db.execSQL("CREATE INDEX idx_audit_revert_of ON config_audit(revert_of)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            super.onOpen(db);
            HashSet columns = new HashSet();
            try {
                Cursor cursorRawQuery = db.rawQuery("PRAGMA table_info(config_audit)", null);
                try {
                    Cursor c = cursorRawQuery;
                    int nameIdx = c.getColumnIndex(HintConstants.AUTOFILL_HINT_NAME);
                    while (c.moveToNext()) {
                        columns.add(c.getString(nameIdx));
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorRawQuery, null);
                    Iterable iterableMissingColumnMigrations$app_githubDebug = ConfigAuditLog.INSTANCE.missingColumnMigrations$app_githubDebug(columns);
                    if (!((Collection) iterableMissingColumnMigrations$app_githubDebug).isEmpty() && !db.isReadOnly()) {
                        Iterable $this$forEach$iv = iterableMissingColumnMigrations$app_githubDebug;
                        for (Object element$iv : $this$forEach$iv) {
                            String p0 = (String) element$iv;
                            db.execSQL(p0);
                        }
                        columns.add(ConfigAuditLog.COL_READABLE);
                        AppLogger.INSTANCE.info(ConfigAuditLog.TAG, "added the readable column");
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th2;
                    }
                }
            } catch (Throwable t) {
                AppLogger.INSTANCE.error(ConfigAuditLog.TAG, "readable column check failed: " + t.getMessage());
            }
            this.readableColumn = columns.contains(ConfigAuditLog.COL_READABLE);
        }
    }

    /* JADX INFO: compiled from: ConfigAuditLog.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eH\u0000¢\u0006\u0002\b\u001fJ\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000200R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010 \u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditLog$Companion;", "", "<init>", "()V", "TAG", "", "DB_NAME", "DB_VERSION", "", "MAX_ROWS", "TABLE", "COL_ID", "COL_AT", "COL_ACTOR", "COL_SESSION_ID", "COL_SCOPE", "COL_KEY", "COL_OLD_VALUE", "COL_NEW_VALUE", "COL_CONFIRMED_AT", "COL_STATUS", "COL_REVERT_OF", "COL_CAPTION", "COL_READABLE", "CREATE_TABLE", "getCREATE_TABLE$app_githubDebug", "()Ljava/lang/String;", "missingColumnMigrations", "", "existingColumns", "", "missingColumnMigrations$app_githubDebug", "COLUMNS", "LEGACY_COLUMNS", "COL_ID_IDX", "COL_AT_IDX", "COL_ACTOR_IDX", "COL_SESSION_ID_IDX", "COL_SCOPE_IDX", "COL_KEY_IDX", "COL_OLD_VALUE_IDX", "COL_NEW_VALUE_IDX", "COL_CONFIRMED_AT_IDX", "COL_STATUS_IDX", "COL_REVERT_OF_IDX", "COL_CAPTION_IDX", "COL_READABLE_IDX", "INSTANCE", "Lcom/openminis/app/config/audit/ConfigAuditLog;", "init", "context", "Landroid/content/Context;", "get", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getCREATE_TABLE$app_githubDebug() {
            return ConfigAuditLog.CREATE_TABLE;
        }

        public final List<String> missingColumnMigrations$app_githubDebug(Set<String> existingColumns) {
            Intrinsics.checkNotNullParameter(existingColumns, "existingColumns");
            return existingColumns.contains(ConfigAuditLog.COL_READABLE) ? CollectionsKt.emptyList() : CollectionsKt.listOf("ALTER TABLE config_audit ADD COLUMN readable TEXT");
        }

        public final ConfigAuditLog init(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ConfigAuditLog it = ConfigAuditLog.INSTANCE;
            if (it != null) {
                return it;
            }
            synchronized (this) {
                ConfigAuditLog configAuditLog = ConfigAuditLog.INSTANCE;
                if (configAuditLog != null) {
                    return configAuditLog;
                }
                ConfigAuditLog l = new ConfigAuditLog(context, null);
                Companion companion = ConfigAuditLog.INSTANCE;
                ConfigAuditLog.INSTANCE = l;
                AppLogger.INSTANCE.info(ConfigAuditLog.TAG, "audit log opened (cap=1000)");
                return l;
            }
        }

        public final ConfigAuditLog get() {
            ConfigAuditLog configAuditLog = ConfigAuditLog.INSTANCE;
            if (configAuditLog != null) {
                return configAuditLog;
            }
            throw new IllegalStateException("ConfigAuditLog not initialized; call init() from Application.onCreate".toString());
        }
    }
}
