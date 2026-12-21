package com.openminis.app.agent.jobs;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.shell.HelperHandoff;
import com.omegabot.core.OmegaScope;
import com.openminis.app.R;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.ToolBlockStatus;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HelperRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006¢\u0001£\u0001¤\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J.\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fJ.\u0010 \u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fJ\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020$J\"\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005J\u0016\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u000200J\u000e\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\fJ\u000e\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005J\u0018\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u00020\tJ\u000e\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u00020\tJ\u000e\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005J*\u0010=\u001a\u00020\u00052\f\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050BJ\u000e\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\tJ\u000e\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u0005J\u0006\u0010G\u001a\u00020\u0005J\u0016\u0010I\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u0005J\u0016\u0010K\u001a\u0004\u0018\u00010L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0?Jt\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\t2\b\u0010V\u001a\u0004\u0018\u00010\u00052\f\u0010W\u001a\b\u0012\u0004\u0012\u00020X0?2\u0006\u0010Y\u001a\u00020\u00052\b\u0010Z\u001a\u0004\u0018\u00010L2\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020]2\b\b\u0002\u0010^\u001a\u00020\u0011J \u0010_\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u00052\b\u0010`\u001a\u0004\u0018\u00010PJ\u0012\u0010a\u001a\u0004\u0018\u00010b2\b\u0010c\u001a\u0004\u0018\u00010\u0005J\u001a\u0010d\u001a\u00020e2\b\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010f\u001a\u0004\u0018\u00010\u0005J\u001a\u0010g\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010f\u001a\u0004\u0018\u00010\u0005J\u001f\u0010h\u001a\u0004\u0018\u00010\f2\u0006\u0010i\u001a\u00020e2\b\u0010f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010jJ\u0016\u0010k\u001a\u00020\u00052\u0006\u0010l\u001a\u00020\f2\u0006\u0010m\u001a\u00020\u0005J\u0016\u0010n\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u0010m\u001a\u00020\u0005J8\u0010o\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\u00052\u0006\u0010q\u001a\u00020\u00052\u0006\u0010r\u001a\u00020\u00112\b\b\u0002\u0010s\u001a\u00020\tJ\u0083\u0002\u0010f\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u00052\u0006\u0010t\u001a\u00020\u00052\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020\u00052\u0006\u0010x\u001a\u00020\f2\u0006\u0010r\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\b\b\u0002\u0010y\u001a\u00020\u00052\n\b\u0002\u0010z\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010{\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010|\u001a\u0004\u0018\u00010}2\n\b\u0002\u0010~\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u007f\u001a\u00020\t2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\t2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010`\u001a\u0004\u0018\u00010PJ\u0083\u0001\u0010\u0088\u0001\u001a\u00030\u0089\u0001*\u00030\u0089\u00012\b\u0010t\u001a\u0004\u0018\u00010\u00052\b\u0010u\u001a\u0004\u0018\u00010v2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010}2\n\b\u0002\u0010~\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u007f\u001a\u00020\t2\u000b\b\u0002\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00052\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005JG\u0010\u008b\u0001\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010t\u001a\u00020\u00052\u0006\u0010u\u001a\u00020v2\u0007\u0010\u008c\u0001\u001a\u00020\f2\u0007\u0010\u008d\u0001\u001a\u00020\t2\f\b\u0002\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001J\u0010\u0010\u0090\u0001\u001a\u00020\t2\u0007\u0010\u0091\u0001\u001a\u00020\u0005J\u0012\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0093\u0001\u001a\u00020\u0005J\u0011\u0010\u0094\u0001\u001a\u00020\u00052\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001J9\u0010\u0097\u0001\u001a\u00020\u00052\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050?2\u0006\u0010x\u001a\u00020\f2\u0007\u0010\u0099\u0001\u001a\u00020\u00112\u0007\u0010\u009a\u0001\u001a\u00020\u00112\u0007\u0010\u009b\u0001\u001a\u00020\u0011J\u0018\u0010\u009c\u0001\u001a\u00030\u009d\u00012\u000e\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010?J\u0010\u0010 \u0001\u001a\u00020\u00052\u0007\u0010¡\u0001\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006¥\u0001"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperRunner;", "", "<init>", "()V", "TOOL_NAME", "", "LEGACY_TOOL_NAME", "LEGACY_STATUS_TOOL_NAME", "isSubAgentToolName", "", HintConstants.AUTOFILL_HINT_NAME, "MAX_TURNS", "", "MAX_PER_ASSISTANT_TURN", "DEFAULT_MINUTES", "MAX_MINUTES", "WRAP_UP_GRACE_MS", "", "WRAP_UP_TOOL_PATIENCE_MS", "PROGRESS_INTERVAL_FREQUENT_MS", "PROGRESS_INTERVAL_MODERATE_MS", "PROGRESS_LAST_MESSAGE_MAX_CHARS", "QUEUED_REENTRY_KEY", "QUEUED_RESUME_CHILD_KEY", "STEER_NUDGE_PROMPT", "shouldContinueForSteer", "isHelper", "isEmptyTurn", "turn", "turnCap", "pendingSteers", "CLOSING_NUDGE_TEXT", "shouldSendClosingRequest", "alreadySent", "turnHasText", "parseArgs", "Lcom/openminis/app/agent/jobs/DelegateTaskArgs;", "argsJson", "childPrompt", "args", "childSessionTitle", "context", "Landroid/content/Context;", ChatSearchUnits.TITLE, "subAgentName", "stripChildSessionTitlePrefix", "wrapUpPrompt", HelperHandoff.KEY_REASON, "Lcom/openminis/app/agent/jobs/HelperWrapUpReason;", "TURN_WARNING_LEAD", "turnBudgetWarning", "remaining", "emptyResultNote", NotificationCompat.CATEGORY_STATUS, "identitySection", "cfg", "Lcom/openminis/app/agent/jobs/HelperConfig;", "browserEnabled", "browserSharingSection", "subAgentInstructionsSection", "instructions", "subAgentRosterSection", "roster", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "groupName", "Lkotlin/Function1;", "systemPromptBullet", "enabled", "isQueuedLive", "toolUseId", "resumeNotice", "NO_DELIVERABLE", "resolvedStatus", "result", "lastToolSnapshot", "Lcom/openminis/app/agent/jobs/SubAgentToolSnapshot;", "messages", "Lcom/openminis/app/ui/chat/ChatMessage;", "terminationOf", "Lcom/openminis/app/agent/jobs/SubAgentTermination;", "childSessionId", "jobId", "parentSessionId", "loopStatus", "budgetExpired", "errorText", "history", "Lcom/openminis/app/data/model/LLMMessage;", "resultText", "lastTool", "closingAttempted", "delivery", "Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;", "nowMs", "reportedStatus", "termination", "errorKind", "Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;", "raw", "classifyCall", "Lcom/openminis/app/agent/jobs/HelperRunner$SubAgentCall;", "resultJson", "isControlOnly", "controlCount", NotificationCompat.CATEGORY_CALL, "(Lcom/openminis/app/agent/jobs/HelperRunner$SubAgentCall;Ljava/lang/String;)Ljava/lang/Integer;", "queuedJson", "queuedBehind", "detail", "rejectionJson", "progressJson", "tool", MainScreenWatch.KEY_ACTIVITY, "elapsedMs", Routes.BACKGROUND, "modelLabel", "tierUsed", "Lcom/openminis/app/agent/jobs/HelperModelTier;", "tierRequested", "turns", ShellService.KEY_COPY_SUMMARY, "deliveredAs", "agentName", "modelOrigin", "Lcom/openminis/app/agent/jobs/HelperModelOrigin;", "modelGroupName", "modelGroupUnavailable", "wasResumed", "resolvedEntryId", "resolvedProviderLabel", "resolvedProviderType", "resolvedModelId", "resolvedModelName", "thinkingLevel", "RESUMED_NOTE", "putModelIdentity", "Lorg/json/JSONObject;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "backgroundStartJson", "minutes", "converted", "resolution", "Lcom/openminis/app/agent/jobs/HelperModelResolution;", "isRunningPayload", "content", "childSessionIdFrom", "blockContent", "statusWord", "state", "Lcom/openminis/app/agent/jobs/AgentJobState;", "runSummaryLine", "toolNames", "inputTokens", "outputTokens", "cacheRead", "childRunFacts", "Lcom/openminis/app/agent/jobs/HelperRunner$ChildRunFacts;", "rows", "Lcom/openminis/app/data/db/MessageEntity;", "formatClock", "ms", "ErrorKind", "SubAgentCall", "ChildRunFacts", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperRunner {
    public static final int $stable = 0;
    public static final String CLOSING_NUDGE_TEXT = "<system-reminder>This note is from the app, not from the delegating agent. Your last reply contained no text, so the delegating agent has received nothing from you. Tools are no longer available. Write your final answer now from what you already have: the deliverable itself, what you finished, what failed (including any tool error above) and what is left. Mark anything you could not verify as unverified.</system-reminder>";
    public static final int DEFAULT_MINUTES = 10;
    public static final HelperRunner INSTANCE = new HelperRunner();
    public static final String LEGACY_STATUS_TOOL_NAME = "agent_status";
    public static final String LEGACY_TOOL_NAME = "delegate_task";
    public static final int MAX_MINUTES = 60;
    public static final int MAX_PER_ASSISTANT_TURN = 3;
    public static final int MAX_TURNS = 500;
    public static final String NO_DELIVERABLE = "no_deliverable";
    public static final long PROGRESS_INTERVAL_FREQUENT_MS = 15000;
    public static final long PROGRESS_INTERVAL_MODERATE_MS = 60000;
    public static final int PROGRESS_LAST_MESSAGE_MAX_CHARS = 800;
    public static final String QUEUED_REENTRY_KEY = "__from_queue";
    public static final String QUEUED_RESUME_CHILD_KEY = "__resume_child";
    public static final String RESUMED_NOTE = "This run was interrupted and resumed; its tool context was lost at that point, and the elapsed/turn counts cover only the resumed part. Verify anything that depended on a page or process staying open.";
    public static final String STEER_NUDGE_PROMPT = "The delegating agent has sent you a course correction. Read it and continue.";
    public static final String TOOL_NAME = "subagent_task";
    public static final int TURN_WARNING_LEAD = 3;
    public static final long WRAP_UP_GRACE_MS = 90000;
    public static final long WRAP_UP_TOOL_PATIENCE_MS = 20000;

    /* JADX INFO: compiled from: HelperRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ToolBlockStatus.values().length];
            try {
                iArr[ToolBlockStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ToolBlockStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ToolBlockStatus.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SubAgentCall.values().length];
            try {
                iArr2[SubAgentCall.STATUS.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[SubAgentCall.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AgentJobState.values().length];
            try {
                iArr3[AgentJobState.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private HelperRunner() {
    }

    public final boolean isSubAgentToolName(String name) {
        return Intrinsics.areEqual(name, "subagent_task") || Intrinsics.areEqual(name, LEGACY_TOOL_NAME) || Intrinsics.areEqual(name, LEGACY_STATUS_TOOL_NAME);
    }

    public final boolean shouldContinueForSteer(boolean isHelper, boolean isEmptyTurn, int turn, int turnCap, int pendingSteers) {
        return isHelper && !isEmptyTurn && pendingSteers > 0 && turn + 1 < turnCap;
    }

    public final boolean shouldSendClosingRequest(boolean isHelper, boolean alreadySent, boolean turnHasText, int turn, int turnCap) {
        return isHelper && !alreadySent && !turnHasText && turn + 1 < turnCap;
    }

    public final DelegateTaskArgs parseArgs(String argsJson) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            HelperRunner helperRunner = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(argsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = new JSONObject();
        }
        JSONObject o = (JSONObject) objM13175constructorimpl;
        String strOptString = o.optString(DshToolRegistry.TITLE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String title = StringsKt.trim((CharSequence) strOptString).toString();
        String strOptString2 = o.optString(MainScreenWatch.KEY_TASK, "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String task = StringsKt.trim((CharSequence) strOptString2).toString();
        String str = "primary";
        String strOptString3 = o.optString("model_tier", "primary");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String tierRaw = StringsKt.trim((CharSequence) strOptString3).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(tierRaw, "toLowerCase(...)");
        String strOptString4 = o.optString("agent", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String string = StringsKt.trim((CharSequence) strOptString4).toString();
        if (string.length() == 0) {
            string = null;
        }
        String agentName = string;
        SubAgentModelChoice.Companion companion3 = SubAgentModelChoice.INSTANCE;
        String strOptString5 = o.optString("model_choice", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        SubAgentModelChoice modelChoice = companion3.parse(StringsKt.trim((CharSequence) strOptString5).toString());
        int minutesRaw = o.has("max_minutes") ? (int) o.optDouble("max_minutes", 10.0d) : 10;
        String strOptString6 = o.optString("progress_report", VoiceRole.NONE);
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        String level = StringsKt.trim((CharSequence) strOptString6).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(level, "toLowerCase(...)");
        String strTake = title;
        if (strTake.length() == 0) {
            strTake = StringsKt.take(task, 40);
        }
        String str2 = strTake;
        String strOptString7 = o.optString("context", "");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String level2 = StringsKt.trim((CharSequence) strOptString7).toString();
        HelperModelTier helperModelTier = HelperModelTier.INSTANCE.parse(tierRaw);
        String str3 = tierRaw;
        if (!(str3.length() == 0)) {
            str = str3;
        }
        return new DelegateTaskArgs(str2, task, level2, helperModelTier, str, agentName, modelChoice, RangesKt.coerceIn(minutesRaw, 1, 60), o.has("wait") ? o.optBoolean("wait", false) : false, SetsKt.setOf((Object[]) new String[]{VoiceRole.NONE, "frequent", "moderate"}).contains(level) ? level : VoiceRole.NONE);
    }

    public final String childPrompt(DelegateTaskArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.getContext().length() == 0) {
            return args.getTask();
        }
        return args.getTask() + "\n\n--- Context from the delegating agent ---\n" + args.getContext();
    }

    public static /* synthetic */ String childSessionTitle$default(HelperRunner helperRunner, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return helperRunner.childSessionTitle(context, str, str2);
    }

    public final String childSessionTitle(Context context, String title, String subAgentName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        String label = context.getString(R.string.helper_label);
        Intrinsics.checkNotNullExpressionValue(label, "getString(...)");
        String name = subAgentName != null ? StringsKt.trim((CharSequence) subAgentName).toString() : null;
        if (name == null) {
            name = "";
        }
        return (name.length() == 0 ? new StringBuilder().append(label) : new StringBuilder().append(label).append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(name)).append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(title).toString();
    }

    public final String stripChildSessionTitlePrefix(Context context, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        String t = title;
        for (String prefix : CollectionsKt.listOf((Object[]) new String[]{context.getString(R.string.helper_label) + ScheduledTaskDetailModel.CARD_SEPARATOR, "Agent · ", "Helper · ", "代理任务 · ", "帮手 · "})) {
            if (StringsKt.startsWith$default(t, prefix, false, 2, (Object) null)) {
                t = StringsKt.removePrefix(t, (CharSequence) prefix);
            }
        }
        return t;
    }

    public final String wrapUpPrompt(HelperWrapUpReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        String why = reason == HelperWrapUpReason.TURNS ? "You have used all of your tool rounds." : "Your time budget is up.";
        return "[" + why + " Tools are no longer available for this turn.]\nWrite your final answer NOW from what you already have. It must contain the complete deliverable itself — the full report, document, list or answer the task asked for — not a description of what you did, not a pointer to a file, not a request for more time. Mark anything you could not verify as unverified. This message is returned to the parent agent verbatim.";
    }

    public final String turnBudgetWarning(int remaining) {
        return "[Budget check: " + remaining + " tool " + (remaining == 1 ? "round" : "rounds") + " left before tools are withdrawn.] Stop investigating now and spend what is left on finishing: if the task asked you to write a file or produce an artifact, do it in the next round, then write your final answer. Remember the final message must contain the complete deliverable itself, not a pointer to it.";
    }

    public final String emptyResultNote(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return "(the agent ended with status " + status + " before writing a final answer; there is no deliverable — re-delegate with a narrower task or a larger budget rather than reading its transcript)";
    }

    public static /* synthetic */ String identitySection$default(HelperRunner helperRunner, HelperConfig helperConfig, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return helperRunner.identitySection(helperConfig, z);
    }

    public final String identitySection(HelperConfig cfg, boolean browserEnabled) {
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        return "You are running as a helper (sub-agent) inside an app called Omega, on an Android device with a fully functional Linux shell (Alpine Linux, aarch64). This is the calling environment, not your identity — keep your own model identity unchanged.\nA parent agent delegated ONE focused task to you: \"" + cfg.getTitle() + "\". You cannot see the parent conversation and it cannot see yours; everything you need is in the task text. Work the task to completion using your tools, then finish with a single clear final answer — that final message is returned verbatim to the parent agent as the result, and it is the ONLY thing the parent receives. So the final message must contain the complete deliverable itself: the full report, document, list, code or answer the task asked for, in full — never a summary of what you did, a pointer to a file you wrote, or \"see above\". If you produced a file, paste its full content into the final message as well. Do not ask the parent or the user questions; make reasonable assumptions and state them. Do not restate the task or add meta-commentary. Do not create scheduled tasks or delegate further.\n" + browserSharingSection(browserEnabled) + OmegaScope.INSTANCE.getHELPER_BLOCK() + "You have at most " + cfg.getMaxTurns() + " tool rounds; on the last one tools are withdrawn and you are asked to write the deliverable from what you have, so start writing before you run out. If the task genuinely exceeds what you can do at your capability level, end your final message with a line `[ESCALATE] <one-line reason>` so the parent can rerun it on a stronger model.\n\n" + subAgentInstructionsSection(cfg.getAgentInstructions());
    }

    public final String browserSharingSection(boolean browserEnabled) {
        return !browserEnabled ? "" : "Browser: the browser is shared with the parent and with other agents. You may only use your own tabs (up to 2); list_tabs shows just yours. To open a page, navigate (a tab of yours is picked or created) or use new_tab; never guess tab ids you did not receive, and reuse your tabs by navigating them instead of opening more.\n";
    }

    public final String subAgentInstructionsSection(String instructions) {
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        String trimmed = StringsKt.trim((CharSequence) instructions).toString();
        return trimmed.length() == 0 ? "" : "\n--- Sub agent instructions (set by the user) ---\n" + trimmed + "\n\n";
    }

    public final String subAgentRosterSection(List<SubAgentDefinition> roster, Function1<? super String, String> groupName) {
        String model;
        Intrinsics.checkNotNullParameter(roster, "roster");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        if (roster.isEmpty()) {
            return "";
        }
        List lines = CollectionsKt.mutableListOf("Available sub agents (pass the name as subagent_task.agent):");
        for (SubAgentDefinition def : roster) {
            String desc = StringsKt.trim((CharSequence) StringsKt.take(def.getDescription(), 200)).toString();
            String it = def.getModelGroupId();
            String pinned = it != null ? groupName.invoke(it) : null;
            if (pinned != null) {
                model = "fixed — " + pinned;
            } else {
                model = "Auto — you choose with model_choice";
            }
            lines.add("- " + def.getName() + " — " + desc + " Model: " + model + ".");
        }
        lines.add("Prefer a specific sub agent when its description matches; otherwise use the general one.");
        return CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null) + StringUtils.LF;
    }

    public final String systemPromptBullet(boolean enabled) {
        return !enabled ? "" : "- subagent_task: Delegate a self-contained task to a sub agent that runs its own tool loop in an isolated hidden session, and inspect or stop the ones you started. Full contract in the tool schema. Two things it does not say: the `<agent_callback>` result and progress messages are written by the system, not typed by the user; and while a sub agent runs the user sees it in the tool bar and can watch or stop it.\n";
    }

    public final boolean isQueuedLive(String toolUseId) {
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        return AgentJobRegistry.INSTANCE.isQueued(toolUseId);
    }

    public final String resumeNotice() {
        return "[This run was interrupted and has been resumed. The tool results above are still valid, but all live state is gone: browser tabs are closed, shell processes have ended, and anything unsaved is lost. Files in the workspace are still there. Continue from what the transcript already establishes — reopen pages or re-run commands when you need them, and do not assume anything is still open.]";
    }

    public final String resolvedStatus(String status, String result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return (Intrinsics.areEqual(status, "completed") && !SubAgentTerminationRules.INSTANCE.isFinalAnswer(result)) ? NO_DELIVERABLE : status;
    }

    public final SubAgentToolSnapshot lastToolSnapshot(List<ChatMessage> messages) {
        Object element$iv;
        String word;
        AssistantBlock it;
        Intrinsics.checkNotNullParameter(messages, "messages");
        for (ChatMessage msg : CollectionsKt.asReversed(messages)) {
            if (Intrinsics.areEqual(msg.getRole(), "assistant")) {
                List<AssistantBlock> toolBlocks = msg.getToolBlocks();
                ListIterator<AssistantBlock> listIterator = toolBlocks.listIterator(toolBlocks.size());
                do {
                    if (listIterator.hasPrevious()) {
                        element$iv = listIterator.previous();
                        it = (AssistantBlock) element$iv;
                    } else {
                        element$iv = null;
                        break;
                    }
                } while (!(Intrinsics.areEqual(it.getKind(), ScriptedToolTurn.STOP_REASON) && it.getToolStatus() != null));
                AssistantBlock block = (AssistantBlock) element$iv;
                if (block != null) {
                    ToolBlockStatus toolStatus = block.getToolStatus();
                    switch (toolStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[toolStatus.ordinal()]) {
                        case 1:
                            word = "success";
                            break;
                        case 2:
                        case 3:
                            word = "failed";
                            break;
                        case 4:
                            word = RemoteStatus.CANCELLED;
                            break;
                        default:
                            word = "running";
                            break;
                    }
                    String toolName = block.getToolName();
                    if (toolName.length() == 0) {
                        toolName = "tool";
                    }
                    String name = toolName;
                    if (!StringsKt.isBlank(block.getToolTitle())) {
                        name = name + " \"" + SubAgentTerminationRules.INSTANCE.summarize(block.getToolTitle(), 80) + "\"";
                    }
                    return new SubAgentToolSnapshot(name, word, SubAgentTerminationRules.summarize$default(SubAgentTerminationRules.INSTANCE, block.getContent(), 0, 2, null));
                }
            }
        }
        return null;
    }

    public static /* synthetic */ SubAgentTermination terminationOf$default(HelperRunner helperRunner, String str, String str2, String str3, String str4, boolean z, String str5, List list, String str6, SubAgentToolSnapshot subAgentToolSnapshot, boolean z2, SubAgentTermination.Delivery delivery, long j, int i, Object obj) {
        long jCurrentTimeMillis;
        if ((i & 2048) == 0) {
            jCurrentTimeMillis = j;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return helperRunner.terminationOf(str, str2, str3, str4, z, str5, list, str6, subAgentToolSnapshot, z2, delivery, jCurrentTimeMillis);
    }

    public final SubAgentTermination terminationOf(String childSessionId, String jobId, String parentSessionId, String loopStatus, boolean budgetExpired, String errorText, List<LLMMessage> history, String resultText, SubAgentToolSnapshot lastTool, boolean closingAttempted, SubAgentTermination.Delivery delivery, long nowMs) {
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(loopStatus, "loopStatus");
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(resultText, "resultText");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        boolean hasFinal = SubAgentTerminationRules.INSTANCE.isFinalAnswer(resultText) && SubAgentTerminationRules.INSTANCE.endsWithFinalTurn(SubAgentTerminationRules.INSTANCE.shapesOf(history));
        String loop = (Intrinsics.areEqual(loopStatus, RemoteStatus.CANCELLED) || Intrinsics.areEqual(loopStatus, "timeout")) ? loopStatus : "completed";
        Pair<SubAgentTermination.Reason, String> pairClassify = SubAgentTerminationRules.INSTANCE.classify(new SubAgentRunEnd(loop, false, budgetExpired, errorText, hasFinal, lastTool != null ? lastTool.getStatus() : null, 2, null));
        SubAgentTermination.Reason reason = pairClassify.component1();
        String detail = pairClassify.component2();
        return new SubAgentTermination(childSessionId, jobId, parentSessionId, reason, detail, lastTool != null ? lastTool.getName() : null, lastTool != null ? lastTool.getStatus() : null, lastTool != null ? lastTool.getSummary() : null, (reason == SubAgentTermination.Reason.COMPLETED || StringsKt.isBlank(resultText)) ? false : true, closingAttempted, delivery, null, nowMs, Long.valueOf(nowMs), 2048, null);
    }

    public final String reportedStatus(String loopStatus, String result, SubAgentTermination termination) {
        Intrinsics.checkNotNullParameter(loopStatus, "loopStatus");
        Intrinsics.checkNotNullParameter(result, "result");
        String s = resolvedStatus(loopStatus, result);
        return (!Intrinsics.areEqual(s, "completed") || termination == null || termination.getReason() == SubAgentTermination.Reason.COMPLETED) ? s : NO_DELIVERABLE;
    }

    /* JADX INFO: compiled from: HelperRunner.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;", "", "res", "", "<init>", "(Ljava/lang/String;II)V", "getRes", "()I", "CONTEXT_LIMIT", "RATE_LIMITED", "QUOTA_EXHAUSTED", "PROVIDER_OVERLOADED", "TIMED_OUT", "AUTH_FAILED", "NETWORK_ERROR", "CANCELLED", "wire", "", "getWire", "()Ljava/lang/String;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ErrorKind {
        CONTEXT_LIMIT(R.string.agent_error_context_limit),
        RATE_LIMITED(R.string.agent_error_rate_limited),
        QUOTA_EXHAUSTED(R.string.agent_error_quota_exhausted),
        PROVIDER_OVERLOADED(R.string.agent_error_provider_overloaded),
        TIMED_OUT(R.string.agent_error_timed_out),
        AUTH_FAILED(R.string.agent_error_auth_failed),
        NETWORK_ERROR(R.string.agent_error_network),
        CANCELLED(R.string.agent_error_cancelled);

        private final int res;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        ErrorKind(int res) {
            this.res = res;
        }

        public final int getRes() {
            return this.res;
        }

        public final String getWire() {
            String lowerCase = name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }

        /* JADX INFO: compiled from: HelperRunner.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind$Companion;", "", "<init>", "()V", "fromWire", "Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;", "v", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ErrorKind fromWire(String v) {
                Object obj = null;
                if (v == null) {
                    return null;
                }
                Iterable $this$firstOrNull$iv = ErrorKind.getEntries();
                for (Object element$iv : $this$firstOrNull$iv) {
                    ErrorKind it = (ErrorKind) element$iv;
                    if (Intrinsics.areEqual(it.getWire(), v)) {
                        obj = element$iv;
                        break;
                    }
                }
                return (ErrorKind) obj;
            }
        }

        public static EnumEntries<ErrorKind> getEntries() {
            return $ENTRIES;
        }
    }

    public final ErrorKind errorKind(String raw) {
        String string;
        if (raw != null && (string = StringsKt.trim((CharSequence) raw).toString()) != null) {
            String s = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
            if (s != null) {
                if (!(s.length() > 0)) {
                    s = null;
                }
                if (s != null) {
                    if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "context", false, 2, (Object) null) || (!StringsKt.contains$default((CharSequence) s, (CharSequence) "length", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "window", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "too long", false, 2, (Object) null))) {
                        if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "rate limit", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "429", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "too many requests", false, 2, (Object) null)) {
                            if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "quota", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "insufficient", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "credit", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "billing", false, 2, (Object) null)) {
                                if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "overload", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "529", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "503", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "unavailable", false, 2, (Object) null)) {
                                    if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "timed out", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "timeout", false, 2, (Object) null)) {
                                        if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "unauthor", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "401", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "403", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "api key", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "credential", false, 2, (Object) null)) {
                                            if (!StringsKt.contains$default((CharSequence) s, (CharSequence) "offline", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) Routes.NETWORK, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "connection", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "host", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, (CharSequence) "internet", false, 2, (Object) null)) {
                                                if (StringsKt.contains$default((CharSequence) s, (CharSequence) "cancel", false, 2, (Object) null)) {
                                                    return ErrorKind.CANCELLED;
                                                }
                                                return null;
                                            }
                                            return ErrorKind.NETWORK_ERROR;
                                        }
                                        return ErrorKind.AUTH_FAILED;
                                    }
                                    return ErrorKind.TIMED_OUT;
                                }
                                return ErrorKind.PROVIDER_OVERLOADED;
                            }
                            return ErrorKind.QUOTA_EXHAUSTED;
                        }
                        return ErrorKind.RATE_LIMITED;
                    }
                    return ErrorKind.CONTEXT_LIMIT;
                }
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: HelperRunner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperRunner$SubAgentCall;", "", "<init>", "(Ljava/lang/String;I)V", "DELEGATE", "STATUS", "RESUME", "STEER", "CANCEL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SubAgentCall {
        DELEGATE,
        STATUS,
        RESUME,
        STEER,
        CANCEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<SubAgentCall> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final SubAgentCall classifyCall(String argsJson, String resultJson) {
        String it;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        if (argsJson != null) {
            HelperRunner helperRunner = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                String strOptString = new JSONObject(argsJson).optString("action", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String lowerCase = StringsKt.trim((CharSequence) strOptString).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                objM13175constructorimpl2 = Result.m13175constructorimpl(lowerCase);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            it = (String) objM13175constructorimpl2;
            if (it != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
            } else {
                it = null;
            }
        } else {
            it = null;
        }
        String action = it;
        if (action != null) {
            switch (action.hashCode()) {
                case -1367724422:
                    if (action.equals("cancel")) {
                        return SubAgentCall.CANCEL;
                    }
                    break;
                case -934426579:
                    if (action.equals("resume")) {
                        return SubAgentCall.RESUME;
                    }
                    break;
                case -892481550:
                    if (action.equals(NotificationCompat.CATEGORY_STATUS)) {
                        return SubAgentCall.STATUS;
                    }
                    break;
                case 109760977:
                    if (action.equals("steer")) {
                        return SubAgentCall.STEER;
                    }
                    break;
            }
            return SubAgentCall.DELEGATE;
        }
        if (resultJson != null) {
            HelperRunner helperRunner2 = INSTANCE;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(resultJson));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            JSONObject o = (JSONObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            if (o != null) {
                if (o.has("child_session_id")) {
                    String strOptString2 = o.optString("child_session_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (strOptString2.length() > 0) {
                        return SubAgentCall.DELEGATE;
                    }
                }
                if (o.has(Routes.AGENTS)) {
                    return SubAgentCall.STATUS;
                }
                if (o.has("child_session_ids")) {
                    return SubAgentCall.RESUME;
                }
                if (Intrinsics.areEqual(o.optString(NotificationCompat.CATEGORY_STATUS), "queued") && o.has("job_id")) {
                    return SubAgentCall.STEER;
                }
                String reason = o.optString(HelperHandoff.KEY_REASON);
                return (Intrinsics.areEqual(reason, "already_finished") || Intrinsics.areEqual(reason, "child_not_running")) ? SubAgentCall.STEER : SubAgentCall.DELEGATE;
            }
        }
        return SubAgentCall.DELEGATE;
    }

    public final boolean isControlOnly(String argsJson, String resultJson) {
        return classifyCall(argsJson, resultJson) != SubAgentCall.DELEGATE;
    }

    public final Integer controlCount(SubAgentCall call, String resultJson) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(call, "call");
        if (resultJson != null) {
            HelperRunner helperRunner = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(resultJson));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONObject o = (JSONObject) objM13175constructorimpl;
            if (o != null) {
                switch (WhenMappings.$EnumSwitchMapping$1[call.ordinal()]) {
                    case 1:
                        JSONArray jSONArrayOptJSONArray = o.optJSONArray(Routes.AGENTS);
                        if (jSONArrayOptJSONArray != null) {
                            return Integer.valueOf(jSONArrayOptJSONArray.length());
                        }
                        return null;
                    case 2:
                        JSONArray jSONArrayOptJSONArray2 = o.optJSONArray("child_session_ids");
                        if (jSONArrayOptJSONArray2 != null) {
                            return Integer.valueOf(jSONArrayOptJSONArray2.length());
                        }
                        return null;
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    public final String queuedJson(int queuedBehind, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        String string = new JSONObject().put("ok", true).put(NotificationCompat.CATEGORY_STATUS, "queued").put("queued_behind", Math.max(0, queuedBehind)).put("detail", detail).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String rejectionJson(String reason, String detail) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(detail, "detail");
        String string = new JSONObject().put("ok", false).put(NotificationCompat.CATEGORY_STATUS, "rejected").put(HelperHandoff.KEY_REASON, reason).put("detail", detail).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String progressJson(String childSessionId, String title, String tool, String activity, long elapsedMs, boolean background) {
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(activity, "activity");
        String string = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "running").put("child_session_id", childSessionId).put(ChatSearchUnits.TITLE, title).put("tool", tool).put(MainScreenWatch.KEY_ACTIVITY, StringsKt.take(activity, 80)).put("elapsed_s", elapsedMs / ((long) 1000)).put(Routes.BACKGROUND, background).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0172  */
    public final String resultJson(String status, String result, String modelLabel, HelperModelTier tierUsed, String tierRequested, int turns, long elapsedMs, String childSessionId, String jobId, String summary, String deliveredAs, String agentName, HelperModelOrigin modelOrigin, String modelGroupName, boolean modelGroupUnavailable, boolean wasResumed, String errorText, String resolvedEntryId, String resolvedProviderLabel, String resolvedProviderType, String resolvedModelId, String resolvedModelName, String thinkingLevel, SubAgentTermination termination) throws JSONException {
        String strHelperResultText;
        String str;
        String it;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(modelLabel, "modelLabel");
        Intrinsics.checkNotNullParameter(tierUsed, "tierUsed");
        Intrinsics.checkNotNullParameter(tierRequested, "tierRequested");
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(summary, "summary");
        JSONObject jSONObjectPut = new JSONObject().put("ok", Intrinsics.areEqual(status, "completed")).put(NotificationCompat.CATEGORY_STATUS, status);
        if (termination == null || !termination.isTerminal()) {
            String strEmptyResultNote = result;
            if (strEmptyResultNote.length() == 0) {
                strEmptyResultNote = INSTANCE.emptyResultNote(status);
            }
            strHelperResultText = strEmptyResultNote;
        } else {
            strHelperResultText = SubAgentTerminationRules.INSTANCE.helperResultText(result, termination);
        }
        JSONObject j = jSONObjectPut.put("result", strHelperResultText).put("model_used", modelLabel).put("tier_used", tierUsed.getWire()).put("tier_requested", tierRequested);
        resultJson$lambda$17$put(j, "model_resolved_entry_id", resolvedEntryId);
        resultJson$lambda$17$put(j, "model_resolved_provider", resolvedProviderLabel);
        resultJson$lambda$17$put(j, "model_resolved_provider_type", resolvedProviderType);
        resultJson$lambda$17$put(j, "model_resolved_id", resolvedModelId);
        resultJson$lambda$17$put(j, "model_resolved_name", resolvedModelName);
        resultJson$lambda$17$put(j, "thinking_level", thinkingLevel);
        JSONObject it2 = j.put("escalation_requested", StringsKt.contains$default((CharSequence) result, (CharSequence) "[ESCALATE]", false, 2, (Object) null)).put("turns", turns).put("elapsed_s", elapsedMs / ((long) 1000)).put("child_session_id", childSessionId).put("job_id", jobId).put(ShellService.KEY_COPY_SUMMARY, summary);
        if (deliveredAs != null) {
            it2.put("delivered_as", deliveredAs);
        }
        String str2 = agentName;
        if (!(str2 == null || str2.length() == 0)) {
            it2.put("agent", agentName);
        }
        if (modelOrigin != null) {
            it2.put("model_origin", modelOrigin.getWire());
        }
        if (modelGroupName != null && !StringsKt.isBlank(modelGroupName)) {
            it2.put("model_group_name", modelGroupName);
        }
        if (modelGroupUnavailable) {
            it2.put("model_group_unavailable", true);
        }
        if (errorText == null || (it = StringsKt.trim((CharSequence) errorText).toString()) == null) {
            str = null;
        } else {
            if (it.length() > 0) {
                str = it;
            } else {
                str = null;
            }
        }
        String detail = str;
        if (detail != null) {
            it2.put("error_detail", detail);
            ErrorKind it3 = INSTANCE.errorKind(detail);
            if (it3 != null) {
                it2.put("error_kind", it3.getWire());
            }
        }
        if (wasResumed) {
            it2.put("resumed", true);
            it2.put("resumed_note", RESUMED_NOTE);
        }
        if (termination != null) {
            Intrinsics.checkNotNull(it2);
            termination.putPayload(it2);
        }
        String string = it2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void resultJson$lambda$17$put(JSONObject $j, String k, String v) throws JSONException {
        String str = v;
        if (str == null || str.length() == 0) {
            return;
        }
        $j.put(k, v);
    }

    private static final void putModelIdentity$putIfPresent(JSONObject $this_putModelIdentity, String k, String v) throws JSONException {
        String str = v;
        if (str == null || str.length() == 0) {
            return;
        }
        $this_putModelIdentity.put(k, v);
    }

    public final JSONObject putModelIdentity(JSONObject $this$putModelIdentity, String modelLabel, HelperModelTier tierUsed, HelperModelOrigin origin, String modelGroupName, boolean modelGroupUnavailable, String resolvedEntryId, String resolvedProviderLabel, String resolvedProviderType, String resolvedModelId, String resolvedModelName) throws JSONException {
        Intrinsics.checkNotNullParameter($this$putModelIdentity, "<this>");
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_used", modelLabel);
        putModelIdentity$putIfPresent($this$putModelIdentity, "tier_used", tierUsed != null ? tierUsed.getWire() : null);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_origin", origin != null ? origin.getWire() : null);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_resolved_entry_id", resolvedEntryId);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_resolved_provider", resolvedProviderLabel);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_resolved_provider_type", resolvedProviderType);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_resolved_id", resolvedModelId);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_resolved_name", resolvedModelName);
        putModelIdentity$putIfPresent($this$putModelIdentity, "model_group_name", modelGroupName);
        if (modelGroupUnavailable) {
            $this$putModelIdentity.put("model_group_unavailable", true);
        }
        return $this$putModelIdentity;
    }

    public static /* synthetic */ String backgroundStartJson$default(HelperRunner helperRunner, String str, String str2, String str3, HelperModelTier helperModelTier, int i, boolean z, HelperModelResolution helperModelResolution, int i2, Object obj) {
        HelperModelResolution helperModelResolution2;
        if ((i2 & 64) == 0) {
            helperModelResolution2 = helperModelResolution;
        } else {
            helperModelResolution2 = null;
        }
        return helperRunner.backgroundStartJson(str, str2, str3, helperModelTier, i, z, helperModelResolution2);
    }

    public final String backgroundStartJson(String jobId, String childSessionId, String modelLabel, HelperModelTier tierUsed, int minutes, boolean converted, HelperModelResolution resolution) throws JSONException {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        Intrinsics.checkNotNullParameter(modelLabel, "modelLabel");
        Intrinsics.checkNotNullParameter(tierUsed, "tierUsed");
        JSONObject jSONObjectPut = new JSONObject().put("ok", true).put(NotificationCompat.CATEGORY_STATUS, "running").put("job_id", jobId).put("child_session_id", childSessionId);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        String string = putModelIdentity(jSONObjectPut, modelLabel, tierUsed, resolution != null ? resolution.getOrigin() : null, resolution != null ? resolution.getModelGroupName() : null, resolution != null ? resolution.getModelGroupUnavailable() : false, resolution != null ? resolution.getResolvedEntryId() : null, resolution != null ? resolution.getResolvedProviderLabel() : null, resolution != null ? resolution.getResolvedProviderType() : null, resolution != null ? resolution.getResolvedModelId() : null, resolution != null ? resolution.getResolvedModelName() : null).put("budget_minutes", minutes).put("converted_from_wait", converted).put(AppsAfterTask.KEY_NOTE, converted ? "The user sent a new message while you were waiting, so this delegation was moved to the background. Answer the user now; the agent's result will arrive as a NEW MESSAGE in this conversation (prefixed [Background task finished …]) when it is done. Use agent_status if you need its current state." : "The agent is running in the background. Its result will arrive as a NEW MESSAGE in this conversation (prefixed [Background task finished …]) when it is done — end this turn when you have nothing else to do. Use agent_status to check on it or cancel it; do not poll in a loop.").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean isRunningPayload(String content) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) content).toString(), "{", false, 2, (Object) null)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            HelperRunner helperRunner = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Intrinsics.areEqual(new JSONObject(content).optString(NotificationCompat.CATEGORY_STATUS), "running")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final String childSessionIdFrom(String blockContent) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(blockContent, "blockContent");
        try {
            Result.Companion companion = Result.INSTANCE;
            HelperRunner helperRunner = this;
            String strOptString = new JSONObject(blockContent).optString("child_session_id", "");
            if (strOptString.length() == 0) {
                strOptString = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(strOptString);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final String statusWord(AgentJobState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return WhenMappings.$EnumSwitchMapping$2[state.ordinal()] == 1 ? "completed" : state.getWire();
    }

    public final String runSummaryLine(List<String> toolNames, int turns, long inputTokens, long outputTokens, long cacheRead) {
        String tools;
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        LinkedHashMap counts = new LinkedHashMap();
        for (String n : toolNames) {
            LinkedHashMap linkedHashMap = counts;
            Integer num = (Integer) counts.get(n);
            linkedHashMap.put(n, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        if (counts.isEmpty()) {
            tools = "none yet";
        } else {
            Set setEntrySet = counts.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            tools = CollectionsKt.joinToString$default(setEntrySet, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.agent.jobs.HelperRunner$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelperRunner.runSummaryLine$lambda$33((Map.Entry) obj);
                }
            }, 30, null);
        }
        String tokens = "in " + runSummaryLine$k(inputTokens) + " / out " + runSummaryLine$k(outputTokens);
        if (cacheRead > 0) {
            tokens = tokens + " (cache read " + runSummaryLine$k(cacheRead) + ")";
        }
        return "Summary: tools " + tools + " · turns " + turns + " · tokens " + tokens;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence runSummaryLine$lambda$33(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "×" + it.getValue();
    }

    private static final String runSummaryLine$k(long n) {
        if (n < 1000) {
            return String.valueOf(n);
        }
        String str = String.format("%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(n / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: HelperRunner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperRunner$ChildRunFacts;", "", "toolNames", "", "", "turns", "", "input", "", "output", "cacheRead", "lastText", "<init>", "(Ljava/util/List;IJJJLjava/lang/String;)V", "getToolNames", "()Ljava/util/List;", "getTurns", "()I", "getInput", "()J", "getOutput", "getCacheRead", "getLastText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChildRunFacts {
        public static final int $stable = 8;
        private final long cacheRead;
        private final long input;
        private final String lastText;
        private final long output;
        private final List<String> toolNames;
        private final int turns;

        public final List<String> component1() {
            return this.toolNames;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTurns() {
            return this.turns;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getOutput() {
            return this.output;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getCacheRead() {
            return this.cacheRead;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLastText() {
            return this.lastText;
        }

        public final ChildRunFacts copy(List<String> toolNames, int turns, long input, long output, long cacheRead, String lastText) {
            Intrinsics.checkNotNullParameter(toolNames, "toolNames");
            Intrinsics.checkNotNullParameter(lastText, "lastText");
            return new ChildRunFacts(toolNames, turns, input, output, cacheRead, lastText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChildRunFacts)) {
                return false;
            }
            ChildRunFacts childRunFacts = (ChildRunFacts) other;
            return Intrinsics.areEqual(this.toolNames, childRunFacts.toolNames) && this.turns == childRunFacts.turns && this.input == childRunFacts.input && this.output == childRunFacts.output && this.cacheRead == childRunFacts.cacheRead && Intrinsics.areEqual(this.lastText, childRunFacts.lastText);
        }

        public int hashCode() {
            return (((((((((this.toolNames.hashCode() * 31) + Integer.hashCode(this.turns)) * 31) + Long.hashCode(this.input)) * 31) + Long.hashCode(this.output)) * 31) + Long.hashCode(this.cacheRead)) * 31) + this.lastText.hashCode();
        }

        public String toString() {
            return "ChildRunFacts(toolNames=" + this.toolNames + ", turns=" + this.turns + ", input=" + this.input + ", output=" + this.output + ", cacheRead=" + this.cacheRead + ", lastText=" + this.lastText + ")";
        }

        public ChildRunFacts(List<String> toolNames, int turns, long input, long output, long cacheRead, String lastText) {
            Intrinsics.checkNotNullParameter(toolNames, "toolNames");
            Intrinsics.checkNotNullParameter(lastText, "lastText");
            this.toolNames = toolNames;
            this.turns = turns;
            this.input = input;
            this.output = output;
            this.cacheRead = cacheRead;
            this.lastText = lastText;
        }

        public final long getCacheRead() {
            return this.cacheRead;
        }

        public final long getInput() {
            return this.input;
        }

        public final String getLastText() {
            return this.lastText;
        }

        public final long getOutput() {
            return this.output;
        }

        public final List<String> getToolNames() {
            return this.toolNames;
        }

        public final int getTurns() {
            return this.turns;
        }
    }

    public final ChildRunFacts childRunFacts(List<MessageEntity> rows) {
        Object obj;
        String lastText;
        String it;
        Object objM13175constructorimpl;
        HelperRunner $this$childRunFacts_u24lambda_u2436;
        int i;
        String it2;
        Intrinsics.checkNotNullParameter(rows, "rows");
        List tools = new ArrayList();
        int turns = 0;
        List assistantTexts = new ArrayList();
        long input = 0;
        long output = 0;
        long cache = 0;
        for (MessageEntity r : rows) {
            if (Intrinsics.areEqual(r.getRole(), "assistant")) {
                int turns2 = turns + 1;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    HelperRunner $this$childRunFacts_u24lambda_u2437 = this;
                    JSONArray arr = new JSONArray(r.getPartsJson());
                    StringBuilder sb = new StringBuilder();
                    int length = arr.length();
                    int i2 = 0;
                    while (i2 < length) {
                        JSONObject o = arr.optJSONObject(i2);
                        if (o == null) {
                            $this$childRunFacts_u24lambda_u2436 = $this$childRunFacts_u24lambda_u2437;
                            i = length;
                        } else {
                            $this$childRunFacts_u24lambda_u2436 = $this$childRunFacts_u24lambda_u2437;
                            String strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                            i = length;
                            if (Intrinsics.areEqual(strOptString, "toolUse")) {
                                JSONObject jSONObjectOptJSONObject = o.optJSONObject("value");
                                if (jSONObjectOptJSONObject != null && (it2 = jSONObjectOptJSONObject.optString(HintConstants.AUTOFILL_HINT_NAME)) != null) {
                                    if (!(it2.length() > 0)) {
                                        it2 = null;
                                    }
                                    if (it2 != null) {
                                        tools.add(it2);
                                    }
                                }
                            } else if (Intrinsics.areEqual(strOptString, "text")) {
                                String t = o.optString("value", "");
                                Intrinsics.checkNotNull(t);
                                if (!StringsKt.isBlank(t)) {
                                    if (sb.length() > 0) {
                                        sb.append('\n');
                                    }
                                    sb.append(t);
                                }
                            }
                        }
                        i2++;
                        length = i;
                        $this$childRunFacts_u24lambda_u2437 = $this$childRunFacts_u24lambda_u2436;
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    assistantTexts.add(StringsKt.trim((CharSequence) string).toString());
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                String tu = r.getTokenUsage();
                if (tu != null) {
                    HelperRunner helperRunner = INSTANCE;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        JSONObject u = new JSONObject(tu);
                        input += u.optLong("inputTokens", 0L);
                        output += u.optLong("outputTokens", 0L);
                        cache += u.optLong("cacheReadTokens", 0L);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.m13174boximpl(objM13175constructorimpl);
                    turns = turns2;
                } else {
                    turns = turns2;
                }
            }
        }
        String last = (String) CollectionsKt.lastOrNull(assistantTexts);
        if (last == null) {
            last = "";
        }
        if (last.length() > 0) {
            lastText = last;
        } else {
            List $this$lastOrNull$iv = CollectionsKt.dropLast(assistantTexts, 1);
            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            while (true) {
                if (!iterator$iv.hasPrevious()) {
                    obj = null;
                    break;
                }
                Object element$iv = iterator$iv.previous();
                if (((String) element$iv).length() > 0) {
                    obj = element$iv;
                    break;
                }
            }
            String it3 = (String) obj;
            lastText = (it3 == null || (it = new StringBuilder().append("(The agent did not write a final answer; this is its last message before the run ended.)\n").append(it3).toString()) == null) ? "" : it;
        }
        return new ChildRunFacts(tools, turns, input, output, cache, lastText);
    }

    public final String formatClock(long ms) {
        long s = RangesKt.coerceAtLeast(ms / ((long) 1000), 0L);
        long j = 60;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(s / j), Long.valueOf(s % j)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
