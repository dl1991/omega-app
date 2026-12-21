package com.openminis.app.sandbox.offload;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.SubAgentTermination;
import com.openminis.app.agent.jobs.SubAgentTerminationRules;
import com.openminis.app.agent.jobs.SubAgentTerminationStore;
import com.openminis.app.agent.jobs.SubAgentToolSnapshot;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.MessagePageItem;
import com.openminis.app.data.repository.MessageSearchMatch;
import com.openminis.app.data.repository.OffloadToolResult;
import com.openminis.app.data.repository.OffloadToolUse;
import com.openminis.app.data.repository.SessionMeta;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012&\b\u0002\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J \u0010&\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002J\u0010\u0010)\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0019\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u00100J\u0019\u00101\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u00100J\u0010\u00102\u001a\u0002032\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J*\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u0002072\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u00108\u001a\u00020\u0007H\u0002J \u00109\u001a\u0002072\u0006\u00105\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006;"}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "repo", "Lcom/openminis/app/data/repository/ChatRepository;", "isRunning", "Lkotlin/Function1;", "", "", "hasLiveJob", "titleRegenerator", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/openminis/app/data/repository/ChatRepository;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "cmdList", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "cmdSearch", "cmdMessages", "cmdStatus", "cmdUpdate", "snapshot", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Snapshot;", "session", "Lcom/openminis/app/data/db/ChatSessionEntity;", "(Lcom/openminis/app/data/db/ChatSessionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performUpdate", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Outcome;", "id", "req", "Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Request;", "(Ljava/lang/String;Lcom/openminis/app/sandbox/offload/SessionsUpdateRules$Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFail", "code", NotificationCompat.CATEGORY_MESSAGE, "cmdGroups", "parseIds", "", "parseKeywords", "parseDate", "", "raw", "(Ljava/lang/String;)Ljava/lang/Long;", "parseEndDate", "parseLimit", "", "emit", "action", "data", "Lorg/json/JSONObject;", "timestamp", "errorEnvelope", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionsOffloadHandler implements NativeOffloadHandler {
    private static final SimpleDateFormat DATE_FMT;
    private static final int DEFAULT_LIMIT = 50;
    private static final int EXIT_INVALID_ARGS = 2;
    private static final String HELP_TEXT = "omega-sessions-cli - Query historical chat sessions and messages\n\nUSAGE:\n  omega-sessions-cli <command> [options]\n\nCOMMANDS:\n  list      List recent sessions (default: 50, max: 100)\n  search    Search message content across sessions (requires --keywords)\n  messages  Read messages from a specific session (requires --id)\n  status    Get current status of a session (requires --id; sub agents:\n            termination_reason, last_tool_status, last_tool_result,\n            delivery_state, ...)\n  update    Change a session's title, group and/or icon (requires --id)\n  groups    List every group: [{name, session_count}]\n\nOPTIONS:\n  --keywords <words>    Space-separated keywords (AND logic, required for search)\n  --ids <id1,id2,...>   Filter by comma-separated session IDs (list/search)\n  --id <session_id>     Session ID to read messages from (messages/status)\n  --full                (messages only) Return full message text up to 50000 chars\n  --tools               (messages only) Also return each message's tool calls:\n                        tool_calls [{tool_use_id, name, input}] with the full\n                        input JSON (e.g. the exact shell command), and\n                        tool_results [{tool_use_id, success, output}].\n                        Same per-field cap as text (600, or 50000 with --full).\n  --offset <n>          Skip first n messages, 0-based (default: 0)\n  --start <YYYY-MM-DD>  Filter results after this date (inclusive)\n  --end <YYYY-MM-DD>    Filter results before this date (inclusive, end of day)\n  --limit <n>           Max results (default: 50, max: 100)\n  --group <name>        (list only) Only sessions in this group (exact name);\n                        \"\" = only ungrouped sessions\n  --help, -h            Show this help message\n  --compact             Minimize JSON output\n  -q, --quiet           Output only data field\n\nUPDATE OPTIONS:\n  --id <session_id>     Session to change (required)\n  --title <text>        New title (must not be empty)\n  --title-auto          Regenerate the title automatically, like the app's\n                        \"Regenerate Title\" (may also set the icon). Not with --title.\n  --group <name>        Move into the group with exactly this name\n                        (case-sensitive); created if missing. \"\" = ungroup.\n  --icon <icon>         One of: code writing research analysis creative chat\n                        math translation health finance travel education\n                        design productivity support other. \"\" = default icon.\n  At least one of --title / --title-auto / --group / --icon is required;\n  fields not given are left unchanged. data.changed lists the fields whose\n  value actually changed.\n  Errors: invalid_arguments, invalid_icon, session_not_found,\n          not_allowed (sub agent sessions), title_auto_failed.\n\nOUTPUT (update):\n  id, title, group, icon, changed (the fields whose value changed).\n\nOUTPUT (groups):\n  count, groups [{name, session_count}].\n\nOUTPUT (list):\n  Each session includes: session_id, title, group (\"\" = ungrouped), icon\n  (\"\" = default), preview (first user message, 60 chars), source,\n  started_at, last_active, message_count.\n\nOUTPUT (search):\n  Each message includes: session_id, message_id, role, created_at,\n  snippet (up to 600 chars centered on keyword match).\n\nOUTPUT (status):\n  session_id, title, model_name, is_running, last_message, last_tool,\n  updated_at, group, icon; when known: last_tool_status (success|failed|cancelled|running),\n  last_tool_result (one-line summary), parent_session_id. Sub agent sessions\n  also carry termination_reason (running|completed|timeout|tool_error|\n  cancelled|interrupted|model_error), termination_detail, last_tool_name,\n  partial_output_available, closing_attempted, delivery_state\n  (inline|pending|delivered|queued|failed), delivery_detail, ended_at.\n\nOUTPUT (messages):\n  Each message includes: message_id, role, created_at, text (up to 600 chars\n  by default; up to 50000 with --full). Messages longer than the cap carry\n  \"truncated\": true. Response also includes: session_id, offset, limit, full,\n  max_chars, total (total message count). With --tools each message also\n  has tool_calls / tool_results (input_truncated / output_truncated when cut)\n  and the response carries \"tools\": true.\n\nWORKFLOW:\n  1. Use 'list' or 'list --keywords <topic>' to find relevant sessions\n  2. Use 'search --keywords <terms>' to find specific messages\n  3. Use 'messages --id <session_id>' to read a conversation\n  4. Use --offset to paginate through long conversations\n\nEXAMPLES:\n  omega-sessions-cli list\n  omega-sessions-cli list --limit 10\n  omega-sessions-cli list --keywords python flask\n  omega-sessions-cli list --start 2025-01-01 --end 2025-03-31\n  omega-sessions-cli search --keywords \"API error\" --limit 20\n  omega-sessions-cli search --keywords deploy --ids abc123,def456\n  omega-sessions-cli messages --id <session_id>\n  omega-sessions-cli messages --id <session_id> --full\n  omega-sessions-cli messages --id <session_id> --tools --full\n  omega-sessions-cli messages --id <session_id> --offset 20 --limit 10\n  omega-sessions-cli status --id <session_id>\n  omega-sessions-cli list --group \"Project A\"\n  omega-sessions-cli groups\n  omega-sessions-cli update --id <session_id> --title \"新标题\" --group \"项目A\" --icon \"code\"\n  omega-sessions-cli update --id <session_id> --group \"\"\n  omega-sessions-cli update --id <session_id> --icon \"\"\n";
    private static final int MAX_LIMIT = 100;
    private static final String TAG = "SessionsOffload";
    private static final long TITLE_AUTO_TIMEOUT_MS = 60000;
    private static final String TOOL_NAME = "minis-sessions-cli";
    private final Function1<String, Boolean> hasLiveJob;
    private final Function1<String, Boolean> isRunning;
    private final ChatRepository repo;
    private final Function2<String, Continuation<? super Boolean>, Object> titleRegenerator;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.SessionsOffloadHandler$performUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionsOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler", f = "SessionsOffloadHandler.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16}, l = {351, 357, 363, 366, 374, 379, 381, 382, 384, 393, 396, 396, 399, 401, 402, 405, 406}, m = "performUpdate", n = {"this", "id", "req", "fail", "this", "id", "req", "fail", "this", "id", "req", "fail", "before", "this", "id", "req", "fail", "before", "this", "id", "req", "fail", "before", "this", "id", "req", "fail", "before", "this", "id", "req", "fail", "before", "current", "newCategory", "this", "id", "req", "fail", "before", "this", "id", "req", "fail", "before", "this", "id", "fail", "before", HintConstants.AUTOFILL_HINT_NAME, "this", "id", "fail", "before", HintConstants.AUTOFILL_HINT_NAME, "folders", "destination$iv$iv", "this", "id", "fail", "before", HintConstants.AUTOFILL_HINT_NAME, "folders", "destination$iv$iv", "destination$iv$iv", "this", "id", "fail", "before", "this", "id", "fail", "before", "folderId", "this", "id", "fail", "before", "this", "id", "fail", "before", "before"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$10", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C17081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C17081(Continuation<? super C17081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionsOffloadHandler.this.performUpdate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.SessionsOffloadHandler$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionsOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler", f = "SessionsOffloadHandler.kt", i = {0}, l = {TarConstants.XSTAR_PREFIX_OFFSET}, m = "snapshot", n = {"session"}, s = {"L$0"})
    static final class C17091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17091(Continuation<? super C17091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionsOffloadHandler.this.snapshot(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SessionsOffloadHandler(ChatRepository repo, Function1<? super String, Boolean> isRunning, Function1<? super String, Boolean> hasLiveJob, Function2<? super String, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(isRunning, "isRunning");
        Intrinsics.checkNotNullParameter(hasLiveJob, "hasLiveJob");
        this.repo = repo;
        this.isRunning = isRunning;
        this.hasLiveJob = hasLiveJob;
        this.titleRegenerator = function2;
    }

    public /* synthetic */ SessionsOffloadHandler(ChatRepository chatRepository, Function1 function1, Function1 function2, Function2 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatRepository, (i & 2) != 0 ? new Function1() { // from class: com.openminis.app.sandbox.offload.SessionsOffloadHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SessionsOffloadHandler._init_$lambda$0((String) obj));
            }
        } : function1, (i & 4) != 0 ? new Function1() { // from class: com.openminis.app.sandbox.offload.SessionsOffloadHandler$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SessionsOffloadHandler._init_$lambda$2((String) obj));
            }
        } : function2, (i & 8) != 0 ? null : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SessionActivityTracker.INSTANCE.isActive(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(String sid) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        Iterable $this$any$iv = AgentJobRegistry.INSTANCE.list();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            AgentJob it = (AgentJob) element$iv;
            if (Intrinsics.areEqual(it.getRunSessionId(), sid) && it.isActive()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), SetsKt.setOf((Object[]) new String[]{"full", "tools", "title-auto"}));
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(HELP_TEXT, args) + StringUtils.LF);
        }
        String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
        if (sub == null) {
            sub = "list";
        }
        try {
            switch (sub.hashCode()) {
                case -1237460524:
                    if (sub.equals("groups")) {
                        return cmdGroups(args);
                    }
                    break;
                case -906336856:
                    if (sub.equals("search")) {
                        return cmdSearch(args);
                    }
                    break;
                case -892481550:
                    if (sub.equals(NotificationCompat.CATEGORY_STATUS)) {
                        return cmdStatus(args);
                    }
                    break;
                case -838846263:
                    if (sub.equals("update")) {
                        return cmdUpdate(args);
                    }
                    break;
                case -462094004:
                    if (sub.equals("messages")) {
                        return cmdMessages(args);
                    }
                    break;
                case 3322014:
                    if (sub.equals("list")) {
                        return cmdList(args);
                    }
                    break;
            }
            JSONObject err = errorEnvelope(sub, "INVALID_ARGS", "Unknown command '" + sub + "'. Valid: list, search, messages, status, update, groups. Use --help for details.");
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = err.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(2, offloadOutput.formatBody(string, args) + "\nomega-sessions-cli - Query historical chat sessions and messages\n\nUSAGE:\n  omega-sessions-cli <command> [options]\n\nCOMMANDS:\n  list      List recent sessions (default: 50, max: 100)\n  search    Search message content across sessions (requires --keywords)\n  messages  Read messages from a specific session (requires --id)\n  status    Get current status of a session (requires --id; sub agents:\n            termination_reason, last_tool_status, last_tool_result,\n            delivery_state, ...)\n  update    Change a session's title, group and/or icon (requires --id)\n  groups    List every group: [{name, session_count}]\n\nOPTIONS:\n  --keywords <words>    Space-separated keywords (AND logic, required for search)\n  --ids <id1,id2,...>   Filter by comma-separated session IDs (list/search)\n  --id <session_id>     Session ID to read messages from (messages/status)\n  --full                (messages only) Return full message text up to 50000 chars\n  --tools               (messages only) Also return each message's tool calls:\n                        tool_calls [{tool_use_id, name, input}] with the full\n                        input JSON (e.g. the exact shell command), and\n                        tool_results [{tool_use_id, success, output}].\n                        Same per-field cap as text (600, or 50000 with --full).\n  --offset <n>          Skip first n messages, 0-based (default: 0)\n  --start <YYYY-MM-DD>  Filter results after this date (inclusive)\n  --end <YYYY-MM-DD>    Filter results before this date (inclusive, end of day)\n  --limit <n>           Max results (default: 50, max: 100)\n  --group <name>        (list only) Only sessions in this group (exact name);\n                        \"\" = only ungrouped sessions\n  --help, -h            Show this help message\n  --compact             Minimize JSON output\n  -q, --quiet           Output only data field\n\nUPDATE OPTIONS:\n  --id <session_id>     Session to change (required)\n  --title <text>        New title (must not be empty)\n  --title-auto          Regenerate the title automatically, like the app's\n                        \"Regenerate Title\" (may also set the icon). Not with --title.\n  --group <name>        Move into the group with exactly this name\n                        (case-sensitive); created if missing. \"\" = ungroup.\n  --icon <icon>         One of: code writing research analysis creative chat\n                        math translation health finance travel education\n                        design productivity support other. \"\" = default icon.\n  At least one of --title / --title-auto / --group / --icon is required;\n  fields not given are left unchanged. data.changed lists the fields whose\n  value actually changed.\n  Errors: invalid_arguments, invalid_icon, session_not_found,\n          not_allowed (sub agent sessions), title_auto_failed.\n\nOUTPUT (update):\n  id, title, group, icon, changed (the fields whose value changed).\n\nOUTPUT (groups):\n  count, groups [{name, session_count}].\n\nOUTPUT (list):\n  Each session includes: session_id, title, group (\"\" = ungrouped), icon\n  (\"\" = default), preview (first user message, 60 chars), source,\n  started_at, last_active, message_count.\n\nOUTPUT (search):\n  Each message includes: session_id, message_id, role, created_at,\n  snippet (up to 600 chars centered on keyword match).\n\nOUTPUT (status):\n  session_id, title, model_name, is_running, last_message, last_tool,\n  updated_at, group, icon; when known: last_tool_status (success|failed|cancelled|running),\n  last_tool_result (one-line summary), parent_session_id. Sub agent sessions\n  also carry termination_reason (running|completed|timeout|tool_error|\n  cancelled|interrupted|model_error), termination_detail, last_tool_name,\n  partial_output_available, closing_attempted, delivery_state\n  (inline|pending|delivered|queued|failed), delivery_detail, ended_at.\n\nOUTPUT (messages):\n  Each message includes: message_id, role, created_at, text (up to 600 chars\n  by default; up to 50000 with --full). Messages longer than the cap carry\n  \"truncated\": true. Response also includes: session_id, offset, limit, full,\n  max_chars, total (total message count). With --tools each message also\n  has tool_calls / tool_results (input_truncated / output_truncated when cut)\n  and the response carries \"tools\": true.\n\nWORKFLOW:\n  1. Use 'list' or 'list --keywords <topic>' to find relevant sessions\n  2. Use 'search --keywords <terms>' to find specific messages\n  3. Use 'messages --id <session_id>' to read a conversation\n  4. Use --offset to paginate through long conversations\n\nEXAMPLES:\n  omega-sessions-cli list\n  omega-sessions-cli list --limit 10\n  omega-sessions-cli list --keywords python flask\n  omega-sessions-cli list --start 2025-01-01 --end 2025-03-31\n  omega-sessions-cli search --keywords \"API error\" --limit 20\n  omega-sessions-cli search --keywords deploy --ids abc123,def456\n  omega-sessions-cli messages --id <session_id>\n  omega-sessions-cli messages --id <session_id> --full\n  omega-sessions-cli messages --id <session_id> --tools --full\n  omega-sessions-cli messages --id <session_id> --offset 20 --limit 10\n  omega-sessions-cli status --id <session_id>\n  omega-sessions-cli list --group \"Project A\"\n  omega-sessions-cli groups\n  omega-sessions-cli update --id <session_id> --title \"新标题\" --group \"项目A\" --icon \"code\"\n  omega-sessions-cli update --id <session_id> --group \"\"\n  omega-sessions-cli update --id <session_id> --icon \"\"\n");
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e.getMessage());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            JSONObject err2 = errorEnvelope(sub, "INTERNAL", message);
            OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
            String string2 = err2.toString(2);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new NativeOffloadResult(1, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult cmdList(OffloadArgs args) throws JSONException {
        List<String> ids = parseIds(args);
        List<String> keywords = parseKeywords(args);
        Long startMs = parseDate(args.get(RootControl.KEY_START));
        Long endMs = parseEndDate(args.get("end"));
        int limit = parseLimit(args);
        String p0 = args.get("group");
        String groupFilter = p0 != null ? SessionsUpdateRules.INSTANCE.normalizedGroup(p0) : null;
        String str = "group";
        Pair pair = (Pair) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(groupFilter, ids, keywords, limit, startMs, endMs, null), 1, null);
        List<SessionMeta> metas = (List) pair.component1();
        Map folderNames = (Map) pair.component2();
        JSONArray sessions = new JSONArray();
        for (SessionMeta m : metas) {
            JSONObject s = new JSONObject().put("session_id", m.getId()).put("started_at", DATE_FMT.format(new Date(m.getStartedAt()))).put("last_active", DATE_FMT.format(new Date(m.getLastActive()))).put("message_count", m.getMessageCount());
            String title = m.getTitle();
            if (title == null) {
                title = "";
            }
            s.put(ChatSearchUnits.TITLE, title);
            String it = m.getFolderId();
            String it2 = it != null ? (String) folderNames.get(it) : null;
            if (it2 == null) {
                it2 = "";
            }
            String str2 = str;
            s.put(str2, it2);
            String category = m.getCategory();
            s.put("icon", category != null ? category : "");
            String it3 = m.getPreview();
            if (it3 != null && !StringsKt.isBlank(it3)) {
                s.put("preview", it3);
            }
            String it4 = m.getSource();
            if (it4 != null && !StringsKt.isBlank(it4)) {
                s.put("source", it4);
            }
            sessions.put(s);
            str = str2;
        }
        JSONObject data = new JSONObject().put("count", sessions.length()).put(Routes.SESSION_LIST, sessions);
        Intrinsics.checkNotNull(data);
        return emit$default(this, "list", data, args, false, 8, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdList$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionsOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/openminis/app/data/repository/SessionMeta;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdList$1", f = "SessionsOffloadHandler.kt", i = {1}, l = {116, 121}, m = "invokeSuspend", n = {"folders"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends SessionMeta>, ? extends Map<String, ? extends String>>>, Object> {
        final /* synthetic */ Long $endMs;
        final /* synthetic */ String $groupFilter;
        final /* synthetic */ List<String> $ids;
        final /* synthetic */ List<String> $kws;
        final /* synthetic */ int $limit;
        final /* synthetic */ Long $startMs;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, List<String> list, List<String> list2, int i, Long l, Long l2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$groupFilter = str;
            this.$ids = list;
            this.$kws = list2;
            this.$limit = i;
            this.$startMs = l;
            this.$endMs = l2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionsOffloadHandler.this.new AnonymousClass1(this.$groupFilter, this.$ids, this.$kws, this.$limit, this.$startMs, this.$endMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends SessionMeta>, ? extends Map<String, ? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<SessionMeta>, ? extends Map<String, String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<SessionMeta>, ? extends Map<String, String>>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0047  */
        /* JADX WARN: Code duplicated, block: B:15:0x0051  */
        /* JADX WARN: Code duplicated, block: B:16:0x0053  */
        /* JADX WARN: Code duplicated, block: B:18:0x0056  */
        /* JADX WARN: Code duplicated, block: B:19:0x005b  */
        /* JADX WARN: Code duplicated, block: B:22:0x0071  */
        /* JADX WARN: Code duplicated, block: B:24:0x0085  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8 A[LOOP:2: B:27:0x00a2->B:29:0x00a8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:45:0x010d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x010e  */
        /* JADX WARN: Code duplicated, block: B:51:0x0137 A[LOOP:0: B:49:0x0131->B:51:0x0137, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:57:0x0088 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objListFolders;
            List folders;
            String g;
            List<String> listEmptyList;
            List<String> list;
            Object objQuerySessionsMeta;
            Object $result2;
            String str;
            boolean z;
            List listEmptyList2;
            boolean z2;
            Collection destination$iv$iv;
            Collection destination$iv$iv2;
            FolderEntity it;
            Map destination$iv$iv3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objListFolders = SessionsOffloadHandler.this.repo.listFolders(this);
                    if (objListFolders == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    folders = (List) objListFolders;
                    g = this.$groupFilter;
                    if (g != null) {
                        if (g.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            List $this$filterTo$iv$iv = folders;
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                it = (FolderEntity) element$iv$iv;
                                if (SessionsUpdateRules.INSTANCE.groupNameMatches(it.getName(), g)) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            Iterable $this$map$iv = (List) destination$iv$iv;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                FolderEntity it2 = (FolderEntity) item$iv$iv;
                                destination$iv$iv2.add(it2.getId());
                            }
                            listEmptyList = (List) destination$iv$iv2;
                        }
                    } else {
                        listEmptyList = null;
                    }
                    list = listEmptyList;
                    if (list != null) {
                        str = this.$groupFilter;
                        Intrinsics.checkNotNull(str);
                        if (str.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z && list.isEmpty()) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        List<FolderEntity> $this$associate$iv = folders;
                        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                        destination$iv$iv3 = new LinkedHashMap(capacity$iv);
                        for (FolderEntity it3 : $this$associate$iv) {
                            Pair pair = TuplesKt.to(it3.getId(), it3.getName());
                            destination$iv$iv3.put(pair.getFirst(), pair.getSecond());
                        }
                        return TuplesKt.to(listEmptyList2, destination$iv$iv3);
                    }
                    this.L$0 = folders;
                    this.label = 2;
                    objQuerySessionsMeta = SessionsOffloadHandler.this.repo.querySessionsMeta(this.$ids, this.$kws, this.$limit, this.$startMs, this.$endMs, list, this);
                    if (objQuerySessionsMeta == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objQuerySessionsMeta;
                    listEmptyList2 = (List) $result2;
                    List<FolderEntity> $this$associate$iv2 = folders;
                    int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
                    destination$iv$iv3 = new LinkedHashMap(capacity$iv2);
                    while (r7.hasNext()) {
                        Pair pair2 = TuplesKt.to(it3.getId(), it3.getName());
                        destination$iv$iv3.put(pair2.getFirst(), pair2.getSecond());
                    }
                    return TuplesKt.to(listEmptyList2, destination$iv$iv3);
                case 1:
                    ResultKt.throwOnFailure($result);
                    objListFolders = $result;
                    folders = (List) objListFolders;
                    g = this.$groupFilter;
                    if (g != null) {
                        if (g.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            List $this$filterTo$iv$iv2 = folders;
                            destination$iv$iv = new ArrayList();
                            while (r13.hasNext()) {
                                it = (FolderEntity) element$iv$iv;
                                if (SessionsUpdateRules.INSTANCE.groupNameMatches(it.getName(), g)) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            Iterable $this$map$iv2 = (List) destination$iv$iv;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            while (r10.hasNext()) {
                                FolderEntity it4 = (FolderEntity) item$iv$iv;
                                destination$iv$iv2.add(it4.getId());
                            }
                            listEmptyList = (List) destination$iv$iv2;
                        }
                    } else {
                        listEmptyList = null;
                    }
                    list = listEmptyList;
                    if (list != null) {
                        str = this.$groupFilter;
                        Intrinsics.checkNotNull(str);
                        if (str.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                        }
                        break;
                    }
                    this.L$0 = folders;
                    this.label = 2;
                    objQuerySessionsMeta = SessionsOffloadHandler.this.repo.querySessionsMeta(this.$ids, this.$kws, this.$limit, this.$startMs, this.$endMs, list, this);
                    if (objQuerySessionsMeta == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objQuerySessionsMeta;
                    listEmptyList2 = (List) $result2;
                    List<FolderEntity> $this$associate$iv3 = folders;
                    int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv3, 10)), 16);
                    destination$iv$iv3 = new LinkedHashMap(capacity$iv3);
                    while (r7.hasNext()) {
                        Pair pair3 = TuplesKt.to(it3.getId(), it3.getName());
                        destination$iv$iv3.put(pair3.getFirst(), pair3.getSecond());
                    }
                    return TuplesKt.to(listEmptyList2, destination$iv$iv3);
                case 2:
                    $result2 = $result;
                    List folders2 = (List) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    folders = folders2;
                    listEmptyList2 = (List) $result2;
                    List<FolderEntity> $this$associate$iv4 = folders;
                    int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv4, 10)), 16);
                    destination$iv$iv3 = new LinkedHashMap(capacity$iv4);
                    while (r7.hasNext()) {
                        Pair pair4 = TuplesKt.to(it3.getId(), it3.getName());
                        destination$iv$iv3.put(pair4.getFirst(), pair4.getSecond());
                    }
                    return TuplesKt.to(listEmptyList2, destination$iv$iv3);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final NativeOffloadResult cmdSearch(OffloadArgs args) throws JSONException {
        List<String> keywords = parseKeywords(args);
        if (keywords == null) {
            keywords = CollectionsKt.emptyList();
        }
        List<String> list = keywords;
        if (list.isEmpty()) {
            JSONObject err = errorEnvelope("search", "INVALID_ARGS", "--keywords is required for search. Example: omega-sessions-cli search --keywords \"API error\"");
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = err.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(2, offloadOutput.formatBody(string, args) + "\nomega-sessions-cli - Query historical chat sessions and messages\n\nUSAGE:\n  omega-sessions-cli <command> [options]\n\nCOMMANDS:\n  list      List recent sessions (default: 50, max: 100)\n  search    Search message content across sessions (requires --keywords)\n  messages  Read messages from a specific session (requires --id)\n  status    Get current status of a session (requires --id; sub agents:\n            termination_reason, last_tool_status, last_tool_result,\n            delivery_state, ...)\n  update    Change a session's title, group and/or icon (requires --id)\n  groups    List every group: [{name, session_count}]\n\nOPTIONS:\n  --keywords <words>    Space-separated keywords (AND logic, required for search)\n  --ids <id1,id2,...>   Filter by comma-separated session IDs (list/search)\n  --id <session_id>     Session ID to read messages from (messages/status)\n  --full                (messages only) Return full message text up to 50000 chars\n  --tools               (messages only) Also return each message's tool calls:\n                        tool_calls [{tool_use_id, name, input}] with the full\n                        input JSON (e.g. the exact shell command), and\n                        tool_results [{tool_use_id, success, output}].\n                        Same per-field cap as text (600, or 50000 with --full).\n  --offset <n>          Skip first n messages, 0-based (default: 0)\n  --start <YYYY-MM-DD>  Filter results after this date (inclusive)\n  --end <YYYY-MM-DD>    Filter results before this date (inclusive, end of day)\n  --limit <n>           Max results (default: 50, max: 100)\n  --group <name>        (list only) Only sessions in this group (exact name);\n                        \"\" = only ungrouped sessions\n  --help, -h            Show this help message\n  --compact             Minimize JSON output\n  -q, --quiet           Output only data field\n\nUPDATE OPTIONS:\n  --id <session_id>     Session to change (required)\n  --title <text>        New title (must not be empty)\n  --title-auto          Regenerate the title automatically, like the app's\n                        \"Regenerate Title\" (may also set the icon). Not with --title.\n  --group <name>        Move into the group with exactly this name\n                        (case-sensitive); created if missing. \"\" = ungroup.\n  --icon <icon>         One of: code writing research analysis creative chat\n                        math translation health finance travel education\n                        design productivity support other. \"\" = default icon.\n  At least one of --title / --title-auto / --group / --icon is required;\n  fields not given are left unchanged. data.changed lists the fields whose\n  value actually changed.\n  Errors: invalid_arguments, invalid_icon, session_not_found,\n          not_allowed (sub agent sessions), title_auto_failed.\n\nOUTPUT (update):\n  id, title, group, icon, changed (the fields whose value changed).\n\nOUTPUT (groups):\n  count, groups [{name, session_count}].\n\nOUTPUT (list):\n  Each session includes: session_id, title, group (\"\" = ungrouped), icon\n  (\"\" = default), preview (first user message, 60 chars), source,\n  started_at, last_active, message_count.\n\nOUTPUT (search):\n  Each message includes: session_id, message_id, role, created_at,\n  snippet (up to 600 chars centered on keyword match).\n\nOUTPUT (status):\n  session_id, title, model_name, is_running, last_message, last_tool,\n  updated_at, group, icon; when known: last_tool_status (success|failed|cancelled|running),\n  last_tool_result (one-line summary), parent_session_id. Sub agent sessions\n  also carry termination_reason (running|completed|timeout|tool_error|\n  cancelled|interrupted|model_error), termination_detail, last_tool_name,\n  partial_output_available, closing_attempted, delivery_state\n  (inline|pending|delivered|queued|failed), delivery_detail, ended_at.\n\nOUTPUT (messages):\n  Each message includes: message_id, role, created_at, text (up to 600 chars\n  by default; up to 50000 with --full). Messages longer than the cap carry\n  \"truncated\": true. Response also includes: session_id, offset, limit, full,\n  max_chars, total (total message count). With --tools each message also\n  has tool_calls / tool_results (input_truncated / output_truncated when cut)\n  and the response carries \"tools\": true.\n\nWORKFLOW:\n  1. Use 'list' or 'list --keywords <topic>' to find relevant sessions\n  2. Use 'search --keywords <terms>' to find specific messages\n  3. Use 'messages --id <session_id>' to read a conversation\n  4. Use --offset to paginate through long conversations\n\nEXAMPLES:\n  omega-sessions-cli list\n  omega-sessions-cli list --limit 10\n  omega-sessions-cli list --keywords python flask\n  omega-sessions-cli list --start 2025-01-01 --end 2025-03-31\n  omega-sessions-cli search --keywords \"API error\" --limit 20\n  omega-sessions-cli search --keywords deploy --ids abc123,def456\n  omega-sessions-cli messages --id <session_id>\n  omega-sessions-cli messages --id <session_id> --full\n  omega-sessions-cli messages --id <session_id> --tools --full\n  omega-sessions-cli messages --id <session_id> --offset 20 --limit 10\n  omega-sessions-cli status --id <session_id>\n  omega-sessions-cli list --group \"Project A\"\n  omega-sessions-cli groups\n  omega-sessions-cli update --id <session_id> --title \"新标题\" --group \"项目A\" --icon \"code\"\n  omega-sessions-cli update --id <session_id> --group \"\"\n  omega-sessions-cli update --id <session_id> --icon \"\"\n");
        }
        List<String> ids = parseIds(args);
        Long startMs = parseDate(args.get(RootControl.KEY_START));
        Long endMs = parseEndDate(args.get("end"));
        int limit = parseLimit(args);
        List<MessageSearchMatch> matches = (List) BuildersKt__BuildersKt.runBlocking$default(null, new SessionsOffloadHandler$cmdSearch$matches$1(this, ids, list, limit, startMs, endMs, null), 1, null);
        JSONArray msgs = new JSONArray();
        for (MessageSearchMatch m : matches) {
            msgs.put(new JSONObject().put("session_id", m.getSessionId()).put("message_id", m.getMessageId()).put(InterfacesKt.DESCRIBED_ROLE, m.getRole()).put("created_at", DATE_FMT.format(new Date(m.getCreatedAt()))).put("snippet", m.getSnippet()));
        }
        JSONObject data = new JSONObject().put("count", msgs.length()).put("messages", msgs);
        Intrinsics.checkNotNull(data);
        return emit$default(this, "search", data, args, false, 8, null);
    }

    private final NativeOffloadResult cmdMessages(OffloadArgs args) throws JSONException {
        int maxChars;
        String it = args.get("id");
        if (it != null) {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                String sessionId = it;
                int limit = parseLimit(args);
                Integer num = args.getInt("offset");
                int offset = RangesKt.coerceAtLeast(num != null ? num.intValue() : 0, 0);
                boolean full = args.hasFlag("full");
                int maxChars2 = full ? ChatRepository.MESSAGE_TEXT_MAX_FULL : 600;
                Long startMs = parseDate(args.get(RootControl.KEY_START));
                Long endMs = parseEndDate(args.get("end"));
                boolean tools = args.hasFlag("tools");
                int maxChars3 = maxChars2;
                Pair pair = (Pair) BuildersKt__BuildersKt.runBlocking$default(null, new C17061(sessionId, offset, limit, maxChars3, startMs, endMs, tools, null), 1, null);
                List<MessagePageItem> page = (List) pair.component1();
                int total = ((Number) pair.component2()).intValue();
                JSONArray msgs = new JSONArray();
                for (MessagePageItem m : page) {
                    JSONObject obj = new JSONObject().put("message_id", m.getMessageId()).put(InterfacesKt.DESCRIBED_ROLE, m.getRole()).put("created_at", DATE_FMT.format(new Date(m.getCreatedAt()))).put("text", m.getText());
                    if (m.getTruncated()) {
                        obj.put("truncated", true);
                    }
                    if (!tools) {
                        maxChars = maxChars3;
                    } else {
                        maxChars = maxChars3;
                        obj.put("tool_calls", INSTANCE.toolCallsJson$app_githubDebug(m.getToolUses(), maxChars));
                        obj.put("tool_results", INSTANCE.toolResultsJson$app_githubDebug(m.getToolResults(), maxChars));
                    }
                    msgs.put(obj);
                    maxChars3 = maxChars;
                }
                JSONObject data = new JSONObject().put("session_id", sessionId).put("offset", offset).put("limit", limit).put("full", full).put("max_chars", maxChars3).put("total", total).put("count", msgs.length()).put("messages", msgs);
                if (tools) {
                    data.put("tools", true);
                }
                Intrinsics.checkNotNull(data);
                return emit$default(this, "messages", data, args, false, 8, null);
            }
        }
        SessionsOffloadHandler $this$cmdMessages_u24lambda_u247 = this;
        JSONObject err = $this$cmdMessages_u24lambda_u247.errorEnvelope("messages", "INVALID_ARGS", "--id <session_id> is required. Use 'list' first to find session IDs.");
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = err.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(2, offloadOutput.formatBody(string, args) + "\nomega-sessions-cli - Query historical chat sessions and messages\n\nUSAGE:\n  omega-sessions-cli <command> [options]\n\nCOMMANDS:\n  list      List recent sessions (default: 50, max: 100)\n  search    Search message content across sessions (requires --keywords)\n  messages  Read messages from a specific session (requires --id)\n  status    Get current status of a session (requires --id; sub agents:\n            termination_reason, last_tool_status, last_tool_result,\n            delivery_state, ...)\n  update    Change a session's title, group and/or icon (requires --id)\n  groups    List every group: [{name, session_count}]\n\nOPTIONS:\n  --keywords <words>    Space-separated keywords (AND logic, required for search)\n  --ids <id1,id2,...>   Filter by comma-separated session IDs (list/search)\n  --id <session_id>     Session ID to read messages from (messages/status)\n  --full                (messages only) Return full message text up to 50000 chars\n  --tools               (messages only) Also return each message's tool calls:\n                        tool_calls [{tool_use_id, name, input}] with the full\n                        input JSON (e.g. the exact shell command), and\n                        tool_results [{tool_use_id, success, output}].\n                        Same per-field cap as text (600, or 50000 with --full).\n  --offset <n>          Skip first n messages, 0-based (default: 0)\n  --start <YYYY-MM-DD>  Filter results after this date (inclusive)\n  --end <YYYY-MM-DD>    Filter results before this date (inclusive, end of day)\n  --limit <n>           Max results (default: 50, max: 100)\n  --group <name>        (list only) Only sessions in this group (exact name);\n                        \"\" = only ungrouped sessions\n  --help, -h            Show this help message\n  --compact             Minimize JSON output\n  -q, --quiet           Output only data field\n\nUPDATE OPTIONS:\n  --id <session_id>     Session to change (required)\n  --title <text>        New title (must not be empty)\n  --title-auto          Regenerate the title automatically, like the app's\n                        \"Regenerate Title\" (may also set the icon). Not with --title.\n  --group <name>        Move into the group with exactly this name\n                        (case-sensitive); created if missing. \"\" = ungroup.\n  --icon <icon>         One of: code writing research analysis creative chat\n                        math translation health finance travel education\n                        design productivity support other. \"\" = default icon.\n  At least one of --title / --title-auto / --group / --icon is required;\n  fields not given are left unchanged. data.changed lists the fields whose\n  value actually changed.\n  Errors: invalid_arguments, invalid_icon, session_not_found,\n          not_allowed (sub agent sessions), title_auto_failed.\n\nOUTPUT (update):\n  id, title, group, icon, changed (the fields whose value changed).\n\nOUTPUT (groups):\n  count, groups [{name, session_count}].\n\nOUTPUT (list):\n  Each session includes: session_id, title, group (\"\" = ungrouped), icon\n  (\"\" = default), preview (first user message, 60 chars), source,\n  started_at, last_active, message_count.\n\nOUTPUT (search):\n  Each message includes: session_id, message_id, role, created_at,\n  snippet (up to 600 chars centered on keyword match).\n\nOUTPUT (status):\n  session_id, title, model_name, is_running, last_message, last_tool,\n  updated_at, group, icon; when known: last_tool_status (success|failed|cancelled|running),\n  last_tool_result (one-line summary), parent_session_id. Sub agent sessions\n  also carry termination_reason (running|completed|timeout|tool_error|\n  cancelled|interrupted|model_error), termination_detail, last_tool_name,\n  partial_output_available, closing_attempted, delivery_state\n  (inline|pending|delivered|queued|failed), delivery_detail, ended_at.\n\nOUTPUT (messages):\n  Each message includes: message_id, role, created_at, text (up to 600 chars\n  by default; up to 50000 with --full). Messages longer than the cap carry\n  \"truncated\": true. Response also includes: session_id, offset, limit, full,\n  max_chars, total (total message count). With --tools each message also\n  has tool_calls / tool_results (input_truncated / output_truncated when cut)\n  and the response carries \"tools\": true.\n\nWORKFLOW:\n  1. Use 'list' or 'list --keywords <topic>' to find relevant sessions\n  2. Use 'search --keywords <terms>' to find specific messages\n  3. Use 'messages --id <session_id>' to read a conversation\n  4. Use --offset to paginate through long conversations\n\nEXAMPLES:\n  omega-sessions-cli list\n  omega-sessions-cli list --limit 10\n  omega-sessions-cli list --keywords python flask\n  omega-sessions-cli list --start 2025-01-01 --end 2025-03-31\n  omega-sessions-cli search --keywords \"API error\" --limit 20\n  omega-sessions-cli search --keywords deploy --ids abc123,def456\n  omega-sessions-cli messages --id <session_id>\n  omega-sessions-cli messages --id <session_id> --full\n  omega-sessions-cli messages --id <session_id> --tools --full\n  omega-sessions-cli messages --id <session_id> --offset 20 --limit 10\n  omega-sessions-cli status --id <session_id>\n  omega-sessions-cli list --group \"Project A\"\n  omega-sessions-cli groups\n  omega-sessions-cli update --id <session_id> --title \"新标题\" --group \"项目A\" --icon \"code\"\n  omega-sessions-cli update --id <session_id> --group \"\"\n  omega-sessions-cli update --id <session_id> --icon \"\"\n");
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionsOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/openminis/app/data/repository/MessagePageItem;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdMessages$1", f = "SessionsOffloadHandler.kt", i = {}, l = {231, 232}, m = "invokeSuspend", n = {}, s = {})
    static final class C17061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends MessagePageItem>, ? extends Integer>>, Object> {
        final /* synthetic */ Long $endMs;
        final /* synthetic */ int $limit;
        final /* synthetic */ int $maxChars;
        final /* synthetic */ int $offset;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ Long $startMs;
        final /* synthetic */ boolean $tools;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17061(String str, int i, int i2, int i3, Long l, Long l2, boolean z, Continuation<? super C17061> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$offset = i;
            this.$limit = i2;
            this.$maxChars = i3;
            this.$startMs = l;
            this.$endMs = l2;
            this.$tools = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionsOffloadHandler.this.new C17061(this.$sessionId, this.$offset, this.$limit, this.$maxChars, this.$startMs, this.$endMs, this.$tools, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends MessagePageItem>, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<MessagePageItem>, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<MessagePageItem>, Integer>> continuation) {
            return ((C17061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x005c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x005d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objLoadMessagePage;
            Object objMessageCountInRange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objLoadMessagePage = SessionsOffloadHandler.this.repo.loadMessagePage(this.$sessionId, this.$offset, this.$limit, this.$maxChars, this.$startMs, this.$endMs, this.$tools, this);
                    if (objLoadMessagePage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = objLoadMessagePage;
                    this.label = 2;
                    objMessageCountInRange = SessionsOffloadHandler.this.repo.messageCountInRange(this.$sessionId, this.$startMs, this.$endMs, this);
                    if (objMessageCountInRange == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objMessageCountInRange;
                    return TuplesKt.to(objLoadMessagePage, $result);
                case 1:
                    ResultKt.throwOnFailure($result);
                    objLoadMessagePage = $result;
                    this.L$0 = objLoadMessagePage;
                    this.label = 2;
                    objMessageCountInRange = SessionsOffloadHandler.this.repo.messageCountInRange(this.$sessionId, this.$startMs, this.$endMs, this);
                    if (objMessageCountInRange == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objMessageCountInRange;
                    return TuplesKt.to(objLoadMessagePage, $result);
                case 2:
                    Object obj = this.L$0;
                    ResultKt.throwOnFailure($result);
                    objLoadMessagePage = obj;
                    return TuplesKt.to(objLoadMessagePage, $result);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final NativeOffloadResult cmdStatus(OffloadArgs args) throws JSONException {
        String sessionId = args.get("id");
        if (sessionId == null) {
            sessionId = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        }
        if (sessionId != null) {
            String it = sessionId;
            if (StringsKt.isBlank(it)) {
                sessionId = null;
            }
            if (sessionId != null) {
                Pair pair = (Pair) BuildersKt__BuildersKt.runBlocking$default(null, new C17071(sessionId, null), 1, null);
                ChatSessionEntity session = (ChatSessionEntity) pair.component1();
                List<MessageEntity> list = (List) pair.component2();
                if (session == null) {
                    JSONObject err = errorEnvelope(NotificationCompat.CATEGORY_STATUS, SessionsUpdateRules.SESSION_NOT_FOUND, "No session with id " + sessionId + ".");
                    err.getJSONObject("data").put("session_id", sessionId);
                    OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                    String string = err.toString(2);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new NativeOffloadResult(1, offloadOutput.formatBody(string, args) + StringUtils.LF);
                }
                boolean running = this.isRunning.invoke(sessionId).booleanValue();
                SubAgentTermination termination = SubAgentTerminationStore.resolved$default(SubAgentTerminationStore.INSTANCE.getShared(), sessionId, running || this.hasLiveJob.invoke(sessionId).booleanValue(), 0L, 4, null);
                String str = (String) BuildersKt__BuildersKt.runBlocking$default(null, new SessionsOffloadHandler$cmdStatus$group$1(session, this, null), 1, null);
                if (str == null) {
                    str = "";
                }
                String group = str;
                return emit$default(this, NotificationCompat.CATEGORY_STATUS, INSTANCE.statusData$app_githubDebug(session, list, running, termination, group), args, false, 8, null);
            }
        }
        SessionsOffloadHandler $this$cmdStatus_u24lambda_u249 = this;
        JSONObject err2 = $this$cmdStatus_u24lambda_u249.errorEnvelope(NotificationCompat.CATEGORY_STATUS, "INVALID_ARGS", "--id <session_id> is required for status.");
        OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
        String string2 = err2.toString(2);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new NativeOffloadResult(2, offloadOutput2.formatBody(string2, args) + "\nomega-sessions-cli - Query historical chat sessions and messages\n\nUSAGE:\n  omega-sessions-cli <command> [options]\n\nCOMMANDS:\n  list      List recent sessions (default: 50, max: 100)\n  search    Search message content across sessions (requires --keywords)\n  messages  Read messages from a specific session (requires --id)\n  status    Get current status of a session (requires --id; sub agents:\n            termination_reason, last_tool_status, last_tool_result,\n            delivery_state, ...)\n  update    Change a session's title, group and/or icon (requires --id)\n  groups    List every group: [{name, session_count}]\n\nOPTIONS:\n  --keywords <words>    Space-separated keywords (AND logic, required for search)\n  --ids <id1,id2,...>   Filter by comma-separated session IDs (list/search)\n  --id <session_id>     Session ID to read messages from (messages/status)\n  --full                (messages only) Return full message text up to 50000 chars\n  --tools               (messages only) Also return each message's tool calls:\n                        tool_calls [{tool_use_id, name, input}] with the full\n                        input JSON (e.g. the exact shell command), and\n                        tool_results [{tool_use_id, success, output}].\n                        Same per-field cap as text (600, or 50000 with --full).\n  --offset <n>          Skip first n messages, 0-based (default: 0)\n  --start <YYYY-MM-DD>  Filter results after this date (inclusive)\n  --end <YYYY-MM-DD>    Filter results before this date (inclusive, end of day)\n  --limit <n>           Max results (default: 50, max: 100)\n  --group <name>        (list only) Only sessions in this group (exact name);\n                        \"\" = only ungrouped sessions\n  --help, -h            Show this help message\n  --compact             Minimize JSON output\n  -q, --quiet           Output only data field\n\nUPDATE OPTIONS:\n  --id <session_id>     Session to change (required)\n  --title <text>        New title (must not be empty)\n  --title-auto          Regenerate the title automatically, like the app's\n                        \"Regenerate Title\" (may also set the icon). Not with --title.\n  --group <name>        Move into the group with exactly this name\n                        (case-sensitive); created if missing. \"\" = ungroup.\n  --icon <icon>         One of: code writing research analysis creative chat\n                        math translation health finance travel education\n                        design productivity support other. \"\" = default icon.\n  At least one of --title / --title-auto / --group / --icon is required;\n  fields not given are left unchanged. data.changed lists the fields whose\n  value actually changed.\n  Errors: invalid_arguments, invalid_icon, session_not_found,\n          not_allowed (sub agent sessions), title_auto_failed.\n\nOUTPUT (update):\n  id, title, group, icon, changed (the fields whose value changed).\n\nOUTPUT (groups):\n  count, groups [{name, session_count}].\n\nOUTPUT (list):\n  Each session includes: session_id, title, group (\"\" = ungrouped), icon\n  (\"\" = default), preview (first user message, 60 chars), source,\n  started_at, last_active, message_count.\n\nOUTPUT (search):\n  Each message includes: session_id, message_id, role, created_at,\n  snippet (up to 600 chars centered on keyword match).\n\nOUTPUT (status):\n  session_id, title, model_name, is_running, last_message, last_tool,\n  updated_at, group, icon; when known: last_tool_status (success|failed|cancelled|running),\n  last_tool_result (one-line summary), parent_session_id. Sub agent sessions\n  also carry termination_reason (running|completed|timeout|tool_error|\n  cancelled|interrupted|model_error), termination_detail, last_tool_name,\n  partial_output_available, closing_attempted, delivery_state\n  (inline|pending|delivered|queued|failed), delivery_detail, ended_at.\n\nOUTPUT (messages):\n  Each message includes: message_id, role, created_at, text (up to 600 chars\n  by default; up to 50000 with --full). Messages longer than the cap carry\n  \"truncated\": true. Response also includes: session_id, offset, limit, full,\n  max_chars, total (total message count). With --tools each message also\n  has tool_calls / tool_results (input_truncated / output_truncated when cut)\n  and the response carries \"tools\": true.\n\nWORKFLOW:\n  1. Use 'list' or 'list --keywords <topic>' to find relevant sessions\n  2. Use 'search --keywords <terms>' to find specific messages\n  3. Use 'messages --id <session_id>' to read a conversation\n  4. Use --offset to paginate through long conversations\n\nEXAMPLES:\n  omega-sessions-cli list\n  omega-sessions-cli list --limit 10\n  omega-sessions-cli list --keywords python flask\n  omega-sessions-cli list --start 2025-01-01 --end 2025-03-31\n  omega-sessions-cli search --keywords \"API error\" --limit 20\n  omega-sessions-cli search --keywords deploy --ids abc123,def456\n  omega-sessions-cli messages --id <session_id>\n  omega-sessions-cli messages --id <session_id> --full\n  omega-sessions-cli messages --id <session_id> --tools --full\n  omega-sessions-cli messages --id <session_id> --offset 20 --limit 10\n  omega-sessions-cli status --id <session_id>\n  omega-sessions-cli list --group \"Project A\"\n  omega-sessions-cli groups\n  omega-sessions-cli update --id <session_id> --title \"新标题\" --group \"项目A\" --icon \"code\"\n  omega-sessions-cli update --id <session_id> --group \"\"\n  omega-sessions-cli update --id <session_id> --icon \"\"\n");
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionsOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/openminis/app/data/db/ChatSessionEntity;", "", "Lcom/openminis/app/data/db/MessageEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdStatus$1", f = "SessionsOffloadHandler.kt", i = {}, l = {283, 283}, m = "invokeSuspend", n = {}, s = {})
    static final class C17071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ChatSessionEntity, ? extends List<? extends MessageEntity>>>, Object> {
        final /* synthetic */ String $sessionId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17071(String str, Continuation<? super C17071> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionsOffloadHandler.this.new C17071(this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ChatSessionEntity, ? extends List<? extends MessageEntity>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<ChatSessionEntity, ? extends List<MessageEntity>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<ChatSessionEntity, ? extends List<MessageEntity>>> continuation) {
            return ((C17071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x004d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object session;
            Object objLoadMessages;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    session = SessionsOffloadHandler.this.repo.getSession(this.$sessionId, this);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = session;
                    this.label = 2;
                    objLoadMessages = SessionsOffloadHandler.this.repo.loadMessages(this.$sessionId, this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objLoadMessages;
                    return TuplesKt.to(session, $result);
                case 1:
                    ResultKt.throwOnFailure($result);
                    session = $result;
                    this.L$0 = session;
                    this.label = 2;
                    objLoadMessages = SessionsOffloadHandler.this.repo.loadMessages(this.$sessionId, this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objLoadMessages;
                    return TuplesKt.to(session, $result);
                case 2:
                    Object obj = this.L$0;
                    ResultKt.throwOnFailure($result);
                    session = obj;
                    return TuplesKt.to(session, $result);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final NativeOffloadResult cmdUpdate(OffloadArgs args) throws JSONException {
        String id;
        for (String f : CollectionsKt.listOf((Object[]) new String[]{"id", ChatSearchUnits.TITLE, "group", "icon"})) {
            if (args.hasFlag(f) && args.get(f) == null) {
                return updateFail(args, SessionsUpdateRules.INVALID_ARGUMENTS, "--" + f + " needs a value.");
            }
        }
        String str = args.get("id");
        if (str != null && (id = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (!(id.length() > 0)) {
                id = null;
            }
            if (id != null) {
                SessionsUpdateRules.Request req = new SessionsUpdateRules.Request(args.get(ChatSearchUnits.TITLE), args.hasFlag("title-auto"), args.get("group"), args.get("icon"));
                SessionsUpdateRules.Failure it = SessionsUpdateRules.INSTANCE.validate(req);
                if (it == null) {
                    SessionsUpdateRules.Outcome outcome = (SessionsUpdateRules.Outcome) BuildersKt__BuildersKt.runBlocking$default(null, new SessionsOffloadHandler$cmdUpdate$outcome$1(this, id, req, null), 1, null);
                    if (outcome instanceof SessionsUpdateRules.Outcome.Failed) {
                        return updateFail(args, ((SessionsUpdateRules.Outcome.Failed) outcome).getCode(), ((SessionsUpdateRules.Outcome.Failed) outcome).getMessage());
                    }
                    if (!(outcome instanceof SessionsUpdateRules.Outcome.Done)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AppLogger.INSTANCE.info(TAG, "[SessionsCLI] update " + StringsKt.take(id, 8) + " changed=" + ((SessionsUpdateRules.Outcome.Done) outcome).getChanged());
                    JSONObject jSONObjectPut = new JSONObject().put("id", id).put(ChatSearchUnits.TITLE, ((SessionsUpdateRules.Outcome.Done) outcome).getAfter().getTitle()).put("group", ((SessionsUpdateRules.Outcome.Done) outcome).getAfter().getGroup()).put("icon", ((SessionsUpdateRules.Outcome.Done) outcome).getAfter().getIcon()).put("changed", new JSONArray((Collection) ((SessionsUpdateRules.Outcome.Done) outcome).getChanged()));
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return emit("update", jSONObjectPut, args, true);
                }
                return updateFail(args, it.getCode(), it.getMessage());
            }
        }
        return updateFail(args, SessionsUpdateRules.INVALID_ARGUMENTS, "--id <session_id> is required for update. Use 'list' first to find a session ID.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object snapshot(ChatSessionEntity session, Continuation<? super SessionsUpdateRules.Snapshot> continuation) {
        C17091 c17091;
        String title;
        Object folder;
        String str;
        ChatSessionEntity session2;
        if (continuation instanceof C17091) {
            c17091 = (C17091) continuation;
            if ((c17091.label & Integer.MIN_VALUE) != 0) {
                c17091.label -= Integer.MIN_VALUE;
            } else {
                c17091 = new C17091(continuation);
            }
        } else {
            c17091 = new C17091(continuation);
        }
        Object $result = c17091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String name = null;
        switch (c17091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                title = session.getTitle();
                if (title == null) {
                    title = "";
                }
                String it = session.getFolderId();
                if (it != null) {
                    ChatRepository chatRepository = this.repo;
                    c17091.L$0 = session;
                    c17091.L$1 = title;
                    c17091.label = 1;
                    folder = chatRepository.getFolder(it, c17091);
                    if (folder == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = title;
                    session2 = session;
                    FolderEntity folderEntity = (FolderEntity) folder;
                    name = folderEntity != null ? folderEntity.getName() : null;
                    session = session2;
                    title = str;
                }
                if (name == null) {
                    name = "";
                }
                String category = session.getCategory();
                return new SessionsUpdateRules.Snapshot(title, name, category != null ? category : "");
            case 1:
                str = (String) c17091.L$1;
                ChatSessionEntity session3 = (ChatSessionEntity) c17091.L$0;
                ResultKt.throwOnFailure($result);
                session2 = session3;
                folder = $result;
                FolderEntity folderEntity2 = (FolderEntity) folder;
                if (folderEntity2 != null) {
                }
                session = session2;
                title = str;
                if (name == null) {
                    name = "";
                }
                String category2 = session.getCategory();
                return new SessionsUpdateRules.Snapshot(title, name, category2 != null ? category2 : "");
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x0420 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x0421  */
    /* JADX WARN: Code duplicated, block: B:110:0x042c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0449  */
    /* JADX WARN: Code duplicated, block: B:116:0x0458  */
    /* JADX WARN: Code duplicated, block: B:119:0x0462  */
    /* JADX WARN: Code duplicated, block: B:121:0x0477  */
    /* JADX WARN: Code duplicated, block: B:122:0x0479  */
    /* JADX WARN: Code duplicated, block: B:124:0x047c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0481  */
    /* JADX WARN: Code duplicated, block: B:158:0x0540 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x0541  */
    /* JADX WARN: Code duplicated, block: B:192:0x069a  */
    /* JADX WARN: Code duplicated, block: B:194:0x06d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:195:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:198:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:199:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:201:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x06d1 -> B:196:0x06ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object performUpdate(java.lang.String r32, com.openminis.app.sandbox.offload.SessionsUpdateRules.Request r33, kotlin.coroutines.Continuation<? super com.openminis.app.sandbox.offload.SessionsUpdateRules.Outcome> r34) {
        /*
            Method dump skipped, instruction units count: 2400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.sandbox.offload.SessionsOffloadHandler.performUpdate(java.lang.String, com.openminis.app.sandbox.offload.SessionsUpdateRules$Request, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final NativeOffloadResult updateFail(OffloadArgs args, String code, String msg) throws JSONException {
        JSONObject error = new JSONObject().put("code", code).put("message", msg);
        if (Intrinsics.areEqual(code, SessionsUpdateRules.INVALID_ICON)) {
            error.put("valid_icons", new JSONArray((Collection) SessionsUpdateRules.INSTANCE.getICON_NAMES()));
        }
        JSONObject err = new JSONObject().put("ok", false).put("tool", TOOL_NAME).put("action", "update").put("error", error).put("timestamp", INSTANCE.isoNow());
        int exit = (Intrinsics.areEqual(code, SessionsUpdateRules.INVALID_ARGUMENTS) || Intrinsics.areEqual(code, SessionsUpdateRules.INVALID_ICON)) ? 2 : 1;
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = err.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(exit, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final NativeOffloadResult cmdGroups(OffloadArgs args) throws JSONException {
        Iterable iterable = (Iterable) BuildersKt__BuildersKt.runBlocking$default(null, new SessionsOffloadHandler$cmdGroups$rows$1(this, null), 1, null);
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdGroups$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Triple it = (Triple) t2;
                Boolean boolValueOf = Boolean.valueOf(((FolderEntity) it.getFirst()).getPinnedAt() != null);
                Triple it2 = (Triple) t;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(((FolderEntity) it2.getFirst()).getPinnedAt() != null));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdGroups$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it = (Triple) t2;
                long pinnedAt = ((FolderEntity) it.getFirst()).getPinnedAt();
                if (pinnedAt == null) {
                    pinnedAt = 0L;
                }
                Long l = pinnedAt;
                Triple it2 = (Triple) t;
                Long pinnedAt2 = ((FolderEntity) it2.getFirst()).getPinnedAt();
                return ComparisonsKt.compareValues(l, pinnedAt2 != null ? pinnedAt2 : (Comparable) 0L);
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdGroups$$inlined$thenByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it = (Triple) t2;
                Boolean boolValueOf = Boolean.valueOf(it.getThird() != null);
                Triple it2 = (Triple) t;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it2.getThird() != null));
            }
        };
        List<Triple> rows = CollectionsKt.sortedWith(iterable, new Comparator() { // from class: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdGroups$$inlined$thenByDescending$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it = (Triple) t2;
                long j = (Long) it.getThird();
                if (j == null) {
                    j = 0L;
                }
                Long l = j;
                Triple it2 = (Triple) t;
                Long l2 = (Long) it2.getThird();
                return ComparisonsKt.compareValues(l, l2 != null ? l2 : (Comparable) 0L);
            }
        });
        JSONArray arr = new JSONArray();
        for (Triple triple : rows) {
            FolderEntity f = (FolderEntity) triple.component1();
            int count = ((Number) triple.component2()).intValue();
            arr.put(new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, f.getName()).put("session_count", count));
        }
        JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("groups", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return emit("groups", jSONObjectPut, args, true);
    }

    private final List<String> parseIds(OffloadArgs args) {
        String raw = args.get("ids");
        if (raw == null) {
            return null;
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List parts = (List) destination$iv$iv2;
        if (parts.isEmpty()) {
            return null;
        }
        return parts;
    }

    private final List<String> parseKeywords(OffloadArgs args) {
        String raw = args.get("keywords");
        if (raw == null) {
            return null;
        }
        Iterable $this$filter$iv = new Regex("\\s+").split(raw, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List parts = (List) destination$iv$iv;
        if (parts.isEmpty()) {
            return null;
        }
        return parts;
    }

    private final Long parseDate(String raw) {
        Object objM13175constructorimpl;
        String str = raw;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SessionsOffloadHandler sessionsOffloadHandler = this;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            sdf.setTimeZone(TimeZone.getDefault());
            sdf.setLenient(false);
            Date date = sdf.parse(raw);
            objM13175constructorimpl = Result.m13175constructorimpl(date != null ? Long.valueOf(date.getTime()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Long) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final Long parseEndDate(String raw) {
        Long date = parseDate(raw);
        if (date == null) {
            return null;
        }
        long ms = date.longValue();
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(ms);
        cal.add(6, 1);
        return Long.valueOf(cal.getTimeInMillis() - 1);
    }

    private final int parseLimit(OffloadArgs args) {
        Integer num = args.getInt("limit");
        if (num != null) {
            int raw = num.intValue();
            return RangesKt.coerceIn(raw, 1, 100);
        }
        return 50;
    }

    static /* synthetic */ NativeOffloadResult emit$default(SessionsOffloadHandler sessionsOffloadHandler, String str, JSONObject jSONObject, OffloadArgs offloadArgs, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return sessionsOffloadHandler.emit(str, jSONObject, offloadArgs, z);
    }

    private final NativeOffloadResult emit(String action, JSONObject data, OffloadArgs args, boolean timestamp) throws JSONException {
        JSONObject envelope = new JSONObject().put("ok", true).put("tool", TOOL_NAME).put("action", action).put("data", data);
        if (timestamp) {
            envelope.put("timestamp", INSTANCE.isoNow());
        }
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = envelope.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final JSONObject errorEnvelope(String action, String code, String msg) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("tool", TOOL_NAME).put("action", action).put("data", new JSONObject().put("error", code).put("message", msg));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: SessionsOffloadHandler.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u0005H\u0002J?\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001cJ#\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00152\u0006\u0010!\u001a\u00020\bH\u0000¢\u0006\u0002\b\"J#\u0010#\u001a\u00020\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00152\u0006\u0010!\u001a\u00020\bH\u0000¢\u0006\u0002\b&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/openminis/app/sandbox/offload/SessionsOffloadHandler$Companion;", "", "<init>", "()V", "TAG", "", "TOOL_NAME", "DEFAULT_LIMIT", "", "MAX_LIMIT", "EXIT_INVALID_ARGS", "TITLE_AUTO_TIMEOUT_MS", "", "isoNow", "DATE_FMT", "Ljava/text/SimpleDateFormat;", "statusData", "Lorg/json/JSONObject;", "session", "Lcom/openminis/app/data/db/ChatSessionEntity;", "rows", "", "Lcom/openminis/app/data/db/MessageEntity;", "isRunning", "", "termination", "Lcom/openminis/app/agent/jobs/SubAgentTermination;", "group", "statusData$app_githubDebug", "toolCallsJson", "Lorg/json/JSONArray;", "uses", "Lcom/openminis/app/data/repository/OffloadToolUse;", "maxChars", "toolCallsJson$app_githubDebug", "toolResultsJson", "results", "Lcom/openminis/app/data/repository/OffloadToolResult;", "toolResultsJson$app_githubDebug", "HELP_TEXT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String isoNow() {
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US).format(new Date());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public static /* synthetic */ JSONObject statusData$app_githubDebug$default(Companion companion, ChatSessionEntity chatSessionEntity, List list, boolean z, SubAgentTermination subAgentTermination, String str, int i, Object obj) {
            String str2;
            if ((i & 16) == 0) {
                str2 = str;
            } else {
                str2 = "";
            }
            return companion.statusData$app_githubDebug(chatSessionEntity, list, z, subAgentTermination, str2);
        }

        public final JSONObject statusData$app_githubDebug(ChatSessionEntity session, List<MessageEntity> rows, boolean isRunning, SubAgentTermination termination, String group) throws JSONException {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(rows, "rows");
            Intrinsics.checkNotNullParameter(group, "group");
            Pair<String, SubAgentToolSnapshot> pairLastActivity = SubAgentTerminationRules.INSTANCE.lastActivity(rows);
            String lastAssistant = pairLastActivity.component1();
            SubAgentToolSnapshot tool = pairLastActivity.component2();
            String str = lastAssistant;
            if (str.length() == 0) {
                String lastMessage = session.getLastMessage();
                if (lastMessage == null) {
                    lastMessage = "";
                }
                str = lastMessage;
            }
            String lastMessage2 = str;
            JSONObject jSONObjectPut = new JSONObject().put("session_id", session.getId());
            String title = session.getTitle();
            if (title == null) {
                title = "";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put(ChatSearchUnits.TITLE, title).put("model_name", session.getModelId()).put("is_running", isRunning).put("last_message", lastMessage2);
            String name = tool != null ? tool.getName() : null;
            if (name == null) {
                name = "";
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("last_tool", name).put("updated_at", SessionsOffloadHandler.DATE_FMT.format(new Date(session.getUpdatedAt()))).put("group", group);
            String category = session.getCategory();
            JSONObject data = jSONObjectPut3.put("icon", category != null ? category : "");
            if (tool != null) {
                if (tool.getStatus().length() > 0) {
                    data.put("last_tool_status", tool.getStatus());
                }
                if (tool.getSummary().length() > 0) {
                    data.put("last_tool_result", tool.getSummary());
                }
            }
            String it = session.getParentSessionId();
            if (it != null) {
                data.put("parent_session_id", it);
            }
            if (termination != null) {
                Intrinsics.checkNotNull(data);
                termination.putPayload(data);
            }
            Intrinsics.checkNotNull(data);
            return data;
        }

        public final JSONArray toolCallsJson$app_githubDebug(List<OffloadToolUse> uses, int maxChars) throws JSONException {
            Intrinsics.checkNotNullParameter(uses, "uses");
            JSONArray out = new JSONArray();
            for (OffloadToolUse tu : uses) {
                JSONObject call = new JSONObject().put("tool_use_id", tu.getToolUseId()).put(HintConstants.AUTOFILL_HINT_NAME, tu.getName()).put("input", StringsKt.take(tu.getInput(), maxChars));
                if (tu.getInput().length() > maxChars) {
                    call.put("input_truncated", true);
                }
                out.put(call);
            }
            return out;
        }

        public final JSONArray toolResultsJson$app_githubDebug(List<OffloadToolResult> results, int maxChars) throws JSONException {
            Intrinsics.checkNotNullParameter(results, "results");
            JSONArray out = new JSONArray();
            for (OffloadToolResult tr : results) {
                JSONObject res = new JSONObject().put("tool_use_id", tr.getToolUseId()).put("success", tr.getSuccess()).put("output", StringsKt.take(tr.getOutput(), maxChars));
                if (tr.getOutput().length() > maxChars) {
                    res.put("output_truncated", true);
                }
                out.put(res);
            }
            return out;
        }
    }

    static {
        SimpleDateFormat $this$DATE_FMT_u24lambda_u2433 = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
        $this$DATE_FMT_u24lambda_u2433.setTimeZone(TimeZone.getDefault());
        DATE_FMT = $this$DATE_FMT_u24lambda_u2433;
    }
}
