package com.openminis.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.autofill.HintConstants;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes31.dex */
public final class ChatDao_Impl implements ChatDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<ChatSessionEntity> __insertionAdapterOfChatSessionEntity;
    private final EntityInsertionAdapter<CompactMarkerEntity> __insertionAdapterOfCompactMarkerEntity;
    private final EntityInsertionAdapter<FolderEntity> __insertionAdapterOfFolderEntity;
    private final EntityInsertionAdapter<MessageEntity> __insertionAdapterOfMessageEntity;
    private final SharedSQLiteStatement __preparedStmtOfClearFolderForSessions;
    private final SharedSQLiteStatement __preparedStmtOfDeleteCompactMarker;
    private final SharedSQLiteStatement __preparedStmtOfDeleteCompactMarkers;
    private final SharedSQLiteStatement __preparedStmtOfDeleteFolder;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMessages;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMessagesAfter;
    private final SharedSQLiteStatement __preparedStmtOfDeleteSession;
    private final SharedSQLiteStatement __preparedStmtOfIncrementStreamInterruptCount;
    private final SharedSQLiteStatement __preparedStmtOfRenameFolder;
    private final SharedSQLiteStatement __preparedStmtOfSetFolderPinned;
    private final SharedSQLiteStatement __preparedStmtOfSetSessionFolder;
    private final SharedSQLiteStatement __preparedStmtOfSetSessionFolderIfUnfiled;
    private final SharedSQLiteStatement __preparedStmtOfTouchSession;
    private final SharedSQLiteStatement __preparedStmtOfUpdateLastAssistantError;
    private final SharedSQLiteStatement __preparedStmtOfUpdateLastMessage;
    private final SharedSQLiteStatement __preparedStmtOfUpdateMemoryEnabled;
    private final SharedSQLiteStatement __preparedStmtOfUpdateMessageErrorInfo;
    private final SharedSQLiteStatement __preparedStmtOfUpdateMessageParts;
    private final SharedSQLiteStatement __preparedStmtOfUpdatePinnedAt;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSessionBinding;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSessionBindingOnly;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSessionCategory;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSessionModel;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSessionTitle;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSessionTitleAndCategory;
    private final SharedSQLiteStatement __preparedStmtOfUpdateSource;
    private final SharedSQLiteStatement __preparedStmtOfUpdateThinkingOverride;
    private final EntityDeletionOrUpdateAdapter<CompactMarkerEntity> __updateAdapterOfCompactMarkerEntity;

    public ChatDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfChatSessionEntity = new EntityInsertionAdapter<ChatSessionEntity>(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `sessions` (`id`,`title`,`model_id`,`created_at`,`updated_at`,`category`,`last_message`,`model_binding`,`source`,`memory_enabled`,`pinned_at`,`edit_count`,`thinking_override`,`folder_id`,`parent_session_id`,`parent_tool_use_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ChatSessionEntity entity) {
                statement.bindString(1, entity.getId());
                if (entity.getTitle() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getTitle());
                }
                statement.bindString(3, entity.getModelId());
                statement.bindLong(4, entity.getCreatedAt());
                statement.bindLong(5, entity.getUpdatedAt());
                if (entity.getCategory() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getCategory());
                }
                if (entity.getLastMessage() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindString(7, entity.getLastMessage());
                }
                if (entity.getModelBinding() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindString(8, entity.getModelBinding());
                }
                if (entity.getSource() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, entity.getSource());
                }
                statement.bindLong(10, entity.getMemoryEnabled());
                if (entity.getPinnedAt() == null) {
                    statement.bindNull(11);
                } else {
                    statement.bindLong(11, entity.getPinnedAt().longValue());
                }
                statement.bindLong(12, entity.getEditCount());
                if (entity.getThinkingOverride() == null) {
                    statement.bindNull(13);
                } else {
                    statement.bindString(13, entity.getThinkingOverride());
                }
                if (entity.getFolderId() == null) {
                    statement.bindNull(14);
                } else {
                    statement.bindString(14, entity.getFolderId());
                }
                if (entity.getParentSessionId() == null) {
                    statement.bindNull(15);
                } else {
                    statement.bindString(15, entity.getParentSessionId());
                }
                if (entity.getParentToolUseId() == null) {
                    statement.bindNull(16);
                } else {
                    statement.bindString(16, entity.getParentToolUseId());
                }
            }
        };
        this.__insertionAdapterOfFolderEntity = new EntityInsertionAdapter<FolderEntity>(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `folders` (`id`,`name`,`icon`,`color`,`origin`,`sort_index`,`pinned_at`,`description`,`created_at`,`updated_at`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final FolderEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getName());
                if (entity.getIcon() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getIcon());
                }
                if (entity.getColor() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getColor());
                }
                statement.bindString(5, entity.getOrigin());
                statement.bindLong(6, entity.getSortIndex());
                if (entity.getPinnedAt() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindLong(7, entity.getPinnedAt().longValue());
                }
                if (entity.getDescription() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindString(8, entity.getDescription());
                }
                statement.bindLong(9, entity.getCreatedAt());
                statement.bindLong(10, entity.getUpdatedAt());
            }
        };
        this.__insertionAdapterOfMessageEntity = new EntityInsertionAdapter<MessageEntity>(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `messages` (`id`,`session_id`,`role`,`parts_json`,`created_at`,`token_usage`,`sort_order`,`reasoning_content`,`stream_interrupt_count`,`updated_at`,`error_info`,`model_id`,`model_display_name`,`provider_type`,`provider_instance_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final MessageEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getSessionId());
                statement.bindString(3, entity.getRole());
                statement.bindString(4, entity.getPartsJson());
                statement.bindLong(5, entity.getCreatedAt());
                if (entity.getTokenUsage() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getTokenUsage());
                }
                statement.bindLong(7, entity.getSortOrder());
                if (entity.getReasoningContent() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindString(8, entity.getReasoningContent());
                }
                statement.bindLong(9, entity.getStreamInterruptCount());
                if (entity.getUpdatedAt() == null) {
                    statement.bindNull(10);
                } else {
                    statement.bindLong(10, entity.getUpdatedAt().longValue());
                }
                if (entity.getErrorInfo() == null) {
                    statement.bindNull(11);
                } else {
                    statement.bindString(11, entity.getErrorInfo());
                }
                if (entity.getModelId() == null) {
                    statement.bindNull(12);
                } else {
                    statement.bindString(12, entity.getModelId());
                }
                if (entity.getModelDisplayName() == null) {
                    statement.bindNull(13);
                } else {
                    statement.bindString(13, entity.getModelDisplayName());
                }
                if (entity.getProviderType() == null) {
                    statement.bindNull(14);
                } else {
                    statement.bindString(14, entity.getProviderType());
                }
                if (entity.getProviderInstanceId() == null) {
                    statement.bindNull(15);
                } else {
                    statement.bindString(15, entity.getProviderInstanceId());
                }
            }
        };
        this.__insertionAdapterOfCompactMarkerEntity = new EntityInsertionAdapter<CompactMarkerEntity>(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `compact_markers` (`id`,`session_id`,`summary`,`first_kept_sort_order`,`compacted_count`,`created_at`,`ui_boundary_sort_order`,`boundary_message_id`,`first_kept_message_id`,`last_compacted_message_id`,`version`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final CompactMarkerEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getSessionId());
                statement.bindString(3, entity.getSummary());
                statement.bindLong(4, entity.getFirstKeptSortOrder());
                statement.bindLong(5, entity.getCompactedCount());
                statement.bindLong(6, entity.getCreatedAt());
                if (entity.getUiBoundarySortOrder() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindLong(7, entity.getUiBoundarySortOrder().intValue());
                }
                if (entity.getBoundaryMessageId() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindString(8, entity.getBoundaryMessageId());
                }
                if (entity.getFirstKeptMessageId() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, entity.getFirstKeptMessageId());
                }
                if (entity.getLastCompactedMessageId() == null) {
                    statement.bindNull(10);
                } else {
                    statement.bindString(10, entity.getLastCompactedMessageId());
                }
                statement.bindLong(11, entity.getVersion());
            }
        };
        this.__updateAdapterOfCompactMarkerEntity = new EntityDeletionOrUpdateAdapter<CompactMarkerEntity>(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.5
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `compact_markers` SET `id` = ?,`session_id` = ?,`summary` = ?,`first_kept_sort_order` = ?,`compacted_count` = ?,`created_at` = ?,`ui_boundary_sort_order` = ?,`boundary_message_id` = ?,`first_kept_message_id` = ?,`last_compacted_message_id` = ?,`version` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final CompactMarkerEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getSessionId());
                statement.bindString(3, entity.getSummary());
                statement.bindLong(4, entity.getFirstKeptSortOrder());
                statement.bindLong(5, entity.getCompactedCount());
                statement.bindLong(6, entity.getCreatedAt());
                if (entity.getUiBoundarySortOrder() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindLong(7, entity.getUiBoundarySortOrder().intValue());
                }
                if (entity.getBoundaryMessageId() == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindString(8, entity.getBoundaryMessageId());
                }
                if (entity.getFirstKeptMessageId() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, entity.getFirstKeptMessageId());
                }
                if (entity.getLastCompactedMessageId() == null) {
                    statement.bindNull(10);
                } else {
                    statement.bindString(10, entity.getLastCompactedMessageId());
                }
                statement.bindLong(11, entity.getVersion());
                statement.bindString(12, entity.getId());
            }
        };
        this.__preparedStmtOfUpdateSessionTitle = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET title = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateSessionTitleAndCategory = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET title = ?, category = COALESCE(?, category), updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateSessionCategory = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET category = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfTouchSession = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateLastMessage = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET last_message = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateSessionModel = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET model_id = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateSessionBinding = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET model_binding = ?, model_id = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateSessionBindingOnly = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET model_binding = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteSession = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.14
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM sessions WHERE id = ?";
            }
        };
        this.__preparedStmtOfRenameFolder = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.15
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "\n        UPDATE folders\n        SET name = ?,\n            description = COALESCE(?, description),\n            updated_at = ?\n        WHERE id = ?\n        ";
            }
        };
        this.__preparedStmtOfSetFolderPinned = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.16
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE folders SET pinned_at = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteFolder = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.17
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM folders WHERE id = ?";
            }
        };
        this.__preparedStmtOfSetSessionFolder = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.18
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET folder_id = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfSetSessionFolderIfUnfiled = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.19
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET folder_id = ? WHERE id = ? AND folder_id IS NULL";
            }
        };
        this.__preparedStmtOfClearFolderForSessions = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.20
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET folder_id = NULL WHERE folder_id = ?";
            }
        };
        this.__preparedStmtOfDeleteMessages = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.21
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM messages WHERE session_id = ?";
            }
        };
        this.__preparedStmtOfDeleteMessagesAfter = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.22
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM messages WHERE session_id = ? AND sort_order >= ?";
            }
        };
        this.__preparedStmtOfUpdateMemoryEnabled = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.23
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET memory_enabled = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateThinkingOverride = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.24
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET thinking_override = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdatePinnedAt = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.25
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET pinned_at = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateSource = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.26
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE sessions SET source = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfIncrementStreamInterruptCount = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.27
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET stream_interrupt_count = stream_interrupt_count + 1, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateMessageParts = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.28
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET parts_json = ?, updated_at = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateMessageErrorInfo = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.29
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET error_info = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateLastAssistantError = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.30
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "\n        UPDATE messages SET error_info = ?\n        WHERE id = (\n            SELECT id FROM messages\n            WHERE session_id = ? AND role = 'assistant'\n            ORDER BY sort_order DESC LIMIT 1\n        )\n    ";
            }
        };
        this.__preparedStmtOfDeleteCompactMarkers = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.31
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM compact_markers WHERE session_id = ?";
            }
        };
        this.__preparedStmtOfDeleteCompactMarker = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.ChatDao_Impl.32
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM compact_markers WHERE id = ?";
            }
        };
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object insertSession(final ChatSessionEntity session, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.33
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ChatDao_Impl.this.__db.beginTransaction();
                try {
                    ChatDao_Impl.this.__insertionAdapterOfChatSessionEntity.insert(session);
                    ChatDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ChatDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object insertFolder(final FolderEntity folder, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.34
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ChatDao_Impl.this.__db.beginTransaction();
                try {
                    ChatDao_Impl.this.__insertionAdapterOfFolderEntity.insert(folder);
                    ChatDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ChatDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object insertMessage(final MessageEntity message, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.35
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ChatDao_Impl.this.__db.beginTransaction();
                try {
                    ChatDao_Impl.this.__insertionAdapterOfMessageEntity.insert(message);
                    ChatDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ChatDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object insertCompactMarker(final CompactMarkerEntity marker, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.36
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ChatDao_Impl.this.__db.beginTransaction();
                try {
                    ChatDao_Impl.this.__insertionAdapterOfCompactMarkerEntity.insert(marker);
                    ChatDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ChatDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateCompactMarker(final CompactMarkerEntity marker, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.37
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ChatDao_Impl.this.__db.beginTransaction();
                try {
                    ChatDao_Impl.this.__updateAdapterOfCompactMarkerEntity.handle(marker);
                    ChatDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ChatDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSessionTitle(final String id, final String title, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.38
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSessionTitle.acquire();
                _stmt.bindString(1, title);
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSessionTitle.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSessionTitle.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSessionTitleAndCategory(final String id, final String title, final String category, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.39
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSessionTitleAndCategory.acquire();
                _stmt.bindString(1, title);
                if (category != null) {
                    _stmt.bindString(2, category);
                } else {
                    _stmt.bindNull(2);
                }
                _stmt.bindLong(3, updatedAt);
                _stmt.bindString(4, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSessionTitleAndCategory.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSessionTitleAndCategory.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSessionCategory(final String id, final String category, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.40
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSessionCategory.acquire();
                if (category != null) {
                    _stmt.bindString(1, category);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSessionCategory.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSessionCategory.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object touchSession(final String id, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.41
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfTouchSession.acquire();
                _stmt.bindLong(1, updatedAt);
                _stmt.bindString(2, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfTouchSession.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfTouchSession.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateLastMessage(final String id, final String preview, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.42
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateLastMessage.acquire();
                if (preview != null) {
                    _stmt.bindString(1, preview);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateLastMessage.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateLastMessage.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSessionModel(final String id, final String modelId, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.43
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSessionModel.acquire();
                _stmt.bindString(1, modelId);
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSessionModel.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSessionModel.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSessionBinding(final String id, final String binding, final String modelId, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.44
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSessionBinding.acquire();
                _stmt.bindString(1, binding);
                _stmt.bindString(2, modelId);
                _stmt.bindLong(3, updatedAt);
                _stmt.bindString(4, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSessionBinding.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSessionBinding.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSessionBindingOnly(final String id, final String binding, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.45
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSessionBindingOnly.acquire();
                _stmt.bindString(1, binding);
                _stmt.bindString(2, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSessionBindingOnly.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSessionBindingOnly.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object deleteSession(final String id, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.46
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfDeleteSession.acquire();
                _stmt.bindString(1, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfDeleteSession.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfDeleteSession.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object renameFolder(final String id, final String name, final String description, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.47
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfRenameFolder.acquire();
                _stmt.bindString(1, name);
                if (description != null) {
                    _stmt.bindString(2, description);
                } else {
                    _stmt.bindNull(2);
                }
                _stmt.bindLong(3, updatedAt);
                _stmt.bindString(4, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfRenameFolder.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfRenameFolder.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object setFolderPinned(final String id, final Long pinnedAt, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.48
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfSetFolderPinned.acquire();
                if (pinnedAt != null) {
                    _stmt.bindLong(1, pinnedAt.longValue());
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfSetFolderPinned.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfSetFolderPinned.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object deleteFolder(final String id, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.49
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfDeleteFolder.acquire();
                _stmt.bindString(1, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfDeleteFolder.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfDeleteFolder.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object setSessionFolder(final String sessionId, final String folderId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.50
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfSetSessionFolder.acquire();
                if (folderId != null) {
                    _stmt.bindString(1, folderId);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindString(2, sessionId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfSetSessionFolder.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfSetSessionFolder.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object setSessionFolderIfUnfiled(final String sessionId, final String folderId, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.51
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfSetSessionFolderIfUnfiled.acquire();
                _stmt.bindString(1, folderId);
                _stmt.bindString(2, sessionId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        Integer _result = Integer.valueOf(_stmt.executeUpdateDelete());
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfSetSessionFolderIfUnfiled.release(_stmt);
                        return _result;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfSetSessionFolderIfUnfiled.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object clearFolderForSessions(final String folderId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.52
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfClearFolderForSessions.acquire();
                _stmt.bindString(1, folderId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfClearFolderForSessions.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfClearFolderForSessions.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object deleteMessages(final String sessionId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.53
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfDeleteMessages.acquire();
                _stmt.bindString(1, sessionId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfDeleteMessages.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfDeleteMessages.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object deleteMessagesAfter(final String sessionId, final int keepCount, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.54
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfDeleteMessagesAfter.acquire();
                _stmt.bindString(1, sessionId);
                _stmt.bindLong(2, keepCount);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfDeleteMessagesAfter.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfDeleteMessagesAfter.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateMemoryEnabled(final String id, final int enabled, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.55
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateMemoryEnabled.acquire();
                _stmt.bindLong(1, enabled);
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateMemoryEnabled.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateMemoryEnabled.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateThinkingOverride(final String id, final String value, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.56
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateThinkingOverride.acquire();
                if (value != null) {
                    _stmt.bindString(1, value);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateThinkingOverride.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateThinkingOverride.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updatePinnedAt(final String id, final Long pinnedAt, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.57
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdatePinnedAt.acquire();
                if (pinnedAt != null) {
                    _stmt.bindLong(1, pinnedAt.longValue());
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdatePinnedAt.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdatePinnedAt.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateSource(final String id, final String source, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.58
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateSource.acquire();
                if (source != null) {
                    _stmt.bindString(1, source);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindString(2, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateSource.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateSource.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object incrementStreamInterruptCount(final String id, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.59
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfIncrementStreamInterruptCount.acquire();
                _stmt.bindLong(1, updatedAt);
                _stmt.bindString(2, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfIncrementStreamInterruptCount.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfIncrementStreamInterruptCount.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateMessageParts(final String id, final String partsJson, final long updatedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.60
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateMessageParts.acquire();
                _stmt.bindString(1, partsJson);
                _stmt.bindLong(2, updatedAt);
                _stmt.bindString(3, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateMessageParts.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateMessageParts.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateMessageErrorInfo(final String messageId, final String errorInfo, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.61
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateMessageErrorInfo.acquire();
                if (errorInfo != null) {
                    _stmt.bindString(1, errorInfo);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindString(2, messageId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateMessageErrorInfo.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateMessageErrorInfo.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object updateLastAssistantError(final String sessionId, final String errorInfo, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.62
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfUpdateLastAssistantError.acquire();
                if (errorInfo != null) {
                    _stmt.bindString(1, errorInfo);
                } else {
                    _stmt.bindNull(1);
                }
                _stmt.bindString(2, sessionId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfUpdateLastAssistantError.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfUpdateLastAssistantError.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object deleteCompactMarkers(final String sessionId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.ChatDao_Impl.63
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfDeleteCompactMarkers.acquire();
                _stmt.bindString(1, sessionId);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfDeleteCompactMarkers.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfDeleteCompactMarkers.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object deleteCompactMarker(final String id, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.64
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement _stmt = ChatDao_Impl.this.__preparedStmtOfDeleteCompactMarker.acquire();
                _stmt.bindString(1, id);
                try {
                    ChatDao_Impl.this.__db.beginTransaction();
                    try {
                        Integer _result = Integer.valueOf(_stmt.executeUpdateDelete());
                        ChatDao_Impl.this.__db.setTransactionSuccessful();
                        ChatDao_Impl.this.__db.endTransaction();
                        ChatDao_Impl.this.__preparedStmtOfDeleteCompactMarker.release(_stmt);
                        return _result;
                    } catch (Throwable th) {
                        ChatDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ChatDao_Impl.this.__preparedStmtOfDeleteCompactMarker.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Flow<List<ChatSessionEntity>> observeSessions() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM sessions ORDER BY updated_at DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{Routes.SESSION_LIST}, new Callable<List<ChatSessionEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.65
            @Override // java.util.concurrent.Callable
            public List<ChatSessionEntity> call() throws Exception {
                String _tmpTitle;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                Long _tmpPinnedAt;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndexOrThrow(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndexOrThrow(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndexOrThrow(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndexOrThrow(_cursor, "folder_id");
                    int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_session_id");
                    int _cursorIndexOfParentSessionId2 = _cursorIndexOfParentSessionId;
                    int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_tool_use_id");
                    int _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentToolUseId;
                    int _cursorIndexOfFolderId2 = _cursorIndexOfFolderId;
                    int _cursorIndexOfFolderId3 = _cursor.getCount();
                    List<ChatSessionEntity> _result = new ArrayList<>(_cursorIndexOfFolderId3);
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        if (_cursor.isNull(_cursorIndexOfTitle)) {
                            _tmpTitle = null;
                        } else {
                            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                        }
                        String _tmpModelId = _cursor.getString(_cursorIndexOfModelId);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                        if (_cursor.isNull(_cursorIndexOfCategory)) {
                            _tmpCategory = null;
                        } else {
                            String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                            _tmpCategory = _tmpCategory2;
                        }
                        if (_cursor.isNull(_cursorIndexOfLastMessage)) {
                            _tmpLastMessage = null;
                        } else {
                            String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                            _tmpLastMessage = _tmpLastMessage2;
                        }
                        if (_cursor.isNull(_cursorIndexOfModelBinding)) {
                            _tmpModelBinding = null;
                        } else {
                            String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                            _tmpModelBinding = _tmpModelBinding2;
                        }
                        if (_cursor.isNull(_cursorIndexOfSource)) {
                            _tmpSource = null;
                        } else {
                            String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                            _tmpSource = _tmpSource2;
                        }
                        int _tmpMemoryEnabled = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                        if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                            _tmpPinnedAt = null;
                        } else {
                            _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                        }
                        int _tmpEditCount = _cursor.getInt(_cursorIndexOfEditCount);
                        if (_cursor.isNull(_cursorIndexOfThinkingOverride)) {
                            _tmpThinkingOverride = null;
                        } else {
                            String _tmpThinkingOverride2 = _cursor.getString(_cursorIndexOfThinkingOverride);
                            _tmpThinkingOverride = _tmpThinkingOverride2;
                        }
                        int _cursorIndexOfId2 = _cursorIndexOfId;
                        int _cursorIndexOfId3 = _cursorIndexOfFolderId2;
                        if (_cursor.isNull(_cursorIndexOfId3)) {
                            _tmpFolderId = null;
                        } else {
                            _tmpFolderId = _cursor.getString(_cursorIndexOfId3);
                        }
                        int _cursorIndexOfFolderId4 = _cursorIndexOfParentSessionId2;
                        if (_cursor.isNull(_cursorIndexOfFolderId4)) {
                            _tmpParentSessionId = null;
                        } else {
                            _tmpParentSessionId = _cursor.getString(_cursorIndexOfFolderId4);
                        }
                        int _cursorIndexOfParentSessionId3 = _cursorIndexOfParentToolUseId2;
                        if (_cursor.isNull(_cursorIndexOfParentSessionId3)) {
                            _tmpParentToolUseId = null;
                        } else {
                            _tmpParentToolUseId = _cursor.getString(_cursorIndexOfParentSessionId3);
                        }
                        ChatSessionEntity _item = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                        _result.add(_item);
                        _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentSessionId3;
                        _cursorIndexOfId = _cursorIndexOfId2;
                        _cursorIndexOfFolderId2 = _cursorIndexOfId3;
                        _cursorIndexOfParentSessionId2 = _cursorIndexOfFolderId4;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object listSessions(final Continuation<? super List<ChatSessionEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM sessions ORDER BY updated_at DESC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ChatSessionEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.66
            @Override // java.util.concurrent.Callable
            public List<ChatSessionEntity> call() throws Exception {
                AnonymousClass66 anonymousClass66;
                String _tmpTitle;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                Long _tmpPinnedAt;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndexOrThrow(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndexOrThrow(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndexOrThrow(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndexOrThrow(_cursor, "folder_id");
                    try {
                        int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_session_id");
                        int _cursorIndexOfParentSessionId2 = _cursorIndexOfParentSessionId;
                        int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_tool_use_id");
                        int _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentToolUseId;
                        int _cursorIndexOfFolderId2 = _cursorIndexOfFolderId;
                        int _cursorIndexOfFolderId3 = _cursor.getCount();
                        List<ChatSessionEntity> _result = new ArrayList<>(_cursorIndexOfFolderId3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfTitle)) {
                                _tmpTitle = null;
                            } else {
                                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                            }
                            String _tmpModelId = _cursor.getString(_cursorIndexOfModelId);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                            if (_cursor.isNull(_cursorIndexOfCategory)) {
                                _tmpCategory = null;
                            } else {
                                String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                                _tmpCategory = _tmpCategory2;
                            }
                            if (_cursor.isNull(_cursorIndexOfLastMessage)) {
                                _tmpLastMessage = null;
                            } else {
                                String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                                _tmpLastMessage = _tmpLastMessage2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelBinding)) {
                                _tmpModelBinding = null;
                            } else {
                                String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                                _tmpModelBinding = _tmpModelBinding2;
                            }
                            if (_cursor.isNull(_cursorIndexOfSource)) {
                                _tmpSource = null;
                            } else {
                                String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                                _tmpSource = _tmpSource2;
                            }
                            int _tmpMemoryEnabled = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                            if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                                _tmpPinnedAt = null;
                            } else {
                                _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                            }
                            int _tmpEditCount = _cursor.getInt(_cursorIndexOfEditCount);
                            if (_cursor.isNull(_cursorIndexOfThinkingOverride)) {
                                _tmpThinkingOverride = null;
                            } else {
                                String _tmpThinkingOverride2 = _cursor.getString(_cursorIndexOfThinkingOverride);
                                _tmpThinkingOverride = _tmpThinkingOverride2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfFolderId2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpFolderId = null;
                            } else {
                                _tmpFolderId = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfFolderId4 = _cursorIndexOfParentSessionId2;
                            if (_cursor.isNull(_cursorIndexOfFolderId4)) {
                                _tmpParentSessionId = null;
                            } else {
                                _tmpParentSessionId = _cursor.getString(_cursorIndexOfFolderId4);
                            }
                            int _cursorIndexOfParentSessionId3 = _cursorIndexOfParentToolUseId2;
                            if (_cursor.isNull(_cursorIndexOfParentSessionId3)) {
                                _tmpParentToolUseId = null;
                            } else {
                                _tmpParentToolUseId = _cursor.getString(_cursorIndexOfParentSessionId3);
                            }
                            ChatSessionEntity _item = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                            _result.add(_item);
                            _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentSessionId3;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfFolderId2 = _cursorIndexOfId3;
                            _cursorIndexOfParentSessionId2 = _cursorIndexOfFolderId4;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass66 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass66 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object listRecentMovableSessions(final String excludeId, final int limit, final Continuation<? super List<ChatSessionEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM sessions WHERE parent_session_id IS NULL AND id != ? ORDER BY updated_at DESC LIMIT ?", 2);
        _statement.bindString(1, excludeId);
        _statement.bindLong(2, limit);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ChatSessionEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.67
            @Override // java.util.concurrent.Callable
            public List<ChatSessionEntity> call() throws Exception {
                AnonymousClass67 anonymousClass67;
                String _tmpTitle;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                Long _tmpPinnedAt;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndexOrThrow(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndexOrThrow(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndexOrThrow(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndexOrThrow(_cursor, "folder_id");
                    try {
                        int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_session_id");
                        int _cursorIndexOfParentSessionId2 = _cursorIndexOfParentSessionId;
                        int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_tool_use_id");
                        int _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentToolUseId;
                        int _cursorIndexOfFolderId2 = _cursorIndexOfFolderId;
                        int _cursorIndexOfFolderId3 = _cursor.getCount();
                        List<ChatSessionEntity> _result = new ArrayList<>(_cursorIndexOfFolderId3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfTitle)) {
                                _tmpTitle = null;
                            } else {
                                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                            }
                            String _tmpModelId = _cursor.getString(_cursorIndexOfModelId);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                            if (_cursor.isNull(_cursorIndexOfCategory)) {
                                _tmpCategory = null;
                            } else {
                                String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                                _tmpCategory = _tmpCategory2;
                            }
                            if (_cursor.isNull(_cursorIndexOfLastMessage)) {
                                _tmpLastMessage = null;
                            } else {
                                String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                                _tmpLastMessage = _tmpLastMessage2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelBinding)) {
                                _tmpModelBinding = null;
                            } else {
                                String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                                _tmpModelBinding = _tmpModelBinding2;
                            }
                            if (_cursor.isNull(_cursorIndexOfSource)) {
                                _tmpSource = null;
                            } else {
                                String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                                _tmpSource = _tmpSource2;
                            }
                            int _tmpMemoryEnabled = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                            if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                                _tmpPinnedAt = null;
                            } else {
                                _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                            }
                            int _tmpEditCount = _cursor.getInt(_cursorIndexOfEditCount);
                            if (_cursor.isNull(_cursorIndexOfThinkingOverride)) {
                                _tmpThinkingOverride = null;
                            } else {
                                String _tmpThinkingOverride2 = _cursor.getString(_cursorIndexOfThinkingOverride);
                                _tmpThinkingOverride = _tmpThinkingOverride2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfFolderId2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpFolderId = null;
                            } else {
                                _tmpFolderId = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfFolderId4 = _cursorIndexOfParentSessionId2;
                            if (_cursor.isNull(_cursorIndexOfFolderId4)) {
                                _tmpParentSessionId = null;
                            } else {
                                _tmpParentSessionId = _cursor.getString(_cursorIndexOfFolderId4);
                            }
                            int _cursorIndexOfParentSessionId3 = _cursorIndexOfParentToolUseId2;
                            if (_cursor.isNull(_cursorIndexOfParentSessionId3)) {
                                _tmpParentToolUseId = null;
                            } else {
                                _tmpParentToolUseId = _cursor.getString(_cursorIndexOfParentSessionId3);
                            }
                            ChatSessionEntity _item = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                            _result.add(_item);
                            _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentSessionId3;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfFolderId2 = _cursorIndexOfId3;
                            _cursorIndexOfParentSessionId2 = _cursorIndexOfFolderId4;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass67 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass67 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object getSession(final String id, final Continuation<? super ChatSessionEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM sessions WHERE id = ?", 1);
        _statement.bindString(1, id);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<ChatSessionEntity>() { // from class: com.openminis.app.data.db.ChatDao_Impl.68
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ChatSessionEntity call() throws Exception {
                int _cursorIndexOfId;
                ChatSessionEntity _result;
                String _tmpTitle;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                Long _tmpPinnedAt;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                AnonymousClass68 anonymousClass68 = this;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId2 = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndexOrThrow(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndexOrThrow(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndexOrThrow(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndexOrThrow(_cursor, "folder_id");
                    try {
                        int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_session_id");
                        int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_tool_use_id");
                        if (!_cursor.moveToFirst()) {
                            _cursorIndexOfId = _cursorIndexOfParentSessionId;
                            _result = null;
                        } else {
                            String _tmpId = _cursor.getString(_cursorIndexOfId2);
                            if (_cursor.isNull(_cursorIndexOfTitle)) {
                                _tmpTitle = null;
                            } else {
                                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                            }
                            String _tmpModelId = _cursor.getString(_cursorIndexOfModelId);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                            if (_cursor.isNull(_cursorIndexOfCategory)) {
                                _tmpCategory = null;
                            } else {
                                String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                                _tmpCategory = _tmpCategory2;
                            }
                            if (_cursor.isNull(_cursorIndexOfLastMessage)) {
                                _tmpLastMessage = null;
                            } else {
                                String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                                _tmpLastMessage = _tmpLastMessage2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelBinding)) {
                                _tmpModelBinding = null;
                            } else {
                                String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                                _tmpModelBinding = _tmpModelBinding2;
                            }
                            if (_cursor.isNull(_cursorIndexOfSource)) {
                                _tmpSource = null;
                            } else {
                                String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                                _tmpSource = _tmpSource2;
                            }
                            int _tmpMemoryEnabled = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                            if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                                _tmpPinnedAt = null;
                            } else {
                                _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                            }
                            int _tmpEditCount = _cursor.getInt(_cursorIndexOfEditCount);
                            if (_cursor.isNull(_cursorIndexOfThinkingOverride)) {
                                _tmpThinkingOverride = null;
                            } else {
                                String _tmpThinkingOverride2 = _cursor.getString(_cursorIndexOfThinkingOverride);
                                _tmpThinkingOverride = _tmpThinkingOverride2;
                            }
                            if (_cursor.isNull(_cursorIndexOfFolderId)) {
                                _tmpFolderId = null;
                            } else {
                                String _tmpFolderId2 = _cursor.getString(_cursorIndexOfFolderId);
                                _tmpFolderId = _tmpFolderId2;
                            }
                            _cursorIndexOfId = _cursorIndexOfParentSessionId;
                            if (_cursor.isNull(_cursorIndexOfId)) {
                                _tmpParentSessionId = null;
                            } else {
                                _tmpParentSessionId = _cursor.getString(_cursorIndexOfId);
                            }
                            if (_cursor.isNull(_cursorIndexOfParentToolUseId)) {
                                _tmpParentToolUseId = null;
                            } else {
                                String _tmpParentToolUseId2 = _cursor.getString(_cursorIndexOfParentToolUseId);
                                _tmpParentToolUseId = _tmpParentToolUseId2;
                            }
                            _result = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass68 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Flow<SessionTitleRow> observeSessionTitle(final String id) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT title, category FROM sessions WHERE id = ?", 1);
        _statement.bindString(1, id);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{Routes.SESSION_LIST}, new Callable<SessionTitleRow>() { // from class: com.openminis.app.data.db.ChatDao_Impl.69
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public SessionTitleRow call() throws Exception {
                SessionTitleRow _result;
                String _tmpTitle;
                String _tmpCategory;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    if (_cursor.moveToFirst()) {
                        if (_cursor.isNull(0)) {
                            _tmpTitle = null;
                        } else {
                            _tmpTitle = _cursor.getString(0);
                        }
                        if (_cursor.isNull(1)) {
                            _tmpCategory = null;
                        } else {
                            _tmpCategory = _cursor.getString(1);
                        }
                        _result = new SessionTitleRow(_tmpTitle, _tmpCategory);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object sessionsWithBindingLike(final String needle, final Continuation<? super List<ChatSessionEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM sessions WHERE model_binding LIKE '%' || ? || '%'", 1);
        _statement.bindString(1, needle);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ChatSessionEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.70
            @Override // java.util.concurrent.Callable
            public List<ChatSessionEntity> call() throws Exception {
                AnonymousClass70 anonymousClass70;
                String _tmpTitle;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                Long _tmpPinnedAt;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndexOrThrow(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndexOrThrow(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndexOrThrow(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndexOrThrow(_cursor, "folder_id");
                    try {
                        int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_session_id");
                        int _cursorIndexOfParentSessionId2 = _cursorIndexOfParentSessionId;
                        int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_tool_use_id");
                        int _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentToolUseId;
                        int _cursorIndexOfFolderId2 = _cursorIndexOfFolderId;
                        int _cursorIndexOfFolderId3 = _cursor.getCount();
                        List<ChatSessionEntity> _result = new ArrayList<>(_cursorIndexOfFolderId3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            if (_cursor.isNull(_cursorIndexOfTitle)) {
                                _tmpTitle = null;
                            } else {
                                _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                            }
                            String _tmpModelId = _cursor.getString(_cursorIndexOfModelId);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                            if (_cursor.isNull(_cursorIndexOfCategory)) {
                                _tmpCategory = null;
                            } else {
                                String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                                _tmpCategory = _tmpCategory2;
                            }
                            if (_cursor.isNull(_cursorIndexOfLastMessage)) {
                                _tmpLastMessage = null;
                            } else {
                                String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                                _tmpLastMessage = _tmpLastMessage2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelBinding)) {
                                _tmpModelBinding = null;
                            } else {
                                String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                                _tmpModelBinding = _tmpModelBinding2;
                            }
                            if (_cursor.isNull(_cursorIndexOfSource)) {
                                _tmpSource = null;
                            } else {
                                String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                                _tmpSource = _tmpSource2;
                            }
                            int _tmpMemoryEnabled = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                            if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                                _tmpPinnedAt = null;
                            } else {
                                _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                            }
                            int _tmpEditCount = _cursor.getInt(_cursorIndexOfEditCount);
                            if (_cursor.isNull(_cursorIndexOfThinkingOverride)) {
                                _tmpThinkingOverride = null;
                            } else {
                                String _tmpThinkingOverride2 = _cursor.getString(_cursorIndexOfThinkingOverride);
                                _tmpThinkingOverride = _tmpThinkingOverride2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfFolderId2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpFolderId = null;
                            } else {
                                _tmpFolderId = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfFolderId4 = _cursorIndexOfParentSessionId2;
                            if (_cursor.isNull(_cursorIndexOfFolderId4)) {
                                _tmpParentSessionId = null;
                            } else {
                                _tmpParentSessionId = _cursor.getString(_cursorIndexOfFolderId4);
                            }
                            int _cursorIndexOfParentSessionId3 = _cursorIndexOfParentToolUseId2;
                            if (_cursor.isNull(_cursorIndexOfParentSessionId3)) {
                                _tmpParentToolUseId = null;
                            } else {
                                _tmpParentToolUseId = _cursor.getString(_cursorIndexOfParentSessionId3);
                            }
                            ChatSessionEntity _item = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                            _result.add(_item);
                            _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentSessionId3;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfFolderId2 = _cursorIndexOfId3;
                            _cursorIndexOfParentSessionId2 = _cursorIndexOfFolderId4;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass70 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass70 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object childSessionIds(final String parentId, final Continuation<? super List<String>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT id FROM sessions WHERE parent_session_id = ?", 1);
        _statement.bindString(1, parentId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<String>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.71
            @Override // java.util.concurrent.Callable
            public List<String> call() throws Exception {
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<String> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _item = _cursor.getString(0);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object childSessionCount(final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM sessions WHERE parent_session_id IS NOT NULL", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.72
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object orphanChildSessionIds(final long olderThanMs, final Continuation<? super List<String>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT id FROM sessions c\n        WHERE c.parent_session_id IS NOT NULL\n          AND c.parent_session_id != ''\n          AND c.updated_at < ?\n          AND NOT EXISTS (SELECT 1 FROM sessions p WHERE p.id = c.parent_session_id)\n        ", 1);
        _statement.bindLong(1, olderThanMs);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<String>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.73
            @Override // java.util.concurrent.Callable
            public List<String> call() throws Exception {
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<String> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _item = _cursor.getString(0);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Flow<List<FolderEntity>> observeFolders() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM folders WHERE id != '' ORDER BY updated_at DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"folders"}, new Callable<List<FolderEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.74
            @Override // java.util.concurrent.Callable
            public List<FolderEntity> call() throws Exception {
                String _tmpIcon;
                String _tmpColor;
                Long _tmpPinnedAt;
                String _tmpDescription;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
                    int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
                    int _cursorIndexOfOrigin = CursorUtil.getColumnIndexOrThrow(_cursor, HttpHeaders.ReferrerPolicyValues.ORIGIN);
                    int _cursorIndexOfSortIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_index");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    List<FolderEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        if (_cursor.isNull(_cursorIndexOfIcon)) {
                            _tmpIcon = null;
                        } else {
                            _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
                        }
                        if (_cursor.isNull(_cursorIndexOfColor)) {
                            _tmpColor = null;
                        } else {
                            String _tmpColor2 = _cursor.getString(_cursorIndexOfColor);
                            _tmpColor = _tmpColor2;
                        }
                        String _tmpOrigin = _cursor.getString(_cursorIndexOfOrigin);
                        int _tmpSortIndex = _cursor.getInt(_cursorIndexOfSortIndex);
                        if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                            _tmpPinnedAt = null;
                        } else {
                            _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                        }
                        if (_cursor.isNull(_cursorIndexOfDescription)) {
                            _tmpDescription = null;
                        } else {
                            String _tmpDescription2 = _cursor.getString(_cursorIndexOfDescription);
                            _tmpDescription = _tmpDescription2;
                        }
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                        FolderEntity _item = new FolderEntity(_tmpId, _tmpName, _tmpIcon, _tmpColor, _tmpOrigin, _tmpSortIndex, _tmpPinnedAt, _tmpDescription, _tmpCreatedAt, _tmpUpdatedAt);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object listFolders(final Continuation<? super List<FolderEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM folders WHERE id != '' ORDER BY updated_at DESC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<FolderEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.75
            @Override // java.util.concurrent.Callable
            public List<FolderEntity> call() throws Exception {
                String _tmpIcon;
                String _tmpColor;
                Long _tmpPinnedAt;
                String _tmpDescription;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
                    int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
                    int _cursorIndexOfOrigin = CursorUtil.getColumnIndexOrThrow(_cursor, HttpHeaders.ReferrerPolicyValues.ORIGIN);
                    int _cursorIndexOfSortIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_index");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    List<FolderEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        if (_cursor.isNull(_cursorIndexOfIcon)) {
                            _tmpIcon = null;
                        } else {
                            _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
                        }
                        if (_cursor.isNull(_cursorIndexOfColor)) {
                            _tmpColor = null;
                        } else {
                            String _tmpColor2 = _cursor.getString(_cursorIndexOfColor);
                            _tmpColor = _tmpColor2;
                        }
                        String _tmpOrigin = _cursor.getString(_cursorIndexOfOrigin);
                        int _tmpSortIndex = _cursor.getInt(_cursorIndexOfSortIndex);
                        if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                            _tmpPinnedAt = null;
                        } else {
                            _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                        }
                        if (_cursor.isNull(_cursorIndexOfDescription)) {
                            _tmpDescription = null;
                        } else {
                            String _tmpDescription2 = _cursor.getString(_cursorIndexOfDescription);
                            _tmpDescription = _tmpDescription2;
                        }
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                        FolderEntity _item = new FolderEntity(_tmpId, _tmpName, _tmpIcon, _tmpColor, _tmpOrigin, _tmpSortIndex, _tmpPinnedAt, _tmpDescription, _tmpCreatedAt, _tmpUpdatedAt);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object getFolder(final String id, final Continuation<? super FolderEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM folders WHERE id = ?", 1);
        _statement.bindString(1, id);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<FolderEntity>() { // from class: com.openminis.app.data.db.ChatDao_Impl.76
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FolderEntity call() throws Exception {
                FolderEntity _result;
                String _tmpIcon;
                String _tmpColor;
                Long _tmpPinnedAt;
                String _tmpDescription;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
                    int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
                    int _cursorIndexOfOrigin = CursorUtil.getColumnIndexOrThrow(_cursor, HttpHeaders.ReferrerPolicyValues.ORIGIN);
                    int _cursorIndexOfSortIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_index");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    if (_cursor.moveToFirst()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        if (_cursor.isNull(_cursorIndexOfIcon)) {
                            _tmpIcon = null;
                        } else {
                            _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
                        }
                        if (_cursor.isNull(_cursorIndexOfColor)) {
                            _tmpColor = null;
                        } else {
                            String _tmpColor2 = _cursor.getString(_cursorIndexOfColor);
                            _tmpColor = _tmpColor2;
                        }
                        String _tmpOrigin = _cursor.getString(_cursorIndexOfOrigin);
                        int _tmpSortIndex = _cursor.getInt(_cursorIndexOfSortIndex);
                        if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                            _tmpPinnedAt = null;
                        } else {
                            _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                        }
                        if (_cursor.isNull(_cursorIndexOfDescription)) {
                            _tmpDescription = null;
                        } else {
                            String _tmpDescription2 = _cursor.getString(_cursorIndexOfDescription);
                            _tmpDescription = _tmpDescription2;
                        }
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                        _result = new FolderEntity(_tmpId, _tmpName, _tmpIcon, _tmpColor, _tmpOrigin, _tmpSortIndex, _tmpPinnedAt, _tmpDescription, _tmpCreatedAt, _tmpUpdatedAt);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object sessionIdsInFolder(final String folderId, final Continuation<? super List<String>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT id FROM sessions WHERE folder_id = ? ORDER BY updated_at DESC", 1);
        _statement.bindString(1, folderId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<String>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.77
            @Override // java.util.concurrent.Callable
            public List<String> call() throws Exception {
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<String> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _item = _cursor.getString(0);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object titledFolderMembers(final Continuation<? super List<FolderMemberTitle>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT folder_id AS folderId, title, updated_at AS updatedAt FROM sessions WHERE folder_id IS NOT NULL AND folder_id != '' AND title IS NOT NULL AND TRIM(title) != '' AND (parent_session_id IS NULL OR parent_session_id = '') ORDER BY folder_id, updated_at DESC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<FolderMemberTitle>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.78
            @Override // java.util.concurrent.Callable
            public List<FolderMemberTitle> call() throws Exception {
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<FolderMemberTitle> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpFolderId = _cursor.getString(0);
                        String _tmpTitle = _cursor.getString(1);
                        long _tmpUpdatedAt = _cursor.getLong(2);
                        FolderMemberTitle _item = new FolderMemberTitle(_tmpFolderId, _tmpTitle, _tmpUpdatedAt);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object sessionCountInFolder(final String folderId, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM sessions WHERE folder_id = ?", 1);
        _statement.bindString(1, folderId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.79
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object loadMessages(final String sessionId, final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE session_id = ? ORDER BY sort_order ASC", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.80
            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass80 anonymousClass80;
                String _tmpTokenUsage;
                String _tmpReasoningContent;
                Long _tmpUpdatedAt;
                String _tmpErrorInfo;
                String _tmpModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                String _tmpProviderInstanceId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, InterfacesKt.DESCRIBED_ROLE);
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "parts_json");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfTokenUsage = CursorUtil.getColumnIndexOrThrow(_cursor, "token_usage");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfReasoningContent = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_content");
                    int _cursorIndexOfStreamInterruptCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stream_interrupt_count");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfErrorInfo = CursorUtil.getColumnIndexOrThrow(_cursor, "error_info");
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfModelDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "model_display_name");
                    int _cursorIndexOfProviderType = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_type");
                    try {
                        int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                        int _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderInstanceId;
                        int _cursorIndexOfProviderType2 = _cursorIndexOfProviderType;
                        int _cursorIndexOfProviderType3 = _cursor.getCount();
                        List<MessageEntity> _result = new ArrayList<>(_cursorIndexOfProviderType3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                            String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                            String _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            if (_cursor.isNull(_cursorIndexOfTokenUsage)) {
                                _tmpTokenUsage = null;
                            } else {
                                _tmpTokenUsage = _cursor.getString(_cursorIndexOfTokenUsage);
                            }
                            int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                            if (_cursor.isNull(_cursorIndexOfReasoningContent)) {
                                _tmpReasoningContent = null;
                            } else {
                                String _tmpReasoningContent2 = _cursor.getString(_cursorIndexOfReasoningContent);
                                _tmpReasoningContent = _tmpReasoningContent2;
                            }
                            int _tmpStreamInterruptCount = _cursor.getInt(_cursorIndexOfStreamInterruptCount);
                            if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
                                _tmpUpdatedAt = null;
                            } else {
                                _tmpUpdatedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfUpdatedAt));
                            }
                            if (_cursor.isNull(_cursorIndexOfErrorInfo)) {
                                _tmpErrorInfo = null;
                            } else {
                                String _tmpErrorInfo2 = _cursor.getString(_cursorIndexOfErrorInfo);
                                _tmpErrorInfo = _tmpErrorInfo2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelId)) {
                                _tmpModelId = null;
                            } else {
                                String _tmpModelId2 = _cursor.getString(_cursorIndexOfModelId);
                                _tmpModelId = _tmpModelId2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelDisplayName)) {
                                _tmpModelDisplayName = null;
                            } else {
                                String _tmpModelDisplayName2 = _cursor.getString(_cursorIndexOfModelDisplayName);
                                _tmpModelDisplayName = _tmpModelDisplayName2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfProviderType2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpProviderType = null;
                            } else {
                                _tmpProviderType = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfProviderType4 = _cursorIndexOfProviderInstanceId2;
                            if (_cursor.isNull(_cursorIndexOfProviderType4)) {
                                _tmpProviderInstanceId = null;
                            } else {
                                _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderType4);
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpSessionId, _tmpRole, _tmpPartsJson, _tmpCreatedAt, _tmpTokenUsage, _tmpSortOrder, _tmpReasoningContent, _tmpStreamInterruptCount, _tmpUpdatedAt, _tmpErrorInfo, _tmpModelId, _tmpModelDisplayName, _tmpProviderType, _tmpProviderInstanceId);
                            _result.add(_item);
                            _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderType4;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfProviderType2 = _cursorIndexOfId3;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass80 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass80 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Flow<List<MessageEntity>> observeMessages(final String sessionId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE session_id = ? ORDER BY sort_order ASC", 1);
        _statement.bindString(1, sessionId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"messages"}, new Callable<List<MessageEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.81
            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                String _tmpTokenUsage;
                String _tmpReasoningContent;
                Long _tmpUpdatedAt;
                String _tmpErrorInfo;
                String _tmpModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                String _tmpProviderInstanceId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, InterfacesKt.DESCRIBED_ROLE);
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "parts_json");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfTokenUsage = CursorUtil.getColumnIndexOrThrow(_cursor, "token_usage");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfReasoningContent = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_content");
                    int _cursorIndexOfStreamInterruptCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stream_interrupt_count");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfErrorInfo = CursorUtil.getColumnIndexOrThrow(_cursor, "error_info");
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfModelDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "model_display_name");
                    int _cursorIndexOfProviderType = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_type");
                    int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                    int _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderInstanceId;
                    int _cursorIndexOfProviderType2 = _cursorIndexOfProviderType;
                    int _cursorIndexOfProviderType3 = _cursor.getCount();
                    List<MessageEntity> _result = new ArrayList<>(_cursorIndexOfProviderType3);
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                        String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                        String _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        if (_cursor.isNull(_cursorIndexOfTokenUsage)) {
                            _tmpTokenUsage = null;
                        } else {
                            _tmpTokenUsage = _cursor.getString(_cursorIndexOfTokenUsage);
                        }
                        int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                        if (_cursor.isNull(_cursorIndexOfReasoningContent)) {
                            _tmpReasoningContent = null;
                        } else {
                            String _tmpReasoningContent2 = _cursor.getString(_cursorIndexOfReasoningContent);
                            _tmpReasoningContent = _tmpReasoningContent2;
                        }
                        int _tmpStreamInterruptCount = _cursor.getInt(_cursorIndexOfStreamInterruptCount);
                        if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
                            _tmpUpdatedAt = null;
                        } else {
                            _tmpUpdatedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfUpdatedAt));
                        }
                        if (_cursor.isNull(_cursorIndexOfErrorInfo)) {
                            _tmpErrorInfo = null;
                        } else {
                            String _tmpErrorInfo2 = _cursor.getString(_cursorIndexOfErrorInfo);
                            _tmpErrorInfo = _tmpErrorInfo2;
                        }
                        if (_cursor.isNull(_cursorIndexOfModelId)) {
                            _tmpModelId = null;
                        } else {
                            String _tmpModelId2 = _cursor.getString(_cursorIndexOfModelId);
                            _tmpModelId = _tmpModelId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfModelDisplayName)) {
                            _tmpModelDisplayName = null;
                        } else {
                            String _tmpModelDisplayName2 = _cursor.getString(_cursorIndexOfModelDisplayName);
                            _tmpModelDisplayName = _tmpModelDisplayName2;
                        }
                        int _cursorIndexOfId2 = _cursorIndexOfId;
                        int _cursorIndexOfId3 = _cursorIndexOfProviderType2;
                        if (_cursor.isNull(_cursorIndexOfId3)) {
                            _tmpProviderType = null;
                        } else {
                            _tmpProviderType = _cursor.getString(_cursorIndexOfId3);
                        }
                        int _cursorIndexOfProviderType4 = _cursorIndexOfProviderInstanceId2;
                        if (_cursor.isNull(_cursorIndexOfProviderType4)) {
                            _tmpProviderInstanceId = null;
                        } else {
                            _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderType4);
                        }
                        MessageEntity _item = new MessageEntity(_tmpId, _tmpSessionId, _tmpRole, _tmpPartsJson, _tmpCreatedAt, _tmpTokenUsage, _tmpSortOrder, _tmpReasoningContent, _tmpStreamInterruptCount, _tmpUpdatedAt, _tmpErrorInfo, _tmpModelId, _tmpModelDisplayName, _tmpProviderType, _tmpProviderInstanceId);
                        _result.add(_item);
                        _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderType4;
                        _cursorIndexOfId = _cursorIndexOfId2;
                        _cursorIndexOfProviderType2 = _cursorIndexOfId3;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object earliestCreatedAt(final List<String> ids, final Continuation<? super Long> $completion) {
        StringBuilder _stringBuilder = StringUtil.newStringBuilder();
        _stringBuilder.append("SELECT MIN(created_at) FROM messages WHERE id IN (");
        int _inputSize = ids.size();
        StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
        _stringBuilder.append(")");
        String _sql = _stringBuilder.toString();
        int _argCount = _inputSize + 0;
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
        int _argIndex = 1;
        for (String _item : ids) {
            _statement.bindString(_argIndex, _item);
            _argIndex++;
        }
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Long>() { // from class: com.openminis.app.data.db.ChatDao_Impl.82
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                Long _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    if (!_cursor.moveToFirst() || _cursor.isNull(0)) {
                        _result = null;
                    } else {
                        _result = Long.valueOf(_cursor.getLong(0));
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object loadUserMessagesSince(final long since, final int limit, final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE role = 'user' AND created_at > ? ORDER BY created_at ASC LIMIT ?", 2);
        _statement.bindLong(1, since);
        _statement.bindLong(2, limit);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.83
            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass83 anonymousClass83;
                String _tmpTokenUsage;
                String _tmpReasoningContent;
                Long _tmpUpdatedAt;
                String _tmpErrorInfo;
                String _tmpModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                String _tmpProviderInstanceId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, InterfacesKt.DESCRIBED_ROLE);
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "parts_json");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfTokenUsage = CursorUtil.getColumnIndexOrThrow(_cursor, "token_usage");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfReasoningContent = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_content");
                    int _cursorIndexOfStreamInterruptCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stream_interrupt_count");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfErrorInfo = CursorUtil.getColumnIndexOrThrow(_cursor, "error_info");
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfModelDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "model_display_name");
                    int _cursorIndexOfProviderType = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_type");
                    try {
                        int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                        int _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderInstanceId;
                        int _cursorIndexOfProviderType2 = _cursorIndexOfProviderType;
                        int _cursorIndexOfProviderType3 = _cursor.getCount();
                        List<MessageEntity> _result = new ArrayList<>(_cursorIndexOfProviderType3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                            String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                            String _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            if (_cursor.isNull(_cursorIndexOfTokenUsage)) {
                                _tmpTokenUsage = null;
                            } else {
                                _tmpTokenUsage = _cursor.getString(_cursorIndexOfTokenUsage);
                            }
                            int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                            if (_cursor.isNull(_cursorIndexOfReasoningContent)) {
                                _tmpReasoningContent = null;
                            } else {
                                String _tmpReasoningContent2 = _cursor.getString(_cursorIndexOfReasoningContent);
                                _tmpReasoningContent = _tmpReasoningContent2;
                            }
                            int _tmpStreamInterruptCount = _cursor.getInt(_cursorIndexOfStreamInterruptCount);
                            if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
                                _tmpUpdatedAt = null;
                            } else {
                                _tmpUpdatedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfUpdatedAt));
                            }
                            if (_cursor.isNull(_cursorIndexOfErrorInfo)) {
                                _tmpErrorInfo = null;
                            } else {
                                String _tmpErrorInfo2 = _cursor.getString(_cursorIndexOfErrorInfo);
                                _tmpErrorInfo = _tmpErrorInfo2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelId)) {
                                _tmpModelId = null;
                            } else {
                                String _tmpModelId2 = _cursor.getString(_cursorIndexOfModelId);
                                _tmpModelId = _tmpModelId2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelDisplayName)) {
                                _tmpModelDisplayName = null;
                            } else {
                                String _tmpModelDisplayName2 = _cursor.getString(_cursorIndexOfModelDisplayName);
                                _tmpModelDisplayName = _tmpModelDisplayName2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfProviderType2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpProviderType = null;
                            } else {
                                _tmpProviderType = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfProviderType4 = _cursorIndexOfProviderInstanceId2;
                            if (_cursor.isNull(_cursorIndexOfProviderType4)) {
                                _tmpProviderInstanceId = null;
                            } else {
                                _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderType4);
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpSessionId, _tmpRole, _tmpPartsJson, _tmpCreatedAt, _tmpTokenUsage, _tmpSortOrder, _tmpReasoningContent, _tmpStreamInterruptCount, _tmpUpdatedAt, _tmpErrorInfo, _tmpModelId, _tmpModelDisplayName, _tmpProviderType, _tmpProviderInstanceId);
                            _result.add(_item);
                            _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderType4;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfProviderType2 = _cursorIndexOfId3;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass83 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass83 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object nextSortOrder(final String sessionId, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COALESCE(MAX(sort_order), -1) + 1 FROM messages WHERE session_id = ?", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.84
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object totalMessageCount(final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM messages", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.85
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object tokenUsages(final String sessionId, final Continuation<? super List<String>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT token_usage FROM messages WHERE session_id = ? AND token_usage IS NOT NULL ORDER BY sort_order ASC", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<String>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.86
            @Override // java.util.concurrent.Callable
            public List<String> call() throws Exception {
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<String> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _item = _cursor.getString(0);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object allUsageRecords(final Continuation<? super List<UsageRecord>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT COALESCE(m.model_id, s.model_id) AS modelId,\n               m.model_display_name  AS modelDisplayName,\n               m.provider_type       AS providerType,\n               (m.model_id IS NOT NULL) AS hasSnapshot,\n               m.token_usage AS tokenUsage, m.created_at AS createdAt, m.session_id AS sessionId\n        FROM messages m LEFT JOIN sessions s ON m.session_id = s.id\n        WHERE m.token_usage IS NOT NULL\n    ", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<UsageRecord>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.87
            @Override // java.util.concurrent.Callable
            public List<UsageRecord> call() throws Exception {
                String _tmpModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<UsageRecord> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        if (_cursor.isNull(0)) {
                            _tmpModelId = null;
                        } else {
                            _tmpModelId = _cursor.getString(0);
                        }
                        if (_cursor.isNull(1)) {
                            _tmpModelDisplayName = null;
                        } else {
                            String _tmpModelDisplayName2 = _cursor.getString(1);
                            _tmpModelDisplayName = _tmpModelDisplayName2;
                        }
                        if (_cursor.isNull(2)) {
                            _tmpProviderType = null;
                        } else {
                            String _tmpProviderType2 = _cursor.getString(2);
                            _tmpProviderType = _tmpProviderType2;
                        }
                        int _tmp = _cursor.getInt(3);
                        boolean _tmpHasSnapshot = _tmp != 0;
                        String _tmpTokenUsage = _cursor.getString(4);
                        long _tmpCreatedAt = _cursor.getLong(5);
                        String _tmpSessionId = _cursor.getString(6);
                        UsageRecord _item = new UsageRecord(_tmpModelId, _tmpModelDisplayName, _tmpProviderType, _tmpHasSnapshot, _tmpTokenUsage, _tmpCreatedAt, _tmpSessionId);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object usageRowsSince(final long sinceMs, final Continuation<? super List<UsageRowRecord>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT m.created_at AS createdAt, m.session_id AS sessionId,\n               m.model_id AS modelId, s.model_id AS sessionModelId,\n               m.model_display_name AS modelDisplayName, m.provider_type AS providerType,\n               m.provider_instance_id AS providerInstanceId, m.token_usage AS tokenUsage\n        FROM messages m LEFT JOIN sessions s ON m.session_id = s.id\n        WHERE m.token_usage IS NOT NULL AND m.created_at >= ?\n    ", 1);
        _statement.bindLong(1, sinceMs);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<UsageRowRecord>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.88
            @Override // java.util.concurrent.Callable
            public List<UsageRowRecord> call() throws Exception {
                String _tmpModelId;
                String _tmpSessionModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                String _tmpProviderInstanceId;
                String _tmpTokenUsage;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<UsageRowRecord> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpCreatedAt = _cursor.getLong(0);
                        String _tmpSessionId = _cursor.getString(1);
                        if (_cursor.isNull(2)) {
                            _tmpModelId = null;
                        } else {
                            _tmpModelId = _cursor.getString(2);
                        }
                        if (_cursor.isNull(3)) {
                            _tmpSessionModelId = null;
                        } else {
                            String _tmpSessionModelId2 = _cursor.getString(3);
                            _tmpSessionModelId = _tmpSessionModelId2;
                        }
                        if (_cursor.isNull(4)) {
                            _tmpModelDisplayName = null;
                        } else {
                            String _tmpModelDisplayName2 = _cursor.getString(4);
                            _tmpModelDisplayName = _tmpModelDisplayName2;
                        }
                        if (_cursor.isNull(5)) {
                            _tmpProviderType = null;
                        } else {
                            String _tmpProviderType2 = _cursor.getString(5);
                            _tmpProviderType = _tmpProviderType2;
                        }
                        if (_cursor.isNull(6)) {
                            _tmpProviderInstanceId = null;
                        } else {
                            String _tmpProviderInstanceId2 = _cursor.getString(6);
                            _tmpProviderInstanceId = _tmpProviderInstanceId2;
                        }
                        if (_cursor.isNull(7)) {
                            _tmpTokenUsage = null;
                        } else {
                            String _tmpTokenUsage2 = _cursor.getString(7);
                            _tmpTokenUsage = _tmpTokenUsage2;
                        }
                        UsageRowRecord _item = new UsageRowRecord(_tmpCreatedAt, _tmpSessionId, _tmpModelId, _tmpSessionModelId, _tmpModelDisplayName, _tmpProviderType, _tmpProviderInstanceId, _tmpTokenUsage);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object lastMessageParts(final String sessionId, final Continuation<? super String> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT parts_json FROM messages\n        WHERE session_id = ?\n        ORDER BY sort_order DESC LIMIT 1\n    ", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<String>() { // from class: com.openminis.app.data.db.ChatDao_Impl.89
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                String _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    if (!_cursor.moveToFirst() || _cursor.isNull(0)) {
                        _result = null;
                    } else {
                        _result = _cursor.getString(0);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object lastMessageTailPerSession(final Continuation<? super List<SessionTailRow>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT m.session_id AS session_id, m.role AS role, m.parts_json AS parts_json\n        FROM messages m\n        WHERE m.sort_order = (\n            SELECT MAX(m2.sort_order) FROM messages m2 WHERE m2.session_id = m.session_id\n        )\n    ", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<SessionTailRow>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.90
            @Override // java.util.concurrent.Callable
            public List<SessionTailRow> call() throws Exception {
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    List<SessionTailRow> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpSessionId = _cursor.getString(0);
                        String _tmpRole = _cursor.getString(1);
                        String _tmpPartsJson = _cursor.getString(2);
                        SessionTailRow _item = new SessionTailRow(_tmpSessionId, _tmpRole, _tmpPartsJson);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object messageHeadNewestFirst(final String sessionId, final int offset, final Continuation<? super MessageHeadRow> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT id, role, parts_json FROM messages\n        WHERE session_id = ?\n        ORDER BY sort_order DESC LIMIT 1 OFFSET ?\n    ", 2);
        _statement.bindString(1, sessionId);
        _statement.bindLong(2, offset);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<MessageHeadRow>() { // from class: com.openminis.app.data.db.ChatDao_Impl.91
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MessageHeadRow call() throws Exception {
                MessageHeadRow _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    if (_cursor.moveToFirst()) {
                        String _tmpId = _cursor.getString(0);
                        String _tmpRole = _cursor.getString(1);
                        String _tmpPartsJson = _cursor.getString(2);
                        _result = new MessageHeadRow(_tmpId, _tmpRole, _tmpPartsJson);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Flow<List<ChatSessionEntity>> observeSessionsSorted() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM sessions ORDER BY CASE WHEN pinned_at IS NOT NULL THEN 0 ELSE 1 END, pinned_at DESC, updated_at DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{Routes.SESSION_LIST}, new Callable<List<ChatSessionEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.92
            @Override // java.util.concurrent.Callable
            public List<ChatSessionEntity> call() throws Exception {
                String _tmpTitle;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                Long _tmpPinnedAt;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndexOrThrow(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndexOrThrow(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndexOrThrow(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndexOrThrow(_cursor, "folder_id");
                    int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_session_id");
                    int _cursorIndexOfParentSessionId2 = _cursorIndexOfParentSessionId;
                    int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndexOrThrow(_cursor, "parent_tool_use_id");
                    int _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentToolUseId;
                    int _cursorIndexOfFolderId2 = _cursorIndexOfFolderId;
                    int _cursorIndexOfFolderId3 = _cursor.getCount();
                    List<ChatSessionEntity> _result = new ArrayList<>(_cursorIndexOfFolderId3);
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        if (_cursor.isNull(_cursorIndexOfTitle)) {
                            _tmpTitle = null;
                        } else {
                            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                        }
                        String _tmpModelId = _cursor.getString(_cursorIndexOfModelId);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        long _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
                        if (_cursor.isNull(_cursorIndexOfCategory)) {
                            _tmpCategory = null;
                        } else {
                            String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                            _tmpCategory = _tmpCategory2;
                        }
                        if (_cursor.isNull(_cursorIndexOfLastMessage)) {
                            _tmpLastMessage = null;
                        } else {
                            String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                            _tmpLastMessage = _tmpLastMessage2;
                        }
                        if (_cursor.isNull(_cursorIndexOfModelBinding)) {
                            _tmpModelBinding = null;
                        } else {
                            String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                            _tmpModelBinding = _tmpModelBinding2;
                        }
                        if (_cursor.isNull(_cursorIndexOfSource)) {
                            _tmpSource = null;
                        } else {
                            String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                            _tmpSource = _tmpSource2;
                        }
                        int _tmpMemoryEnabled = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                        if (_cursor.isNull(_cursorIndexOfPinnedAt)) {
                            _tmpPinnedAt = null;
                        } else {
                            _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                        }
                        int _tmpEditCount = _cursor.getInt(_cursorIndexOfEditCount);
                        if (_cursor.isNull(_cursorIndexOfThinkingOverride)) {
                            _tmpThinkingOverride = null;
                        } else {
                            String _tmpThinkingOverride2 = _cursor.getString(_cursorIndexOfThinkingOverride);
                            _tmpThinkingOverride = _tmpThinkingOverride2;
                        }
                        int _cursorIndexOfId2 = _cursorIndexOfId;
                        int _cursorIndexOfId3 = _cursorIndexOfFolderId2;
                        if (_cursor.isNull(_cursorIndexOfId3)) {
                            _tmpFolderId = null;
                        } else {
                            _tmpFolderId = _cursor.getString(_cursorIndexOfId3);
                        }
                        int _cursorIndexOfFolderId4 = _cursorIndexOfParentSessionId2;
                        if (_cursor.isNull(_cursorIndexOfFolderId4)) {
                            _tmpParentSessionId = null;
                        } else {
                            _tmpParentSessionId = _cursor.getString(_cursorIndexOfFolderId4);
                        }
                        int _cursorIndexOfParentSessionId3 = _cursorIndexOfParentToolUseId2;
                        if (_cursor.isNull(_cursorIndexOfParentSessionId3)) {
                            _tmpParentToolUseId = null;
                        } else {
                            _tmpParentToolUseId = _cursor.getString(_cursorIndexOfParentSessionId3);
                        }
                        ChatSessionEntity _item = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                        _result.add(_item);
                        _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentSessionId3;
                        _cursorIndexOfId = _cursorIndexOfId2;
                        _cursorIndexOfFolderId2 = _cursorIndexOfId3;
                        _cursorIndexOfParentSessionId2 = _cursorIndexOfFolderId4;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object latestCompactMarker(final String sessionId, final Continuation<? super CompactMarkerEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM compact_markers WHERE session_id = ? ORDER BY created_at DESC LIMIT 1", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<CompactMarkerEntity>() { // from class: com.openminis.app.data.db.ChatDao_Impl.93
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public CompactMarkerEntity call() throws Exception {
                CompactMarkerEntity _result;
                Integer _tmpUiBoundarySortOrder;
                String _tmpBoundaryMessageId;
                String _tmpFirstKeptMessageId;
                String _tmpLastCompactedMessageId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfSummary = CursorUtil.getColumnIndexOrThrow(_cursor, ShellService.KEY_COPY_SUMMARY);
                    int _cursorIndexOfFirstKeptSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "first_kept_sort_order");
                    int _cursorIndexOfCompactedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "compacted_count");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUiBoundarySortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "ui_boundary_sort_order");
                    int _cursorIndexOfBoundaryMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "boundary_message_id");
                    int _cursorIndexOfFirstKeptMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "first_kept_message_id");
                    int _cursorIndexOfLastCompactedMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "last_compacted_message_id");
                    int _cursorIndexOfVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "version");
                    if (_cursor.moveToFirst()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                        String _tmpSummary = _cursor.getString(_cursorIndexOfSummary);
                        int _tmpFirstKeptSortOrder = _cursor.getInt(_cursorIndexOfFirstKeptSortOrder);
                        int _tmpCompactedCount = _cursor.getInt(_cursorIndexOfCompactedCount);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        if (_cursor.isNull(_cursorIndexOfUiBoundarySortOrder)) {
                            _tmpUiBoundarySortOrder = null;
                        } else {
                            _tmpUiBoundarySortOrder = Integer.valueOf(_cursor.getInt(_cursorIndexOfUiBoundarySortOrder));
                        }
                        if (_cursor.isNull(_cursorIndexOfBoundaryMessageId)) {
                            _tmpBoundaryMessageId = null;
                        } else {
                            String _tmpBoundaryMessageId2 = _cursor.getString(_cursorIndexOfBoundaryMessageId);
                            _tmpBoundaryMessageId = _tmpBoundaryMessageId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfFirstKeptMessageId)) {
                            _tmpFirstKeptMessageId = null;
                        } else {
                            String _tmpFirstKeptMessageId2 = _cursor.getString(_cursorIndexOfFirstKeptMessageId);
                            _tmpFirstKeptMessageId = _tmpFirstKeptMessageId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfLastCompactedMessageId)) {
                            _tmpLastCompactedMessageId = null;
                        } else {
                            String _tmpLastCompactedMessageId2 = _cursor.getString(_cursorIndexOfLastCompactedMessageId);
                            _tmpLastCompactedMessageId = _tmpLastCompactedMessageId2;
                        }
                        int _tmpVersion = _cursor.getInt(_cursorIndexOfVersion);
                        _result = new CompactMarkerEntity(_tmpId, _tmpSessionId, _tmpSummary, _tmpFirstKeptSortOrder, _tmpCompactedCount, _tmpCreatedAt, _tmpUiBoundarySortOrder, _tmpBoundaryMessageId, _tmpFirstKeptMessageId, _tmpLastCompactedMessageId, _tmpVersion);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object listCompactMarkers(final String sessionId, final Continuation<? super List<CompactMarkerEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM compact_markers WHERE session_id = ? ORDER BY created_at ASC", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<CompactMarkerEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.94
            @Override // java.util.concurrent.Callable
            public List<CompactMarkerEntity> call() throws Exception {
                Integer _tmpUiBoundarySortOrder;
                String _tmpBoundaryMessageId;
                String _tmpFirstKeptMessageId;
                String _tmpLastCompactedMessageId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfSummary = CursorUtil.getColumnIndexOrThrow(_cursor, ShellService.KEY_COPY_SUMMARY);
                    int _cursorIndexOfFirstKeptSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "first_kept_sort_order");
                    int _cursorIndexOfCompactedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "compacted_count");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfUiBoundarySortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "ui_boundary_sort_order");
                    int _cursorIndexOfBoundaryMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "boundary_message_id");
                    int _cursorIndexOfFirstKeptMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "first_kept_message_id");
                    int _cursorIndexOfLastCompactedMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "last_compacted_message_id");
                    int _cursorIndexOfVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "version");
                    List<CompactMarkerEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                        String _tmpSummary = _cursor.getString(_cursorIndexOfSummary);
                        int _tmpFirstKeptSortOrder = _cursor.getInt(_cursorIndexOfFirstKeptSortOrder);
                        int _tmpCompactedCount = _cursor.getInt(_cursorIndexOfCompactedCount);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        if (_cursor.isNull(_cursorIndexOfUiBoundarySortOrder)) {
                            _tmpUiBoundarySortOrder = null;
                        } else {
                            _tmpUiBoundarySortOrder = Integer.valueOf(_cursor.getInt(_cursorIndexOfUiBoundarySortOrder));
                        }
                        if (_cursor.isNull(_cursorIndexOfBoundaryMessageId)) {
                            _tmpBoundaryMessageId = null;
                        } else {
                            String _tmpBoundaryMessageId2 = _cursor.getString(_cursorIndexOfBoundaryMessageId);
                            _tmpBoundaryMessageId = _tmpBoundaryMessageId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfFirstKeptMessageId)) {
                            _tmpFirstKeptMessageId = null;
                        } else {
                            String _tmpFirstKeptMessageId2 = _cursor.getString(_cursorIndexOfFirstKeptMessageId);
                            _tmpFirstKeptMessageId = _tmpFirstKeptMessageId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfLastCompactedMessageId)) {
                            _tmpLastCompactedMessageId = null;
                        } else {
                            String _tmpLastCompactedMessageId2 = _cursor.getString(_cursorIndexOfLastCompactedMessageId);
                            _tmpLastCompactedMessageId = _tmpLastCompactedMessageId2;
                        }
                        int _tmpVersion = _cursor.getInt(_cursorIndexOfVersion);
                        CompactMarkerEntity _item = new CompactMarkerEntity(_tmpId, _tmpSessionId, _tmpSummary, _tmpFirstKeptSortOrder, _tmpCompactedCount, _tmpCreatedAt, _tmpUiBoundarySortOrder, _tmpBoundaryMessageId, _tmpFirstKeptMessageId, _tmpLastCompactedMessageId, _tmpVersion);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object loadMessagesPage(final String sessionId, final int offset, final int limit, final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT * FROM messages\n        WHERE session_id = ?\n        ORDER BY sort_order ASC, created_at ASC\n        LIMIT ? OFFSET ?\n    ", 3);
        _statement.bindString(1, sessionId);
        _statement.bindLong(2, limit);
        _statement.bindLong(3, offset);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.95
            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass95 anonymousClass95;
                String _tmpTokenUsage;
                String _tmpReasoningContent;
                Long _tmpUpdatedAt;
                String _tmpErrorInfo;
                String _tmpModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                String _tmpProviderInstanceId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, InterfacesKt.DESCRIBED_ROLE);
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "parts_json");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfTokenUsage = CursorUtil.getColumnIndexOrThrow(_cursor, "token_usage");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfReasoningContent = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_content");
                    int _cursorIndexOfStreamInterruptCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stream_interrupt_count");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfErrorInfo = CursorUtil.getColumnIndexOrThrow(_cursor, "error_info");
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfModelDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "model_display_name");
                    int _cursorIndexOfProviderType = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_type");
                    try {
                        int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                        int _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderInstanceId;
                        int _cursorIndexOfProviderType2 = _cursorIndexOfProviderType;
                        int _cursorIndexOfProviderType3 = _cursor.getCount();
                        List<MessageEntity> _result = new ArrayList<>(_cursorIndexOfProviderType3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                            String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                            String _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            if (_cursor.isNull(_cursorIndexOfTokenUsage)) {
                                _tmpTokenUsage = null;
                            } else {
                                _tmpTokenUsage = _cursor.getString(_cursorIndexOfTokenUsage);
                            }
                            int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                            if (_cursor.isNull(_cursorIndexOfReasoningContent)) {
                                _tmpReasoningContent = null;
                            } else {
                                String _tmpReasoningContent2 = _cursor.getString(_cursorIndexOfReasoningContent);
                                _tmpReasoningContent = _tmpReasoningContent2;
                            }
                            int _tmpStreamInterruptCount = _cursor.getInt(_cursorIndexOfStreamInterruptCount);
                            if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
                                _tmpUpdatedAt = null;
                            } else {
                                _tmpUpdatedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfUpdatedAt));
                            }
                            if (_cursor.isNull(_cursorIndexOfErrorInfo)) {
                                _tmpErrorInfo = null;
                            } else {
                                String _tmpErrorInfo2 = _cursor.getString(_cursorIndexOfErrorInfo);
                                _tmpErrorInfo = _tmpErrorInfo2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelId)) {
                                _tmpModelId = null;
                            } else {
                                String _tmpModelId2 = _cursor.getString(_cursorIndexOfModelId);
                                _tmpModelId = _tmpModelId2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelDisplayName)) {
                                _tmpModelDisplayName = null;
                            } else {
                                String _tmpModelDisplayName2 = _cursor.getString(_cursorIndexOfModelDisplayName);
                                _tmpModelDisplayName = _tmpModelDisplayName2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfProviderType2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpProviderType = null;
                            } else {
                                _tmpProviderType = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfProviderType4 = _cursorIndexOfProviderInstanceId2;
                            if (_cursor.isNull(_cursorIndexOfProviderType4)) {
                                _tmpProviderInstanceId = null;
                            } else {
                                _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderType4);
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpSessionId, _tmpRole, _tmpPartsJson, _tmpCreatedAt, _tmpTokenUsage, _tmpSortOrder, _tmpReasoningContent, _tmpStreamInterruptCount, _tmpUpdatedAt, _tmpErrorInfo, _tmpModelId, _tmpModelDisplayName, _tmpProviderType, _tmpProviderInstanceId);
                            _result.add(_item);
                            _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderType4;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfProviderType2 = _cursorIndexOfId3;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass95 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass95 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object loadMessagesPageInRange(final String sessionId, final int offset, final int limit, final Long startMs, final Long endMs, final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT * FROM messages\n        WHERE session_id = ?\n          AND (? IS NULL OR created_at >= ?)\n          AND (? IS NULL OR created_at <= ?)\n        ORDER BY sort_order ASC, created_at ASC\n        LIMIT ? OFFSET ?\n    ", 7);
        _statement.bindString(1, sessionId);
        if (startMs != null) {
            _statement.bindLong(2, startMs.longValue());
        } else {
            _statement.bindNull(2);
        }
        if (startMs != null) {
            _statement.bindLong(3, startMs.longValue());
        } else {
            _statement.bindNull(3);
        }
        if (endMs != null) {
            _statement.bindLong(4, endMs.longValue());
        } else {
            _statement.bindNull(4);
        }
        if (endMs != null) {
            _statement.bindLong(5, endMs.longValue());
        } else {
            _statement.bindNull(5);
        }
        _statement.bindLong(6, limit);
        _statement.bindLong(7, offset);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.96
            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass96 anonymousClass96;
                String _tmpTokenUsage;
                String _tmpReasoningContent;
                Long _tmpUpdatedAt;
                String _tmpErrorInfo;
                String _tmpModelId;
                String _tmpModelDisplayName;
                String _tmpProviderType;
                String _tmpProviderInstanceId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "session_id");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, InterfacesKt.DESCRIBED_ROLE);
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "parts_json");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfTokenUsage = CursorUtil.getColumnIndexOrThrow(_cursor, "token_usage");
                    int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sort_order");
                    int _cursorIndexOfReasoningContent = CursorUtil.getColumnIndexOrThrow(_cursor, "reasoning_content");
                    int _cursorIndexOfStreamInterruptCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stream_interrupt_count");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
                    int _cursorIndexOfErrorInfo = CursorUtil.getColumnIndexOrThrow(_cursor, "error_info");
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndexOrThrow(_cursor, "model_id");
                    int _cursorIndexOfModelDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "model_display_name");
                    int _cursorIndexOfProviderType = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_type");
                    try {
                        int _cursorIndexOfProviderInstanceId = CursorUtil.getColumnIndexOrThrow(_cursor, "provider_instance_id");
                        int _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderInstanceId;
                        int _cursorIndexOfProviderType2 = _cursorIndexOfProviderType;
                        int _cursorIndexOfProviderType3 = _cursor.getCount();
                        List<MessageEntity> _result = new ArrayList<>(_cursorIndexOfProviderType3);
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                            String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                            String _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                            long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                            if (_cursor.isNull(_cursorIndexOfTokenUsage)) {
                                _tmpTokenUsage = null;
                            } else {
                                _tmpTokenUsage = _cursor.getString(_cursorIndexOfTokenUsage);
                            }
                            int _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
                            if (_cursor.isNull(_cursorIndexOfReasoningContent)) {
                                _tmpReasoningContent = null;
                            } else {
                                String _tmpReasoningContent2 = _cursor.getString(_cursorIndexOfReasoningContent);
                                _tmpReasoningContent = _tmpReasoningContent2;
                            }
                            int _tmpStreamInterruptCount = _cursor.getInt(_cursorIndexOfStreamInterruptCount);
                            if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
                                _tmpUpdatedAt = null;
                            } else {
                                _tmpUpdatedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfUpdatedAt));
                            }
                            if (_cursor.isNull(_cursorIndexOfErrorInfo)) {
                                _tmpErrorInfo = null;
                            } else {
                                String _tmpErrorInfo2 = _cursor.getString(_cursorIndexOfErrorInfo);
                                _tmpErrorInfo = _tmpErrorInfo2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelId)) {
                                _tmpModelId = null;
                            } else {
                                String _tmpModelId2 = _cursor.getString(_cursorIndexOfModelId);
                                _tmpModelId = _tmpModelId2;
                            }
                            if (_cursor.isNull(_cursorIndexOfModelDisplayName)) {
                                _tmpModelDisplayName = null;
                            } else {
                                String _tmpModelDisplayName2 = _cursor.getString(_cursorIndexOfModelDisplayName);
                                _tmpModelDisplayName = _tmpModelDisplayName2;
                            }
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            int _cursorIndexOfId3 = _cursorIndexOfProviderType2;
                            if (_cursor.isNull(_cursorIndexOfId3)) {
                                _tmpProviderType = null;
                            } else {
                                _tmpProviderType = _cursor.getString(_cursorIndexOfId3);
                            }
                            int _cursorIndexOfProviderType4 = _cursorIndexOfProviderInstanceId2;
                            if (_cursor.isNull(_cursorIndexOfProviderType4)) {
                                _tmpProviderInstanceId = null;
                            } else {
                                _tmpProviderInstanceId = _cursor.getString(_cursorIndexOfProviderType4);
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpSessionId, _tmpRole, _tmpPartsJson, _tmpCreatedAt, _tmpTokenUsage, _tmpSortOrder, _tmpReasoningContent, _tmpStreamInterruptCount, _tmpUpdatedAt, _tmpErrorInfo, _tmpModelId, _tmpModelDisplayName, _tmpProviderType, _tmpProviderInstanceId);
                            _result.add(_item);
                            _cursorIndexOfProviderInstanceId2 = _cursorIndexOfProviderType4;
                            _cursorIndexOfId = _cursorIndexOfId2;
                            _cursorIndexOfProviderType2 = _cursorIndexOfId3;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass96 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass96 = this;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object messageCountForSession(final String sessionId, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM messages WHERE session_id = ?", 1);
        _statement.bindString(1, sessionId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.97
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object messageCountForSessionInRange(final String sessionId, final Long startMs, final Long endMs, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("\n        SELECT COUNT(*) FROM messages\n        WHERE session_id = ?\n          AND (? IS NULL OR created_at >= ?)\n          AND (? IS NULL OR created_at <= ?)\n    ", 5);
        _statement.bindString(1, sessionId);
        if (startMs != null) {
            _statement.bindLong(2, startMs.longValue());
        } else {
            _statement.bindNull(2);
        }
        if (startMs != null) {
            _statement.bindLong(3, startMs.longValue());
        } else {
            _statement.bindNull(3);
        }
        if (endMs != null) {
            _statement.bindLong(4, endMs.longValue());
        } else {
            _statement.bindNull(4);
        }
        if (endMs != null) {
            _statement.bindLong(5, endMs.longValue());
        } else {
            _statement.bindNull(5);
        }
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>() { // from class: com.openminis.app.data.db.ChatDao_Impl.98
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, _statement, false, null);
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

    @Override // com.openminis.app.data.db.ChatDao
    public Object runSessionSearchQuery(final SupportSQLiteQuery query, final Continuation<? super List<SessionSearchRow>> $completion) {
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<SessionSearchRow>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.99
            @Override // java.util.concurrent.Callable
            public List<SessionSearchRow> call() throws Exception {
                String _tmpHitPartsJson;
                String _tmpId;
                String _tmpTitle;
                String _tmpModelId;
                long _tmpCreatedAt;
                long _tmpUpdatedAt;
                String _tmpCategory;
                String _tmpLastMessage;
                String _tmpModelBinding;
                String _tmpSource;
                int _tmpMemoryEnabled;
                Long _tmpPinnedAt;
                int _tmpEditCount;
                String _tmpThinkingOverride;
                String _tmpFolderId;
                String _tmpParentSessionId;
                String _tmpParentToolUseId;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, query, false, null);
                try {
                    int _cursorIndexOfHitPartsJson = CursorUtil.getColumnIndex(_cursor, "hit_parts_json");
                    int _cursorIndexOfId = CursorUtil.getColumnIndex(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndex(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfModelId = CursorUtil.getColumnIndex(_cursor, "model_id");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndex(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndex(_cursor, "updated_at");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndex(_cursor, "category");
                    int _cursorIndexOfLastMessage = CursorUtil.getColumnIndex(_cursor, "last_message");
                    int _cursorIndexOfModelBinding = CursorUtil.getColumnIndex(_cursor, "model_binding");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndex(_cursor, "source");
                    int _cursorIndexOfMemoryEnabled = CursorUtil.getColumnIndex(_cursor, "memory_enabled");
                    int _cursorIndexOfPinnedAt = CursorUtil.getColumnIndex(_cursor, "pinned_at");
                    int _cursorIndexOfEditCount = CursorUtil.getColumnIndex(_cursor, "edit_count");
                    int _cursorIndexOfThinkingOverride = CursorUtil.getColumnIndex(_cursor, "thinking_override");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndex(_cursor, "folder_id");
                    int _cursorIndexOfFolderId2 = _cursorIndexOfFolderId;
                    int _cursorIndexOfParentSessionId = CursorUtil.getColumnIndex(_cursor, "parent_session_id");
                    int _cursorIndexOfParentSessionId2 = _cursorIndexOfParentSessionId;
                    int _cursorIndexOfParentToolUseId = CursorUtil.getColumnIndex(_cursor, "parent_tool_use_id");
                    int _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentToolUseId;
                    int _cursorIndexOfThinkingOverride2 = _cursorIndexOfThinkingOverride;
                    int _cursorIndexOfThinkingOverride3 = _cursor.getCount();
                    List<SessionSearchRow> _result = new ArrayList<>(_cursorIndexOfThinkingOverride3);
                    while (_cursor.moveToNext()) {
                        if (_cursorIndexOfHitPartsJson == -1 || _cursor.isNull(_cursorIndexOfHitPartsJson)) {
                            _tmpHitPartsJson = null;
                        } else {
                            String _tmpHitPartsJson2 = _cursor.getString(_cursorIndexOfHitPartsJson);
                            _tmpHitPartsJson = _tmpHitPartsJson2;
                        }
                        if (_cursorIndexOfId == -1) {
                            _tmpId = null;
                        } else {
                            _tmpId = _cursor.getString(_cursorIndexOfId);
                        }
                        if (_cursorIndexOfTitle == -1 || _cursor.isNull(_cursorIndexOfTitle)) {
                            _tmpTitle = null;
                        } else {
                            String _tmpTitle2 = _cursor.getString(_cursorIndexOfTitle);
                            _tmpTitle = _tmpTitle2;
                        }
                        if (_cursorIndexOfModelId == -1) {
                            _tmpModelId = null;
                        } else {
                            String _tmpModelId2 = _cursor.getString(_cursorIndexOfModelId);
                            _tmpModelId = _tmpModelId2;
                        }
                        if (_cursorIndexOfCreatedAt == -1) {
                            _tmpCreatedAt = 0;
                        } else {
                            long _tmpCreatedAt2 = _cursor.getLong(_cursorIndexOfCreatedAt);
                            _tmpCreatedAt = _tmpCreatedAt2;
                        }
                        if (_cursorIndexOfUpdatedAt == -1) {
                            _tmpUpdatedAt = 0;
                        } else {
                            long _tmpUpdatedAt2 = _cursor.getLong(_cursorIndexOfUpdatedAt);
                            _tmpUpdatedAt = _tmpUpdatedAt2;
                        }
                        if (_cursorIndexOfCategory == -1 || _cursor.isNull(_cursorIndexOfCategory)) {
                            _tmpCategory = null;
                        } else {
                            String _tmpCategory2 = _cursor.getString(_cursorIndexOfCategory);
                            _tmpCategory = _tmpCategory2;
                        }
                        if (_cursorIndexOfLastMessage == -1 || _cursor.isNull(_cursorIndexOfLastMessage)) {
                            _tmpLastMessage = null;
                        } else {
                            String _tmpLastMessage2 = _cursor.getString(_cursorIndexOfLastMessage);
                            _tmpLastMessage = _tmpLastMessage2;
                        }
                        if (_cursorIndexOfModelBinding == -1 || _cursor.isNull(_cursorIndexOfModelBinding)) {
                            _tmpModelBinding = null;
                        } else {
                            String _tmpModelBinding2 = _cursor.getString(_cursorIndexOfModelBinding);
                            _tmpModelBinding = _tmpModelBinding2;
                        }
                        if (_cursorIndexOfSource == -1 || _cursor.isNull(_cursorIndexOfSource)) {
                            _tmpSource = null;
                        } else {
                            String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                            _tmpSource = _tmpSource2;
                        }
                        if (_cursorIndexOfMemoryEnabled == -1) {
                            _tmpMemoryEnabled = 0;
                        } else {
                            int _tmpMemoryEnabled2 = _cursor.getInt(_cursorIndexOfMemoryEnabled);
                            _tmpMemoryEnabled = _tmpMemoryEnabled2;
                        }
                        if (_cursorIndexOfPinnedAt == -1 || _cursor.isNull(_cursorIndexOfPinnedAt)) {
                            _tmpPinnedAt = null;
                        } else {
                            _tmpPinnedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfPinnedAt));
                        }
                        if (_cursorIndexOfEditCount == -1) {
                            _tmpEditCount = 0;
                        } else {
                            int _tmpEditCount2 = _cursor.getInt(_cursorIndexOfEditCount);
                            _tmpEditCount = _tmpEditCount2;
                        }
                        int _cursorIndexOfId2 = _cursorIndexOfId;
                        int _cursorIndexOfId3 = _cursorIndexOfThinkingOverride2;
                        if (_cursorIndexOfId3 == -1 || _cursor.isNull(_cursorIndexOfId3)) {
                            _tmpThinkingOverride = null;
                        } else {
                            _tmpThinkingOverride = _cursor.getString(_cursorIndexOfId3);
                        }
                        int _cursorIndexOfThinkingOverride4 = _cursorIndexOfFolderId2;
                        if (_cursorIndexOfThinkingOverride4 == -1 || _cursor.isNull(_cursorIndexOfThinkingOverride4)) {
                            _tmpFolderId = null;
                        } else {
                            _tmpFolderId = _cursor.getString(_cursorIndexOfThinkingOverride4);
                        }
                        int _cursorIndexOfFolderId3 = _cursorIndexOfParentSessionId2;
                        if (_cursorIndexOfFolderId3 == -1 || _cursor.isNull(_cursorIndexOfFolderId3)) {
                            _tmpParentSessionId = null;
                        } else {
                            _tmpParentSessionId = _cursor.getString(_cursorIndexOfFolderId3);
                        }
                        int _cursorIndexOfParentSessionId3 = _cursorIndexOfParentToolUseId2;
                        if (_cursorIndexOfParentSessionId3 == -1 || _cursor.isNull(_cursorIndexOfParentSessionId3)) {
                            _tmpParentToolUseId = null;
                        } else {
                            _tmpParentToolUseId = _cursor.getString(_cursorIndexOfParentSessionId3);
                        }
                        ChatSessionEntity _tmpSession = new ChatSessionEntity(_tmpId, _tmpTitle, _tmpModelId, _tmpCreatedAt, _tmpUpdatedAt, _tmpCategory, _tmpLastMessage, _tmpModelBinding, _tmpSource, _tmpMemoryEnabled, _tmpPinnedAt, _tmpEditCount, _tmpThinkingOverride, _tmpFolderId, _tmpParentSessionId, _tmpParentToolUseId);
                        _cursorIndexOfParentToolUseId2 = _cursorIndexOfParentSessionId3;
                        int _cursorIndexOfTitle2 = _cursorIndexOfTitle;
                        SessionSearchRow _item = new SessionSearchRow(_tmpSession, _tmpHitPartsJson);
                        _result.add(_item);
                        _cursorIndexOfHitPartsJson = _cursorIndexOfHitPartsJson;
                        _cursorIndexOfTitle = _cursorIndexOfTitle2;
                        _cursorIndexOfId = _cursorIndexOfId2;
                        _cursorIndexOfThinkingOverride2 = _cursorIndexOfId3;
                        _cursorIndexOfFolderId2 = _cursorIndexOfThinkingOverride4;
                        _cursorIndexOfParentSessionId2 = _cursorIndexOfFolderId3;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object runPartsJsonQuery(final SupportSQLiteQuery query, final Continuation<? super List<PartsJsonRow>> $completion) {
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<PartsJsonRow>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.100
            @Override // java.util.concurrent.Callable
            public List<PartsJsonRow> call() throws Exception {
                String _tmpPartsJson;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, query, false, null);
                try {
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndex(_cursor, "parts_json");
                    List<PartsJsonRow> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        if (_cursorIndexOfPartsJson == -1) {
                            _tmpPartsJson = null;
                        } else {
                            _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                        }
                        PartsJsonRow _item = new PartsJsonRow(_tmpPartsJson);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object runSessionsMetaQuery(final SupportSQLiteQuery query, final Continuation<? super List<SessionMetaRow>> $completion) {
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<SessionMetaRow>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.101
            @Override // java.util.concurrent.Callable
            public List<SessionMetaRow> call() throws Exception {
                String _tmpId;
                String _tmpTitle;
                String _tmpFirstUserMsg;
                String _tmpSource;
                long _tmpCreatedAt;
                long _tmpUpdatedAt;
                int _tmpMsgCount;
                String _tmpFolderId;
                String _tmpCategory;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, query, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndex(_cursor, "id");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndex(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfFirstUserMsg = CursorUtil.getColumnIndex(_cursor, "first_user_msg");
                    int _cursorIndexOfSource = CursorUtil.getColumnIndex(_cursor, "source");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndex(_cursor, "created_at");
                    int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndex(_cursor, "updated_at");
                    int _cursorIndexOfMsgCount = CursorUtil.getColumnIndex(_cursor, "msg_count");
                    int _cursorIndexOfFolderId = CursorUtil.getColumnIndex(_cursor, "folder_id");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndex(_cursor, "category");
                    List<SessionMetaRow> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        if (_cursorIndexOfId == -1) {
                            _tmpId = null;
                        } else {
                            _tmpId = _cursor.getString(_cursorIndexOfId);
                        }
                        if (_cursorIndexOfTitle == -1 || _cursor.isNull(_cursorIndexOfTitle)) {
                            _tmpTitle = null;
                        } else {
                            String _tmpTitle2 = _cursor.getString(_cursorIndexOfTitle);
                            _tmpTitle = _tmpTitle2;
                        }
                        if (_cursorIndexOfFirstUserMsg == -1 || _cursor.isNull(_cursorIndexOfFirstUserMsg)) {
                            _tmpFirstUserMsg = null;
                        } else {
                            String _tmpFirstUserMsg2 = _cursor.getString(_cursorIndexOfFirstUserMsg);
                            _tmpFirstUserMsg = _tmpFirstUserMsg2;
                        }
                        if (_cursorIndexOfSource == -1 || _cursor.isNull(_cursorIndexOfSource)) {
                            _tmpSource = null;
                        } else {
                            String _tmpSource2 = _cursor.getString(_cursorIndexOfSource);
                            _tmpSource = _tmpSource2;
                        }
                        if (_cursorIndexOfCreatedAt == -1) {
                            _tmpCreatedAt = 0;
                        } else {
                            long _tmpCreatedAt2 = _cursor.getLong(_cursorIndexOfCreatedAt);
                            _tmpCreatedAt = _tmpCreatedAt2;
                        }
                        if (_cursorIndexOfUpdatedAt == -1) {
                            _tmpUpdatedAt = 0;
                        } else {
                            long _tmpUpdatedAt2 = _cursor.getLong(_cursorIndexOfUpdatedAt);
                            _tmpUpdatedAt = _tmpUpdatedAt2;
                        }
                        if (_cursorIndexOfMsgCount == -1) {
                            _tmpMsgCount = 0;
                        } else {
                            int _tmpMsgCount2 = _cursor.getInt(_cursorIndexOfMsgCount);
                            _tmpMsgCount = _tmpMsgCount2;
                        }
                        if (_cursorIndexOfFolderId == -1 || _cursor.isNull(_cursorIndexOfFolderId)) {
                            _tmpFolderId = null;
                        } else {
                            String _tmpFolderId2 = _cursor.getString(_cursorIndexOfFolderId);
                            _tmpFolderId = _tmpFolderId2;
                        }
                        if (_cursorIndexOfCategory == -1) {
                            _tmpCategory = null;
                        } else if (_cursor.isNull(_cursorIndexOfCategory)) {
                            _tmpCategory = null;
                        } else {
                            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
                        }
                        SessionMetaRow _item = new SessionMetaRow(_tmpId, _tmpTitle, _tmpFirstUserMsg, _tmpSource, _tmpCreatedAt, _tmpUpdatedAt, _tmpMsgCount, _tmpFolderId, _tmpCategory);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.ChatDao
    public Object runMessageSearchQuery(final SupportSQLiteQuery query, final Continuation<? super List<MessageSearchRow>> $completion) {
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageSearchRow>>() { // from class: com.openminis.app.data.db.ChatDao_Impl.102
            @Override // java.util.concurrent.Callable
            public List<MessageSearchRow> call() throws Exception {
                String _tmpSessionId;
                String _tmpId;
                String _tmpRole;
                long _tmpCreatedAt;
                String _tmpPartsJson;
                Cursor _cursor = DBUtil.query(ChatDao_Impl.this.__db, query, false, null);
                try {
                    int _cursorIndexOfSessionId = CursorUtil.getColumnIndex(_cursor, "session_id");
                    int _cursorIndexOfId = CursorUtil.getColumnIndex(_cursor, "id");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndex(_cursor, InterfacesKt.DESCRIBED_ROLE);
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndex(_cursor, "created_at");
                    int _cursorIndexOfPartsJson = CursorUtil.getColumnIndex(_cursor, "parts_json");
                    List<MessageSearchRow> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        if (_cursorIndexOfSessionId == -1) {
                            _tmpSessionId = null;
                        } else {
                            _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
                        }
                        if (_cursorIndexOfId == -1) {
                            _tmpId = null;
                        } else {
                            String _tmpId2 = _cursor.getString(_cursorIndexOfId);
                            _tmpId = _tmpId2;
                        }
                        if (_cursorIndexOfRole == -1) {
                            _tmpRole = null;
                        } else {
                            String _tmpRole2 = _cursor.getString(_cursorIndexOfRole);
                            _tmpRole = _tmpRole2;
                        }
                        if (_cursorIndexOfCreatedAt == -1) {
                            _tmpCreatedAt = 0;
                        } else {
                            long _tmpCreatedAt2 = _cursor.getLong(_cursorIndexOfCreatedAt);
                            _tmpCreatedAt = _tmpCreatedAt2;
                        }
                        if (_cursorIndexOfPartsJson == -1) {
                            _tmpPartsJson = null;
                        } else {
                            _tmpPartsJson = _cursor.getString(_cursorIndexOfPartsJson);
                        }
                        MessageSearchRow _item = new MessageSearchRow(_tmpSessionId, _tmpId, _tmpRole, _tmpCreatedAt, _tmpPartsJson);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
