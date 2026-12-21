package com.openminis.app.data.db;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDatabase.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/db/ProviderDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "providerConfigDao", "Lcom/openminis/app/data/db/ProviderConfigDao;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ProviderDatabase extends RoomDatabase {
    public static final int $stable = 0;
    private static volatile ProviderDatabase INSTANCE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Migration MIGRATION_1_2 = new Migration() { // from class: com.openminis.app.data.db.ProviderDatabase$Companion$MIGRATION_1_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE provider_instances ADD COLUMN azure_mode INTEGER NOT NULL DEFAULT 0");
        }
    };
    private static final Migration MIGRATION_2_3 = new Migration() { // from class: com.openminis.app.data.db.ProviderDatabase$Companion$MIGRATION_2_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE provider_instances ADD COLUMN image_endpoint_mode TEXT");
            db.execSQL("ALTER TABLE provider_instances ADD COLUMN image_endpoint_resolved TEXT");
        }
    };
    private static final Migration MIGRATION_3_4 = new Migration() { // from class: com.openminis.app.data.db.ProviderDatabase$Companion$MIGRATION_3_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS provider_thinking_rules (\n    id TEXT NOT NULL PRIMARY KEY,\n    provider_instance_id TEXT NOT NULL,\n    label TEXT NOT NULL,\n    scope_kind TEXT NOT NULL,\n    scope_pattern TEXT,\n    wire_format_json TEXT,\n    reasoning_echo_json TEXT,\n    sort_order INTEGER NOT NULL DEFAULT 0\n)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_provider_thinking_rules_provider_instance_id ON provider_thinking_rules(provider_instance_id)");
        }
    };

    public abstract ProviderConfigDao providerConfigDao();

    /* JADX INFO: compiled from: ProviderDatabase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/db/ProviderDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/openminis/app/data/db/ProviderDatabase;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "getMIGRATION_1_2", "()Landroidx/room/migration/Migration;", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_3_4", "getMIGRATION_3_4", "getInstance", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Migration getMIGRATION_1_2() {
            return ProviderDatabase.MIGRATION_1_2;
        }

        public final Migration getMIGRATION_2_3() {
            return ProviderDatabase.MIGRATION_2_3;
        }

        public final Migration getMIGRATION_3_4() {
            return ProviderDatabase.MIGRATION_3_4;
        }

        public final ProviderDatabase getInstance(Context context) {
            ProviderDatabase providerDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            ProviderDatabase providerDatabase2 = ProviderDatabase.INSTANCE;
            if (providerDatabase2 != null) {
                return providerDatabase2;
            }
            synchronized (this) {
                providerDatabase = ProviderDatabase.INSTANCE;
                if (providerDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    RoomDatabase roomDatabaseBuild = Room.databaseBuilder(applicationContext, ProviderDatabase.class, "provider.db").addMigrations(ProviderDatabase.INSTANCE.getMIGRATION_1_2(), ProviderDatabase.INSTANCE.getMIGRATION_2_3(), ProviderDatabase.INSTANCE.getMIGRATION_3_4()).build();
                    ProviderDatabase it = (ProviderDatabase) roomDatabaseBuild;
                    Companion companion = ProviderDatabase.INSTANCE;
                    ProviderDatabase.INSTANCE = it;
                    providerDatabase = (ProviderDatabase) roomDatabaseBuild;
                }
            }
            return providerDatabase;
        }
    }
}
