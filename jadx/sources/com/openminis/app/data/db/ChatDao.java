package com.openminis.app.data.db;

import androidx.autofill.HintConstants;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00032\u0006\u0010\u000f\u001a\u00020\nH'J&\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ0\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001eJ(\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ\u001e\u0010 \u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010!J(\u0010\"\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ(\u0010$\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ0\u0010&\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010)\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001e\u0010*\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH§@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010.\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u000e\u0010/\u001a\u00020\fH§@¢\u0006\u0002\u0010\u0007J\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u00101\u001a\u00020\u001aH§@¢\u0006\u0002\u00102J\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00042\u0006\u00105\u001a\u000206H§@¢\u0006\u0002\u00107J\u001c\u00108\u001a\b\u0012\u0004\u0012\u0002090\u00042\u0006\u00105\u001a\u000206H§@¢\u0006\u0002\u00107J\u0014\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u00040\u0003H'J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0004H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010=\u001a\u0004\u0018\u00010;2\u0006\u0010\u000f\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0016\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020;H§@¢\u0006\u0002\u0010@J0\u0010A\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001eJ(\u0010D\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010I\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u0004H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010L\u001a\u00020\f2\u0006\u0010I\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J \u0010M\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0002\u0010+J\u001e\u0010O\u001a\u00020\f2\u0006\u0010N\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH§@¢\u0006\u0002\u0010+J\u0016\u0010P\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u00042\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001c\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00040\u00032\u0006\u0010N\u001a\u00020\nH'J\u001e\u0010T\u001a\u0004\u0018\u00010\u001a2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H§@¢\u0006\u0002\u0010VJ\u0016\u0010W\u001a\u00020\u00122\u0006\u0010X\u001a\u00020RH§@¢\u0006\u0002\u0010YJ$\u0010Z\u001a\b\u0012\u0004\u0012\u00020R0\u00042\u0006\u0010[\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\\J\u0016\u0010]\u001a\u00020\f2\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0016\u0010^\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001e\u0010_\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\n2\u0006\u0010`\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u000e\u0010a\u001a\u00020\fH§@¢\u0006\u0002\u0010\u0007J\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u0004H§@¢\u0006\u0002\u0010\u0007J\u001c\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\u00042\u0006\u0010g\u001a\u00020\u001aH§@¢\u0006\u0002\u00102J\u0018\u0010h\u001a\u0004\u0018\u00010\n2\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0014\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\u0004H§@¢\u0006\u0002\u0010\u0007J(\u0010k\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010l\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010mJ*\u0010n\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\u0010o\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ*\u0010p\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010FJ \u0010q\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\u0010r\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0002\u0010+J \u0010s\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010!J(\u0010t\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010u\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ \u0010v\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\n2\b\u0010x\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0002\u0010+J \u0010y\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\n2\b\u0010x\u001a\u0004\u0018\u00010\nH§@¢\u0006\u0002\u0010+J \u0010z\u001a\u0004\u0018\u00010{2\u0006\u0010N\u001a\u00020\n2\u0006\u0010|\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u0014\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0018\u0010~\u001a\u00020\u00122\u0007\u0010\u007f\u001a\u00030\u0080\u0001H§@¢\u0006\u0003\u0010\u0081\u0001J\u0019\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u007f\u001a\u00030\u0080\u0001H§@¢\u0006\u0003\u0010\u0081\u0001J\u001a\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00012\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00042\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0085\u0001\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0086\u0001\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u00042\u0006\u00105\u001a\u000206H§@¢\u0006\u0002\u00107J\u001e\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u00042\u0006\u00105\u001a\u000206H§@¢\u0006\u0002\u00107J.\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020R0\u00042\u0006\u0010N\u001a\u00020\n2\u0006\u0010|\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0003\u0010\u008c\u0001JD\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020R0\u00042\u0006\u0010N\u001a\u00020\n2\u0006\u0010|\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001a2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001aH§@¢\u0006\u0003\u0010\u0090\u0001J\u0017\u0010\u0091\u0001\u001a\u00020\f2\u0006\u0010N\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0010J.\u0010\u0092\u0001\u001a\u00020\f2\u0006\u0010N\u001a\u00020\n2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001a2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001aH§@¢\u0006\u0003\u0010\u0093\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/openminis/app/data/db/ChatDao;", "", "observeSessions", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "listSessions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listRecentMovableSessions", "excludeId", "", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSession", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertSession", "", "session", "(Lcom/openminis/app/data/db/ChatSessionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeSessionTitle", "Lcom/openminis/app/data/db/SessionTitleRow;", "updateSessionTitle", ChatSearchUnits.TITLE, "updatedAt", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionTitleAndCategory", "category", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionCategory", "touchSession", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateLastMessage", "preview", "updateSessionModel", "modelId", "updateSessionBinding", "binding", "sessionsWithBindingLike", "needle", "updateSessionBindingOnly", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSession", "childSessionIds", "parentId", "childSessionCount", "orphanChildSessionIds", "olderThanMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runSessionSearchQuery", "Lcom/openminis/app/data/db/SessionSearchRow;", SearchIntents.EXTRA_QUERY, "Landroidx/sqlite/db/SupportSQLiteQuery;", "(Landroidx/sqlite/db/SupportSQLiteQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runPartsJsonQuery", "Lcom/openminis/app/data/db/PartsJsonRow;", "observeFolders", "Lcom/openminis/app/data/db/FolderEntity;", "listFolders", "getFolder", "insertFolder", "folder", "(Lcom/openminis/app/data/db/FolderEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renameFolder", HintConstants.AUTOFILL_HINT_NAME, "description", "setFolderPinned", "pinnedAt", "(Ljava/lang/String;Ljava/lang/Long;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFolder", "sessionIdsInFolder", "folderId", "titledFolderMembers", "Lcom/openminis/app/data/db/FolderMemberTitle;", "sessionCountInFolder", "setSessionFolder", "sessionId", "setSessionFolderIfUnfiled", "clearFolderForSessions", "loadMessages", "Lcom/openminis/app/data/db/MessageEntity;", "observeMessages", "earliestCreatedAt", "ids", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMessage", "message", "(Lcom/openminis/app/data/db/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUserMessagesSince", "since", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextSortOrder", "deleteMessages", "deleteMessagesAfter", "keepCount", "totalMessageCount", "tokenUsages", "allUsageRecords", "Lcom/openminis/app/data/db/UsageRecord;", "usageRowsSince", "Lcom/openminis/app/data/db/UsageRowRecord;", "sinceMs", "lastMessageParts", "lastMessageTailPerSession", "Lcom/openminis/app/data/db/SessionTailRow;", "updateMemoryEnabled", "enabled", "(Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateThinkingOverride", "value", "updatePinnedAt", "updateSource", "source", "incrementStreamInterruptCount", "updateMessageParts", "partsJson", "updateMessageErrorInfo", "messageId", "errorInfo", "updateLastAssistantError", "messageHeadNewestFirst", "Lcom/openminis/app/data/db/MessageHeadRow;", "offset", "observeSessionsSorted", "insertCompactMarker", "marker", "Lcom/openminis/app/data/db/CompactMarkerEntity;", "(Lcom/openminis/app/data/db/CompactMarkerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCompactMarker", "latestCompactMarker", "listCompactMarkers", "deleteCompactMarkers", "deleteCompactMarker", "runSessionsMetaQuery", "Lcom/openminis/app/data/db/SessionMetaRow;", "runMessageSearchQuery", "Lcom/openminis/app/data/db/MessageSearchRow;", "loadMessagesPage", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMessagesPageInRange", "startMs", "endMs", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "messageCountForSession", "messageCountForSessionInRange", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChatDao {
    Object allUsageRecords(Continuation<? super List<UsageRecord>> continuation);

    Object childSessionCount(Continuation<? super Integer> continuation);

    Object childSessionIds(String str, Continuation<? super List<String>> continuation);

    Object clearFolderForSessions(String str, Continuation<? super Unit> continuation);

    Object deleteCompactMarker(String str, Continuation<? super Integer> continuation);

    Object deleteCompactMarkers(String str, Continuation<? super Unit> continuation);

    Object deleteFolder(String str, Continuation<? super Unit> continuation);

    Object deleteMessages(String str, Continuation<? super Unit> continuation);

    Object deleteMessagesAfter(String str, int i, Continuation<? super Unit> continuation);

    Object deleteSession(String str, Continuation<? super Unit> continuation);

    Object earliestCreatedAt(List<String> list, Continuation<? super Long> continuation);

    Object getFolder(String str, Continuation<? super FolderEntity> continuation);

    Object getSession(String str, Continuation<? super ChatSessionEntity> continuation);

    Object incrementStreamInterruptCount(String str, long j, Continuation<? super Unit> continuation);

    Object insertCompactMarker(CompactMarkerEntity compactMarkerEntity, Continuation<? super Unit> continuation);

    Object insertFolder(FolderEntity folderEntity, Continuation<? super Unit> continuation);

    Object insertMessage(MessageEntity messageEntity, Continuation<? super Unit> continuation);

    Object insertSession(ChatSessionEntity chatSessionEntity, Continuation<? super Unit> continuation);

    Object lastMessageParts(String str, Continuation<? super String> continuation);

    Object lastMessageTailPerSession(Continuation<? super List<SessionTailRow>> continuation);

    Object latestCompactMarker(String str, Continuation<? super CompactMarkerEntity> continuation);

    Object listCompactMarkers(String str, Continuation<? super List<CompactMarkerEntity>> continuation);

    Object listFolders(Continuation<? super List<FolderEntity>> continuation);

    Object listRecentMovableSessions(String str, int i, Continuation<? super List<ChatSessionEntity>> continuation);

    Object listSessions(Continuation<? super List<ChatSessionEntity>> continuation);

    Object loadMessages(String str, Continuation<? super List<MessageEntity>> continuation);

    Object loadMessagesPage(String str, int i, int i2, Continuation<? super List<MessageEntity>> continuation);

    Object loadMessagesPageInRange(String str, int i, int i2, Long l, Long l2, Continuation<? super List<MessageEntity>> continuation);

    Object loadUserMessagesSince(long j, int i, Continuation<? super List<MessageEntity>> continuation);

    Object messageCountForSession(String str, Continuation<? super Integer> continuation);

    Object messageCountForSessionInRange(String str, Long l, Long l2, Continuation<? super Integer> continuation);

    Object messageHeadNewestFirst(String str, int i, Continuation<? super MessageHeadRow> continuation);

    Object nextSortOrder(String str, Continuation<? super Integer> continuation);

    Flow<List<FolderEntity>> observeFolders();

    Flow<List<MessageEntity>> observeMessages(String sessionId);

    Flow<SessionTitleRow> observeSessionTitle(String id);

    Flow<List<ChatSessionEntity>> observeSessions();

    Flow<List<ChatSessionEntity>> observeSessionsSorted();

    Object orphanChildSessionIds(long j, Continuation<? super List<String>> continuation);

    Object renameFolder(String str, String str2, String str3, long j, Continuation<? super Unit> continuation);

    Object runMessageSearchQuery(SupportSQLiteQuery supportSQLiteQuery, Continuation<? super List<MessageSearchRow>> continuation);

    Object runPartsJsonQuery(SupportSQLiteQuery supportSQLiteQuery, Continuation<? super List<PartsJsonRow>> continuation);

    Object runSessionSearchQuery(SupportSQLiteQuery supportSQLiteQuery, Continuation<? super List<SessionSearchRow>> continuation);

    Object runSessionsMetaQuery(SupportSQLiteQuery supportSQLiteQuery, Continuation<? super List<SessionMetaRow>> continuation);

    Object sessionCountInFolder(String str, Continuation<? super Integer> continuation);

    Object sessionIdsInFolder(String str, Continuation<? super List<String>> continuation);

    Object sessionsWithBindingLike(String str, Continuation<? super List<ChatSessionEntity>> continuation);

    Object setFolderPinned(String str, Long l, long j, Continuation<? super Unit> continuation);

    Object setSessionFolder(String str, String str2, Continuation<? super Unit> continuation);

    Object setSessionFolderIfUnfiled(String str, String str2, Continuation<? super Integer> continuation);

    Object titledFolderMembers(Continuation<? super List<FolderMemberTitle>> continuation);

    Object tokenUsages(String str, Continuation<? super List<String>> continuation);

    Object totalMessageCount(Continuation<? super Integer> continuation);

    Object touchSession(String str, long j, Continuation<? super Unit> continuation);

    Object updateCompactMarker(CompactMarkerEntity compactMarkerEntity, Continuation<? super Unit> continuation);

    Object updateLastAssistantError(String str, String str2, Continuation<? super Unit> continuation);

    Object updateLastMessage(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updateMemoryEnabled(String str, int i, long j, Continuation<? super Unit> continuation);

    Object updateMessageErrorInfo(String str, String str2, Continuation<? super Unit> continuation);

    Object updateMessageParts(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updatePinnedAt(String str, Long l, long j, Continuation<? super Unit> continuation);

    Object updateSessionBinding(String str, String str2, String str3, long j, Continuation<? super Unit> continuation);

    Object updateSessionBindingOnly(String str, String str2, Continuation<? super Unit> continuation);

    Object updateSessionCategory(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updateSessionModel(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updateSessionTitle(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updateSessionTitleAndCategory(String str, String str2, String str3, long j, Continuation<? super Unit> continuation);

    Object updateSource(String str, String str2, Continuation<? super Unit> continuation);

    Object updateThinkingOverride(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object usageRowsSince(long j, Continuation<? super List<UsageRowRecord>> continuation);

    /* JADX INFO: compiled from: ChatDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object listRecentMovableSessions$default(ChatDao chatDao, String str, int i, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecentMovableSessions");
            }
            if ((i2 & 2) != 0) {
                i = 50;
            }
            return chatDao.listRecentMovableSessions(str, i, continuation);
        }

        public static /* synthetic */ Object updateSessionModel$default(ChatDao chatDao, String str, String str2, long j, Continuation continuation, int i, Object obj) {
            long jCurrentTimeMillis;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSessionModel");
            }
            if ((i & 4) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return chatDao.updateSessionModel(str, str2, jCurrentTimeMillis, continuation);
        }

        public static /* synthetic */ Object updateSessionBinding$default(ChatDao chatDao, String str, String str2, String str3, long j, Continuation continuation, int i, Object obj) {
            long jCurrentTimeMillis;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSessionBinding");
            }
            if ((i & 8) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return chatDao.updateSessionBinding(str, str2, str3, jCurrentTimeMillis, continuation);
        }

        public static /* synthetic */ Object updateMemoryEnabled$default(ChatDao chatDao, String str, int i, long j, Continuation continuation, int i2, Object obj) {
            long jCurrentTimeMillis;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMemoryEnabled");
            }
            if ((i2 & 4) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return chatDao.updateMemoryEnabled(str, i, jCurrentTimeMillis, continuation);
        }

        public static /* synthetic */ Object updateThinkingOverride$default(ChatDao chatDao, String str, String str2, long j, Continuation continuation, int i, Object obj) {
            long jCurrentTimeMillis;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateThinkingOverride");
            }
            if ((i & 4) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return chatDao.updateThinkingOverride(str, str2, jCurrentTimeMillis, continuation);
        }

        public static /* synthetic */ Object updatePinnedAt$default(ChatDao chatDao, String str, Long l, long j, Continuation continuation, int i, Object obj) {
            long jCurrentTimeMillis;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePinnedAt");
            }
            if ((i & 4) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return chatDao.updatePinnedAt(str, l, jCurrentTimeMillis, continuation);
        }

        public static /* synthetic */ Object incrementStreamInterruptCount$default(ChatDao chatDao, String str, long j, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementStreamInterruptCount");
            }
            if ((i & 2) != 0) {
                j = System.currentTimeMillis();
            }
            return chatDao.incrementStreamInterruptCount(str, j, continuation);
        }

        public static /* synthetic */ Object updateMessageParts$default(ChatDao chatDao, String str, String str2, long j, Continuation continuation, int i, Object obj) {
            long jCurrentTimeMillis;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMessageParts");
            }
            if ((i & 4) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return chatDao.updateMessageParts(str, str2, jCurrentTimeMillis, continuation);
        }
    }
}
