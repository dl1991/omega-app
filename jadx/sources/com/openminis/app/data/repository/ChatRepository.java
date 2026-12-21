package com.openminis.app.data.repository;

import android.database.sqlite.SQLiteException;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.autofill.HintConstants;
import androidx.core.view.MotionEventCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.agent.InterruptedTailDetector;
import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.agent.jobs.AgentCallbackLabels;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.db.MessageHeadRow;
import com.openminis.app.data.db.MessageSearchRow;
import com.openminis.app.data.db.PartsJsonRow;
import com.openminis.app.data.db.SessionMetaRow;
import com.openminis.app.data.db.SessionTailRow;
import com.openminis.app.data.db.SessionTitleRow;
import com.openminis.app.data.model.ModelAttributionSnapshot;
import com.openminis.app.data.session.SessionTree;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.tools.FileEditTool;
import com.openminis.app.tools.FileReadTool;
import com.openminis.app.tools.FileWriteTool;
import com.openminis.app.ui.chat.FolderOfferFormat;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u0084\u00012\u00020\u0001:\u0006\u0082\u0001\u0083\u0001\u0084\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tJD\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u0019\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\t2\u0006\u0010\u0016\u001a\u00020\u000eJ\u001e\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010$J(\u0010%\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010'J \u0010(\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010$J\u001e\u0010)\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010$J&\u0010*\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010'J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010-\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010.\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010/\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\n0\tJ\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002010\nH\u0086@¢\u0006\u0002\u0010\u001cJ\u0018\u00103\u001a\u0004\u0018\u0001012\u0006\u0010\u0016\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J,\u00104\u001a\u0002012\u0006\u00105\u001a\u00020\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u00107\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010'J*\u00108\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010'J\u0016\u00109\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u0016\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010<\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J&\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020?0>2\b\b\u0002\u0010@\u001a\u00020AH\u0080@¢\u0006\u0004\bB\u0010CJ&\u0010D\u001a\u00020#2\b\u0010<\u001a\u0004\u0018\u00010\u000e2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0086@¢\u0006\u0002\u0010FJ\u001e\u0010G\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010$J\u0018\u0010H\u001a\u0004\u0018\u0001012\u0006\u00105\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\n2\u0006\u0010K\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J.\u0010L\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010N\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010OJ\u001a\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\n0\t2\u0006\u0010\u0019\u001a\u00020\u000eJ\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\n2\u0006\u0010\u0019\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J,\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\n2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020A2\u0006\u0010U\u001a\u00020AH\u0082@¢\u0006\u0002\u0010VJ\u001e\u0010W\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020AH\u0086@¢\u0006\u0002\u0010YJ\u001e\u0010Z\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010$J \u0010[\u001a\u00020#2\u0006\u0010\\\u001a\u00020\u000e2\b\u0010]\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010$J \u0010^\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010]\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010$J\u001e\u0010_\u001a\u00020`2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010$J\u001e\u0010a\u001a\u00020`2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010$JJ\u0010b\u001a\u00020Q2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010fH\u0086@¢\u0006\u0002\u0010gJ\u001e\u0010h\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010$Jb\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\n2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\u000e\u0010k\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\u0006\u0010U\u001a\u00020A2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010m2\u0010\b\u0002\u0010o\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010pJN\u0010q\u001a\b\u0012\u0004\u0012\u00020r0\n2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010U\u001a\u00020A2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010mH\u0086@¢\u0006\u0002\u0010sJX\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\n2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010v\u001a\u00020A2\u0006\u0010U\u001a\u00020A2\b\b\u0002\u0010w\u001a\u00020A2\n\b\u0002\u0010l\u001a\u0004\u0018\u00010m2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010m2\b\b\u0002\u0010x\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010yJ\u0016\u0010z\u001a\u00020A2\u0006\u0010\u0019\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0017J*\u0010{\u001a\u00020A2\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010l\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010mH\u0086@¢\u0006\u0002\u0010|J,\u0010}\u001a\b\u0012\u0004\u0012\u00020Q0\n2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010v\u001a\u00020A2\u0006\u0010U\u001a\u00020AH\u0086@¢\u0006\u0002\u0010VJ\u0010\u0010~\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J(\u0010\u007f\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\u000e2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0007\u0010\u0081\u0001\u001a\u00020AH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0085\u0001"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository;", "", "dao", "Lcom/openminis/app/data/db/ChatDao;", "<init>", "(Lcom/openminis/app/data/db/ChatDao;)V", "getDao$app_githubDebug", "()Lcom/openminis/app/data/db/ChatDao;", "observeSessions", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "createSession", "modelId", "", ChatSearchUnits.TITLE, "memoryEnabled", "", "parentSessionId", "parentToolUseId", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSession", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionTokenUsages", "sessionId", "interruptedSessionIds", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isInterruptedTail", InterfacesKt.DESCRIBED_ROLE, "partsJson", "observeSessionTitle", "Lcom/openminis/app/data/db/SessionTitleRow;", "updateSessionTitle", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionTitleAndCategory", "category", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionCategory", "updateSessionModel", "updateSessionBinding", "binding", "sessionSubtreeIds", "rootId", "deleteSession", "deleteSessionOnly", "observeFolders", "Lcom/openminis/app/data/db/FolderEntity;", "listFolders", "getFolder", "createFolder", HintConstants.AUTOFILL_HINT_NAME, "description", HttpHeaders.ReferrerPolicyValues.ORIGIN, "renameFolder", "toggleFolderPin", "dissolveFolder", "sessionIdsInFolder", "folderId", "recentSessionTitlesByFolder", "", "Lcom/openminis/app/ui/chat/FolderOfferFormat$Recent;", "perFolder", "", "recentSessionTitlesByFolder$app_githubDebug", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setFolderForSessions", "sessionIds", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setFolderIfUnfiled", "findFolderByName", "searchSessionsWithHits", "Lcom/openminis/app/data/repository/ChatRepository$SessionSearchResult;", SearchIntents.EXTRA_QUERY, "olderSearchSnippet", "terms", "visibleOnly", "(Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeMessages", "Lcom/openminis/app/data/db/MessageEntity;", "loadMessages", "loadPageRowByRow", "baseOffset", "limit", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMessagesAfter", "keepCount", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMessageParts", "updateMessageErrorInfo", "messageId", "errorInfo", "updateLastAssistantError", "persistTurnError", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite;", "insertErrorCarrier", "appendMessage", "tokenUsage", "reasoningContent", "modelSnapshot", "Lcom/openminis/app/data/model/ModelAttributionSnapshot;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ModelAttributionSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionPreview", "querySessionsMeta", "Lcom/openminis/app/data/repository/SessionMeta;", "keywords", "startMs", "", "endMs", "folderIds", "(Ljava/util/List;Ljava/util/List;ILjava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchMessages", "Lcom/openminis/app/data/repository/MessageSearchMatch;", "(Ljava/util/List;Ljava/util/List;ILjava/lang/Long;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMessagePage", "Lcom/openminis/app/data/repository/MessagePageItem;", "offset", "maxChars", "includeTools", "(Ljava/lang/String;IIILjava/lang/Long;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "messageCount", "messageCountInRange", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMessagePageRaw", "extractTextForOffload", "keywordSnippet", "text", "maxLength", "SessionSearchResult", "TurnErrorWrite", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatRepository {
    public static final String ERROR_CARRIER_PARTS_JSON = "[]";
    private static final int LOAD_PAGE_SIZE = 200;
    public static final int MAX_MESSAGE_PARTS_JSON_LENGTH = 500000;
    private static final int MAX_TURN_ERROR_SCAN = 500;
    public static final int MESSAGE_TEXT_MAX = 600;
    public static final int MESSAGE_TEXT_MAX_FULL = 50000;
    public static final int SNIPPET_MAX = 600;
    private final ChatDao dao;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Companion.ErrorTargetStep.values().length];
            try {
                iArr[Companion.ErrorTargetStep.TARGET.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Companion.ErrorTargetStep.TURN_START.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Companion.ErrorTargetStep.SKIP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$appendMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 3}, l = {572, 599, 614, 616}, m = "appendMessage", n = {"this", "sessionId", InterfacesKt.DESCRIBED_ROLE, "partsJson", "tokenUsage", "reasoningContent", "modelSnapshot", "this", "sessionId", "capped", "message", MainScreenWatch.KEY_NOW, "message", "message"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.appendMessage(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$createFolder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {190}, m = "createFolder", n = {"folder"}, s = {"L$0"})
    static final class C15051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15051(Continuation<? super C15051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.createFolder(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$createSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "createSession", n = {"session"}, s = {"L$0"})
    static final class C15061 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15061(Continuation<? super C15061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.createSession(null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$deleteSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 1}, l = {TarConstants.CHKSUM_OFFSET, 151}, m = "deleteSession", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C15071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15071(Continuation<? super C15071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.deleteSession(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$deleteSessionOnly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0}, l = {157, 158}, m = "deleteSessionOnly", n = {"this", "id"}, s = {"L$0", "L$1"})
    static final class C15081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15081(Continuation<? super C15081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.deleteSessionOnly(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$dissolveFolder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 1, 1, 1, 2}, l = {235, 236, 237}, m = "dissolveFolder", n = {"this", "id", "this", "id", "memberIds", "memberIds"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0"})
    static final class C15091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15091(Continuation<? super C15091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.dissolveFolder(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$findFolderByName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {278}, m = "findFolderByName", n = {"needle"}, s = {"L$0"})
    static final class C15101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15101(Continuation<? super C15101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.findFolderByName(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$insertErrorCarrier$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 1}, l = {543, 548}, m = "insertErrorCarrier", n = {"this", "errorInfo", "carrier"}, s = {"L$0", "L$1", "L$0"})
    static final class C15111 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C15111(Continuation<? super C15111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.insertErrorCarrier(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$interruptedSessionIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {62}, m = "interruptedSessionIds", n = {"this"}, s = {"L$0"})
    static final class C15121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15121(Continuation<? super C15121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.interruptedSessionIds(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$loadMessagePage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 0, 1, 1, 1}, l = {835, 837}, m = "loadMessagePage", n = {"this", "maxChars", "includeTools", "this", "maxChars", "includeTools"}, s = {"L$0", "I$0", "Z$0", "L$0", "I$0", "Z$0"})
    static final class C15131 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C15131(Continuation<? super C15131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.loadMessagePage(null, 0, 0, 0, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$loadMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {402, 409, 413, 419}, m = "loadMessages", n = {"this", "sessionId", "this", "sessionId", "out", "total", "offset", "limit", "this", "sessionId", "out", "total", "offset", "limit", "this", "sessionId", "out", "total", "offset", "limit"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2"})
    static final class C15141 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15141(Continuation<? super C15141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.loadMessages(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$loadPageRowByRow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {439}, m = "loadPageRowByRow", n = {"this", "sessionId", "result", "baseOffset", "limit", "i"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2"})
    static final class C15151 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15151(Continuation<? super C15151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.loadPageRowByRow(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$olderSearchSnippet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {355}, m = "olderSearchSnippet", n = {"terms"}, s = {"L$0"})
    static final class C15161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15161(Continuation<? super C15161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.olderSearchSnippet(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$persistTurnError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 0, 0, 2}, l = {516, 522, 526, 529}, m = "persistTurnError", n = {"this", "sessionId", "errorInfo", "offset", "row"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0"})
    static final class C15171 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15171(Continuation<? super C15171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.persistTurnError(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$querySessionsMeta$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {728}, m = "querySessionsMeta", n = {"this"}, s = {"L$0"})
    static final class C15181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15181(Continuation<? super C15181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.querySessionsMeta(null, null, 0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$searchMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 0}, l = {795}, m = "searchMessages", n = {"this", "keywords", "limit"}, s = {"L$0", "L$1", "I$0"})
    static final class C15191 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15191(Continuation<? super C15191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.searchMessages(null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$searchSessionsWithHits$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {320, 324, 335}, m = "searchSessionsWithHits", n = {"this", "terms", "args", "visibleOnly", "this", "terms", "visibleOnly", "this", "terms", "out", "row", "visibleOnly", "lookbackBudget", "dropped", "titleMatched"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3"})
    static final class C15201 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C15201(Continuation<? super C15201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.searchSessionsWithHits(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$setFolderForSessions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0}, l = {257}, m = "setFolderForSessions", n = {"this", "folderId"}, s = {"L$0", "L$1"})
    static final class C15211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15211(Continuation<? super C15211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.setFolderForSessions(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$setFolderIfUnfiled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {}, l = {268}, m = "setFolderIfUnfiled", n = {}, s = {})
    static final class C15221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15221(Continuation<? super C15221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.setFolderIfUnfiled(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$toggleFolderPin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0, 0, 1}, l = {216, 219}, m = "toggleFolderPin", n = {"this", "id", "nowPinned"}, s = {"L$0", "L$1", "I$0"})
    static final class C15231 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15231(Continuation<? super C15231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatRepository.this.toggleFolderPin(null, this);
        }
    }

    public ChatRepository(ChatDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    /* JADX INFO: renamed from: getDao$app_githubDebug, reason: from getter */
    public final ChatDao getDao() {
        return this.dao;
    }

    public final Flow<List<ChatSessionEntity>> observeSessions() {
        return this.dao.observeSessions();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object createSession(String str, String str2, boolean memoryEnabled, String str3, String str4, Continuation<? super ChatSessionEntity> continuation) {
        C15061 c15061;
        if (continuation instanceof C15061) {
            c15061 = (C15061) continuation;
            if ((c15061.label & Integer.MIN_VALUE) != 0) {
                c15061.label -= Integer.MIN_VALUE;
            } else {
                c15061 = new C15061(continuation);
            }
        } else {
            c15061 = new C15061(continuation);
        }
        Object $result = c15061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15061.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ChatSessionEntity session = new ChatSessionEntity(string, str2, str, jCurrentTimeMillis, jCurrentTimeMillis, null, null, null, null, memoryEnabled ? 1 : 0, null, 0, null, null, str3, str4, 15840, null);
                ChatDao chatDao = this.dao;
                c15061.L$0 = session;
                c15061.label = 1;
                return chatDao.insertSession(session, c15061) == coroutine_suspended ? coroutine_suspended : session;
            case 1:
                ChatSessionEntity session2 = (ChatSessionEntity) c15061.L$0;
                ResultKt.throwOnFailure($result);
                return session2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object getSession(String id, Continuation<? super ChatSessionEntity> continuation) {
        return this.dao.getSession(id, continuation);
    }

    public final Object sessionTokenUsages(String sessionId, Continuation<? super List<String>> continuation) {
        return this.dao.tokenUsages(sessionId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    public final Object interruptedSessionIds(Continuation<? super Set<String>> continuation) {
        C15121 c15121;
        Object objM13175constructorimpl;
        ChatRepository chatRepository;
        Object objLastMessageTailPerSession;
        if (continuation instanceof C15121) {
            c15121 = (C15121) continuation;
            if ((c15121.label & Integer.MIN_VALUE) != 0) {
                c15121.label -= Integer.MIN_VALUE;
            } else {
                c15121 = new C15121(continuation);
            }
        } else {
            c15121 = new C15121(continuation);
        }
        Object obj = c15121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15121.label;
        try {
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ChatRepository chatRepository2 = this;
                    Result.Companion companion = Result.INSTANCE;
                    ChatDao chatDao = chatRepository2.dao;
                    c15121.L$0 = chatRepository2;
                    c15121.label = 1;
                    objLastMessageTailPerSession = chatDao.lastMessageTailPerSession(c15121);
                    if (objLastMessageTailPerSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = chatRepository2;
                    break;
                    break;
                case 1:
                    ChatRepository chatRepository3 = (ChatRepository) c15121.L$0;
                    ResultKt.throwOnFailure(obj);
                    objLastMessageTailPerSession = obj;
                    i = chatRepository3;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM13175constructorimpl = Result.m13175constructorimpl((List) objLastMessageTailPerSession);
            chatRepository = i;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            chatRepository = i;
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = CollectionsKt.emptyList();
        }
        HashSet hashSet = new HashSet();
        for (SessionTailRow sessionTailRow : (List) objM13175constructorimpl) {
            if (chatRepository.isInterruptedTail(sessionTailRow.getRole(), sessionTailRow.getPartsJson())) {
                hashSet.add(sessionTailRow.getSessionId());
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    private final boolean isInterruptedTail(String role, String partsJson) {
        Object objM13175constructorimpl;
        boolean allToolResults;
        boolean isContinueReminder;
        boolean z;
        String strOptString;
        boolean z2;
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatRepository chatRepository = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(partsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONArray arr = (JSONArray) objM13175constructorimpl;
        if (arr == null) {
            return false;
        }
        ArrayList types = new ArrayList(arr.length());
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject it = arr.optJSONObject(i);
            if (it != null) {
                types.add(it.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY));
            }
        }
        String upperCase = role.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!Intrinsics.areEqual(upperCase, "USER")) {
            if (!Intrinsics.areEqual(upperCase, "ASSISTANT")) {
                return false;
            }
            ArrayList $this$any$iv = types;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                if (Intrinsics.areEqual((String) element$iv, "toolUse")) {
                    return true;
                }
            }
            return false;
        }
        if (types.isEmpty()) {
            allToolResults = false;
        } else {
            ArrayList $this$all$iv = types;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it2 = $this$all$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    if (!Intrinsics.areEqual((String) element$iv2, "toolResult")) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
            }
            if (z2) {
                allToolResults = true;
            } else {
                allToolResults = false;
            }
        }
        if (arr.length() != 1) {
            isContinueReminder = false;
        } else {
            JSONObject it3 = arr.optJSONObject(0);
            if (it3 == null) {
                z = false;
            } else {
                if (!Intrinsics.areEqual(it3.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                    it3 = null;
                }
                if (it3 == null || (strOptString = it3.optString("value")) == null || !StringsKt.contains$default((CharSequence) strOptString, (CharSequence) InterruptedTailDetector.CONTINUE_REMINDER_MARKER, false, 2, (Object) null)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                isContinueReminder = true;
            } else {
                isContinueReminder = false;
            }
        }
        return allToolResults || isContinueReminder;
    }

    public final Flow<SessionTitleRow> observeSessionTitle(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return FlowKt.distinctUntilChanged(FlowKt.filterNotNull(this.dao.observeSessionTitle(id)));
    }

    public final Object updateSessionTitle(String id, String title, Continuation<? super Unit> continuation) {
        Object objUpdateSessionTitle = this.dao.updateSessionTitle(id, title, System.currentTimeMillis(), continuation);
        return objUpdateSessionTitle == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSessionTitle : Unit.INSTANCE;
    }

    public final Object updateSessionTitleAndCategory(String id, String title, String category, Continuation<? super Unit> continuation) {
        Object objUpdateSessionTitleAndCategory = this.dao.updateSessionTitleAndCategory(id, title, category, System.currentTimeMillis(), continuation);
        return objUpdateSessionTitleAndCategory == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSessionTitleAndCategory : Unit.INSTANCE;
    }

    public final Object updateSessionCategory(String id, String category, Continuation<? super Unit> continuation) {
        Object objUpdateSessionCategory = this.dao.updateSessionCategory(id, category, System.currentTimeMillis(), continuation);
        return objUpdateSessionCategory == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSessionCategory : Unit.INSTANCE;
    }

    public final Object updateSessionModel(String sessionId, String modelId, Continuation<? super Unit> continuation) {
        Object objUpdateSessionModel$default = ChatDao.DefaultImpls.updateSessionModel$default(this.dao, sessionId, modelId, 0L, continuation, 4, null);
        return objUpdateSessionModel$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSessionModel$default : Unit.INSTANCE;
    }

    public final Object updateSessionBinding(String sessionId, String binding, String modelId, Continuation<? super Unit> continuation) {
        Object objUpdateSessionBinding$default = ChatDao.DefaultImpls.updateSessionBinding$default(this.dao, sessionId, binding, modelId, 0L, continuation, 8, null);
        return objUpdateSessionBinding$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSessionBinding$default : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.ChatRepository$sessionSubtreeIds$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository$sessionSubtreeIds$2", f = "ChatRepository.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<String, Continuation<? super List<? extends String>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ChatRepository.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(String str, Continuation<? super List<? extends String>> continuation) {
            return invoke2(str, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(String str, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String it = (String) this.L$0;
                    this.label = 1;
                    Object objChildSessionIds = ChatRepository.this.getDao().childSessionIds(it, this);
                    return objChildSessionIds == coroutine_suspended ? coroutine_suspended : objChildSessionIds;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object sessionSubtreeIds(String rootId, Continuation<? super List<String>> continuation) {
        return SessionTree.INSTANCE.subtreeDeepestFirst(rootId, new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:18:0x0058->B:32:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteSession(String id, Continuation<? super Unit> continuation) {
        C15071 c15071;
        ChatRepository chatRepository;
        Object objSessionSubtreeIds;
        Iterator it;
        String sid;
        AgentJob it2;
        if (continuation instanceof C15071) {
            c15071 = (C15071) continuation;
            if ((c15071.label & Integer.MIN_VALUE) != 0) {
                c15071.label -= Integer.MIN_VALUE;
            } else {
                c15071 = new C15071(continuation);
            }
        } else {
            c15071 = new C15071(continuation);
        }
        Object $result = c15071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                c15071.L$0 = chatRepository;
                c15071.label = 1;
                objSessionSubtreeIds = chatRepository.sessionSubtreeIds(id, c15071);
                if (objSessionSubtreeIds == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it = ((List) objSessionSubtreeIds).iterator();
                while (it.hasNext()) {
                    sid = (String) it.next();
                    it2 = AgentJobRegistry.INSTANCE.jobForSession(sid);
                    if (it2 != null) {
                        AgentJobRegistry.INSTANCE.cancel(it2.getId(), "parent-deleted");
                    }
                    c15071.L$0 = chatRepository;
                    c15071.L$1 = it;
                    c15071.label = 2;
                    if (chatRepository.deleteSessionOnly(sid, c15071) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ChatRepository chatRepository2 = (ChatRepository) c15071.L$0;
                ResultKt.throwOnFailure($result);
                chatRepository = chatRepository2;
                objSessionSubtreeIds = $result;
                it = ((List) objSessionSubtreeIds).iterator();
                while (it.hasNext()) {
                    sid = (String) it.next();
                    it2 = AgentJobRegistry.INSTANCE.jobForSession(sid);
                    if (it2 != null) {
                        AgentJobRegistry.INSTANCE.cancel(it2.getId(), "parent-deleted");
                    }
                    c15071.L$0 = chatRepository;
                    c15071.L$1 = it;
                    c15071.label = 2;
                    if (chatRepository.deleteSessionOnly(sid, c15071) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 2:
                it = (Iterator) c15071.L$1;
                chatRepository = (ChatRepository) c15071.L$0;
                ResultKt.throwOnFailure($result);
                while (it.hasNext()) {
                    sid = (String) it.next();
                    it2 = AgentJobRegistry.INSTANCE.jobForSession(sid);
                    if (it2 != null) {
                        AgentJobRegistry.INSTANCE.cancel(it2.getId(), "parent-deleted");
                    }
                    c15071.L$0 = chatRepository;
                    c15071.L$1 = it;
                    c15071.label = 2;
                    if (chatRepository.deleteSessionOnly(sid, c15071) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteSessionOnly(String id, Continuation<? super Unit> continuation) {
        C15081 c15081;
        ChatRepository chatRepository;
        ChatDao chatDao;
        if (continuation instanceof C15081) {
            c15081 = (C15081) continuation;
            if ((c15081.label & Integer.MIN_VALUE) != 0) {
                c15081.label -= Integer.MIN_VALUE;
            } else {
                c15081 = new C15081(continuation);
            }
        } else {
            c15081 = new C15081(continuation);
        }
        Object $result = c15081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15081.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                ChatDao chatDao2 = chatRepository.dao;
                c15081.L$0 = chatRepository;
                c15081.L$1 = id;
                c15081.label = 1;
                if (chatDao2.deleteMessages(id, c15081) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatDao = chatRepository.dao;
                c15081.L$0 = null;
                c15081.L$1 = null;
                c15081.label = 2;
                if (chatDao.deleteSession(id, c15081) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                id = (String) c15081.L$1;
                chatRepository = (ChatRepository) c15081.L$0;
                ResultKt.throwOnFailure($result);
                chatDao = chatRepository.dao;
                c15081.L$0 = null;
                c15081.L$1 = null;
                c15081.label = 2;
                if (chatDao.deleteSession(id, c15081) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Flow<List<FolderEntity>> observeFolders() {
        return this.dao.observeFolders();
    }

    public final Object listFolders(Continuation<? super List<FolderEntity>> continuation) {
        return this.dao.listFolders(continuation);
    }

    public final Object getFolder(String id, Continuation<? super FolderEntity> continuation) {
        return this.dao.getFolder(id, continuation);
    }

    public static /* synthetic */ Object createFolder$default(ChatRepository chatRepository, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = FolderEntity.ORIGIN_MANUAL;
        }
        return chatRepository.createFolder(str, str2, str3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object createFolder(String name, String description, String str, Continuation<? super FolderEntity> continuation) {
        C15051 c15051;
        String description2;
        String strTake;
        if (continuation instanceof C15051) {
            c15051 = (C15051) continuation;
            if ((c15051.label & Integer.MIN_VALUE) != 0) {
                c15051.label -= Integer.MIN_VALUE;
            } else {
                c15051 = new C15051(continuation);
            }
        } else {
            c15051 = new C15051(continuation);
        }
        Object $result = c15051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = StringsKt.trim((CharSequence) name).toString();
                String str2 = null;
                if (description != null && (description2 = StringsKt.trim((CharSequence) description).toString()) != null && (strTake = StringsKt.take(description2, 100)) != null) {
                    String str3 = strTake;
                    if (!StringsKt.isBlank(str3)) {
                        str2 = str3;
                    }
                    str2 = str2;
                }
                FolderEntity folder = new FolderEntity(string, string2, null, null, str, 0, null, str2, jCurrentTimeMillis, jCurrentTimeMillis, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                ChatDao chatDao = this.dao;
                c15051.L$0 = folder;
                c15051.label = 1;
                return chatDao.insertFolder(folder, c15051) == coroutine_suspended ? coroutine_suspended : folder;
            case 1:
                FolderEntity folder2 = (FolderEntity) c15051.L$0;
                ResultKt.throwOnFailure($result);
                return folder2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object renameFolder$default(ChatRepository chatRepository, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return chatRepository.renameFolder(str, str2, str3, continuation);
    }

    public final Object renameFolder(String id, String name, String description, Continuation<? super Unit> continuation) {
        String string;
        String trimmed = StringsKt.trim((CharSequence) name).toString();
        if (trimmed.length() == 0) {
            return Unit.INSTANCE;
        }
        Object objRenameFolder = this.dao.renameFolder(id, trimmed, (description == null || (string = StringsKt.trim((CharSequence) description).toString()) == null) ? null : StringsKt.take(string, 100), System.currentTimeMillis(), continuation);
        return objRenameFolder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRenameFolder : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object toggleFolderPin(String id, Continuation<? super Boolean> continuation) {
        C15231 c15231;
        ChatRepository chatRepository;
        String id2;
        Object obj;
        FolderEntity current;
        int i;
        int i2;
        long now;
        ChatDao chatDao;
        Long lBoxLong;
        int i3;
        if (continuation instanceof C15231) {
            c15231 = (C15231) continuation;
            if ((c15231.label & Integer.MIN_VALUE) != 0) {
                c15231.label -= Integer.MIN_VALUE;
            } else {
                c15231 = new C15231(continuation);
            }
        } else {
            c15231 = new C15231(continuation);
        }
        Object $result = c15231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15231.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                ChatDao chatDao2 = chatRepository.dao;
                c15231.L$0 = chatRepository;
                c15231.L$1 = id;
                c15231.label = 1;
                Object folder = chatDao2.getFolder(id, c15231);
                if (folder == coroutine_suspended) {
                    return coroutine_suspended;
                }
                id2 = id;
                obj = folder;
                current = (FolderEntity) obj;
                if (current == null) {
                    return Boxing.boxBoolean(false);
                }
                if (current.getPinnedAt() == null) {
                    i = 1;
                } else {
                    i = 0;
                }
                i2 = i;
                now = System.currentTimeMillis();
                chatDao = chatRepository.dao;
                if (i2 != 0) {
                    lBoxLong = Boxing.boxLong(now);
                } else {
                    lBoxLong = null;
                }
                c15231.L$0 = null;
                c15231.L$1 = null;
                c15231.I$0 = i2;
                c15231.label = 2;
                if (chatDao.setFolderPinned(id2, lBoxLong, now, c15231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i2;
                return Boxing.boxBoolean(i3 != 0);
            case 1:
                String id3 = (String) c15231.L$1;
                chatRepository = (ChatRepository) c15231.L$0;
                ResultKt.throwOnFailure($result);
                id2 = id3;
                obj = $result;
                current = (FolderEntity) obj;
                if (current == null) {
                    return Boxing.boxBoolean(false);
                }
                if (current.getPinnedAt() == null) {
                    i = 1;
                } else {
                    i = 0;
                }
                i2 = i;
                now = System.currentTimeMillis();
                chatDao = chatRepository.dao;
                if (i2 != 0) {
                    lBoxLong = Boxing.boxLong(now);
                } else {
                    lBoxLong = null;
                }
                c15231.L$0 = null;
                c15231.L$1 = null;
                c15231.I$0 = i2;
                c15231.label = 2;
                if (chatDao.setFolderPinned(id2, lBoxLong, now, c15231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i2;
                return Boxing.boxBoolean(i3 != 0);
            case 2:
                i3 = c15231.I$0;
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(i3 != 0);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dissolveFolder(String id, Continuation<? super List<String>> continuation) {
        C15091 c15091;
        Object objSessionIdsInFolder;
        String id2;
        ChatRepository chatRepository;
        List memberIds;
        ChatDao chatDao;
        ChatRepository chatRepository2;
        List memberIds2;
        ChatDao chatDao2;
        if (continuation instanceof C15091) {
            c15091 = (C15091) continuation;
            if ((c15091.label & Integer.MIN_VALUE) != 0) {
                c15091.label -= Integer.MIN_VALUE;
            } else {
                c15091 = new C15091(continuation);
            }
        } else {
            c15091 = new C15091(continuation);
        }
        Object $result = c15091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ChatDao chatDao3 = this.dao;
                c15091.L$0 = this;
                c15091.L$1 = id;
                c15091.label = 1;
                objSessionIdsInFolder = chatDao3.sessionIdsInFolder(id, c15091);
                if (objSessionIdsInFolder == coroutine_suspended) {
                    return coroutine_suspended;
                }
                id2 = id;
                chatRepository = this;
                memberIds = (List) objSessionIdsInFolder;
                chatDao = chatRepository.dao;
                c15091.L$0 = chatRepository;
                c15091.L$1 = id2;
                c15091.L$2 = memberIds;
                c15091.label = 2;
                if (chatDao.clearFolderForSessions(id2, c15091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatRepository2 = chatRepository;
                memberIds2 = memberIds;
                chatDao2 = chatRepository2.dao;
                c15091.L$0 = memberIds2;
                c15091.L$1 = null;
                c15091.L$2 = null;
                c15091.label = 3;
                if (chatDao2.deleteFolder(id2, c15091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return memberIds2;
            case 1:
                String id3 = (String) c15091.L$1;
                ChatRepository chatRepository3 = (ChatRepository) c15091.L$0;
                ResultKt.throwOnFailure($result);
                objSessionIdsInFolder = $result;
                id2 = id3;
                chatRepository = chatRepository3;
                memberIds = (List) objSessionIdsInFolder;
                chatDao = chatRepository.dao;
                c15091.L$0 = chatRepository;
                c15091.L$1 = id2;
                c15091.L$2 = memberIds;
                c15091.label = 2;
                if (chatDao.clearFolderForSessions(id2, c15091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatRepository2 = chatRepository;
                memberIds2 = memberIds;
                chatDao2 = chatRepository2.dao;
                c15091.L$0 = memberIds2;
                c15091.L$1 = null;
                c15091.L$2 = null;
                c15091.label = 3;
                if (chatDao2.deleteFolder(id2, c15091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return memberIds2;
            case 2:
                memberIds2 = (List) c15091.L$2;
                id2 = (String) c15091.L$1;
                chatRepository2 = (ChatRepository) c15091.L$0;
                ResultKt.throwOnFailure($result);
                chatDao2 = chatRepository2.dao;
                c15091.L$0 = memberIds2;
                c15091.L$1 = null;
                c15091.L$2 = null;
                c15091.label = 3;
                if (chatDao2.deleteFolder(id2, c15091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return memberIds2;
            case 3:
                List memberIds3 = (List) c15091.L$0;
                ResultKt.throwOnFailure($result);
                return memberIds3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object sessionIdsInFolder(String folderId, Continuation<? super List<String>> continuation) {
        return this.dao.sessionIdsInFolder(folderId, continuation);
    }

    public static /* synthetic */ Object recentSessionTitlesByFolder$app_githubDebug$default(ChatRepository chatRepository, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8;
        }
        return chatRepository.recentSessionTitlesByFolder$app_githubDebug(i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object recentSessionTitlesByFolder$app_githubDebug(int perFolder, Continuation<? super Map<String, FolderOfferFormat.Recent>> continuation) {
        ChatRepository$recentSessionTitlesByFolder$1 chatRepository$recentSessionTitlesByFolder$1;
        Object objTitledFolderMembers;
        FolderOfferFormat folderOfferFormat;
        if (continuation instanceof ChatRepository$recentSessionTitlesByFolder$1) {
            chatRepository$recentSessionTitlesByFolder$1 = (ChatRepository$recentSessionTitlesByFolder$1) continuation;
            if ((chatRepository$recentSessionTitlesByFolder$1.label & Integer.MIN_VALUE) != 0) {
                chatRepository$recentSessionTitlesByFolder$1.label -= Integer.MIN_VALUE;
            } else {
                chatRepository$recentSessionTitlesByFolder$1 = new ChatRepository$recentSessionTitlesByFolder$1(this, continuation);
            }
        } else {
            chatRepository$recentSessionTitlesByFolder$1 = new ChatRepository$recentSessionTitlesByFolder$1(this, continuation);
        }
        Object $result = chatRepository$recentSessionTitlesByFolder$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (chatRepository$recentSessionTitlesByFolder$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                FolderOfferFormat folderOfferFormat2 = FolderOfferFormat.INSTANCE;
                ChatDao chatDao = this.dao;
                chatRepository$recentSessionTitlesByFolder$1.L$0 = folderOfferFormat2;
                chatRepository$recentSessionTitlesByFolder$1.I$0 = perFolder;
                chatRepository$recentSessionTitlesByFolder$1.label = 1;
                objTitledFolderMembers = chatDao.titledFolderMembers(chatRepository$recentSessionTitlesByFolder$1);
                if (objTitledFolderMembers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                folderOfferFormat = folderOfferFormat2;
                break;
                break;
            case 1:
                perFolder = chatRepository$recentSessionTitlesByFolder$1.I$0;
                folderOfferFormat = (FolderOfferFormat) chatRepository$recentSessionTitlesByFolder$1.L$0;
                ResultKt.throwOnFailure($result);
                objTitledFolderMembers = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return folderOfferFormat.group((List) objTitledFolderMembers, perFolder);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setFolderForSessions(String folderId, List<String> list, Continuation<? super Unit> continuation) {
        C15211 c15211;
        ChatRepository chatRepository;
        String folderId2;
        Iterator<String> it;
        if (continuation instanceof C15211) {
            c15211 = (C15211) continuation;
            if ((c15211.label & Integer.MIN_VALUE) != 0) {
                c15211.label -= Integer.MIN_VALUE;
            } else {
                c15211 = new C15211(continuation);
            }
        } else {
            c15211 = new C15211(continuation);
        }
        Object $result = c15211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                if (list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                Iterator<String> it2 = list.iterator();
                folderId2 = folderId;
                it = it2;
                break;
            case 1:
                it = (Iterator) c15211.L$2;
                folderId2 = (String) c15211.L$1;
                chatRepository = (ChatRepository) c15211.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            String sid = it.next();
            ChatDao chatDao = chatRepository.dao;
            c15211.L$0 = chatRepository;
            c15211.L$1 = folderId2;
            c15211.L$2 = it;
            c15211.label = 1;
            if (chatDao.setSessionFolder(sid, folderId2, c15211) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setFolderIfUnfiled(String folderId, String sessionId, Continuation<? super Boolean> continuation) {
        C15221 c15221;
        Object sessionFolderIfUnfiled;
        if (continuation instanceof C15221) {
            c15221 = (C15221) continuation;
            if ((c15221.label & Integer.MIN_VALUE) != 0) {
                c15221.label -= Integer.MIN_VALUE;
            } else {
                c15221 = new C15221(continuation);
            }
        } else {
            c15221 = new C15221(continuation);
        }
        Object $result = c15221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15221.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ChatDao chatDao = this.dao;
                c15221.label = 1;
                sessionFolderIfUnfiled = chatDao.setSessionFolderIfUnfiled(sessionId, folderId, c15221);
                if (sessionFolderIfUnfiled == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                sessionFolderIfUnfiled = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(((Number) sessionFolderIfUnfiled).intValue() > 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object findFolderByName(String name, Continuation<? super FolderEntity> continuation) {
        C15101 c15101;
        String needle;
        Object objListFolders;
        if (continuation instanceof C15101) {
            c15101 = (C15101) continuation;
            if ((c15101.label & Integer.MIN_VALUE) != 0) {
                c15101.label -= Integer.MIN_VALUE;
            } else {
                c15101 = new C15101(continuation);
            }
        } else {
            c15101 = new C15101(continuation);
        }
        Object $result = c15101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15101.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                needle = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(needle, "toLowerCase(...)");
                if (needle.length() == 0) {
                    return null;
                }
                ChatDao chatDao = this.dao;
                c15101.L$0 = needle;
                c15101.label = 1;
                objListFolders = chatDao.listFolders(c15101);
                if (objListFolders == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                needle = (String) c15101.L$0;
                ResultKt.throwOnFailure($result);
                objListFolders = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable $this$firstOrNull$iv = (Iterable) objListFolders;
        for (Object element$iv : $this$firstOrNull$iv) {
            FolderEntity it = (FolderEntity) element$iv;
            String lowerCase = StringsKt.trim((CharSequence) it.getName()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, needle)) {
                return element$iv;
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$SessionSearchResult;", "", "session", "Lcom/openminis/app/data/db/ChatSessionEntity;", "snippet", "", "titleMatched", "", "<init>", "(Lcom/openminis/app/data/db/ChatSessionEntity;Ljava/lang/String;Z)V", "getSession", "()Lcom/openminis/app/data/db/ChatSessionEntity;", "getSnippet", "()Ljava/lang/String;", "getTitleMatched", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SessionSearchResult {
        public static final int $stable = 0;
        private final ChatSessionEntity session;
        private final String snippet;
        private final boolean titleMatched;

        public static /* synthetic */ SessionSearchResult copy$default(SessionSearchResult sessionSearchResult, ChatSessionEntity chatSessionEntity, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                chatSessionEntity = sessionSearchResult.session;
            }
            if ((i & 2) != 0) {
                str = sessionSearchResult.snippet;
            }
            if ((i & 4) != 0) {
                z = sessionSearchResult.titleMatched;
            }
            return sessionSearchResult.copy(chatSessionEntity, str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChatSessionEntity getSession() {
            return this.session;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSnippet() {
            return this.snippet;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTitleMatched() {
            return this.titleMatched;
        }

        public final SessionSearchResult copy(ChatSessionEntity session, String snippet, boolean titleMatched) {
            Intrinsics.checkNotNullParameter(session, "session");
            return new SessionSearchResult(session, snippet, titleMatched);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionSearchResult)) {
                return false;
            }
            SessionSearchResult sessionSearchResult = (SessionSearchResult) other;
            return Intrinsics.areEqual(this.session, sessionSearchResult.session) && Intrinsics.areEqual(this.snippet, sessionSearchResult.snippet) && this.titleMatched == sessionSearchResult.titleMatched;
        }

        public int hashCode() {
            return (((this.session.hashCode() * 31) + (this.snippet == null ? 0 : this.snippet.hashCode())) * 31) + Boolean.hashCode(this.titleMatched);
        }

        public String toString() {
            return "SessionSearchResult(session=" + this.session + ", snippet=" + this.snippet + ", titleMatched=" + this.titleMatched + ")";
        }

        public SessionSearchResult(ChatSessionEntity session, String snippet, boolean titleMatched) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.session = session;
            this.snippet = snippet;
            this.titleMatched = titleMatched;
        }

        public final ChatSessionEntity getSession() {
            return this.session;
        }

        public final String getSnippet() {
            return this.snippet;
        }

        public final boolean getTitleMatched() {
            return this.titleMatched;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x013d  */
    /* JADX WARN: Code duplicated, block: B:38:0x014d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0157  */
    /* JADX WARN: Code duplicated, block: B:44:0x015e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0169  */
    /* JADX WARN: Code duplicated, block: B:47:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01a3 -> B:58:0x01b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01c1 -> B:60:0x01d0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object searchSessionsWithHits(java.lang.String r21, kotlin.coroutines.Continuation<? super java.util.List<com.openminis.app.data.repository.ChatRepository.SessionSearchResult>> r22) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.ChatRepository.searchSessionsWithHits(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object olderSearchSnippet(String sessionId, List<String> list, boolean visibleOnly, Continuation<? super String> continuation) {
        C15161 c15161;
        Object objRunPartsJsonQuery;
        if (continuation instanceof C15161) {
            c15161 = (C15161) continuation;
            if ((c15161.label & Integer.MIN_VALUE) != 0) {
                c15161.label -= Integer.MIN_VALUE;
            } else {
                c15161 = new C15161(continuation);
            }
        } else {
            c15161 = new C15161(continuation);
        }
        Object $result = c15161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c15161.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ChatDao chatDao = this.dao;
                    SessionSearch sessionSearch = SessionSearch.INSTANCE;
                    boolean visibleOnly2 = visibleOnly;
                    SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery(sessionSearch.olderMatchesSql(visibleOnly2, list.size()), ArraysKt.plus((String[]) SessionSearch.INSTANCE.searchArgs(list), sessionId));
                    c15161.L$0 = list;
                    c15161.label = 1;
                    objRunPartsJsonQuery = chatDao.runPartsJsonQuery(simpleSQLiteQuery, c15161);
                    if (objRunPartsJsonQuery == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    List<String> list2 = (List) c15161.L$0;
                    ResultKt.throwOnFailure($result);
                    list = list2;
                    objRunPartsJsonQuery = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List older = (List) objRunPartsJsonQuery;
            for (PartsJsonRow it : CollectionsKt.drop(older, 1)) {
                String strSearchSnippet = SessionSearch.INSTANCE.searchSnippet(it.getPartsJson(), list);
                if (strSearchSnippet != null) {
                    return strSearchSnippet;
                }
            }
            return null;
        } catch (SQLiteException e) {
            return null;
        }
    }

    public final Flow<List<MessageEntity>> observeMessages(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this.dao.observeMessages(sessionId);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7 A[Catch: IllegalStateException -> 0x0073, SQLiteBlobTooBigException -> 0x0076, TRY_LEAVE, TryCatch #2 {SQLiteBlobTooBigException -> 0x0076, IllegalStateException -> 0x0073, blocks: (B:37:0x00df, B:40:0x00f7, B:15:0x006e), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0124 -> B:52:0x0127). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loadMessages(java.lang.String r12, kotlin.coroutines.Continuation<? super java.util.List<com.openminis.app.data.db.MessageEntity>> r13) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.ChatRepository.loadMessages(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0090 -> B:49:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00d2 -> B:42:0x00e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00dc -> B:42:0x00e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loadPageRowByRow(java.lang.String r19, int r20, int r21, kotlin.coroutines.Continuation<? super java.util.List<com.openminis.app.data.db.MessageEntity>> r22) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.ChatRepository.loadPageRowByRow(java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object deleteMessagesAfter(String sessionId, int keepCount, Continuation<? super Unit> continuation) {
        Object objDeleteMessagesAfter = this.dao.deleteMessagesAfter(sessionId, keepCount, continuation);
        return objDeleteMessagesAfter == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteMessagesAfter : Unit.INSTANCE;
    }

    public final Object updateMessageParts(String id, String partsJson, Continuation<? super Unit> continuation) {
        Object objUpdateMessageParts$default = ChatDao.DefaultImpls.updateMessageParts$default(this.dao, id, partsJson, 0L, continuation, 4, null);
        return objUpdateMessageParts$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateMessageParts$default : Unit.INSTANCE;
    }

    public final Object updateMessageErrorInfo(String messageId, String errorInfo, Continuation<? super Unit> continuation) {
        Object objUpdateMessageErrorInfo = this.dao.updateMessageErrorInfo(messageId, errorInfo, continuation);
        return objUpdateMessageErrorInfo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateMessageErrorInfo : Unit.INSTANCE;
    }

    public final Object updateLastAssistantError(String sessionId, String errorInfo, Continuation<? super Unit> continuation) {
        Object objUpdateLastAssistantError = this.dao.updateLastAssistantError(sessionId, errorInfo, continuation);
        return objUpdateLastAssistantError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateLastAssistantError : Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite;", "", "<init>", "()V", "Stamped", "Carrier", "Skipped", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite$Carrier;", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite$Skipped;", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite$Stamped;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class TurnErrorWrite {
        public static final int $stable = 0;

        public /* synthetic */ TurnErrorWrite(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TurnErrorWrite() {
        }

        /* JADX INFO: compiled from: ChatRepository.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite$Stamped;", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite;", "messageId", "", "<init>", "(Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Stamped extends TurnErrorWrite {
            public static final int $stable = 0;
            private final String messageId;

            public static /* synthetic */ Stamped copy$default(Stamped stamped, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = stamped.messageId;
                }
                return stamped.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessageId() {
                return this.messageId;
            }

            public final Stamped copy(String messageId) {
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                return new Stamped(messageId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Stamped) && Intrinsics.areEqual(this.messageId, ((Stamped) other).messageId);
            }

            public int hashCode() {
                return this.messageId.hashCode();
            }

            public String toString() {
                return "Stamped(messageId=" + this.messageId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Stamped(String messageId) {
                super(null);
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                this.messageId = messageId;
            }

            public final String getMessageId() {
                return this.messageId;
            }
        }

        /* JADX INFO: compiled from: ChatRepository.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite$Carrier;", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite;", "messageId", "", "<init>", "(Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Carrier extends TurnErrorWrite {
            public static final int $stable = 0;
            private final String messageId;

            public static /* synthetic */ Carrier copy$default(Carrier carrier, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = carrier.messageId;
                }
                return carrier.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessageId() {
                return this.messageId;
            }

            public final Carrier copy(String messageId) {
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                return new Carrier(messageId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Carrier) && Intrinsics.areEqual(this.messageId, ((Carrier) other).messageId);
            }

            public int hashCode() {
                return this.messageId.hashCode();
            }

            public String toString() {
                return "Carrier(messageId=" + this.messageId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Carrier(String messageId) {
                super(null);
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                this.messageId = messageId;
            }

            public final String getMessageId() {
                return this.messageId;
            }
        }

        /* JADX INFO: compiled from: ChatRepository.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite$Skipped;", "Lcom/openminis/app/data/repository/ChatRepository$TurnErrorWrite;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Skipped extends TurnErrorWrite {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Skipped copy$default(Skipped skipped, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = skipped.reason;
                }
                return skipped.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Skipped copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Skipped(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Skipped) && Intrinsics.areEqual(this.reason, ((Skipped) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Skipped(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Skipped(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:23:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object persistTurnError(java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.openminis.app.data.repository.ChatRepository.TurnErrorWrite> r14) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.ChatRepository.persistTurnError(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object insertErrorCarrier(String sessionId, String errorInfo, Continuation<? super TurnErrorWrite> continuation) {
        C15111 c15111;
        ChatRepository chatRepository;
        Object objNextSortOrder;
        long j;
        String str;
        String str2;
        String str3;
        String errorInfo2;
        String str4;
        MessageEntity carrier;
        ChatDao chatDao;
        MessageEntity carrier2;
        if (continuation instanceof C15111) {
            c15111 = (C15111) continuation;
            if ((c15111.label & Integer.MIN_VALUE) != 0) {
                c15111.label -= Integer.MIN_VALUE;
            } else {
                c15111 = new C15111(continuation);
            }
        } else {
            c15111 = new C15111(continuation);
        }
        Object $result = c15111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                long jCurrentTimeMillis = System.currentTimeMillis();
                ChatDao chatDao2 = chatRepository.dao;
                c15111.L$0 = chatRepository;
                c15111.L$1 = errorInfo;
                c15111.L$2 = string;
                c15111.L$3 = sessionId;
                c15111.L$4 = "assistant";
                c15111.L$5 = "[]";
                c15111.J$0 = jCurrentTimeMillis;
                c15111.label = 1;
                objNextSortOrder = chatDao2.nextSortOrder(sessionId, c15111);
                if (objNextSortOrder == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
                str = "assistant";
                str2 = sessionId;
                str3 = string;
                errorInfo2 = errorInfo;
                str4 = "[]";
                carrier = new MessageEntity(str3, str2, str, str4, j, null, ((Number) objNextSortOrder).intValue(), null, 0, null, errorInfo2, null, null, null, null, 31648, null);
                chatDao = chatRepository.dao;
                c15111.L$0 = carrier;
                c15111.L$1 = null;
                c15111.L$2 = null;
                c15111.L$3 = null;
                c15111.L$4 = null;
                c15111.L$5 = null;
                c15111.label = 2;
                if (chatDao.insertMessage(carrier, c15111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                carrier2 = carrier;
                return new TurnErrorWrite.Carrier(carrier2.getId());
            case 1:
                long j2 = c15111.J$0;
                String str5 = (String) c15111.L$5;
                String str6 = (String) c15111.L$4;
                String str7 = (String) c15111.L$3;
                String str8 = (String) c15111.L$2;
                String errorInfo3 = (String) c15111.L$1;
                chatRepository = (ChatRepository) c15111.L$0;
                ResultKt.throwOnFailure($result);
                j = j2;
                str4 = str5;
                str = str6;
                str2 = str7;
                str3 = str8;
                errorInfo2 = errorInfo3;
                objNextSortOrder = $result;
                carrier = new MessageEntity(str3, str2, str, str4, j, null, ((Number) objNextSortOrder).intValue(), null, 0, null, errorInfo2, null, null, null, null, 31648, null);
                chatDao = chatRepository.dao;
                c15111.L$0 = carrier;
                c15111.L$1 = null;
                c15111.L$2 = null;
                c15111.L$3 = null;
                c15111.L$4 = null;
                c15111.L$5 = null;
                c15111.label = 2;
                if (chatDao.insertMessage(carrier, c15111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                carrier2 = carrier;
                return new TurnErrorWrite.Carrier(carrier2.getId());
            case 2:
                carrier2 = (MessageEntity) c15111.L$0;
                ResultKt.throwOnFailure($result);
                return new TurnErrorWrite.Carrier(carrier2.getId());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:32:0x0101  */
    /* JADX WARN: Code duplicated, block: B:33:0x0108  */
    /* JADX WARN: Code duplicated, block: B:35:0x010c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0112  */
    /* JADX WARN: Code duplicated, block: B:39:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0158  */
    /* JADX WARN: Code duplicated, block: B:43:0x0167  */
    /* JADX WARN: Code duplicated, block: B:45:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0186  */
    /* JADX WARN: Code duplicated, block: B:48:0x0188  */
    /* JADX WARN: Code duplicated, block: B:50:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x019d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object appendMessage(String sessionId, String str, String partsJson, String tokenUsage, String reasoningContent, ModelAttributionSnapshot modelSnapshot, Continuation<? super MessageEntity> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        String role;
        Object objNextSortOrder;
        ChatRepository chatRepository;
        ModelAttributionSnapshot modelSnapshot2;
        String tokenUsage2;
        String sessionId2;
        String sessionId3;
        String reasoningContent2;
        long now;
        String capped;
        String modelId;
        String displayName;
        String providerTypeRaw;
        String providerInstanceId;
        ChatRepository chatRepository2;
        String sessionId4;
        MessageEntity message;
        ChatDao chatDao;
        ChatRepository chatRepository3;
        String sessionId5;
        String capped2;
        long now2;
        String preview;
        ChatDao chatDao2;
        ChatDao chatDao3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                role = str;
                ChatDao chatDao4 = this.dao;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = sessionId;
                anonymousClass1.L$2 = role;
                anonymousClass1.L$3 = partsJson;
                anonymousClass1.L$4 = tokenUsage;
                anonymousClass1.L$5 = reasoningContent;
                anonymousClass1.L$6 = modelSnapshot;
                anonymousClass1.label = 1;
                objNextSortOrder = chatDao4.nextSortOrder(sessionId, anonymousClass1);
                if (objNextSortOrder == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatRepository = this;
                modelSnapshot2 = modelSnapshot;
                tokenUsage2 = tokenUsage;
                sessionId2 = sessionId;
                sessionId3 = partsJson;
                reasoningContent2 = reasoningContent;
                int iIntValue = ((Number) objNextSortOrder).intValue();
                now = System.currentTimeMillis();
                if (sessionId3.length() > 500000) {
                    sessionId3 = INSTANCE.buildTruncatedPartsJson$app_githubDebug(sessionId3);
                }
                capped = sessionId3;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (modelSnapshot2 != null) {
                    modelId = modelSnapshot2.getModelId();
                } else {
                    modelId = null;
                }
                if (modelSnapshot2 != null) {
                    displayName = modelSnapshot2.getDisplayName();
                } else {
                    displayName = null;
                }
                if (modelSnapshot2 != null) {
                    providerTypeRaw = modelSnapshot2.getProviderTypeRaw();
                } else {
                    providerTypeRaw = null;
                }
                if (modelSnapshot2 != null) {
                    providerInstanceId = modelSnapshot2.getProviderInstanceId();
                } else {
                    providerInstanceId = null;
                }
                chatRepository2 = chatRepository;
                sessionId4 = sessionId2;
                message = new MessageEntity(string, sessionId2, role, capped, now, tokenUsage2, iIntValue, reasoningContent2, 0, null, null, modelId, displayName, providerTypeRaw, providerInstanceId, 1792, null);
                chatDao = chatRepository2.dao;
                anonymousClass1.L$0 = chatRepository2;
                anonymousClass1.L$1 = sessionId4;
                anonymousClass1.L$2 = capped;
                anonymousClass1.L$3 = message;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.J$0 = now;
                anonymousClass1.label = 2;
                if (chatDao.insertMessage(message, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatRepository3 = chatRepository2;
                sessionId5 = sessionId4;
                capped2 = capped;
                now2 = now;
                preview = INSTANCE.extractTextPreview$app_githubDebug(capped2);
                if (preview != null) {
                    chatDao3 = chatRepository3.dao;
                    anonymousClass1.L$0 = message;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 3;
                    if (chatDao3.updateLastMessage(sessionId5, preview, now2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return message;
                }
                chatDao2 = chatRepository3.dao;
                anonymousClass1.L$0 = message;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                if (chatDao2.touchSession(sessionId5, now2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return message;
            case 1:
                modelSnapshot2 = (ModelAttributionSnapshot) anonymousClass1.L$6;
                String reasoningContent3 = (String) anonymousClass1.L$5;
                String tokenUsage3 = (String) anonymousClass1.L$4;
                sessionId3 = (String) anonymousClass1.L$3;
                role = (String) anonymousClass1.L$2;
                String sessionId6 = (String) anonymousClass1.L$1;
                ChatRepository chatRepository4 = (ChatRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objNextSortOrder = $result;
                reasoningContent2 = reasoningContent3;
                tokenUsage2 = tokenUsage3;
                sessionId2 = sessionId6;
                chatRepository = chatRepository4;
                int iIntValue2 = ((Number) objNextSortOrder).intValue();
                now = System.currentTimeMillis();
                if (sessionId3.length() > 500000) {
                    sessionId3 = INSTANCE.buildTruncatedPartsJson$app_githubDebug(sessionId3);
                }
                capped = sessionId3;
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                if (modelSnapshot2 != null) {
                    modelId = modelSnapshot2.getModelId();
                } else {
                    modelId = null;
                }
                if (modelSnapshot2 != null) {
                    displayName = modelSnapshot2.getDisplayName();
                } else {
                    displayName = null;
                }
                if (modelSnapshot2 != null) {
                    providerTypeRaw = modelSnapshot2.getProviderTypeRaw();
                } else {
                    providerTypeRaw = null;
                }
                if (modelSnapshot2 != null) {
                    providerInstanceId = modelSnapshot2.getProviderInstanceId();
                } else {
                    providerInstanceId = null;
                }
                chatRepository2 = chatRepository;
                sessionId4 = sessionId2;
                message = new MessageEntity(string2, sessionId2, role, capped, now, tokenUsage2, iIntValue2, reasoningContent2, 0, null, null, modelId, displayName, providerTypeRaw, providerInstanceId, 1792, null);
                chatDao = chatRepository2.dao;
                anonymousClass1.L$0 = chatRepository2;
                anonymousClass1.L$1 = sessionId4;
                anonymousClass1.L$2 = capped;
                anonymousClass1.L$3 = message;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.J$0 = now;
                anonymousClass1.label = 2;
                if (chatDao.insertMessage(message, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatRepository3 = chatRepository2;
                sessionId5 = sessionId4;
                capped2 = capped;
                now2 = now;
                preview = INSTANCE.extractTextPreview$app_githubDebug(capped2);
                if (preview != null) {
                    chatDao3 = chatRepository3.dao;
                    anonymousClass1.L$0 = message;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 3;
                    if (chatDao3.updateLastMessage(sessionId5, preview, now2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return message;
                }
                chatDao2 = chatRepository3.dao;
                anonymousClass1.L$0 = message;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                if (chatDao2.touchSession(sessionId5, now2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return message;
            case 2:
                now2 = anonymousClass1.J$0;
                message = (MessageEntity) anonymousClass1.L$3;
                capped2 = (String) anonymousClass1.L$2;
                sessionId5 = (String) anonymousClass1.L$1;
                chatRepository3 = (ChatRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                preview = INSTANCE.extractTextPreview$app_githubDebug(capped2);
                if (preview != null) {
                    chatDao3 = chatRepository3.dao;
                    anonymousClass1.L$0 = message;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 3;
                    if (chatDao3.updateLastMessage(sessionId5, preview, now2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return message;
                }
                chatDao2 = chatRepository3.dao;
                anonymousClass1.L$0 = message;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                if (chatDao2.touchSession(sessionId5, now2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return message;
            case 3:
                MessageEntity message2 = (MessageEntity) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                return message2;
            case 4:
                MessageEntity message3 = (MessageEntity) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                return message3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object updateSessionPreview(String sessionId, String partsJson, Continuation<? super Unit> continuation) {
        Object objUpdateLastMessage;
        String preview = INSTANCE.extractTextPreview$app_githubDebug(partsJson);
        return (preview != null && (objUpdateLastMessage = this.dao.updateLastMessage(sessionId, preview, System.currentTimeMillis(), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateLastMessage : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object querySessionsMeta$default(ChatRepository chatRepository, List list, List list2, int i, Long l, Long l2, List list3, Continuation continuation, int i2, Object obj) {
        List list4;
        if ((i2 & 32) == 0) {
            list4 = list3;
        } else {
            list4 = null;
        }
        return chatRepository.querySessionsMeta(list, list2, i, l, l2, list4, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object querySessionsMeta(List<String> list, List<String> list2, int limit, Long startMs, Long endMs, List<String> list3, Continuation<? super List<SessionMeta>> continuation) {
        C15181 c15181;
        boolean z;
        boolean z2;
        Object objRunSessionsMetaQuery;
        ChatRepository chatRepository;
        String it;
        if (continuation instanceof C15181) {
            c15181 = (C15181) continuation;
            if ((c15181.label & Integer.MIN_VALUE) != 0) {
                c15181.label -= Integer.MIN_VALUE;
            } else {
                c15181 = new C15181(continuation);
            }
        } else {
            c15181 = new C15181(continuation);
        }
        Object $result = c15181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15181.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List conditions = new ArrayList();
                List args = new ArrayList();
                if (list3 != null) {
                    if (list3.isEmpty()) {
                        conditions.add("(s.folder_id IS NULL OR s.folder_id NOT IN (SELECT id FROM folders))");
                    } else {
                        conditions.add("s.folder_id IN (" + CollectionsKt.joinToString$default(list3, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ChatRepository$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatRepository.querySessionsMeta$lambda$12((String) obj);
                            }
                        }, 30, null) + ")");
                        Boxing.boxBoolean(args.addAll(list3));
                    }
                }
                List<String> list4 = list;
                if (!(list4 == null || list4.isEmpty())) {
                    conditions.add("s.id IN (" + CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ChatRepository$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatRepository.querySessionsMeta$lambda$13((String) obj);
                        }
                    }, 30, null) + ")");
                    args.addAll(list);
                }
                if (startMs != null) {
                    conditions.add("s.updated_at >= ?");
                    args.add(startMs);
                }
                if (endMs != null) {
                    conditions.add("s.updated_at <= ?");
                    args.add(endMs);
                }
                List<String> list5 = list2;
                if (!(list5 == null || list5.isEmpty())) {
                    for (String kw : list2) {
                        String pat = "%" + kw + "%";
                        conditions.add("(s.title LIKE ? OR EXISTS (SELECT 1 FROM messages m WHERE m.session_id = s.id AND m.parts_json LIKE ?))");
                        args.add(pat);
                        args.add(pat);
                    }
                }
                String where = conditions.isEmpty() ? "" : "WHERE " + CollectionsKt.joinToString$default(conditions, " AND ", null, null, 0, null, null, 62, null);
                String where2 = StringsKt.trimIndent("\n            SELECT s.id, s.title,\n                   (SELECT m2.parts_json FROM messages m2\n                    WHERE m2.session_id = s.id AND m2.role = 'user'\n                    ORDER BY m2.sort_order ASC LIMIT 1) AS first_user_msg,\n                   s.source, s.created_at, s.updated_at,\n                   (SELECT COUNT(*) FROM messages m3 WHERE m3.session_id = s.id) AS msg_count,\n                   s.folder_id, s.category\n            FROM sessions s\n            " + where + "\n            ORDER BY s.updated_at DESC\n            LIMIT ?\n        ");
                args.add(Boxing.boxInt(limit));
                ChatDao chatDao = this.dao;
                List $this$toTypedArray$iv = args;
                z = false;
                SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery(where2, $this$toTypedArray$iv.toArray(new Object[0]));
                c15181.L$0 = this;
                z2 = true;
                c15181.label = 1;
                objRunSessionsMetaQuery = chatDao.runSessionsMetaQuery(simpleSQLiteQuery, c15181);
                if (objRunSessionsMetaQuery == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatRepository = this;
                break;
                break;
            case 1:
                chatRepository = (ChatRepository) c15181.L$0;
                ResultKt.throwOnFailure($result);
                objRunSessionsMetaQuery = $result;
                z2 = true;
                z = false;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable rows = (List) objRunSessionsMetaQuery;
        Iterable $this$map$iv = rows;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SessionMetaRow r = (SessionMetaRow) item$iv$iv;
            String it2 = r.getFirstUserMsg();
            String strTake = null;
            if (it2 != null && (it = chatRepository.extractTextForOffload(it2)) != null) {
                if (!(!StringsKt.isBlank(it) ? z2 : z)) {
                    it = null;
                }
                if (it != null) {
                    strTake = StringsKt.take(it, 60);
                }
            }
            String preview = strTake;
            destination$iv$iv.add(new SessionMeta(r.getId(), r.getTitle(), preview, r.getSource(), r.getCreatedAt(), r.getUpdatedAt(), r.getMsgCount(), r.getFolderId(), r.getCategory()));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence querySessionsMeta$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence querySessionsMeta$lambda$13(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object searchMessages(List<String> list, List<String> list2, int limit, Long startMs, Long endMs, Continuation<? super List<MessageSearchMatch>> continuation) {
        C15191 c15191;
        ChatRepository chatRepository;
        List<String> list3;
        Object objRunMessageSearchQuery;
        int limit2;
        if (continuation instanceof C15191) {
            c15191 = (C15191) continuation;
            if ((c15191.label & Integer.MIN_VALUE) != 0) {
                c15191.label -= Integer.MIN_VALUE;
            } else {
                c15191 = new C15191(continuation);
            }
        } else {
            c15191 = new C15191(continuation);
        }
        Object $result = c15191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                list3 = list2;
                if (list3.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                List conditions = new ArrayList();
                List args = new ArrayList();
                for (String kw : list3) {
                    conditions.add("m.parts_json LIKE ?");
                    args.add("%" + kw + "%");
                }
                List<String> list4 = list;
                if (!(list4 == null || list4.isEmpty())) {
                    conditions.add("m.session_id IN (" + CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ChatRepository$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatRepository.searchMessages$lambda$17((String) obj);
                        }
                    }, 30, null) + ")");
                    args.addAll(list);
                }
                if (startMs != null) {
                    conditions.add("m.created_at >= ?");
                    args.add(startMs);
                }
                if (endMs != null) {
                    conditions.add("m.created_at <= ?");
                    args.add(endMs);
                }
                String where = CollectionsKt.joinToString$default(conditions, " AND ", null, null, 0, null, null, 62, null);
                String where2 = StringsKt.trimIndent("\n            SELECT m.session_id, m.id, m.role, m.created_at, m.parts_json\n            FROM messages m\n            WHERE " + where + "\n            ORDER BY m.created_at DESC\n            LIMIT ?\n        ");
                args.add(Boxing.boxInt(limit * 3));
                ChatDao chatDao = chatRepository.dao;
                List $this$toTypedArray$iv = args;
                SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery(where2, $this$toTypedArray$iv.toArray(new Object[0]));
                c15191.L$0 = chatRepository;
                c15191.L$1 = list3;
                c15191.I$0 = limit;
                c15191.label = 1;
                objRunMessageSearchQuery = chatDao.runMessageSearchQuery(simpleSQLiteQuery, c15191);
                if (objRunMessageSearchQuery == coroutine_suspended) {
                    return coroutine_suspended;
                }
                limit2 = limit;
                break;
                break;
            case 1:
                limit2 = c15191.I$0;
                list3 = (List) c15191.L$1;
                chatRepository = (ChatRepository) c15191.L$0;
                ResultKt.throwOnFailure($result);
                objRunMessageSearchQuery = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<MessageSearchRow> rows = (List) objRunMessageSearchQuery;
        List out = new ArrayList();
        for (MessageSearchRow r : rows) {
            String text = chatRepository.extractTextForOffload(r.getPartsJson());
            if (!StringsKt.isBlank(text)) {
                String snip = chatRepository.keywordSnippet(text, list3, 600);
                if (!StringsKt.isBlank(snip)) {
                    C15191 c15192 = c15191;
                    out.add(new MessageSearchMatch(r.getSessionId(), r.getId(), r.getRole(), r.getCreatedAt(), snip));
                    if (out.size() >= limit2) {
                        return out;
                    }
                    c15191 = c15192;
                }
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence searchMessages$lambda$17(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x010a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0111  */
    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r26v2 */
    public final Object loadMessagePage(String sessionId, int offset, int limit, int i, Long startMs, Long endMs, boolean includeTools, Continuation<? super List<MessagePageItem>> continuation) {
        C15131 c15131;
        ChatRepository chatRepository;
        int maxChars;
        Object objLoadMessagesPageInRange;
        boolean includeTools2;
        Object objLoadMessagesPage;
        Iterable rows;
        Collection destination$iv$iv;
        MessageEntity e;
        String text;
        Object messagePageItem;
        Pair<List<OffloadToolUse>, List<OffloadToolResult>> pairDecodeToolParts$app_githubDebug;
        boolean z;
        List<OffloadToolUse> listEmptyList;
        ?? EmptyList;
        if (continuation instanceof C15131) {
            c15131 = (C15131) continuation;
            if ((c15131.label & Integer.MIN_VALUE) != 0) {
                c15131.label -= Integer.MIN_VALUE;
            } else {
                c15131 = new C15131(continuation);
            }
        } else {
            c15131 = new C15131(continuation);
        }
        Object $result = c15131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15131.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatRepository = this;
                maxChars = i;
                if (startMs == null && endMs == null) {
                    ChatDao chatDao = chatRepository.dao;
                    c15131.L$0 = chatRepository;
                    c15131.I$0 = maxChars;
                    c15131.Z$0 = includeTools;
                    c15131.label = 1;
                    objLoadMessagesPage = chatDao.loadMessagesPage(sessionId, offset, limit, c15131);
                    if (objLoadMessagesPage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    includeTools2 = includeTools;
                    rows = (List) objLoadMessagesPage;
                    Iterable $this$forEach$iv$iv$iv = rows;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                        e = (MessageEntity) element$iv$iv;
                        text = chatRepository.extractTextForOffload(e.getPartsJson());
                        messagePageItem = null;
                        if (StringsKt.isBlank(text)) {
                            c15131 = c15131;
                        } else {
                            if (includeTools2) {
                                pairDecodeToolParts$app_githubDebug = INSTANCE.decodeToolParts$app_githubDebug(e.getPartsJson());
                            } else {
                                pairDecodeToolParts$app_githubDebug = null;
                            }
                            String id = e.getId();
                            String role = e.getRole();
                            long createdAt = e.getCreatedAt();
                            String strTake = StringsKt.take(text, maxChars);
                            if (text.length() > maxChars) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (pairDecodeToolParts$app_githubDebug != null) {
                                listEmptyList = pairDecodeToolParts$app_githubDebug.getFirst();
                            } else {
                                listEmptyList = null;
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List<OffloadToolUse> list = listEmptyList;
                            if (pairDecodeToolParts$app_githubDebug != null) {
                            }
                            if (messagePageItem == null) {
                                EmptyList = CollectionsKt.emptyList();
                            } else {
                                EmptyList = messagePageItem;
                            }
                            messagePageItem = new MessagePageItem(id, role, createdAt, strTake, z, list, EmptyList);
                        }
                        if (messagePageItem != null) {
                            Object it$iv$iv = messagePageItem;
                            destination$iv$iv.add(it$iv$iv);
                        }
                        c15131 = c15131;
                    }
                    return (List) destination$iv$iv;
                }
                ChatDao chatDao2 = chatRepository.dao;
                c15131.L$0 = chatRepository;
                c15131.I$0 = maxChars;
                c15131.Z$0 = includeTools;
                c15131.label = 2;
                objLoadMessagesPageInRange = chatDao2.loadMessagesPageInRange(sessionId, offset, limit, startMs, endMs, c15131);
                if (objLoadMessagesPageInRange == coroutine_suspended) {
                    return coroutine_suspended;
                }
                includeTools2 = includeTools;
                rows = (List) objLoadMessagesPageInRange;
                Iterable $this$forEach$iv$iv$iv2 = rows;
                destination$iv$iv = new ArrayList();
                while (r13.hasNext()) {
                    e = (MessageEntity) element$iv$iv;
                    text = chatRepository.extractTextForOffload(e.getPartsJson());
                    messagePageItem = null;
                    if (StringsKt.isBlank(text)) {
                        c15131 = c15131;
                    } else {
                        if (includeTools2) {
                            pairDecodeToolParts$app_githubDebug = INSTANCE.decodeToolParts$app_githubDebug(e.getPartsJson());
                        } else {
                            pairDecodeToolParts$app_githubDebug = null;
                        }
                        String id2 = e.getId();
                        String role2 = e.getRole();
                        long createdAt2 = e.getCreatedAt();
                        String strTake2 = StringsKt.take(text, maxChars);
                        if (text.length() > maxChars) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (pairDecodeToolParts$app_githubDebug != null) {
                            listEmptyList = pairDecodeToolParts$app_githubDebug.getFirst();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List<OffloadToolUse> list2 = listEmptyList;
                        messagePageItem = pairDecodeToolParts$app_githubDebug != null ? (List) pairDecodeToolParts$app_githubDebug.getSecond() : null;
                        if (messagePageItem == null) {
                            EmptyList = CollectionsKt.emptyList();
                        } else {
                            EmptyList = messagePageItem;
                        }
                        messagePageItem = new MessagePageItem(id2, role2, createdAt2, strTake2, z, list2, EmptyList);
                    }
                    if (messagePageItem != null) {
                        Object it$iv$iv2 = messagePageItem;
                        destination$iv$iv.add(it$iv$iv2);
                    }
                    c15131 = c15131;
                }
                return (List) destination$iv$iv;
            case 1:
                includeTools2 = c15131.Z$0;
                int maxChars2 = c15131.I$0;
                chatRepository = (ChatRepository) c15131.L$0;
                ResultKt.throwOnFailure($result);
                maxChars = maxChars2;
                objLoadMessagesPage = $result;
                rows = (List) objLoadMessagesPage;
                Iterable $this$forEach$iv$iv$iv3 = rows;
                destination$iv$iv = new ArrayList();
                while (r13.hasNext()) {
                    e = (MessageEntity) element$iv$iv;
                    text = chatRepository.extractTextForOffload(e.getPartsJson());
                    messagePageItem = null;
                    if (StringsKt.isBlank(text)) {
                        c15131 = c15131;
                    } else {
                        if (includeTools2) {
                            pairDecodeToolParts$app_githubDebug = INSTANCE.decodeToolParts$app_githubDebug(e.getPartsJson());
                        } else {
                            pairDecodeToolParts$app_githubDebug = null;
                        }
                        String id3 = e.getId();
                        String role3 = e.getRole();
                        long createdAt3 = e.getCreatedAt();
                        String strTake3 = StringsKt.take(text, maxChars);
                        if (text.length() > maxChars) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (pairDecodeToolParts$app_githubDebug != null) {
                            listEmptyList = pairDecodeToolParts$app_githubDebug.getFirst();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List<OffloadToolUse> list3 = listEmptyList;
                        if (pairDecodeToolParts$app_githubDebug != null) {
                        }
                        if (messagePageItem == null) {
                            EmptyList = CollectionsKt.emptyList();
                        } else {
                            EmptyList = messagePageItem;
                        }
                        messagePageItem = new MessagePageItem(id3, role3, createdAt3, strTake3, z, list3, EmptyList);
                    }
                    if (messagePageItem != null) {
                        Object it$iv$iv3 = messagePageItem;
                        destination$iv$iv.add(it$iv$iv3);
                    }
                    c15131 = c15131;
                }
                return (List) destination$iv$iv;
            case 2:
                includeTools2 = c15131.Z$0;
                int maxChars3 = c15131.I$0;
                chatRepository = (ChatRepository) c15131.L$0;
                ResultKt.throwOnFailure($result);
                maxChars = maxChars3;
                objLoadMessagesPageInRange = $result;
                rows = (List) objLoadMessagesPageInRange;
                Iterable $this$forEach$iv$iv$iv4 = rows;
                destination$iv$iv = new ArrayList();
                while (r13.hasNext()) {
                    e = (MessageEntity) element$iv$iv;
                    text = chatRepository.extractTextForOffload(e.getPartsJson());
                    messagePageItem = null;
                    if (StringsKt.isBlank(text)) {
                        c15131 = c15131;
                    } else {
                        if (includeTools2) {
                            pairDecodeToolParts$app_githubDebug = INSTANCE.decodeToolParts$app_githubDebug(e.getPartsJson());
                        } else {
                            pairDecodeToolParts$app_githubDebug = null;
                        }
                        String id4 = e.getId();
                        String role4 = e.getRole();
                        long createdAt4 = e.getCreatedAt();
                        String strTake4 = StringsKt.take(text, maxChars);
                        if (text.length() > maxChars) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (pairDecodeToolParts$app_githubDebug != null) {
                            listEmptyList = pairDecodeToolParts$app_githubDebug.getFirst();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List<OffloadToolUse> list4 = listEmptyList;
                        if (pairDecodeToolParts$app_githubDebug != null) {
                        }
                        if (messagePageItem == null) {
                            EmptyList = CollectionsKt.emptyList();
                        } else {
                            EmptyList = messagePageItem;
                        }
                        messagePageItem = new MessagePageItem(id4, role4, createdAt4, strTake4, z, list4, EmptyList);
                    }
                    if (messagePageItem != null) {
                        Object it$iv$iv4 = messagePageItem;
                        destination$iv$iv.add(it$iv$iv4);
                    }
                    c15131 = c15131;
                }
                return (List) destination$iv$iv;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object messageCount(String sessionId, Continuation<? super Integer> continuation) {
        return this.dao.messageCountForSession(sessionId, continuation);
    }

    public final Object messageCountInRange(String sessionId, Long startMs, Long endMs, Continuation<? super Integer> continuation) {
        if (startMs == null && endMs == null) {
            return this.dao.messageCountForSession(sessionId, continuation);
        }
        return this.dao.messageCountForSessionInRange(sessionId, startMs, endMs, continuation);
    }

    public final Object loadMessagePageRaw(String sessionId, int offset, int limit, Continuation<? super List<MessageEntity>> continuation) {
        return this.dao.loadMessagesPage(sessionId, offset, limit, continuation);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String extractTextForOffload(String partsJson) {
        String strOptString;
        JSONObject it;
        JSONObject it2;
        try {
            JSONArray arr = new JSONArray(partsJson);
            List texts = new ArrayList();
            boolean hasMedia = false;
            List toolUses = new ArrayList();
            List toolResults = new ArrayList();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null && (strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY)) != null) {
                    switch (strOptString.hashCode()) {
                        case -1140106033:
                            if (strOptString.equals("toolUse") && (it = o.optJSONObject("value")) != null) {
                                toolUses.add(it);
                            }
                            break;
                        case -900786673:
                            if (strOptString.equals("mediaRef")) {
                                hasMedia = true;
                            }
                            break;
                        case -395736107:
                            if (strOptString.equals("toolResult") && (it2 = o.optJSONObject("value")) != null) {
                                toolResults.add(it2);
                            }
                            break;
                        case 3556653:
                            if (strOptString.equals("text")) {
                                String v = o.optString("value", "");
                                Intrinsics.checkNotNull(v);
                                if (!StringsKt.isBlank(v)) {
                                    texts.add(INSTANCE.stripSystemReminders$app_githubDebug(v));
                                }
                            }
                            break;
                    }
                }
            }
            if (!texts.isEmpty()) {
                return CollectionsKt.joinToString$default(texts, StringUtils.LF, null, null, 0, null, null, 62, null);
            }
            if (hasMedia) {
                return "[Image]";
            }
            if (toolUses.isEmpty()) {
                return !toolResults.isEmpty() ? CollectionsKt.joinToString$default(toolResults, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ChatRepository$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatRepository.extractTextForOffload$lambda$22((JSONObject) obj);
                    }
                }, 30, null) : "";
            }
            return CollectionsKt.joinToString$default(toolUses, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.ChatRepository$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatRepository.extractTextForOffload$lambda$21((JSONObject) obj);
                }
            }, 30, null);
        } catch (Exception e) {
            return INSTANCE.stripSystemReminders$app_githubDebug(partsJson);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence extractTextForOffload$lambda$21(JSONObject tu) {
        Intrinsics.checkNotNullParameter(tu, "tu");
        String title = tu.optString(HintConstants.AUTOFILL_HINT_NAME, "tool");
        String toolTitle = "";
        String inp = tu.optString("input", "");
        try {
            toolTitle = new JSONObject(inp).optString(DshToolRegistry.TITLE, "");
        } catch (Exception e) {
        }
        Intrinsics.checkNotNull(toolTitle);
        if (!StringsKt.isBlank(toolTitle)) {
            return StringsKt.take(toolTitle, 100);
        }
        Intrinsics.checkNotNull(title);
        return title;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence extractTextForOffload$lambda$22(JSONObject tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        String strOptString = tr.optString("output", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String output = StringsKt.take(strOptString, 200);
        return "[Tool result: " + output + "]";
    }

    private final String keywordSnippet(String text, List<String> keywords, int maxLength) {
        if (text.length() == 0) {
            return "";
        }
        String lower = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        int earliest = text.length();
        for (String kw : keywords) {
            String lowerCase = kw.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int pos = StringsKt.indexOf$default((CharSequence) lower, lowerCase, 0, false, 6, (Object) null);
            if (pos >= 0 && pos < earliest) {
                earliest = pos;
            }
        }
        if (earliest == text.length()) {
            return StringsKt.take(text, maxLength);
        }
        int half = maxLength / 2;
        int start = RangesKt.coerceAtLeast(earliest - half, 0);
        int end = RangesKt.coerceAtMost(start + maxLength, text.length());
        String s = text.substring(start, end);
        Intrinsics.checkNotNullExpressionValue(s, "substring(...)");
        if (start > 0) {
            s = ToolTextTail.ELLIPSIS + s;
        }
        if (end < text.length()) {
            return s + ToolTextTail.ELLIPSIS;
        }
        return s;
    }

    /* JADX INFO: compiled from: ChatRepository.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001fJ-\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00120!2\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b$J\u0015\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005H\u0000¢\u0006\u0002\b,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$Companion;", "", "<init>", "()V", "ERROR_CARRIER_PARTS_JSON", "", "MAX_TURN_ERROR_SCAN", "", "errorTargetStep", "Lcom/openminis/app/data/repository/ChatRepository$Companion$ErrorTargetStep;", InterfacesKt.DESCRIBED_ROLE, "partsJson", "errorTargetStep$app_githubDebug", "isTurnStartingUserParts", "", "isTurnStartingUserParts$app_githubDebug", "currentTurnErrorRowId", "rowsNewestFirst", "", "Lcom/openminis/app/data/db/MessageHeadRow;", "currentTurnErrorRowId$app_githubDebug", "isEmptyAssistantCarrier", "isEmptyAssistantCarrier$app_githubDebug", "cleanPreview", "raw", "summarizeToolUse", "value", "Lorg/json/JSONObject;", "extractTextPreview", "extractTextPreview$app_githubDebug", "stripSystemReminders", "stripSystemReminders$app_githubDebug", "decodeToolParts", "Lkotlin/Pair;", "Lcom/openminis/app/data/repository/OffloadToolUse;", "Lcom/openminis/app/data/repository/OffloadToolResult;", "decodeToolParts$app_githubDebug", "SNIPPET_MAX", "MESSAGE_TEXT_MAX", "MESSAGE_TEXT_MAX_FULL", "LOAD_PAGE_SIZE", "MAX_MESSAGE_PARTS_JSON_LENGTH", "buildTruncatedPartsJson", "original", "buildTruncatedPartsJson$app_githubDebug", "ErrorTargetStep", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ChatRepository.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ErrorTargetStep.values().length];
                try {
                    iArr[ErrorTargetStep.TARGET.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ErrorTargetStep.TURN_START.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ErrorTargetStep.SKIP.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: compiled from: ChatRepository.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/repository/ChatRepository$Companion$ErrorTargetStep;", "", "<init>", "(Ljava/lang/String;I)V", "TARGET", "TURN_START", "SKIP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum ErrorTargetStep {
            TARGET,
            TURN_START,
            SKIP;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

            public static EnumEntries<ErrorTargetStep> getEntries() {
                return $ENTRIES;
            }
        }

        public final ErrorTargetStep errorTargetStep$app_githubDebug(String role, String partsJson) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(partsJson, "partsJson");
            if (Intrinsics.areEqual(role, "assistant")) {
                return ErrorTargetStep.TARGET;
            }
            if (Intrinsics.areEqual(role, "user") && isTurnStartingUserParts$app_githubDebug(partsJson)) {
                return ErrorTargetStep.TURN_START;
            }
            return ErrorTargetStep.SKIP;
        }

        public final boolean isTurnStartingUserParts$app_githubDebug(String partsJson) {
            Object objM13175constructorimpl;
            String type;
            Intrinsics.checkNotNullParameter(partsJson, "partsJson");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(partsJson));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONArray arr = (JSONArray) objM13175constructorimpl;
            if (arr == null) {
                return true;
            }
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = arr.optJSONObject(i);
                if (jSONObjectOptJSONObject == null || (type = jSONObjectOptJSONObject.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY)) == null || !Intrinsics.areEqual(type, "toolResult")) {
                    return true;
                }
            }
            return false;
        }

        public final String currentTurnErrorRowId$app_githubDebug(List<MessageHeadRow> rowsNewestFirst) {
            Intrinsics.checkNotNullParameter(rowsNewestFirst, "rowsNewestFirst");
            for (MessageHeadRow row : rowsNewestFirst) {
                switch (WhenMappings.$EnumSwitchMapping$0[errorTargetStep$app_githubDebug(row.getRole(), row.getPartsJson()).ordinal()]) {
                    case 1:
                        return row.getId();
                    case 2:
                        return null;
                    case 3:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            return null;
        }

        public final boolean isEmptyAssistantCarrier$app_githubDebug(String role, String partsJson) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(partsJson, "partsJson");
            return Intrinsics.areEqual(role, "assistant") && Intrinsics.areEqual(StringsKt.trim((CharSequence) partsJson).toString(), "[]");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String cleanPreview(String raw) {
            return StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s{2,}").replace(new Regex("!\\[([^]]*)]\\([^)]+\\)").replace(new Regex("\\[([^]]+)]\\([^)]+\\)").replace(new Regex("^>\\s?", RegexOption.MULTILINE).replace(new Regex("^\\s*\\d+\\.\\s", RegexOption.MULTILINE).replace(new Regex("^\\s*[-*+]\\s", RegexOption.MULTILINE).replace(new Regex("`{1,3}").replace(new Regex("~~").replace(new Regex("\\*{1,3}|_{1,3}").replace(new Regex("#{1,6}\\s").replace(new Regex("[\r\n]+").replace(InlineHtmlTags.INSTANCE.stripForPreview(InternalTags.INSTANCE.stripForPreview(raw)), StringUtils.SPACE), ""), ""), ""), ""), ""), ""), ""), "$1"), "$1"), StringUtils.SPACE)).toString(), 100);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final String summarizeToolUse(JSONObject value) {
            JSONObject jSONObject;
            String it;
            String it2;
            String it3;
            String it4;
            String it5;
            String toolName = value.optString(HintConstants.AUTOFILL_HINT_NAME, "");
            String strOptString = value.optString("description", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String description = StringsKt.trim((CharSequence) strOptString).toString();
            try {
                Object raw = value.opt("input");
                jSONObject = raw instanceof JSONObject ? (JSONObject) raw : (!(raw instanceof String) || StringsKt.isBlank((CharSequence) raw)) ? new JSONObject() : new JSONObject((String) raw);
            } catch (Exception e) {
                jSONObject = new JSONObject();
            }
            JSONObject input = jSONObject;
            String title = summarizeToolUse$str(input, DshToolRegistry.TITLE);
            if (title == null) {
                title = description.length() > 0 ? description : null;
            }
            if (title != null) {
                return summarizeToolUse$cap$default(cleanPreview(title), 0, 2, null);
            }
            if (toolName != null) {
                switch (toolName.hashCode()) {
                    case -2146983076:
                        if (toolName.equals(FileWriteTool.NAME) && (it = summarizeToolUse$str(input, "path")) != null) {
                            return summarizeToolUse$cap$default(ChatRepository.INSTANCE.cleanPreview("Writing " + it), 0, 2, null);
                        }
                        break;
                    case -1316733203:
                        if (toolName.equals(FileEditTool.NAME) && (it2 = summarizeToolUse$str(input, "path")) != null) {
                            return summarizeToolUse$cap$default(ChatRepository.INSTANCE.cleanPreview("Editing " + it2), 0, 2, null);
                        }
                        break;
                    case -1316345223:
                        if (toolName.equals(FileReadTool.NAME) && (it3 = summarizeToolUse$str(input, "path")) != null) {
                            return summarizeToolUse$cap$default(ChatRepository.INSTANCE.cleanPreview("Reading " + it3), 0, 2, null);
                        }
                        break;
                    case -774747152:
                        if (toolName.equals(BrowserUseTool.NAME)) {
                            String action = summarizeToolUse$str(input, "action");
                            if (action == null) {
                                action = "browse";
                            }
                            String url = summarizeToolUse$str(input, ImagesContract.URL);
                            return url != null ? summarizeToolUse$cap$default(cleanPreview(action + StringUtils.SPACE + url), 0, 2, null) : summarizeToolUse$cap$default(cleanPreview("browser_use " + action), 0, 2, null);
                        }
                        break;
                    case -586888090:
                        if (toolName.equals(PrefilledToolCall.SHELL_TOOL) && (it4 = summarizeToolUse$str(input, DshToolRegistry.COMMAND_TOOL)) != null) {
                            return summarizeToolUse$cap$default(ChatRepository.INSTANCE.cleanPreview("$ " + it4), 0, 2, null);
                        }
                        break;
                    case 1036383009:
                        if (toolName.equals("memory_write") && (it5 = summarizeToolUse$str(input, "content")) != null) {
                            return summarizeToolUse$cap$default(ChatRepository.INSTANCE.cleanPreview("memory_write: " + it5), 0, 2, null);
                        }
                        break;
                    case 1985418008:
                        if (toolName.equals("memory_get")) {
                            JSONArray arr = input.optJSONArray("keywords");
                            if (arr != null && arr.length() > 0) {
                                StringBuilder $this$summarizeToolUse_u24lambda_u247 = new StringBuilder();
                                int length = arr.length();
                                for (int i = 0; i < length; i++) {
                                    if (i > 0) {
                                        $this$summarizeToolUse_u24lambda_u247.append(ReadableCore.listSeparatorKey);
                                    }
                                    $this$summarizeToolUse_u24lambda_u247.append(arr.optString(i));
                                }
                                String joined = $this$summarizeToolUse_u24lambda_u247.toString();
                                if (!StringsKt.isBlank(joined)) {
                                    return summarizeToolUse$cap$default(cleanPreview("memory_get: " + joined), 0, 2, null);
                                }
                            }
                            String it6 = summarizeToolUse$str(input, "keywords");
                            if (it6 != null) {
                                return summarizeToolUse$cap$default(ChatRepository.INSTANCE.cleanPreview("memory_get: " + it6), 0, 2, null);
                            }
                        }
                        break;
                }
            }
            String str = toolName;
            if (StringsKt.isBlank(str)) {
                str = "tool";
            }
            return summarizeToolUse$cap$default("🔧 " + ((Object) str), 0, 2, null);
        }

        private static final String summarizeToolUse$str(JSONObject input, String key) {
            String strOptString = input.optString(key, "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String v = StringsKt.trim((CharSequence) strOptString).toString();
            if (v.length() == 0) {
                return null;
            }
            return v;
        }

        static /* synthetic */ String summarizeToolUse$cap$default(String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 100;
            }
            return summarizeToolUse$cap(str, i);
        }

        private static final String summarizeToolUse$cap(String s, int n) {
            if (s.length() <= n) {
                return s;
            }
            String strSubstring = s.substring(0, n);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + ToolTextTail.ELLIPSIS;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final String extractTextPreview$app_githubDebug(String partsJson) {
            JSONObject v;
            Intrinsics.checkNotNullParameter(partsJson, "partsJson");
            try {
                JSONArray array = new JSONArray(partsJson);
                boolean hasMedia = false;
                JSONObject lastToolUse = null;
                int length = array.length();
                for (int i = 0; i < length; i++) {
                    JSONObject obj = array.getJSONObject(i);
                    String type = obj.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    if (type != null) {
                        switch (type.hashCode()) {
                            case -1140106033:
                                if (type.equals("toolUse") && (v = obj.optJSONObject("value")) != null) {
                                    lastToolUse = v;
                                }
                                break;
                            case -900786673:
                                if (type.equals("mediaRef")) {
                                    hasMedia = true;
                                }
                                break;
                            case 3556653:
                                if (type.equals("text")) {
                                    String text = obj.optString("value", "");
                                    Intrinsics.checkNotNull(text);
                                    if (StringsKt.isBlank(text)) {
                                        continue;
                                    } else {
                                        AgentCallback cb = AgentCallback.INSTANCE.parse(text);
                                        if (cb != null) {
                                            return AgentCallbackLabels.INSTANCE.previewLine(cb);
                                        }
                                        String it = InternalTags.INSTANCE.scheduledPreviewLine(text, AgentCallbackLabels.INSTANCE.getScheduled(), new ChatRepository$Companion$extractTextPreview$2(this));
                                        if (it != null) {
                                            return StringsKt.take(it, 100);
                                        }
                                        String cleaned = cleanPreview(text);
                                        if (!(cleaned.length() == 0)) {
                                            return cleaned;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                                break;
                        }
                    }
                }
                if (hasMedia) {
                    return "[Image]";
                }
                if (lastToolUse != null) {
                    return summarizeToolUse(lastToolUse);
                }
                return null;
            } catch (Exception e) {
                if (StringsKt.isBlank(partsJson)) {
                    return null;
                }
                return cleanPreview(partsJson);
            }
        }

        public final String stripSystemReminders$app_githubDebug(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            return InternalTags.INSTANCE.stripSystemReminders(raw);
        }

        public final Pair<List<OffloadToolUse>, List<OffloadToolResult>> decodeToolParts$app_githubDebug(String partsJson) {
            JSONObject v;
            Intrinsics.checkNotNullParameter(partsJson, "partsJson");
            List uses = new ArrayList();
            List results = new ArrayList();
            try {
                JSONArray arr = new JSONArray(partsJson);
                int length = arr.length();
                for (int i = 0; i < length; i++) {
                    JSONObject o = arr.optJSONObject(i);
                    if (o != null && (v = o.optJSONObject("value")) != null) {
                        String strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                        if (Intrinsics.areEqual(strOptString, "toolUse")) {
                            String strOptString2 = v.optString("toolUseId");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            String strOptString3 = v.optString(HintConstants.AUTOFILL_HINT_NAME);
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            String strOptString4 = v.optString("input");
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            uses.add(new OffloadToolUse(strOptString2, strOptString3, strOptString4));
                        } else if (Intrinsics.areEqual(strOptString, "toolResult")) {
                            String strOptString5 = v.optString("toolUseId");
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            boolean zOptBoolean = v.optBoolean("success");
                            String strOptString6 = v.optString("output");
                            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                            results.add(new OffloadToolResult(strOptString5, zOptBoolean, strOptString6));
                        }
                    }
                }
                return TuplesKt.to(uses, results);
            } catch (Exception e) {
                return TuplesKt.to(uses, results);
            }
        }

        public final String buildTruncatedPartsJson$app_githubDebug(String original) throws JSONException {
            Intrinsics.checkNotNullParameter(original, "original");
            String keep = StringsKt.take(original, ChatRepository.MAX_MESSAGE_PARTS_JSON_LENGTH);
            String marker = "\n\n[Content truncated at 500 KB — original length " + original.length() + " chars]";
            String combined = keep + marker;
            JSONObject textObj = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("value", combined);
            String string = new JSONArray().put(textObj).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }
}
