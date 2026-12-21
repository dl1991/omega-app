package com.openminis.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.autofill.HintConstants;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes31.dex */
public final class ProviderConfigDao_Impl implements ProviderConfigDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<ProviderAgentLoopIdEntity> __insertionAdapterOfProviderAgentLoopIdEntity;
    private final EntityInsertionAdapter<ProviderConfigMetaEntity> __insertionAdapterOfProviderConfigMetaEntity;
    private final EntityInsertionAdapter<ProviderInstanceEntity> __insertionAdapterOfProviderInstanceEntity;
    private final EntityInsertionAdapter<ProviderModelEntryEntity> __insertionAdapterOfProviderModelEntryEntity;
    private final EntityInsertionAdapter<ProviderModelGroupEntity> __insertionAdapterOfProviderModelGroupEntity;
    private final EntityInsertionAdapter<ProviderThinkingRuleEntity> __insertionAdapterOfProviderThinkingRuleEntity;
    private final SharedSQLiteStatement __preparedStmtOfClearAgentLoopIds;
    private final SharedSQLiteStatement __preparedStmtOfClearEntries;
    private final SharedSQLiteStatement __preparedStmtOfClearGroups;
    private final SharedSQLiteStatement __preparedStmtOfClearInstances;
    private final SharedSQLiteStatement __preparedStmtOfClearMeta;
    private final SharedSQLiteStatement __preparedStmtOfDeleteThinkingRule;
    private final SharedSQLiteStatement __preparedStmtOfDeleteThinkingRulesForInstance;

    public ProviderConfigDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfProviderInstanceEntity = new EntityInsertionAdapter<ProviderInstanceEntity>(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `provider_instances` (`id`,`label`,`provider_type`,`credential_type`,`custom_base_url`,`append_v1_suffix`,`use_responses_api`,`azure_mode`,`image_endpoint_mode`,`image_endpoint_resolved`,`custom_user_agent`,`is_enabled`,`sort_order`,`created_at`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ProviderInstanceEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getLabel());
                statement.bindString(3, entity.getProviderType());
                statement.bindString(4, entity.getCredentialType());
                if (entity.getCustomBaseURL() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getCustomBaseURL());
                }
                statement.bindLong(6, entity.getAppendV1Suffix());
                statement.bindLong(7, entity.getUseResponsesAPI());
                statement.bindLong(8, entity.getAzureMode());
                if (entity.getImageEndpointMode() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, entity.getImageEndpointMode());
                }
                if (entity.getImageEndpointResolved() == null) {
                    statement.bindNull(10);
                } else {
                    statement.bindString(10, entity.getImageEndpointResolved());
                }
                if (entity.getCustomUserAgent() == null) {
                    statement.bindNull(11);
                } else {
                    statement.bindString(11, entity.getCustomUserAgent());
                }
                statement.bindLong(12, entity.isEnabled());
                statement.bindLong(13, entity.getSortOrder());
                statement.bindLong(14, entity.getCreatedAt());
            }
        };
        this.__insertionAdapterOfProviderModelEntryEntity = new EntityInsertionAdapter<ProviderModelEntryEntity>(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `provider_model_entries` (`id`,`provider_instance_id`,`base_model_json`,`overrides_json`,`is_custom`,`is_hidden`,`sort_order`,`user_modified_at`) VALUES (?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ProviderModelEntryEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getProviderInstanceId());
                statement.bindString(3, entity.getBaseModelJson());
                if (entity.getOverridesJson() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getOverridesJson());
                }
                statement.bindLong(5, entity.isCustom());
                statement.bindLong(6, entity.isHidden());
                statement.bindLong(7, entity.getSortOrder());
                if (entity.getUserModifiedAt() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindLong(8, entity.getUserModifiedAt().longValue());
                }
            }
        };
        this.__insertionAdapterOfProviderModelGroupEntity = new EntityInsertionAdapter<ProviderModelGroupEntity>(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `provider_model_groups` (`id`,`name`,`strategy`,`fallback_strategy`,`default_thinking_level`,`context_limit_tokens`,`last_context_limit_tokens`,`member_entry_ids_json`,`sort_order`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ProviderModelGroupEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getName());
                statement.bindString(3, entity.getStrategy());
                statement.bindString(4, entity.getFallbackStrategy());
                if (entity.getDefaultThinkingLevel() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getDefaultThinkingLevel());
                }
                if (entity.getContextLimitTokens() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindLong(6, entity.getContextLimitTokens().intValue());
                }
                if (entity.getLastContextLimitTokens() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindLong(7, entity.getLastContextLimitTokens().intValue());
                }
                statement.bindString(8, entity.getMemberEntryIdsJson());
                statement.bindLong(9, entity.getSortOrder());
            }
        };
        this.__insertionAdapterOfProviderAgentLoopIdEntity = new EntityInsertionAdapter<ProviderAgentLoopIdEntity>(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `provider_agent_loop_ids` (`kind`,`target_id`,`sort_order`) VALUES (?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ProviderAgentLoopIdEntity entity) {
                statement.bindString(1, entity.getKind());
                statement.bindString(2, entity.getTargetId());
                statement.bindLong(3, entity.getSortOrder());
            }
        };
        this.__insertionAdapterOfProviderConfigMetaEntity = new EntityInsertionAdapter<ProviderConfigMetaEntity>(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `provider_config_meta` (`key`,`value`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ProviderConfigMetaEntity entity) {
                statement.bindString(1, entity.getKey());
                if (entity.getValue() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getValue());
                }
            }
        };
        this.__insertionAdapterOfProviderThinkingRuleEntity = new EntityInsertionAdapter<ProviderThinkingRuleEntity>(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `provider_thinking_rules` (`id`,`provider_instance_id`,`label`,`scope_kind`,`scope_pattern`,`wire_format_json`,`reasoning_echo_json`,`sort_order`) VALUES (?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ProviderThinkingRuleEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getProviderInstanceId());
                statement.bindString(3, entity.getLabel());
                statement.bindString(4, entity.getScopeKind());
                if (entity.getScopePattern() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getScopePattern());
                }
                if (entity.getWireFormatJson() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getWireFormatJson());
                }
                if (entity.getReasoningEchoJson() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindString(7, entity.getReasoningEchoJson());
                }
                statement.bindLong(8, entity.getSortOrder());
            }
        };
        this.__preparedStmtOfClearInstances = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_instances";
            }
        };
        this.__preparedStmtOfClearEntries = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_model_entries";
            }
        };
        this.__preparedStmtOfClearGroups = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_model_groups";
            }
        };
        this.__preparedStmtOfClearAgentLoopIds = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_agent_loop_ids";
            }
        };
        this.__preparedStmtOfClearMeta = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_config_meta";
            }
        };
        this.__preparedStmtOfDeleteThinkingRule = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_thinking_rules WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteThinkingRulesForInstance = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM provider_thinking_rules WHERE provider_instance_id = ?";
            }
        };
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object upsertInstances(final List<ProviderInstanceEntity> rows, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.14
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ProviderConfigDao_Impl.this.__db.beginTransaction();
                try {
                    ProviderConfigDao_Impl.this.__insertionAdapterOfProviderInstanceEntity.insert((Iterable) rows);
                    ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProviderConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object upsertEntries(final List<ProviderModelEntryEntity> rows, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.15
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ProviderConfigDao_Impl.this.__db.beginTransaction();
                try {
                    ProviderConfigDao_Impl.this.__insertionAdapterOfProviderModelEntryEntity.insert((Iterable) rows);
                    ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProviderConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object upsertGroups(final List<ProviderModelGroupEntity> rows, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.16
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ProviderConfigDao_Impl.this.__db.beginTransaction();
                try {
                    ProviderConfigDao_Impl.this.__insertionAdapterOfProviderModelGroupEntity.insert((Iterable) rows);
                    ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProviderConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object upsertAgentLoopIds(final List<ProviderAgentLoopIdEntity> rows, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.17
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ProviderConfigDao_Impl.this.__db.beginTransaction();
                try {
                    ProviderConfigDao_Impl.this.__insertionAdapterOfProviderAgentLoopIdEntity.insert((Iterable) rows);
                    ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProviderConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object upsertMeta(final List<ProviderConfigMetaEntity> rows, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.18
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ProviderConfigDao_Impl.this.__db.beginTransaction();
                try {
                    ProviderConfigDao_Impl.this.__insertionAdapterOfProviderConfigMetaEntity.insert((Iterable) rows);
                    ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProviderConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object upsertThinkingRule(final ProviderThinkingRuleEntity row, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.19
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ProviderConfigDao_Impl.this.__db.beginTransaction();
                try {
                    ProviderConfigDao_Impl.this.__insertionAdapterOfProviderThinkingRuleEntity.insert(row);
                    ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProviderConfigDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$replaceAll$0(List instances, List entries, List groups, List loopIds, List meta, Continuation __cont) {
        return ProviderConfigDao.DefaultImpls.replaceAll(this, instances, entries, groups, loopIds, meta, __cont);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object replaceAll(final List<ProviderInstanceEntity> instances, final List<ProviderModelEntryEntity> entries, final List<ProviderModelGroupEntity> groups, final List<ProviderAgentLoopIdEntity> loopIds, final List<ProviderConfigMetaEntity> meta, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$replaceAll$0(instances, entries, groups, loopIds, meta, (Continuation) obj);
            }
        }, $completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$replaceThinkingRules$1(String instanceId, List rows, Continuation __cont) {
        return ProviderConfigDao.DefaultImpls.replaceThinkingRules(this, instanceId, rows, __cont);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object replaceThinkingRules(final String instanceId, final List<ProviderThinkingRuleEntity> rows, final Continuation<? super Unit> $completion) {
        return RoomDatabaseKt.withTransaction(this.__db, new Function1() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$replaceThinkingRules$1(instanceId, rows, (Continuation) obj);
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object clearInstances(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.20
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfClearInstances.acquire();
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfClearInstances.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfClearInstances.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object clearEntries(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.21
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfClearEntries.acquire();
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfClearEntries.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfClearEntries.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object clearGroups(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.22
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfClearGroups.acquire();
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfClearGroups.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfClearGroups.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object clearAgentLoopIds(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.23
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfClearAgentLoopIds.acquire();
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfClearAgentLoopIds.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfClearAgentLoopIds.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object clearMeta(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.24
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfClearMeta.acquire();
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfClearMeta.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfClearMeta.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object deleteThinkingRule(final String id, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.25
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfDeleteThinkingRule.acquire();
                _stmt.bindString(1, id);
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfDeleteThinkingRule.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfDeleteThinkingRule.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object deleteThinkingRulesForInstance(final String instanceId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.26
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ProviderConfigDao_Impl.this.__preparedStmtOfDeleteThinkingRulesForInstance.acquire();
                _stmt.bindString(1, instanceId);
                try {
                    ProviderConfigDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ProviderConfigDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        ProviderConfigDao_Impl.this.__preparedStmtOfDeleteThinkingRulesForInstance.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ProviderConfigDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProviderConfigDao_Impl.this.__preparedStmtOfDeleteThinkingRulesForInstance.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadInstances(final Continuation<? super List<ProviderInstanceEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_instances ORDER BY sort_order ASC, created_at ASC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderInstanceEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.27
            @Override // java.util.concurrent.Callable
            public List<ProviderInstanceEntity> call() throws Exception {
                AnonymousClass27 anonymousClass27;
                String _tmpCustomBaseURL;
                String _tmpImageEndpointMode;
                String _tmpImageEndpointResolved;
                String _tmpCustomUserAgent;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
                    int _cursorIndexOfProviderType = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_type");
                    int _cursorIndexOfCredentialType = CursorUtil.getColumnIndexOrThrow(_cursor, "credential_type");
                    int _cursorIndexOfCustomBaseURL = CursorUtil.getColumnIndexOrThrow(_cursor, "custom_base_url");
                    int _cursorIndexOfAppendV1Suffix = CursorUtil.getColumnIndexOrThrow(_cursor, "append_v1_suffix");
                    int _cursorIndexOfUseResponsesAPI = CursorUtil.getColumnIndexOrThrow(_cursor, "use_responses_api");
                    int _cursorIndexOfAzureMode = CursorUtil.getColumnIndexOrThrow(_cursor, "azure_mode");
                    int _cursorIndexOfImageEndpointMode = CursorUtil.getColumnIndexOrThrow(_cursor, "image_endpoint_mode");
                    int _cursorIndexOfImageEndpointResolved = CursorUtil.getColumnIndexOrThrow(_cursor, "image_endpoint_resolved");
                    int _cursorIndexOfCustomUserAgent = CursorUtil.getColumnIndexOrThrow(_cursor, "custom_user_agent");
                    int _cursorIndexOfIsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "is_enabled");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    try {
                        int _cursorIndexOfCreatedAt2 = _cursorIndexOfCreatedAt;
                        int _cursorIndexOfCreatedAt3 = _cursor.getCount();
                        List<ProviderInstanceEntity> _result = new ArrayList<>(_cursorIndexOfCreatedAt3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
                            String _tmpProviderType = _cursor.getString(_cursorIndexOfProviderType);
                            String _tmpCredentialType = _cursor.getString(_cursorIndexOfCredentialType);
                            if (_cursor.isNull(_cursorIndexOfCustomBaseURL)) {
                                _tmpCustomBaseURL = null;
                            } else {
                                _tmpCustomBaseURL = _cursor.getString(_cursorIndexOfCustomBaseURL);
                            }
                            int _tmpAppendV1Suffix = _cursor.getInt(_cursorIndexOfAppendV1Suffix);
                            int _tmpUseResponsesAPI = _cursor.getInt(_cursorIndexOfUseResponsesAPI);
                            int _tmpAzureMode = _cursor.getInt(_cursorIndexOfAzureMode);
                            if (_cursor.isNull(_cursorIndexOfImageEndpointMode)) {
                                _tmpImageEndpointMode = null;
                            } else {
                                String _tmpImageEndpointMode2 = _cursor.getString(_cursorIndexOfImageEndpointMode);
                                _tmpImageEndpointMode = _tmpImageEndpointMode2;
                            }
                            if (_cursor.isNull(_cursorIndexOfImageEndpointResolved)) {
                                _tmpImageEndpointResolved = null;
                            } else {
                                String _tmpImageEndpointResolved2 = _cursor.getString(_cursorIndexOfImageEndpointResolved);
                                _tmpImageEndpointResolved = _tmpImageEndpointResolved2;
                            }
                            if (_cursor.isNull(_cursorIndexOfCustomUserAgent)) {
                                _tmpCustomUserAgent = null;
                            } else {
                                String _tmpCustomUserAgent2 = _cursor.getString(_cursorIndexOfCustomUserAgent);
                                _tmpCustomUserAgent = _tmpCustomUserAgent2;
                            }
                            int _tmpIsEnabled = _cursor.getInt(_cursorIndexOfIsEnabled);
                            int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfCreatedAt2;
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfId3);
                            ProviderInstanceEntity _item = new ProviderInstanceEntity(_tmpId, _tmpLabel, _tmpProviderType, _tmpCredentialType, _tmpCustomBaseURL, _tmpAppendV1Suffix, _tmpUseResponsesAPI, _tmpAzureMode, _tmpImageEndpointMode, _tmpImageEndpointResolved, _tmpCustomUserAgent, _tmpIsEnabled, _tmpSortOrder, _tmpCreatedAt);
                            _cursorIndexOfCreatedAt2 = _cursorIndexOfId3;
                            _result.add(_item);
                            _cursorIndexOfId = _cursorIndexOfId2;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass27 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass27 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadEntries(final Continuation<? super List<ProviderModelEntryEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_model_entries ORDER BY provider_instance_id, sort_order ASC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderModelEntryEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.28
            @Override // java.util.concurrent.Callable
            public List<ProviderModelEntryEntity> call() throws Exception {
                String _tmpOverridesJson;
                Long _tmpUserModifiedAt;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                    int _cursorIndexOfBaseModelJson = CursorUtil.getColumnIndexOrThrow(_cursor, "base_model_json");
                    int _cursorIndexOfOverridesJson = CursorUtil.getColumnIndexOrThrow(_cursor, "overrides_json");
                    int _cursorIndexOfIsCustom = CursorUtil.getColumnIndexOrThrow(_cursor, "is_custom");
                    int _cursorIndexOfIsHidden = CursorUtil.getColumnIndexOrThrow(_cursor, "is_hidden");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfUserModifiedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "user_modified_at");
                    List<ProviderModelEntryEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderInstanceId);
                        String _tmpBaseModelJson = _cursor.getString(_cursorIndexOfBaseModelJson);
                        if (_cursor.isNull(_cursorIndexOfOverridesJson)) {
                            _tmpOverridesJson = null;
                        } else {
                            _tmpOverridesJson = _cursor.getString(_cursorIndexOfOverridesJson);
                        }
                        int _tmpIsCustom = _cursor.getInt(_cursorIndexOfIsCustom);
                        int _tmpIsHidden = _cursor.getInt(_cursorIndexOfIsHidden);
                        int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                        if (_cursor.isNull(_cursorIndexOfUserModifiedAt)) {
                            _tmpUserModifiedAt = null;
                        } else {
                            _tmpUserModifiedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfUserModifiedAt));
                        }
                        ProviderModelEntryEntity _item = new ProviderModelEntryEntity(_tmpId, _tmpProviderInstanceId, _tmpBaseModelJson, _tmpOverridesJson, _tmpIsCustom, _tmpIsHidden, _tmpSortOrder, _tmpUserModifiedAt);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadGroups(final Continuation<? super List<ProviderModelGroupEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_model_groups ORDER BY sort_order ASC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderModelGroupEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.29
            @Override // java.util.concurrent.Callable
            public List<ProviderModelGroupEntity> call() throws Exception {
                String _tmpDefaultThinkingLevel;
                Integer _tmpContextLimitTokens;
                Integer _tmpLastContextLimitTokens;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfStrategy = CursorUtil.getColumnIndexOrThrow(_cursor, "strategy");
                    int _cursorIndexOfFallbackStrategy = CursorUtil.getColumnIndexOrThrow(_cursor, "fallback_strategy");
                    int _cursorIndexOfDefaultThinkingLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "default_thinking_level");
                    int _cursorIndexOfContextLimitTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "context_limit_tokens");
                    int _cursorIndexOfLastContextLimitTokens = CursorUtil.getColumnIndexOrThrow(_cursor, "last_context_limit_tokens");
                    int _cursorIndexOfMemberEntryIdsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "member_entry_ids_json");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    List<ProviderModelGroupEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        String _tmpStrategy = _cursor.getString(_cursorIndexOfStrategy);
                        String _tmpFallbackStrategy = _cursor.getString(_cursorIndexOfFallbackStrategy);
                        if (_cursor.isNull(_cursorIndexOfDefaultThinkingLevel)) {
                            _tmpDefaultThinkingLevel = null;
                        } else {
                            _tmpDefaultThinkingLevel = _cursor.getString(_cursorIndexOfDefaultThinkingLevel);
                        }
                        if (_cursor.isNull(_cursorIndexOfContextLimitTokens)) {
                            _tmpContextLimitTokens = null;
                        } else {
                            _tmpContextLimitTokens = Integer.valueOf(_cursor.getInt(_cursorIndexOfContextLimitTokens));
                        }
                        if (_cursor.isNull(_cursorIndexOfLastContextLimitTokens)) {
                            _tmpLastContextLimitTokens = null;
                        } else {
                            _tmpLastContextLimitTokens = Integer.valueOf(_cursor.getInt(_cursorIndexOfLastContextLimitTokens));
                        }
                        String _tmpMemberEntryIdsJson = _cursor.getString(_cursorIndexOfMemberEntryIdsJson);
                        int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                        ProviderModelGroupEntity _item = new ProviderModelGroupEntity(_tmpId, _tmpName, _tmpStrategy, _tmpFallbackStrategy, _tmpDefaultThinkingLevel, _tmpContextLimitTokens, _tmpLastContextLimitTokens, _tmpMemberEntryIdsJson, _tmpSortOrder);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadAgentLoopIds(final Continuation<? super List<ProviderAgentLoopIdEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_agent_loop_ids ORDER BY kind, sort_order ASC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderAgentLoopIdEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.30
            @Override // java.util.concurrent.Callable
            public List<ProviderAgentLoopIdEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfKind = CursorUtil.getColumnIndexOrThrow(_cursor, "kind");
                    int _cursorIndexOfTargetId = CursorUtil.getColumnIndexOrThrow(_cursor, "target_id");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    List<ProviderAgentLoopIdEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpKind = _cursor.getString(_cursorIndexOfKind);
                        String _tmpTargetId = _cursor.getString(_cursorIndexOfTargetId);
                        int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                        ProviderAgentLoopIdEntity _item = new ProviderAgentLoopIdEntity(_tmpKind, _tmpTargetId, _tmpSortOrder);
                        _result.add(_item);
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadMeta(final Continuation<? super List<ProviderConfigMetaEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_config_meta", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderConfigMetaEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.31
            @Override // java.util.concurrent.Callable
            public List<ProviderConfigMetaEntity> call() throws Exception {
                String _tmpValue;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfKey = CursorUtil.getColumnIndexOrThrow(_cursor, "key");
                    int _cursorIndexOfValue = CursorUtil.getColumnIndexOrThrow(_cursor, "value");
                    List<ProviderConfigMetaEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpKey = _cursor.getString(_cursorIndexOfKey);
                        if (_cursor.isNull(_cursorIndexOfValue)) {
                            _tmpValue = null;
                        } else {
                            _tmpValue = _cursor.getString(_cursorIndexOfValue);
                        }
                        ProviderConfigMetaEntity _item = new ProviderConfigMetaEntity(_tmpKey, _tmpValue);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object instanceCount(final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM provider_instances", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.32
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    if (_cursor.moveToFirst()) {
                        int _tmp = _cursor.getInt(0);
                        _result = Integer.valueOf(_tmp);
                    } else {
                        _result = 0;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadThinkingRules(final String instanceId, final Continuation<? super List<ProviderThinkingRuleEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_thinking_rules WHERE provider_instance_id = ? ORDER BY sort_order ASC", 1);
        _statement.bindString(1, instanceId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderThinkingRuleEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.33
            @Override // java.util.concurrent.Callable
            public List<ProviderThinkingRuleEntity> call() throws Exception {
                String _tmpScopePattern;
                String _tmpWireFormatJson;
                String _tmpReasoningEchoJson;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                    int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
                    int _cursorIndexOfScopeKind = CursorUtil.getColumnIndexOrThrow(_cursor, "scope_kind");
                    int _cursorIndexOfScopePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "scope_pattern");
                    int _cursorIndexOfWireFormatJson = CursorUtil.getColumnIndexOrThrow(_cursor, "wire_format_json");
                    int _cursorIndexOfReasoningEchoJson = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_echo_json");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    List<ProviderThinkingRuleEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderInstanceId);
                        String _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
                        String _tmpScopeKind = _cursor.getString(_cursorIndexOfScopeKind);
                        if (_cursor.isNull(_cursorIndexOfScopePattern)) {
                            _tmpScopePattern = null;
                        } else {
                            _tmpScopePattern = _cursor.getString(_cursorIndexOfScopePattern);
                        }
                        if (_cursor.isNull(_cursorIndexOfWireFormatJson)) {
                            _tmpWireFormatJson = null;
                        } else {
                            String _tmpWireFormatJson2 = _cursor.getString(_cursorIndexOfWireFormatJson);
                            _tmpWireFormatJson = _tmpWireFormatJson2;
                        }
                        if (_cursor.isNull(_cursorIndexOfReasoningEchoJson)) {
                            _tmpReasoningEchoJson = null;
                        } else {
                            String _tmpReasoningEchoJson2 = _cursor.getString(_cursorIndexOfReasoningEchoJson);
                            _tmpReasoningEchoJson = _tmpReasoningEchoJson2;
                        }
                        int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                        ProviderThinkingRuleEntity _item = new ProviderThinkingRuleEntity(_tmpId, _tmpProviderInstanceId, _tmpLabel, _tmpScopeKind, _tmpScopePattern, _tmpWireFormatJson, _tmpReasoningEchoJson, _tmpSortOrder);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ProviderConfigDao
    public Object loadAllThinkingRules(final Continuation<? super List<ProviderThinkingRuleEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM provider_thinking_rules ORDER BY provider_instance_id, sort_order ASC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ProviderThinkingRuleEntity>>() { // from class: com.openminis.app.data.db.ProviderConfigDao_Impl.34
            @Override // java.util.concurrent.Callable
            public List<ProviderThinkingRuleEntity> call() throws Exception {
                String _tmpScopePattern;
                String _tmpWireFormatJson;
                String _tmpReasoningEchoJson;
                Cursor _cursor = DBUtil.query(ProviderConfigDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                    int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
                    int _cursorIndexOfScopeKind = CursorUtil.getColumnIndexOrThrow(_cursor, "scope_kind");
                    int _cursorIndexOfScopePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "scope_pattern");
                    int _cursorIndexOfWireFormatJson = CursorUtil.getColumnIndexOrThrow(_cursor, "wire_format_json");
                    int _cursorIndexOfReasoningEchoJson = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_echo_json");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    List<ProviderThinkingRuleEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderInstanceId);
                        String _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
                        String _tmpScopeKind = _cursor.getString(_cursorIndexOfScopeKind);
                        if (_cursor.isNull(_cursorIndexOfScopePattern)) {
                            _tmpScopePattern = null;
                        } else {
                            _tmpScopePattern = _cursor.getString(_cursorIndexOfScopePattern);
                        }
                        if (_cursor.isNull(_cursorIndexOfWireFormatJson)) {
                            _tmpWireFormatJson = null;
                        } else {
                            String _tmpWireFormatJson2 = _cursor.getString(_cursorIndexOfWireFormatJson);
                            _tmpWireFormatJson = _tmpWireFormatJson2;
                        }
                        if (_cursor.isNull(_cursorIndexOfReasoningEchoJson)) {
                            _tmpReasoningEchoJson = null;
                        } else {
                            String _tmpReasoningEchoJson2 = _cursor.getString(_cursorIndexOfReasoningEchoJson);
                            _tmpReasoningEchoJson = _tmpReasoningEchoJson2;
                        }
                        int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                        ProviderThinkingRuleEntity _item = new ProviderThinkingRuleEntity(_tmpId, _tmpProviderInstanceId, _tmpLabel, _tmpScopeKind, _tmpScopePattern, _tmpWireFormatJson, _tmpReasoningEchoJson, _tmpSortOrder);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
