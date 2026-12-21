package com.openminis.app.data.db;

import androidx.autofill.HintConstants;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes31.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile ChatDao _chatDao;
    private volatile WebAppShortcutDao _webAppShortcutDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(14) { // from class: com.openminis.app.data.db.AppDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `sessions` (`id` TEXT NOT NULL, `title` TEXT, `model_id` TEXT NOT NULL, `created_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL, `category` TEXT, `last_message` TEXT, `model_binding` TEXT, `source` TEXT, `memory_enabled` INTEGER NOT NULL, `pinned_at` INTEGER, `edit_count` INTEGER NOT NULL, `thinking_override` TEXT, `folder_id` TEXT, `parent_session_id` TEXT, `parent_tool_use_id` TEXT, PRIMARY KEY(`id`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_sessions_folder_id` ON `sessions` (`folder_id`)");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_sessions_updated_at` ON `sessions` (`updated_at`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `messages` (`id` TEXT NOT NULL, `session_id` TEXT NOT NULL, `role` TEXT NOT NULL, `parts_json` TEXT NOT NULL, `created_at` INTEGER NOT NULL, `token_usage` TEXT, `sort_order` INTEGER NOT NULL, `reasoning_content` TEXT, `stream_interrupt_count` INTEGER NOT NULL, `updated_at` INTEGER, `error_info` TEXT, `model_id` TEXT, `model_display_name` TEXT, `provider_type` TEXT, `provider_instance_id` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`session_id`) REFERENCES `sessions`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_session_id_sort_order` ON `messages` (`session_id`, `sort_order`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `compact_markers` (`id` TEXT NOT NULL, `session_id` TEXT NOT NULL, `summary` TEXT NOT NULL, `first_kept_sort_order` INTEGER NOT NULL, `compacted_count` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, `ui_boundary_sort_order` INTEGER, `boundary_message_id` TEXT, `first_kept_message_id` TEXT, `last_compacted_message_id` TEXT, `version` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`session_id`) REFERENCES `sessions`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_compact_markers_session_id` ON `compact_markers` (`session_id`)");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_compact_markers_first_kept_message_id` ON `compact_markers` (`first_kept_message_id`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `webapp_shortcuts` (`id` TEXT NOT NULL, `html_path` TEXT NOT NULL, `path_scope` TEXT NOT NULL, `scope_context` TEXT, `title` TEXT NOT NULL, `icon_ref` TEXT NOT NULL, `icon_cache_path` TEXT, `created_at` INTEGER NOT NULL, `source_session_id` TEXT, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `folders` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `icon` TEXT, `color` TEXT, `origin` TEXT NOT NULL, `sort_index` INTEGER NOT NULL, `pinned_at` INTEGER, `description` TEXT, `created_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '831ed4ecd3f76fc46369d123773abc7a')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `sessions`");
                db.execSQL("DROP TABLE IF EXISTS `messages`");
                db.execSQL("DROP TABLE IF EXISTS `compact_markers`");
                db.execSQL("DROP TABLE IF EXISTS `webapp_shortcuts`");
                db.execSQL("DROP TABLE IF EXISTS `folders`");
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                AppDatabase_Impl.this.mDatabase = db;
                db.execSQL("PRAGMA foreign_keys = ON");
                AppDatabase_Impl.this.internalInitInvalidationTracker(db);
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap<String, TableInfo.Column> _columnsSessions = new HashMap<>(16);
                _columnsSessions.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsSessions.put(ChatSearchUnits.TITLE, new TableInfo.Column(ChatSearchUnits.TITLE, "TEXT", false, 0, null, 1));
                _columnsSessions.put("model_id", new TableInfo.Column("model_id", "TEXT", true, 0, null, 1));
                _columnsSessions.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                _columnsSessions.put("updated_at", new TableInfo.Column("updated_at", "INTEGER", true, 0, null, 1));
                _columnsSessions.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, 1));
                _columnsSessions.put("last_message", new TableInfo.Column("last_message", "TEXT", false, 0, null, 1));
                _columnsSessions.put("model_binding", new TableInfo.Column("model_binding", "TEXT", false, 0, null, 1));
                _columnsSessions.put("source", new TableInfo.Column("source", "TEXT", false, 0, null, 1));
                _columnsSessions.put("memory_enabled", new TableInfo.Column("memory_enabled", "INTEGER", true, 0, null, 1));
                _columnsSessions.put("pinned_at", new TableInfo.Column("pinned_at", "INTEGER", false, 0, null, 1));
                _columnsSessions.put("edit_count", new TableInfo.Column("edit_count", "INTEGER", true, 0, null, 1));
                _columnsSessions.put("thinking_override", new TableInfo.Column("thinking_override", "TEXT", false, 0, null, 1));
                _columnsSessions.put("folder_id", new TableInfo.Column("folder_id", "TEXT", false, 0, null, 1));
                _columnsSessions.put("parent_session_id", new TableInfo.Column("parent_session_id", "TEXT", false, 0, null, 1));
                _columnsSessions.put("parent_tool_use_id", new TableInfo.Column("parent_tool_use_id", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysSessions = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesSessions = new HashSet<>(2);
                _indicesSessions.add(new TableInfo.Index("index_sessions_folder_id", false, Arrays.asList("folder_id"), Arrays.asList("ASC")));
                _indicesSessions.add(new TableInfo.Index("index_sessions_updated_at", false, Arrays.asList("updated_at"), Arrays.asList("ASC")));
                TableInfo _infoSessions = new TableInfo(Routes.SESSION_LIST, _columnsSessions, _foreignKeysSessions, _indicesSessions);
                TableInfo _existingSessions = TableInfo.read(db, Routes.SESSION_LIST);
                if (!_infoSessions.equals(_existingSessions)) {
                    return new RoomOpenHelper.ValidationResult(false, "sessions(com.openminis.app.data.db.ChatSessionEntity).\n Expected:\n" + _infoSessions + "\n Found:\n" + _existingSessions);
                }
                HashMap<String, TableInfo.Column> _columnsMessages = new HashMap<>(15);
                _columnsMessages.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsMessages.put("session_id", new TableInfo.Column("session_id", "TEXT", true, 0, null, 1));
                _columnsMessages.put(InterfacesKt.DESCRIBED_ROLE, new TableInfo.Column(InterfacesKt.DESCRIBED_ROLE, "TEXT", true, 0, null, 1));
                _columnsMessages.put("parts_json", new TableInfo.Column("parts_json", "TEXT", true, 0, null, 1));
                _columnsMessages.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                _columnsMessages.put("token_usage", new TableInfo.Column("token_usage", "TEXT", false, 0, null, 1));
                _columnsMessages.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, 1));
                _columnsMessages.put("reasoning_content", new TableInfo.Column("reasoning_content", "TEXT", false, 0, null, 1));
                _columnsMessages.put("stream_interrupt_count", new TableInfo.Column("stream_interrupt_count", "INTEGER", true, 0, null, 1));
                _columnsMessages.put("updated_at", new TableInfo.Column("updated_at", "INTEGER", false, 0, null, 1));
                _columnsMessages.put("error_info", new TableInfo.Column("error_info", "TEXT", false, 0, null, 1));
                _columnsMessages.put("model_id", new TableInfo.Column("model_id", "TEXT", false, 0, null, 1));
                _columnsMessages.put("model_display_name", new TableInfo.Column("model_display_name", "TEXT", false, 0, null, 1));
                _columnsMessages.put("provider_type", new TableInfo.Column("provider_type", "TEXT", false, 0, null, 1));
                _columnsMessages.put("provider_instance_id", new TableInfo.Column("provider_instance_id", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysMessages = new HashSet<>(1);
                _foreignKeysMessages.add(new TableInfo.ForeignKey(Routes.SESSION_LIST, "CASCADE", "NO ACTION", Arrays.asList("session_id"), Arrays.asList("id")));
                HashSet<TableInfo.Index> _indicesMessages = new HashSet<>(1);
                _indicesMessages.add(new TableInfo.Index("index_messages_session_id_sort_order", false, Arrays.asList("session_id", "sort_order"), Arrays.asList("ASC", "ASC")));
                TableInfo _infoMessages = new TableInfo("messages", _columnsMessages, _foreignKeysMessages, _indicesMessages);
                TableInfo _existingMessages = TableInfo.read(db, "messages");
                if (!_infoMessages.equals(_existingMessages)) {
                    return new RoomOpenHelper.ValidationResult(false, "messages(com.openminis.app.data.db.MessageEntity).\n Expected:\n" + _infoMessages + "\n Found:\n" + _existingMessages);
                }
                HashMap<String, TableInfo.Column> _columnsCompactMarkers = new HashMap<>(11);
                _columnsCompactMarkers.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsCompactMarkers.put("session_id", new TableInfo.Column("session_id", "TEXT", true, 0, null, 1));
                _columnsCompactMarkers.put(ShellService.KEY_COPY_SUMMARY, new TableInfo.Column(ShellService.KEY_COPY_SUMMARY, "TEXT", true, 0, null, 1));
                _columnsCompactMarkers.put("first_kept_sort_order", new TableInfo.Column("first_kept_sort_order", "INTEGER", true, 0, null, 1));
                _columnsCompactMarkers.put("compacted_count", new TableInfo.Column("compacted_count", "INTEGER", true, 0, null, 1));
                _columnsCompactMarkers.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                _columnsCompactMarkers.put("ui_boundary_sort_order", new TableInfo.Column("ui_boundary_sort_order", "INTEGER", false, 0, null, 1));
                _columnsCompactMarkers.put("boundary_message_id", new TableInfo.Column("boundary_message_id", "TEXT", false, 0, null, 1));
                _columnsCompactMarkers.put("first_kept_message_id", new TableInfo.Column("first_kept_message_id", "TEXT", false, 0, null, 1));
                _columnsCompactMarkers.put("last_compacted_message_id", new TableInfo.Column("last_compacted_message_id", "TEXT", false, 0, null, 1));
                _columnsCompactMarkers.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysCompactMarkers = new HashSet<>(1);
                _foreignKeysCompactMarkers.add(new TableInfo.ForeignKey(Routes.SESSION_LIST, "CASCADE", "NO ACTION", Arrays.asList("session_id"), Arrays.asList("id")));
                HashSet<TableInfo.Index> _indicesCompactMarkers = new HashSet<>(2);
                _indicesCompactMarkers.add(new TableInfo.Index("index_compact_markers_session_id", false, Arrays.asList("session_id"), Arrays.asList("ASC")));
                _indicesCompactMarkers.add(new TableInfo.Index("index_compact_markers_first_kept_message_id", false, Arrays.asList("first_kept_message_id"), Arrays.asList("ASC")));
                TableInfo _infoCompactMarkers = new TableInfo("compact_markers", _columnsCompactMarkers, _foreignKeysCompactMarkers, _indicesCompactMarkers);
                TableInfo _existingCompactMarkers = TableInfo.read(db, "compact_markers");
                if (!_infoCompactMarkers.equals(_existingCompactMarkers)) {
                    return new RoomOpenHelper.ValidationResult(false, "compact_markers(com.openminis.app.data.db.CompactMarkerEntity).\n Expected:\n" + _infoCompactMarkers + "\n Found:\n" + _existingCompactMarkers);
                }
                HashMap<String, TableInfo.Column> _columnsWebappShortcuts = new HashMap<>(9);
                _columnsWebappShortcuts.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsWebappShortcuts.put("html_path", new TableInfo.Column("html_path", "TEXT", true, 0, null, 1));
                _columnsWebappShortcuts.put("path_scope", new TableInfo.Column("path_scope", "TEXT", true, 0, null, 1));
                _columnsWebappShortcuts.put("scope_context", new TableInfo.Column("scope_context", "TEXT", false, 0, null, 1));
                _columnsWebappShortcuts.put(ChatSearchUnits.TITLE, new TableInfo.Column(ChatSearchUnits.TITLE, "TEXT", true, 0, null, 1));
                _columnsWebappShortcuts.put("icon_ref", new TableInfo.Column("icon_ref", "TEXT", true, 0, null, 1));
                _columnsWebappShortcuts.put("icon_cache_path", new TableInfo.Column("icon_cache_path", "TEXT", false, 0, null, 1));
                _columnsWebappShortcuts.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                _columnsWebappShortcuts.put("source_session_id", new TableInfo.Column("source_session_id", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysWebappShortcuts = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesWebappShortcuts = new HashSet<>(0);
                TableInfo _infoWebappShortcuts = new TableInfo("webapp_shortcuts", _columnsWebappShortcuts, _foreignKeysWebappShortcuts, _indicesWebappShortcuts);
                TableInfo _existingWebappShortcuts = TableInfo.read(db, "webapp_shortcuts");
                if (!_infoWebappShortcuts.equals(_existingWebappShortcuts)) {
                    return new RoomOpenHelper.ValidationResult(false, "webapp_shortcuts(com.openminis.app.data.db.WebAppShortcutEntity).\n Expected:\n" + _infoWebappShortcuts + "\n Found:\n" + _existingWebappShortcuts);
                }
                HashMap<String, TableInfo.Column> _columnsFolders = new HashMap<>(10);
                _columnsFolders.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsFolders.put(HintConstants.AUTOFILL_HINT_NAME, new TableInfo.Column(HintConstants.AUTOFILL_HINT_NAME, "TEXT", true, 0, null, 1));
                _columnsFolders.put("icon", new TableInfo.Column("icon", "TEXT", false, 0, null, 1));
                _columnsFolders.put("color", new TableInfo.Column("color", "TEXT", false, 0, null, 1));
                _columnsFolders.put(HttpHeaders.ReferrerPolicyValues.ORIGIN, new TableInfo.Column(HttpHeaders.ReferrerPolicyValues.ORIGIN, "TEXT", true, 0, null, 1));
                _columnsFolders.put("sort_index", new TableInfo.Column("sort_index", "INTEGER", true, 0, null, 1));
                _columnsFolders.put("pinned_at", new TableInfo.Column("pinned_at", "INTEGER", false, 0, null, 1));
                _columnsFolders.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, 1));
                _columnsFolders.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                _columnsFolders.put("updated_at", new TableInfo.Column("updated_at", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysFolders = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesFolders = new HashSet<>(0);
                TableInfo _infoFolders = new TableInfo("folders", _columnsFolders, _foreignKeysFolders, _indicesFolders);
                TableInfo _existingFolders = TableInfo.read(db, "folders");
                return !_infoFolders.equals(_existingFolders) ? new RoomOpenHelper.ValidationResult(false, "folders(com.openminis.app.data.db.FolderEntity).\n Expected:\n" + _infoFolders + "\n Found:\n" + _existingFolders) : new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "831ed4ecd3f76fc46369d123773abc7a", "5c1b1c510eee724c2e51b7e97402e2c9");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap<String, String> _shadowTablesMap = new HashMap<>(0);
        HashMap<String, Set<String>> _viewTables = new HashMap<>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, Routes.SESSION_LIST, "messages", "compact_markers", "webapp_shortcuts", "folders");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        if (1 == 0) {
            try {
                _db.execSQL("PRAGMA foreign_keys = FALSE");
            } finally {
                super.endTransaction();
                if (1 == 0) {
                    _db.execSQL("PRAGMA foreign_keys = TRUE");
                }
                _db.query("PRAGMA wal_checkpoint(FULL)").close();
                if (!_db.inTransaction()) {
                    _db.execSQL("VACUUM");
                }
            }
        }
        super.beginTransaction();
        if (1 != 0) {
            _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
        }
        _db.execSQL("DELETE FROM `sessions`");
        _db.execSQL("DELETE FROM `messages`");
        _db.execSQL("DELETE FROM `compact_markers`");
        _db.execSQL("DELETE FROM `webapp_shortcuts`");
        _db.execSQL("DELETE FROM `folders`");
        super.setTransactionSuccessful();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(ChatDao.class, ChatDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(WebAppShortcutDao.class, WebAppShortcutDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<>();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        List<Migration> _autoMigrations = new ArrayList<>();
        return _autoMigrations;
    }

    @Override // com.openminis.app.data.db.AppDatabase
    public ChatDao chatDao() {
        ChatDao chatDao;
        if (this._chatDao != null) {
            return this._chatDao;
        }
        synchronized (this) {
            if (this._chatDao == null) {
                this._chatDao = new ChatDao_Impl(this);
            }
            chatDao = this._chatDao;
        }
        return chatDao;
    }

    @Override // com.openminis.app.data.db.AppDatabase
    public WebAppShortcutDao webAppShortcutDao() {
        WebAppShortcutDao webAppShortcutDao;
        if (this._webAppShortcutDao != null) {
            return this._webAppShortcutDao;
        }
        synchronized (this) {
            if (this._webAppShortcutDao == null) {
                this._webAppShortcutDao = new WebAppShortcutDao_Impl(this);
            }
            webAppShortcutDao = this._webAppShortcutDao;
        }
        return webAppShortcutDao;
    }
}
