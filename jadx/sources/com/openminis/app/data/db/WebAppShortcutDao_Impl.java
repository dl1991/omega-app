package com.openminis.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes31.dex */
public final class WebAppShortcutDao_Impl implements WebAppShortcutDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<WebAppShortcutEntity> __deletionAdapterOfWebAppShortcutEntity;
    private final EntityInsertionAdapter<WebAppShortcutEntity> __insertionAdapterOfWebAppShortcutEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final EntityDeletionOrUpdateAdapter<WebAppShortcutEntity> __updateAdapterOfWebAppShortcutEntity;

    public WebAppShortcutDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfWebAppShortcutEntity = new EntityInsertionAdapter<WebAppShortcutEntity>(__db) { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `webapp_shortcuts` (`id`,`html_path`,`path_scope`,`scope_context`,`title`,`icon_ref`,`icon_cache_path`,`created_at`,`source_session_id`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final WebAppShortcutEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getHtmlPath());
                statement.bindString(3, entity.getPathScope());
                if (entity.getScopeContext() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getScopeContext());
                }
                statement.bindString(5, entity.getTitle());
                statement.bindString(6, entity.getIconRef());
                if (entity.getIconCachePath() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindString(7, entity.getIconCachePath());
                }
                statement.bindLong(8, entity.getCreatedAt());
                if (entity.getSourceSessionId() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, entity.getSourceSessionId());
                }
            }
        };
        this.__deletionAdapterOfWebAppShortcutEntity = new EntityDeletionOrUpdateAdapter<WebAppShortcutEntity>(__db) { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `webapp_shortcuts` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final WebAppShortcutEntity entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfWebAppShortcutEntity = new EntityDeletionOrUpdateAdapter<WebAppShortcutEntity>(__db) { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `webapp_shortcuts` SET `id` = ?,`html_path` = ?,`path_scope` = ?,`scope_context` = ?,`title` = ?,`icon_ref` = ?,`icon_cache_path` = ?,`created_at` = ?,`source_session_id` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final WebAppShortcutEntity entity) {
                statement.bindString(1, entity.getId());
                statement.bindString(2, entity.getHtmlPath());
                statement.bindString(3, entity.getPathScope());
                if (entity.getScopeContext() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getScopeContext());
                }
                statement.bindString(5, entity.getTitle());
                statement.bindString(6, entity.getIconRef());
                if (entity.getIconCachePath() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindString(7, entity.getIconCachePath());
                }
                statement.bindLong(8, entity.getCreatedAt());
                if (entity.getSourceSessionId() == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, entity.getSourceSessionId());
                }
                statement.bindString(10, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM webapp_shortcuts WHERE id = ?";
            }
        };
    }

    @Override // com.openminis.app.data.db.WebAppShortcutDao
    public Object insert(final WebAppShortcutEntity entity, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WebAppShortcutDao_Impl.this.__db.beginTransaction();
                try {
                    WebAppShortcutDao_Impl.this.__insertionAdapterOfWebAppShortcutEntity.insert(entity);
                    WebAppShortcutDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    WebAppShortcutDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.WebAppShortcutDao
    public Object delete(final WebAppShortcutEntity entity, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WebAppShortcutDao_Impl.this.__db.beginTransaction();
                try {
                    WebAppShortcutDao_Impl.this.__deletionAdapterOfWebAppShortcutEntity.handle(entity);
                    WebAppShortcutDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    WebAppShortcutDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.WebAppShortcutDao
    public Object update(final WebAppShortcutEntity entity, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.7
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WebAppShortcutDao_Impl.this.__db.beginTransaction();
                try {
                    WebAppShortcutDao_Impl.this.__updateAdapterOfWebAppShortcutEntity.handle(entity);
                    WebAppShortcutDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    WebAppShortcutDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.WebAppShortcutDao
    public Object deleteById(final String id, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.8
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = WebAppShortcutDao_Impl.this.__preparedStmtOfDeleteById.acquire();
                _stmt.bindString(1, id);
                try {
                    WebAppShortcutDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        WebAppShortcutDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        WebAppShortcutDao_Impl.this.__db.endTransaction();
                        WebAppShortcutDao_Impl.this.__preparedStmtOfDeleteById.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        WebAppShortcutDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    WebAppShortcutDao_Impl.this.__preparedStmtOfDeleteById.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.openminis.app.data.db.WebAppShortcutDao
    public Object getById(final String id, final Continuation<? super WebAppShortcutEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM webapp_shortcuts WHERE id = ? LIMIT 1", 1);
        _statement.bindString(1, id);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<WebAppShortcutEntity>() { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public WebAppShortcutEntity call() throws Exception {
                WebAppShortcutEntity _result;
                String _tmpScopeContext;
                String _tmpIconCachePath;
                String _tmpSourceSessionId;
                Cursor _cursor = DBUtil.query(WebAppShortcutDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfHtmlPath = CursorUtil.getColumnIndexOrThrow(_cursor, "html_path");
                    int _cursorIndexOfPathScope = CursorUtil.getColumnIndexOrThrow(_cursor, "path_scope");
                    int _cursorIndexOfScopeContext = CursorUtil.getColumnIndexOrThrow(_cursor, "scope_context");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfIconRef = CursorUtil.getColumnIndexOrThrow(_cursor, "icon_ref");
                    int _cursorIndexOfIconCachePath = CursorUtil.getColumnIndexOrThrow(_cursor, "icon_cache_path");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfSourceSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "source_session_id");
                    if (_cursor.moveToFirst()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpHtmlPath = _cursor.getString(_cursorIndexOfHtmlPath);
                        String _tmpPathScope = _cursor.getString(_cursorIndexOfPathScope);
                        if (_cursor.isNull(_cursorIndexOfScopeContext)) {
                            _tmpScopeContext = null;
                        } else {
                            _tmpScopeContext = _cursor.getString(_cursorIndexOfScopeContext);
                        }
                        String _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                        String _tmpIconRef = _cursor.getString(_cursorIndexOfIconRef);
                        if (_cursor.isNull(_cursorIndexOfIconCachePath)) {
                            _tmpIconCachePath = null;
                        } else {
                            String _tmpIconCachePath2 = _cursor.getString(_cursorIndexOfIconCachePath);
                            _tmpIconCachePath = _tmpIconCachePath2;
                        }
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        if (_cursor.isNull(_cursorIndexOfSourceSessionId)) {
                            _tmpSourceSessionId = null;
                        } else {
                            String _tmpSourceSessionId2 = _cursor.getString(_cursorIndexOfSourceSessionId);
                            _tmpSourceSessionId = _tmpSourceSessionId2;
                        }
                        _result = new WebAppShortcutEntity(_tmpId, _tmpHtmlPath, _tmpPathScope, _tmpScopeContext, _tmpTitle, _tmpIconRef, _tmpIconCachePath, _tmpCreatedAt, _tmpSourceSessionId);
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

    @Override // com.openminis.app.data.db.WebAppShortcutDao
    public Object getAll(final Continuation<? super List<WebAppShortcutEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM webapp_shortcuts ORDER BY created_at DESC", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<WebAppShortcutEntity>>() { // from class: com.openminis.app.data.db.WebAppShortcutDao_Impl.10
            @Override // java.util.concurrent.Callable
            public List<WebAppShortcutEntity> call() throws Exception {
                String _tmpScopeContext;
                String _tmpIconCachePath;
                String _tmpSourceSessionId;
                Cursor _cursor = DBUtil.query(WebAppShortcutDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfHtmlPath = CursorUtil.getColumnIndexOrThrow(_cursor, "html_path");
                    int _cursorIndexOfPathScope = CursorUtil.getColumnIndexOrThrow(_cursor, "path_scope");
                    int _cursorIndexOfScopeContext = CursorUtil.getColumnIndexOrThrow(_cursor, "scope_context");
                    int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, ChatSearchUnits.TITLE);
                    int _cursorIndexOfIconRef = CursorUtil.getColumnIndexOrThrow(_cursor, "icon_ref");
                    int _cursorIndexOfIconCachePath = CursorUtil.getColumnIndexOrThrow(_cursor, "icon_cache_path");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
                    int _cursorIndexOfSourceSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "source_session_id");
                    List<WebAppShortcutEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpHtmlPath = _cursor.getString(_cursorIndexOfHtmlPath);
                        String _tmpPathScope = _cursor.getString(_cursorIndexOfPathScope);
                        if (_cursor.isNull(_cursorIndexOfScopeContext)) {
                            _tmpScopeContext = null;
                        } else {
                            _tmpScopeContext = _cursor.getString(_cursorIndexOfScopeContext);
                        }
                        String _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
                        String _tmpIconRef = _cursor.getString(_cursorIndexOfIconRef);
                        if (_cursor.isNull(_cursorIndexOfIconCachePath)) {
                            _tmpIconCachePath = null;
                        } else {
                            String _tmpIconCachePath2 = _cursor.getString(_cursorIndexOfIconCachePath);
                            _tmpIconCachePath = _tmpIconCachePath2;
                        }
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        if (_cursor.isNull(_cursorIndexOfSourceSessionId)) {
                            _tmpSourceSessionId = null;
                        } else {
                            String _tmpSourceSessionId2 = _cursor.getString(_cursorIndexOfSourceSessionId);
                            _tmpSourceSessionId = _tmpSourceSessionId2;
                        }
                        WebAppShortcutEntity _item = new WebAppShortcutEntity(_tmpId, _tmpHtmlPath, _tmpPathScope, _tmpScopeContext, _tmpTitle, _tmpIconRef, _tmpIconCachePath, _tmpCreatedAt, _tmpSourceSessionId);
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
