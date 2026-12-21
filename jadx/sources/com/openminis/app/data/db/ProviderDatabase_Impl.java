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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes31.dex */
public final class ProviderDatabase_Impl extends ProviderDatabase {
    private volatile ProviderConfigDao _providerConfigDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(4) { // from class: com.openminis.app.data.db.ProviderDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `provider_instances` (`id` TEXT NOT NULL, `label` TEXT NOT NULL, `provider_type` TEXT NOT NULL, `credential_type` TEXT NOT NULL, `custom_base_url` TEXT, `append_v1_suffix` INTEGER NOT NULL, `use_responses_api` INTEGER NOT NULL, `azure_mode` INTEGER NOT NULL, `image_endpoint_mode` TEXT, `image_endpoint_resolved` TEXT, `custom_user_agent` TEXT, `is_enabled` INTEGER NOT NULL, `sort_order` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `provider_model_entries` (`id` TEXT NOT NULL, `provider_instance_id` TEXT NOT NULL, `base_model_json` TEXT NOT NULL, `overrides_json` TEXT, `is_custom` INTEGER NOT NULL, `is_hidden` INTEGER NOT NULL, `sort_order` INTEGER NOT NULL, `user_modified_at` INTEGER, PRIMARY KEY(`id`), FOREIGN KEY(`provider_instance_id`) REFERENCES `provider_instances`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_provider_model_entries_provider_instance_id` ON `provider_model_entries` (`provider_instance_id`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `provider_model_groups` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `strategy` TEXT NOT NULL, `fallback_strategy` TEXT NOT NULL, `default_thinking_level` TEXT, `context_limit_tokens` INTEGER, `last_context_limit_tokens` INTEGER, `member_entry_ids_json` TEXT NOT NULL, `sort_order` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `provider_agent_loop_ids` (`kind` TEXT NOT NULL, `target_id` TEXT NOT NULL, `sort_order` INTEGER NOT NULL, PRIMARY KEY(`kind`, `target_id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `provider_config_meta` (`key` TEXT NOT NULL, `value` TEXT, PRIMARY KEY(`key`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `provider_thinking_rules` (`id` TEXT NOT NULL, `provider_instance_id` TEXT NOT NULL, `label` TEXT NOT NULL, `scope_kind` TEXT NOT NULL, `scope_pattern` TEXT, `wire_format_json` TEXT, `reasoning_echo_json` TEXT, `sort_order` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_provider_thinking_rules_provider_instance_id` ON `provider_thinking_rules` (`provider_instance_id`)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '728a7352098cf04bdd5ae4794493998a')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `provider_instances`");
                db.execSQL("DROP TABLE IF EXISTS `provider_model_entries`");
                db.execSQL("DROP TABLE IF EXISTS `provider_model_groups`");
                db.execSQL("DROP TABLE IF EXISTS `provider_agent_loop_ids`");
                db.execSQL("DROP TABLE IF EXISTS `provider_config_meta`");
                db.execSQL("DROP TABLE IF EXISTS `provider_thinking_rules`");
                List<? extends RoomDatabase.Callback> _callbacks = ProviderDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List<? extends RoomDatabase.Callback> _callbacks = ProviderDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                ProviderDatabase_Impl.this.mDatabase = db;
                db.execSQL("PRAGMA foreign_keys = ON");
                ProviderDatabase_Impl.this.internalInitInvalidationTracker(db);
                List<? extends RoomDatabase.Callback> _callbacks = ProviderDatabase_Impl.this.mCallbacks;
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
                HashMap<String, TableInfo.Column> _columnsProviderInstances = new HashMap<>(14);
                _columnsProviderInstances.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsProviderInstances.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, 1));
                _columnsProviderInstances.put("provider_type", new TableInfo.Column("provider_type", "TEXT", true, 0, null, 1));
                _columnsProviderInstances.put("credential_type", new TableInfo.Column("credential_type", "TEXT", true, 0, null, 1));
                _columnsProviderInstances.put("custom_base_url", new TableInfo.Column("custom_base_url", "TEXT", false, 0, null, 1));
                _columnsProviderInstances.put("append_v1_suffix", new TableInfo.Column("append_v1_suffix", "INTEGER", true, 0, null, 1));
                _columnsProviderInstances.put("use_responses_api", new TableInfo.Column("use_responses_api", "INTEGER", true, 0, null, 1));
                _columnsProviderInstances.put("azure_mode", new TableInfo.Column("azure_mode", "INTEGER", true, 0, null, 1));
                _columnsProviderInstances.put("image_endpoint_mode", new TableInfo.Column("image_endpoint_mode", "TEXT", false, 0, null, 1));
                _columnsProviderInstances.put("image_endpoint_resolved", new TableInfo.Column("image_endpoint_resolved", "TEXT", false, 0, null, 1));
                _columnsProviderInstances.put("custom_user_agent", new TableInfo.Column("custom_user_agent", "TEXT", false, 0, null, 1));
                _columnsProviderInstances.put("is_enabled", new TableInfo.Column("is_enabled", "INTEGER", true, 0, null, 1));
                _columnsProviderInstances.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, 1));
                _columnsProviderInstances.put("created_at", new TableInfo.Column("created_at", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysProviderInstances = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesProviderInstances = new HashSet<>(0);
                TableInfo _infoProviderInstances = new TableInfo("provider_instances", _columnsProviderInstances, _foreignKeysProviderInstances, _indicesProviderInstances);
                TableInfo _existingProviderInstances = TableInfo.read(db, "provider_instances");
                if (!_infoProviderInstances.equals(_existingProviderInstances)) {
                    return new RoomOpenHelper.ValidationResult(false, "provider_instances(com.openminis.app.data.db.ProviderInstanceEntity).\n Expected:\n" + _infoProviderInstances + "\n Found:\n" + _existingProviderInstances);
                }
                HashMap<String, TableInfo.Column> _columnsProviderModelEntries = new HashMap<>(8);
                _columnsProviderModelEntries.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsProviderModelEntries.put("provider_instance_id", new TableInfo.Column("provider_instance_id", "TEXT", true, 0, null, 1));
                _columnsProviderModelEntries.put("base_model_json", new TableInfo.Column("base_model_json", "TEXT", true, 0, null, 1));
                _columnsProviderModelEntries.put("overrides_json", new TableInfo.Column("overrides_json", "TEXT", false, 0, null, 1));
                _columnsProviderModelEntries.put("is_custom", new TableInfo.Column("is_custom", "INTEGER", true, 0, null, 1));
                _columnsProviderModelEntries.put("is_hidden", new TableInfo.Column("is_hidden", "INTEGER", true, 0, null, 1));
                _columnsProviderModelEntries.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, 1));
                _columnsProviderModelEntries.put("user_modified_at", new TableInfo.Column("user_modified_at", "INTEGER", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysProviderModelEntries = new HashSet<>(1);
                _foreignKeysProviderModelEntries.add(new TableInfo.ForeignKey("provider_instances", "CASCADE", "NO ACTION", Arrays.asList("provider_instance_id"), Arrays.asList("id")));
                HashSet<TableInfo.Index> _indicesProviderModelEntries = new HashSet<>(1);
                _indicesProviderModelEntries.add(new TableInfo.Index("index_provider_model_entries_provider_instance_id", false, Arrays.asList("provider_instance_id"), Arrays.asList("ASC")));
                TableInfo _infoProviderModelEntries = new TableInfo("provider_model_entries", _columnsProviderModelEntries, _foreignKeysProviderModelEntries, _indicesProviderModelEntries);
                TableInfo _existingProviderModelEntries = TableInfo.read(db, "provider_model_entries");
                if (!_infoProviderModelEntries.equals(_existingProviderModelEntries)) {
                    return new RoomOpenHelper.ValidationResult(false, "provider_model_entries(com.openminis.app.data.db.ProviderModelEntryEntity).\n Expected:\n" + _infoProviderModelEntries + "\n Found:\n" + _existingProviderModelEntries);
                }
                HashMap<String, TableInfo.Column> _columnsProviderModelGroups = new HashMap<>(9);
                _columnsProviderModelGroups.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsProviderModelGroups.put(HintConstants.AUTOFILL_HINT_NAME, new TableInfo.Column(HintConstants.AUTOFILL_HINT_NAME, "TEXT", true, 0, null, 1));
                _columnsProviderModelGroups.put("strategy", new TableInfo.Column("strategy", "TEXT", true, 0, null, 1));
                _columnsProviderModelGroups.put("fallback_strategy", new TableInfo.Column("fallback_strategy", "TEXT", true, 0, null, 1));
                _columnsProviderModelGroups.put("default_thinking_level", new TableInfo.Column("default_thinking_level", "TEXT", false, 0, null, 1));
                _columnsProviderModelGroups.put("context_limit_tokens", new TableInfo.Column("context_limit_tokens", "INTEGER", false, 0, null, 1));
                _columnsProviderModelGroups.put("last_context_limit_tokens", new TableInfo.Column("last_context_limit_tokens", "INTEGER", false, 0, null, 1));
                _columnsProviderModelGroups.put("member_entry_ids_json", new TableInfo.Column("member_entry_ids_json", "TEXT", true, 0, null, 1));
                _columnsProviderModelGroups.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysProviderModelGroups = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesProviderModelGroups = new HashSet<>(0);
                TableInfo _infoProviderModelGroups = new TableInfo("provider_model_groups", _columnsProviderModelGroups, _foreignKeysProviderModelGroups, _indicesProviderModelGroups);
                TableInfo _existingProviderModelGroups = TableInfo.read(db, "provider_model_groups");
                if (!_infoProviderModelGroups.equals(_existingProviderModelGroups)) {
                    return new RoomOpenHelper.ValidationResult(false, "provider_model_groups(com.openminis.app.data.db.ProviderModelGroupEntity).\n Expected:\n" + _infoProviderModelGroups + "\n Found:\n" + _existingProviderModelGroups);
                }
                HashMap<String, TableInfo.Column> _columnsProviderAgentLoopIds = new HashMap<>(3);
                _columnsProviderAgentLoopIds.put("kind", new TableInfo.Column("kind", "TEXT", true, 1, null, 1));
                _columnsProviderAgentLoopIds.put("target_id", new TableInfo.Column("target_id", "TEXT", true, 2, null, 1));
                _columnsProviderAgentLoopIds.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysProviderAgentLoopIds = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesProviderAgentLoopIds = new HashSet<>(0);
                TableInfo _infoProviderAgentLoopIds = new TableInfo("provider_agent_loop_ids", _columnsProviderAgentLoopIds, _foreignKeysProviderAgentLoopIds, _indicesProviderAgentLoopIds);
                TableInfo _existingProviderAgentLoopIds = TableInfo.read(db, "provider_agent_loop_ids");
                if (!_infoProviderAgentLoopIds.equals(_existingProviderAgentLoopIds)) {
                    return new RoomOpenHelper.ValidationResult(false, "provider_agent_loop_ids(com.openminis.app.data.db.ProviderAgentLoopIdEntity).\n Expected:\n" + _infoProviderAgentLoopIds + "\n Found:\n" + _existingProviderAgentLoopIds);
                }
                HashMap<String, TableInfo.Column> _columnsProviderConfigMeta = new HashMap<>(2);
                _columnsProviderConfigMeta.put("key", new TableInfo.Column("key", "TEXT", true, 1, null, 1));
                _columnsProviderConfigMeta.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysProviderConfigMeta = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesProviderConfigMeta = new HashSet<>(0);
                TableInfo _infoProviderConfigMeta = new TableInfo("provider_config_meta", _columnsProviderConfigMeta, _foreignKeysProviderConfigMeta, _indicesProviderConfigMeta);
                TableInfo _existingProviderConfigMeta = TableInfo.read(db, "provider_config_meta");
                if (!_infoProviderConfigMeta.equals(_existingProviderConfigMeta)) {
                    return new RoomOpenHelper.ValidationResult(false, "provider_config_meta(com.openminis.app.data.db.ProviderConfigMetaEntity).\n Expected:\n" + _infoProviderConfigMeta + "\n Found:\n" + _existingProviderConfigMeta);
                }
                HashMap<String, TableInfo.Column> _columnsProviderThinkingRules = new HashMap<>(8);
                _columnsProviderThinkingRules.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsProviderThinkingRules.put("provider_instance_id", new TableInfo.Column("provider_instance_id", "TEXT", true, 0, null, 1));
                _columnsProviderThinkingRules.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, 1));
                _columnsProviderThinkingRules.put("scope_kind", new TableInfo.Column("scope_kind", "TEXT", true, 0, null, 1));
                _columnsProviderThinkingRules.put("scope_pattern", new TableInfo.Column("scope_pattern", "TEXT", false, 0, null, 1));
                _columnsProviderThinkingRules.put("wire_format_json", new TableInfo.Column("wire_format_json", "TEXT", false, 0, null, 1));
                _columnsProviderThinkingRules.put("reasoning_echo_json", new TableInfo.Column("reasoning_echo_json", "TEXT", false, 0, null, 1));
                _columnsProviderThinkingRules.put("sort_order", new TableInfo.Column("sort_order", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysProviderThinkingRules = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesProviderThinkingRules = new HashSet<>(1);
                _indicesProviderThinkingRules.add(new TableInfo.Index("index_provider_thinking_rules_provider_instance_id", false, Arrays.asList("provider_instance_id"), Arrays.asList("ASC")));
                TableInfo _infoProviderThinkingRules = new TableInfo("provider_thinking_rules", _columnsProviderThinkingRules, _foreignKeysProviderThinkingRules, _indicesProviderThinkingRules);
                TableInfo _existingProviderThinkingRules = TableInfo.read(db, "provider_thinking_rules");
                if (!_infoProviderThinkingRules.equals(_existingProviderThinkingRules)) {
                    return new RoomOpenHelper.ValidationResult(false, "provider_thinking_rules(com.openminis.app.data.db.ProviderThinkingRuleEntity).\n Expected:\n" + _infoProviderThinkingRules + "\n Found:\n" + _existingProviderThinkingRules);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "728a7352098cf04bdd5ae4794493998a", "470d867cac6e0fbbd5e3657b8bc15441");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap<String, String> _shadowTablesMap = new HashMap<>(0);
        HashMap<String, Set<String>> _viewTables = new HashMap<>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "provider_instances", "provider_model_entries", "provider_model_groups", "provider_agent_loop_ids", "provider_config_meta", "provider_thinking_rules");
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
        _db.execSQL("DELETE FROM `provider_instances`");
        _db.execSQL("DELETE FROM `provider_model_entries`");
        _db.execSQL("DELETE FROM `provider_model_groups`");
        _db.execSQL("DELETE FROM `provider_agent_loop_ids`");
        _db.execSQL("DELETE FROM `provider_config_meta`");
        _db.execSQL("DELETE FROM `provider_thinking_rules`");
        super.setTransactionSuccessful();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(ProviderConfigDao.class, ProviderConfigDao_Impl.getRequiredConverters());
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

    @Override // com.openminis.app.data.db.ProviderDatabase
    public ProviderConfigDao providerConfigDao() {
        ProviderConfigDao providerConfigDao;
        if (this._providerConfigDao != null) {
            return this._providerConfigDao;
        }
        synchronized (this) {
            if (this._providerConfigDao == null) {
                this._providerConfigDao = new ProviderConfigDao_Impl(this);
            }
            providerConfigDao = this._providerConfigDao;
        }
        return providerConfigDao;
    }
}
