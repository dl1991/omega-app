package com.openminis.app.data.db;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lcom/openminis/app/data/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "chatDao", "Lcom/openminis/app/data/db/ChatDao;", "webAppShortcutDao", "Lcom/openminis/app/data/db/WebAppShortcutDao;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AppDatabase extends RoomDatabase {
    public static final int $stable = 0;
    private static volatile AppDatabase INSTANCE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Migration MIGRATION_1_2 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_1_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE sessions ADD COLUMN last_message TEXT");
            db.execSQL("ALTER TABLE sessions ADD COLUMN model_binding TEXT");
        }
    };
    private static final Migration MIGRATION_2_3 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_2_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE messages ADD COLUMN reasoning_content TEXT");
        }
    };
    private static final Migration MIGRATION_4_5 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_4_5$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE compact_markers ADD COLUMN first_kept_message_id TEXT");
            db.execSQL("ALTER TABLE compact_markers ADD COLUMN last_compacted_message_id TEXT");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_compact_markers_first_kept_message_id ON compact_markers(first_kept_message_id)");
        }
    };
    private static final Migration MIGRATION_5_6 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_5_6$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE sessions ADD COLUMN thinking_override TEXT");
        }
    };
    private static final Migration MIGRATION_6_7 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_6_7$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS pwa_shortcuts (\n    id TEXT NOT NULL PRIMARY KEY,\n    html_path TEXT NOT NULL,\n    path_scope TEXT NOT NULL,\n    scope_context TEXT,\n    title TEXT NOT NULL,\n    icon_ref TEXT NOT NULL,\n    icon_cache_path TEXT,\n    created_at INTEGER NOT NULL,\n    source_session_id TEXT\n)");
        }
    };
    private static final Migration MIGRATION_7_8 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_7_8$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE compact_markers ADD COLUMN version INTEGER NOT NULL DEFAULT 1");
        }
    };
    private static final Migration MIGRATION_8_9 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_8_9$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS webapp_shortcuts (\n    id TEXT NOT NULL PRIMARY KEY,\n    html_path TEXT NOT NULL,\n    path_scope TEXT NOT NULL,\n    scope_context TEXT,\n    title TEXT NOT NULL,\n    icon_ref TEXT NOT NULL,\n    icon_cache_path TEXT,\n    created_at INTEGER NOT NULL,\n    source_session_id TEXT\n)");
            db.execSQL("INSERT INTO webapp_shortcuts (\n    id, html_path, path_scope, scope_context, title,\n    icon_ref, icon_cache_path, created_at, source_session_id\n)\nSELECT\n    id, html_path, path_scope, scope_context, title,\n    icon_ref, icon_cache_path, created_at, source_session_id\nFROM pwa_shortcuts");
            db.execSQL("DROP TABLE IF EXISTS pwa_shortcuts");
        }
    };
    private static final Migration MIGRATION_9_10 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_9_10$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE messages ADD COLUMN error_info TEXT");
        }
    };
    private static final Migration MIGRATION_10_11 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_10_11$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS folders (\n    id TEXT NOT NULL PRIMARY KEY,\n    name TEXT NOT NULL,\n    icon TEXT,\n    color TEXT,\n    origin TEXT NOT NULL DEFAULT 'manual',\n    sort_index INTEGER NOT NULL DEFAULT 0,\n    pinned_at INTEGER,\n    description TEXT,\n    created_at INTEGER NOT NULL,\n    updated_at INTEGER NOT NULL\n)");
            db.execSQL("ALTER TABLE sessions ADD COLUMN folder_id TEXT");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_sessions_folder_id ON sessions(folder_id)");
        }
    };
    private static final Migration MIGRATION_3_4 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_3_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE sessions ADD COLUMN source TEXT");
            db.execSQL("ALTER TABLE sessions ADD COLUMN memory_enabled INTEGER NOT NULL DEFAULT 1");
            db.execSQL("ALTER TABLE sessions ADD COLUMN pinned_at INTEGER");
            db.execSQL("ALTER TABLE sessions ADD COLUMN edit_count INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE messages ADD COLUMN stream_interrupt_count INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE messages ADD COLUMN updated_at INTEGER");
            db.execSQL("CREATE TABLE IF NOT EXISTS compact_markers (\n    id TEXT NOT NULL PRIMARY KEY,\n    session_id TEXT NOT NULL,\n    summary TEXT NOT NULL,\n    first_kept_sort_order INTEGER NOT NULL,\n    compacted_count INTEGER NOT NULL,\n    created_at INTEGER NOT NULL,\n    ui_boundary_sort_order INTEGER,\n    boundary_message_id TEXT,\n    FOREIGN KEY (session_id) REFERENCES sessions(id) ON DELETE CASCADE\n)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_compact_markers_session_id ON compact_markers(session_id)");
        }
    };
    private static final Migration MIGRATION_11_12 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_11_12$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE messages ADD COLUMN model_id TEXT");
            db.execSQL("ALTER TABLE messages ADD COLUMN model_display_name TEXT");
            db.execSQL("ALTER TABLE messages ADD COLUMN provider_type TEXT");
            db.execSQL("ALTER TABLE messages ADD COLUMN provider_instance_id TEXT");
        }
    };
    private static final Migration MIGRATION_12_11 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_12_11$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }
    };
    private static final Migration MIGRATION_12_13 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_12_13$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE sessions ADD COLUMN parent_session_id TEXT");
            db.execSQL("ALTER TABLE sessions ADD COLUMN parent_tool_use_id TEXT");
        }
    };
    private static final Migration MIGRATION_13_12 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_13_12$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }
    };
    private static final Migration MIGRATION_13_14 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_13_14$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_sessions_updated_at ON sessions(updated_at)");
        }
    };
    private static final Migration MIGRATION_14_13 = new Migration() { // from class: com.openminis.app.data.db.AppDatabase$Companion$MIGRATION_14_13$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("DROP INDEX IF EXISTS index_sessions_updated_at");
        }
    };

    public abstract ChatDao chatDao();

    public abstract WebAppShortcutDao webAppShortcutDao();

    /* JADX INFO: compiled from: AppDatabase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0011\u0010\u001e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0011\u0010 \u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0011\u0010\"\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0011\u0010$\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0011\u0010&\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\t¨\u0006+"}, d2 = {"Lcom/openminis/app/data/db/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/openminis/app/data/db/AppDatabase;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "getMIGRATION_1_2", "()Landroidx/room/migration/Migration;", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_4_5", "getMIGRATION_4_5", "MIGRATION_5_6", "getMIGRATION_5_6", "MIGRATION_6_7", "getMIGRATION_6_7", "MIGRATION_7_8", "getMIGRATION_7_8", "MIGRATION_8_9", "getMIGRATION_8_9", "MIGRATION_9_10", "getMIGRATION_9_10", "MIGRATION_10_11", "getMIGRATION_10_11", "MIGRATION_3_4", "getMIGRATION_3_4", "MIGRATION_11_12", "getMIGRATION_11_12", "MIGRATION_12_11", "getMIGRATION_12_11", "MIGRATION_12_13", "getMIGRATION_12_13", "MIGRATION_13_12", "getMIGRATION_13_12", "MIGRATION_13_14", "getMIGRATION_13_14", "MIGRATION_14_13", "getMIGRATION_14_13", "getInstance", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Migration getMIGRATION_1_2() {
            return AppDatabase.MIGRATION_1_2;
        }

        public final Migration getMIGRATION_2_3() {
            return AppDatabase.MIGRATION_2_3;
        }

        public final Migration getMIGRATION_4_5() {
            return AppDatabase.MIGRATION_4_5;
        }

        public final Migration getMIGRATION_5_6() {
            return AppDatabase.MIGRATION_5_6;
        }

        public final Migration getMIGRATION_6_7() {
            return AppDatabase.MIGRATION_6_7;
        }

        public final Migration getMIGRATION_7_8() {
            return AppDatabase.MIGRATION_7_8;
        }

        public final Migration getMIGRATION_8_9() {
            return AppDatabase.MIGRATION_8_9;
        }

        public final Migration getMIGRATION_9_10() {
            return AppDatabase.MIGRATION_9_10;
        }

        public final Migration getMIGRATION_10_11() {
            return AppDatabase.MIGRATION_10_11;
        }

        public final Migration getMIGRATION_3_4() {
            return AppDatabase.MIGRATION_3_4;
        }

        public final Migration getMIGRATION_11_12() {
            return AppDatabase.MIGRATION_11_12;
        }

        public final Migration getMIGRATION_12_11() {
            return AppDatabase.MIGRATION_12_11;
        }

        public final Migration getMIGRATION_12_13() {
            return AppDatabase.MIGRATION_12_13;
        }

        public final Migration getMIGRATION_13_12() {
            return AppDatabase.MIGRATION_13_12;
        }

        public final Migration getMIGRATION_13_14() {
            return AppDatabase.MIGRATION_13_14;
        }

        public final Migration getMIGRATION_14_13() {
            return AppDatabase.MIGRATION_14_13;
        }

        public final AppDatabase getInstance(Context context) {
            AppDatabase appDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            AppDatabase appDatabase2 = AppDatabase.INSTANCE;
            if (appDatabase2 != null) {
                return appDatabase2;
            }
            synchronized (this) {
                appDatabase = AppDatabase.INSTANCE;
                if (appDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    RoomDatabase roomDatabaseBuild = Room.databaseBuilder(applicationContext, AppDatabase.class, "minis.db").addMigrations(AppDatabase.INSTANCE.getMIGRATION_1_2(), AppDatabase.INSTANCE.getMIGRATION_2_3(), AppDatabase.INSTANCE.getMIGRATION_3_4(), AppDatabase.INSTANCE.getMIGRATION_4_5(), AppDatabase.INSTANCE.getMIGRATION_5_6(), AppDatabase.INSTANCE.getMIGRATION_6_7(), AppDatabase.INSTANCE.getMIGRATION_7_8(), AppDatabase.INSTANCE.getMIGRATION_8_9(), AppDatabase.INSTANCE.getMIGRATION_9_10(), AppDatabase.INSTANCE.getMIGRATION_10_11(), AppDatabase.INSTANCE.getMIGRATION_11_12(), AppDatabase.INSTANCE.getMIGRATION_12_13(), AppDatabase.INSTANCE.getMIGRATION_13_12(), AppDatabase.INSTANCE.getMIGRATION_12_11(), AppDatabase.INSTANCE.getMIGRATION_13_14(), AppDatabase.INSTANCE.getMIGRATION_14_13()).build();
                    AppDatabase it = (AppDatabase) roomDatabaseBuild;
                    Companion companion = AppDatabase.INSTANCE;
                    AppDatabase.INSTANCE = it;
                    appDatabase = (AppDatabase) roomDatabaseBuild;
                }
            }
            return appDatabase;
        }
    }
}
