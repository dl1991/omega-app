package com.openminis.app.sandbox.offload;

import android.content.Context;
import androidx.core.text.util.LocalePreferences;
import androidx.window.core.layout.WindowSizeClass;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.MinisApp;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledModelSource;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTargetDelivery;
import com.openminis.app.scheduled.ScheduledTargetMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledTriggerKind;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledTaskOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006."}, d2 = {"Lcom/openminis/app/sandbox/offload/ScheduledTaskOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Lcom/openminis/app/scheduled/ScheduledTaskManager;", "getManager", "()Lcom/openminis/app/scheduled/ScheduledTaskManager;", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleList", "handleCreate", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "callerSessionId", "", "resolveUpstream", "raw", "handleDelete", "handleSetEnabled", "enabled", "", "handleRun", "resolveTarget", "Lkotlin/Pair;", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "resolveModel", "Lcom/openminis/app/scheduled/ScheduledModelSource$Resolved;", "sessionEntity", "Lcom/openminis/app/data/db/ChatSessionEntity;", "id", "sessionExists", "sessionTitle", "parseDate", "", "s", "taskJson", "Lorg/json/JSONObject;", "t", "Lcom/openminis/app/scheduled/ScheduledTask;", "Trigger", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskOffloadHandler implements NativeOffloadHandler {
    public static final long MIN_INTERVAL_SEC = 60;
    private static final String TAG = "ScheduledTaskOffload";
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String HELP = "omega-scheduled — manage timed AI tasks (the same tasks as Settings › Scheduled Tasks).\n\n(no subcommand)  Same as `list`\nlist\ncreate --prompt \"...\" [--label L]  plus ONE trigger:\n       --after 30m                               once, after a delay (90s, 30m, 2h)\n       --interval 10m [--count N]                every interval (>= 60s), N times (default: until deleted)\n       --time HH:MM [--repeat once|daily|weekdays|custom --days mon,tue,...]\n                                                 at a time of day (default once)\n       --trigger on-completion --of <taskId|jobId>\n                                                 once, when that task or agent job finishes;\n                                                 a task finishes when its schedule is over\n                                                 (its one fire, or its last --count fire;\n                                                 a daily task or endless --interval never);\n                                                 {{result}} in --prompt becomes its result\n       [--trigger once|loop|cron|on-completion]  optional; inferred from the flags above\n       [--target follow-up|new|rerun --session <id> --message <id>]\n       [--model entry:<id>|group:<id>|<modelId>] [--thinking off|low|medium|high|xhigh|max|ultra]\n       [--start YYYY-MM-DD] [--end YYYY-MM-DD] [--disabled]\n       [--command \"<shell command>\" [--command-timeout 2m]]   prefilled first step\n       [--tool shell_execute --tool-args '{\"command\":\"...\"}']\ndelete  --id <taskId>\nenable  --id <taskId>          re-enabling an --after/--interval task starts it over\ndisable --id <taskId>\nrun     --id <taskId>          fire immediately, off-schedule (not counted by --count)\n\nTARGET (default: follow-up when run inside a chat, new otherwise):\n  follow-up  each fire is a new turn IN THIS CHAT (or in --session <id>); the\n             result comes back to the conversation that created the task\n  new        each fire opens a separate new chat \"Scheduled · <label>\"; the\n             result does NOT appear in this conversation — only when the user\n             asks for that\n  rerun      re-run a chat (--session) from a chosen user message (--message,\n             prompt ignored)\n\nMODEL (--model, --target new only): entry:<id> or a bare entry id pins that exact\n  entry, group:<id> a model group (the forms `omega-config get session.primaryModel`\n  prints; ids from `omega-config get models`). A bare model id is accepted only\n  when one visible entry serves it; otherwise create fails and lists the entry ids.\n\nOUTPUT: `create` answers with a `delivery` line saying where every fire will\nland (this chat, another chat, a new chat, a rerun). Check it; if it is not\nwhat the user asked for, `delete --id` and create again with the right --target.\n\nPREFILLED TOOL CALL (--command, alias --shell):\n  The shell command runs as the FIRST step of every fire, before the model is\n  asked anything; the model receives its real output as an already-completed\n  tool call and only has to act on it — one model request per fire instead of\n  two. Use it when the command is the same every time (fetch a page, check a\n  status, run a script). --command-timeout (alias --shell-timeout) takes 90s,\n  2m, 1h (1s..1h; default 15m). --tool/--tool-args is the general form; only\n  shell_execute is supported today (args: command, timeout).\n  A failing command is not a failed task: the model sees its output and exit\n  status and decides what to do (explain, retry, or report).\n\nTasks are kept by the system alarm service: they fire even when Minis is in the\nbackground or closed, and survive a reboot (a force-stop pauses them until the\napp is next opened).\n\nEXAMPLES:\n  omega-scheduled create --prompt \"Remind me to drink water\" --after 30m\n  omega-scheduled create --prompt \"Check the build status\" --interval 10m --count 6 --label build-watch\n  omega-scheduled create --time 08:00 --repeat daily --label Weather \\\n    --command \"curl -s 'wttr.in/Shanghai?format=3'\" \\\n    --prompt \"Summarise today's weather and say whether I need an umbrella.\"\n  omega-scheduled create --trigger on-completion --of build-watch \\\n    --prompt \"The build watch ended with: {{result}}. Tell me if anything failed.\"";

    /* JADX INFO: compiled from: ScheduledTaskOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScheduledTriggerKind.values().length];
            try {
                iArr[ScheduledTriggerKind.CALENDAR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTriggerKind.AFTER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTriggerKind.INTERVAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ScheduledTaskOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final ScheduledTaskManager getManager() {
        return new ScheduledTaskManager(this.context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        String sid;
        String strTake;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), SetsKt.setOf((Object[]) new String[]{UiStates.DISABLED, "h", "help"}));
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        try {
            String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
            if (sub == null) {
                sub = "list";
            }
            switch (sub.hashCode()) {
                case -1352294148:
                    if (!sub.equals("create")) {
                    }
                    OffloadCallerSession.Caller caller = OffloadCallerSession.resolve$default(OffloadCallerSession.INSTANCE, request.getSessionId(), null, 2, null);
                    AppLogger appLogger = AppLogger.INSTANCE;
                    sid = caller.getSid();
                    if (sid != null || (strTake = StringsKt.take(sid, 8)) == null) {
                        strTake = "nil";
                    }
                    appLogger.info(TAG, "create caller=" + strTake + " via=" + caller.getSource());
                    return handleCreate(args, caller.getSid());
                case -1335458389:
                    if (!sub.equals("delete")) {
                    }
                    return handleDelete(args);
                case -1298848381:
                    return !sub.equals("enable") ? new NativeOffloadResult(2, "omega-scheduled: unknown subcommand '" + sub + "'\n" + HELP) : handleSetEnabled(args, true);
                case -934610812:
                    if (!sub.equals("remove")) {
                    }
                    return handleDelete(args);
                case 3643:
                    if (!sub.equals("rm")) {
                    }
                    return handleDelete(args);
                case 96417:
                    if (!sub.equals("add")) {
                    }
                    OffloadCallerSession.Caller caller2 = OffloadCallerSession.resolve$default(OffloadCallerSession.INSTANCE, request.getSessionId(), null, 2, null);
                    AppLogger appLogger2 = AppLogger.INSTANCE;
                    sid = caller2.getSid();
                    if (sid != null) {
                        strTake = "nil";
                    } else {
                        strTake = "nil";
                    }
                    appLogger2.info(TAG, "create caller=" + strTake + " via=" + caller2.getSource());
                    return handleCreate(args, caller2.getSid());
                case 113291:
                    if (sub.equals("run")) {
                        return handleRun(args);
                    }
                case 3322014:
                    if (sub.equals("list")) {
                        return handleList();
                    }
                case 1671308008:
                    if (sub.equals("disable")) {
                        return handleSetEnabled(args, false);
                    }
                default:
            }
        } catch (IllegalArgumentException e) {
            return new NativeOffloadResult(2, "omega-scheduled: " + e.getMessage());
        } catch (Throwable e2) {
            AppLogger.INSTANCE.warning(TAG, "handle failed: " + e2.getMessage());
            return new NativeOffloadResult(1, "omega-scheduled: " + e2.getMessage());
        }
    }

    private final NativeOffloadResult handleList() throws JSONException {
        JSONArray arr = new JSONArray();
        for (ScheduledTask t : getManager().list()) {
            arr.put(taskJson(t));
        }
        JSONObject out = new JSONObject().put("tasks", arr).put("count", arr.length());
        String string = out.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, string);
    }

    /* JADX INFO: compiled from: ScheduledTaskOffloadHandler.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jv\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0005HÖ\u0001J\t\u00104\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/openminis/app/sandbox/offload/ScheduledTaskOffloadHandler$Trigger;", "", "kind", "Lcom/openminis/app/scheduled/ScheduledTriggerKind;", "hour", "", "minute", "repeat", "Lcom/openminis/app/scheduled/ScheduledRepeatMode;", "customDays", "", "delaySec", "", "intervalSec", "maxFires", "onCompletionOf", "", "<init>", "(Lcom/openminis/app/scheduled/ScheduledTriggerKind;IILcom/openminis/app/scheduled/ScheduledRepeatMode;Ljava/util/Set;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/scheduled/ScheduledTriggerKind;", "getHour", "()I", "getMinute", "getRepeat", "()Lcom/openminis/app/scheduled/ScheduledRepeatMode;", "getCustomDays", "()Ljava/util/Set;", "getDelaySec", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIntervalSec", "getMaxFires", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOnCompletionOf", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/openminis/app/scheduled/ScheduledTriggerKind;IILcom/openminis/app/scheduled/ScheduledRepeatMode;Ljava/util/Set;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/openminis/app/sandbox/offload/ScheduledTaskOffloadHandler$Trigger;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Trigger {
        public static final int $stable = 8;
        private final Set<Integer> customDays;
        private final Long delaySec;
        private final int hour;
        private final Long intervalSec;
        private final ScheduledTriggerKind kind;
        private final Integer maxFires;
        private final int minute;
        private final String onCompletionOf;
        private final ScheduledRepeatMode repeat;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScheduledTriggerKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getHour() {
            return this.hour;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMinute() {
            return this.minute;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ScheduledRepeatMode getRepeat() {
            return this.repeat;
        }

        public final Set<Integer> component5() {
            return this.customDays;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Long getDelaySec() {
            return this.delaySec;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Long getIntervalSec() {
            return this.intervalSec;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getMaxFires() {
            return this.maxFires;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getOnCompletionOf() {
            return this.onCompletionOf;
        }

        public final Trigger copy(ScheduledTriggerKind kind, int hour, int minute, ScheduledRepeatMode repeat, Set<Integer> customDays, Long delaySec, Long intervalSec, Integer maxFires, String onCompletionOf) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(repeat, "repeat");
            Intrinsics.checkNotNullParameter(customDays, "customDays");
            return new Trigger(kind, hour, minute, repeat, customDays, delaySec, intervalSec, maxFires, onCompletionOf);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return this.kind == trigger.kind && this.hour == trigger.hour && this.minute == trigger.minute && this.repeat == trigger.repeat && Intrinsics.areEqual(this.customDays, trigger.customDays) && Intrinsics.areEqual(this.delaySec, trigger.delaySec) && Intrinsics.areEqual(this.intervalSec, trigger.intervalSec) && Intrinsics.areEqual(this.maxFires, trigger.maxFires) && Intrinsics.areEqual(this.onCompletionOf, trigger.onCompletionOf);
        }

        public int hashCode() {
            return (((((((((((((((this.kind.hashCode() * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute)) * 31) + this.repeat.hashCode()) * 31) + this.customDays.hashCode()) * 31) + (this.delaySec == null ? 0 : this.delaySec.hashCode())) * 31) + (this.intervalSec == null ? 0 : this.intervalSec.hashCode())) * 31) + (this.maxFires == null ? 0 : this.maxFires.hashCode())) * 31) + (this.onCompletionOf != null ? this.onCompletionOf.hashCode() : 0);
        }

        public String toString() {
            return "Trigger(kind=" + this.kind + ", hour=" + this.hour + ", minute=" + this.minute + ", repeat=" + this.repeat + ", customDays=" + this.customDays + ", delaySec=" + this.delaySec + ", intervalSec=" + this.intervalSec + ", maxFires=" + this.maxFires + ", onCompletionOf=" + this.onCompletionOf + ")";
        }

        public Trigger(ScheduledTriggerKind kind, int hour, int minute, ScheduledRepeatMode repeat, Set<Integer> customDays, Long delaySec, Long intervalSec, Integer maxFires, String onCompletionOf) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(repeat, "repeat");
            Intrinsics.checkNotNullParameter(customDays, "customDays");
            this.kind = kind;
            this.hour = hour;
            this.minute = minute;
            this.repeat = repeat;
            this.customDays = customDays;
            this.delaySec = delaySec;
            this.intervalSec = intervalSec;
            this.maxFires = maxFires;
            this.onCompletionOf = onCompletionOf;
        }

        public /* synthetic */ Trigger(ScheduledTriggerKind scheduledTriggerKind, int i, int i2, ScheduledRepeatMode scheduledRepeatMode, Set set, Long l, Long l2, Integer num, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(scheduledTriggerKind, (i3 & 2) != 0 ? 9 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? ScheduledRepeatMode.ONCE : scheduledRepeatMode, (i3 & 16) != 0 ? SetsKt.emptySet() : set, (i3 & 32) != 0 ? null : l, (i3 & 64) != 0 ? null : l2, (i3 & 128) != 0 ? null : num, (i3 & 256) == 0 ? str : null);
        }

        public final ScheduledTriggerKind getKind() {
            return this.kind;
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public final ScheduledRepeatMode getRepeat() {
            return this.repeat;
        }

        public final Set<Integer> getCustomDays() {
            return this.customDays;
        }

        public final Long getDelaySec() {
            return this.delaySec;
        }

        public final Long getIntervalSec() {
            return this.intervalSec;
        }

        public final Integer getMaxFires() {
            return this.maxFires;
        }

        public final String getOnCompletionOf() {
            return this.onCompletionOf;
        }
    }

    private final NativeOffloadResult handleCreate(OffloadArgs args, String callerSessionId) throws JSONException {
        ScheduledModelSource.Resolved resolvedResolveModel;
        ScheduledTargetDelivery.Destination.NewChat destination;
        String label = args.get("label", "l");
        if (label == null) {
            label = "";
        }
        Trigger trigger = INSTANCE.parseTrigger$app_githubDebug(args, new Function1() { // from class: com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledTaskOffloadHandler.handleCreate$lambda$0(this.f$0, (String) obj);
            }
        });
        ThinkingLevel thinking = INSTANCE.parseThinking$app_githubDebug(args.get("thinking"));
        Pair<ScheduledTargetMode, Boolean> pairResolveTarget = resolveTarget(args, callerSessionId);
        ScheduledTargetMode target = pairResolveTarget.component1();
        boolean defaulted = pairResolveTarget.component2().booleanValue();
        String str = args.get(PageDialog.PROMPT, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX);
        String prompt = str != null ? str : "";
        if (!(target instanceof ScheduledTargetMode.RerunMessage) && StringsKt.isBlank(prompt)) {
            throw new IllegalArgumentException("--prompt required (except for rerun target)");
        }
        PrefilledToolCall prefill = INSTANCE.parsePrefill$app_githubDebug(args, label);
        if (prefill != null && (target instanceof ScheduledTargetMode.RerunMessage)) {
            throw new IllegalArgumentException("--command/--tool cannot be used with the rerun target (it replays an existing message)");
        }
        String raw = args.get("model", "m");
        String str2 = null;
        if (raw == null) {
            resolvedResolveModel = null;
        } else {
            if (!(target instanceof ScheduledTargetMode.NewSession)) {
                throw new IllegalArgumentException("--model only applies to --target new; a follow-up or rerun runs in an existing chat and keeps that chat's model");
            }
            resolvedResolveModel = resolveModel(raw);
        }
        ScheduledModelSource.Resolved model = resolvedResolveModel;
        ScheduledTaskManager manager = getManager();
        int hour = trigger.getHour();
        int minute = trigger.getMinute();
        ScheduledRepeatMode repeat = trigger.getRepeat();
        Set<Integer> customDays = trigger.getCustomDays();
        String modelId = model != null ? model.getModelId() : null;
        String bindingJson = model != null ? model.getBindingJson() : null;
        boolean z = !args.hasFlag(UiStates.DISABLED);
        String it = args.get(RootControl.KEY_START);
        Long lValueOf = it != null ? Long.valueOf(parseDate(it)) : null;
        String it2 = args.get("end");
        ScheduledTask task = manager.create(new ScheduledTask(null, label, hour, minute, repeat, customDays, prompt, target, modelId, bindingJson, thinking, prefill, z, 0L, lValueOf, it2 != null ? Long.valueOf(parseDate(it2)) : null, null, null, null, null, null, trigger.getKind(), trigger.getDelaySec(), trigger.getIntervalSec(), trigger.getMaxFires(), trigger.getOnCompletionOf(), null, null, callerSessionId, null, 740237313, null));
        if (target instanceof ScheduledTargetMode.AppendToSession) {
            destination = new ScheduledTargetDelivery.Destination.FollowUp(((ScheduledTargetMode.AppendToSession) target).getSessionId(), sessionTitle(((ScheduledTargetMode.AppendToSession) target).getSessionId()), Intrinsics.areEqual(((ScheduledTargetMode.AppendToSession) target).getSessionId(), callerSessionId));
        } else if (target instanceof ScheduledTargetMode.RerunMessage) {
            destination = new ScheduledTargetDelivery.Destination.Rerun(((ScheduledTargetMode.RerunMessage) target).getSessionId(), ((ScheduledTargetMode.RerunMessage) target).getMessageId(), sessionTitle(((ScheduledTargetMode.RerunMessage) target).getSessionId()));
        } else {
            String str3 = label;
            if (!StringsKt.isBlank(str3)) {
                str2 = str3;
            }
            destination = new ScheduledTargetDelivery.Destination.NewChat(str2);
        }
        JSONObject out = new JSONObject().put("created", taskJson(task)).put("delivery", ScheduledTargetDelivery.INSTANCE.sentence(destination, defaulted)).put("deliveryTarget", new JSONObject(ScheduledTargetDelivery.INSTANCE.summary(destination, defaulted)));
        String string = out.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleCreate$lambda$0(ScheduledTaskOffloadHandler this$0, String ofRaw) {
        Intrinsics.checkNotNullParameter(ofRaw, "ofRaw");
        return this$0.resolveUpstream(ofRaw);
    }

    private final String resolveUpstream(String raw) {
        Object element$iv;
        Iterable list = getManager().list();
        Iterable $this$firstOrNull$iv = list;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!Intrinsics.areEqual(((ScheduledTask) element$iv).getId(), raw));
        ScheduledTask it2 = (ScheduledTask) element$iv;
        if (it2 != null) {
            return it2.getId();
        }
        Iterable $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (Intrinsics.areEqual(((ScheduledTask) element$iv$iv).getLabel(), raw)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List byLabel = (List) destination$iv$iv;
        if (byLabel.size() == 1) {
            return ((ScheduledTask) CollectionsKt.first(byLabel)).getId();
        }
        if (byLabel.size() > 1) {
            throw new IllegalArgumentException("--of '" + raw + "' matches " + byLabel.size() + " tasks by label; use its id");
        }
        if (AgentJobRegistry.INSTANCE.job(raw) != null) {
            return raw;
        }
        throw new IllegalArgumentException("--of: no scheduled task or agent job with id or label '" + raw + "' (see `omega-scheduled list`)");
    }

    private final NativeOffloadResult handleDelete(OffloadArgs args) {
        String id = args.get("id");
        if (id == null) {
            throw new IllegalArgumentException("--id required");
        }
        if (getManager().get(id) == null) {
            return new NativeOffloadResult(1, "omega-scheduled: no task with id=" + id);
        }
        getManager().delete(id);
        String string = new JSONObject().put("deleted", id).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, string);
    }

    private final NativeOffloadResult handleSetEnabled(OffloadArgs args, boolean enabled) {
        String id = args.get("id");
        if (id == null) {
            throw new IllegalArgumentException("--id required");
        }
        if (getManager().get(id) == null) {
            return new NativeOffloadResult(1, "omega-scheduled: no task with id=" + id);
        }
        getManager().setEnabled(id, enabled);
        String string = new JSONObject().put("id", id).put("enabled", enabled).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, string);
    }

    private final NativeOffloadResult handleRun(OffloadArgs args) throws JSONException {
        String id = args.get("id");
        if (id == null) {
            throw new IllegalArgumentException("--id required");
        }
        ScheduledTask task = getManager().get(id);
        if (task != null) {
            String sessionId = (String) BuildersKt__BuildersKt.runBlocking$default(null, new ScheduledTaskOffloadHandler$handleRun$sessionId$1(this, task, null), 1, null);
            JSONObject out = new JSONObject().put("id", id).put("ran", sessionId != null);
            if (sessionId != null) {
                out.put("sessionId", sessionId);
            }
            int i = sessionId != null ? 0 : 1;
            String string = out.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(i, string);
        }
        return new NativeOffloadResult(1, "omega-scheduled: no task with id=" + id);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if (r4.equals("retry") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        if (r4.equals("rerun") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r4.equals("re-run") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        r2 = r8.get("message");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        throw new java.lang.IllegalArgumentException("--message required for rerun target");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        throw new java.lang.IllegalArgumentException("--session required for rerun target");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ae, code lost:
    
        if (r4.equals("follow") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        if (r0 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        if (r9 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bd, code lost:
    
        throw new java.lang.IllegalArgumentException("--session required for follow-up target");
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00be, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c4, code lost:
    
        if (sessionExists(r2) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
    
        if (r1 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
    
        return kotlin.TuplesKt.to(com.openminis.app.scheduled.ScheduledTargetMode.NewSession.INSTANCE, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0101, code lost:
    
        throw new java.lang.IllegalArgumentException("no chat session with id=" + r2 + " for the follow-up target");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return kotlin.TuplesKt.to(new com.openminis.app.scheduled.ScheduledTargetMode.RerunMessage(r0, r2), java.lang.Boolean.valueOf(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return kotlin.TuplesKt.to(new com.openminis.app.scheduled.ScheduledTargetMode.AppendToSession(r2), java.lang.Boolean.valueOf(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0040, code lost:
    
        if (r4.equals("follow-up") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004a, code lost:
    
        if (r4.equals("followup") != false) goto L32;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Pair<ScheduledTargetMode, Boolean> resolveTarget(OffloadArgs args, String callerSessionId) {
        String session = args.get("session", "s");
        Pair<String, Boolean> pairResolveTarget = ScheduledTargetDelivery.INSTANCE.resolveTarget(args.get("target"), session, callerSessionId);
        String target = pairResolveTarget.component1();
        boolean defaulted = pairResolveTarget.component2().booleanValue();
        switch (target.hashCode()) {
            case -1268958287:
                break;
            case -936514575:
                break;
            case 108960:
                if (target.equals("new")) {
                    return TuplesKt.to(ScheduledTargetMode.NewSession.INSTANCE, Boolean.valueOf(defaulted));
                }
                throw new IllegalArgumentException("--target must be follow-up|new|rerun");
            case 108403576:
                break;
            case 108405416:
                break;
            case 301801996:
                break;
            case 765858359:
                break;
            default:
                throw new IllegalArgumentException("--target must be follow-up|new|rerun");
        }
    }

    private final ScheduledModelSource.Resolved resolveModel(String raw) {
        ProviderRepository repo;
        Context applicationContext = this.context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
        if (minisApp == null || (repo = minisApp.getProviderRepositoryOrNull()) == null) {
            throw new IllegalStateException("--model: model settings are not loaded yet; try again");
        }
        ProviderConfig cfg = repo.getConfig().getValue();
        return ScheduledModelSource.INSTANCE.resolve(raw, ScheduledModelSource.INSTANCE.entryRefs(cfg.getModelEntries(), repo.allVisibleEntries()), ScheduledModelSource.INSTANCE.groupRefs(cfg.getModelGroups()));
    }

    private final ChatSessionEntity sessionEntity(String id) {
        ChatRepository repo;
        Context applicationContext = this.context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
        if (minisApp == null || (repo = minisApp.getChatRepositoryOrNull()) == null) {
            return null;
        }
        return (ChatSessionEntity) BuildersKt__BuildersKt.runBlocking$default(null, new ScheduledTaskOffloadHandler$sessionEntity$1$1(repo, id, null), 1, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler$sessionExists$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/db/ChatSessionEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler$sessionExists$1", f = "ScheduledTaskOffloadHandler.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatSessionEntity>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ ChatRepository $repo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatRepository chatRepository, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$repo = chatRepository;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$repo, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatSessionEntity> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object session = this.$repo.getSession(this.$id, this);
                    return session == coroutine_suspended ? coroutine_suspended : session;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final boolean sessionExists(String id) {
        ChatRepository repo;
        Context applicationContext = this.context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
        return minisApp == null || (repo = minisApp.getChatRepositoryOrNull()) == null || BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(repo, id, null), 1, null) != null;
    }

    private final String sessionTitle(String id) {
        String it;
        ChatSessionEntity chatSessionEntitySessionEntity = sessionEntity(id);
        if (chatSessionEntitySessionEntity == null || (it = chatSessionEntitySessionEntity.getTitle()) == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    private final long parseDate(String s) {
        List parts = StringsKt.split$default((CharSequence) s, new String[]{"-"}, false, 0, 6, (Object) null);
        if (!(parts.size() == 3)) {
            throw new IllegalArgumentException("--start/--end must be YYYY-MM-DD".toString());
        }
        int y = Integer.parseInt((String) parts.get(0));
        int mo = Integer.parseInt((String) parts.get(1));
        int d = Integer.parseInt((String) parts.get(2));
        Calendar $this$parseDate_u24lambda_u2413 = Calendar.getInstance();
        $this$parseDate_u24lambda_u2413.clear();
        $this$parseDate_u24lambda_u2413.set(y, mo - 1, d, 0, 0, 0);
        return $this$parseDate_u24lambda_u2413.getTimeInMillis();
    }

    private final JSONObject taskJson(ScheduledTask t) throws JSONException {
        JSONObject $this$taskJson_u24lambda_u2423 = new JSONObject();
        $this$taskJson_u24lambda_u2423.put("id", t.getId());
        $this$taskJson_u24lambda_u2423.put("label", t.getLabel());
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(t.getTimeOfDayHour()), Integer.valueOf(t.getTimeOfDayMinute())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        $this$taskJson_u24lambda_u2423.put("time", str);
        String lowerCase = t.getRepeatMode().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        $this$taskJson_u24lambda_u2423.put("repeat", lowerCase);
        if (!t.getCustomDays().isEmpty()) {
            $this$taskJson_u24lambda_u2423.put("days", new JSONArray((Collection) CollectionsKt.toList(t.getCustomDays())));
        }
        $this$taskJson_u24lambda_u2423.put(PageDialog.PROMPT, t.getPrompt());
        $this$taskJson_u24lambda_u2423.put("target", t.getTargetMode().encode());
        String str2 = "once";
        switch (WhenMappings.$EnumSwitchMapping$0[t.getTriggerKind().ordinal()]) {
            case 1:
                if (t.getRepeatMode() != ScheduledRepeatMode.ONCE) {
                    str2 = "cron";
                }
                break;
            case 2:
                break;
            case 3:
                str2 = "loop";
                break;
            case 4:
                str2 = "on-completion";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        $this$taskJson_u24lambda_u2423.put("trigger", str2);
        Long delaySec = t.getDelaySec();
        if (delaySec != null) {
            $this$taskJson_u24lambda_u2423.put("afterSec", delaySec.longValue());
        }
        Long intervalSec = t.getIntervalSec();
        if (intervalSec != null) {
            $this$taskJson_u24lambda_u2423.put("intervalSec", intervalSec.longValue());
        }
        Integer maxFires = t.getMaxFires();
        if (maxFires != null) {
            $this$taskJson_u24lambda_u2423.put("count", maxFires.intValue());
        }
        Integer remainingFires = t.getRemainingFires();
        if (remainingFires != null) {
            $this$taskJson_u24lambda_u2423.put("remaining", remainingFires.intValue());
        }
        String it = t.getOnCompletionOf();
        if (it != null) {
            $this$taskJson_u24lambda_u2423.put("of", it);
        }
        if (t.getUsesAnchor()) {
            Integer triggeredCount = t.getTriggeredCount();
            $this$taskJson_u24lambda_u2423.put("firedCount", triggeredCount != null ? triggeredCount.intValue() : 0);
        }
        ThinkingLevel it2 = t.getThinkingLevel();
        if (it2 != null) {
            String lowerCase2 = it2.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            $this$taskJson_u24lambda_u2423.put("thinking", lowerCase2);
        }
        String it3 = ScheduledModelSource.INSTANCE.display(t.getModelBinding(), t.getModelId());
        if (it3 != null) {
            $this$taskJson_u24lambda_u2423.put("model", it3);
        }
        PrefilledToolCall it4 = t.getPrefillToolCall();
        if (it4 != null) {
            $this$taskJson_u24lambda_u2423.put("prefillTool", it4.toJson());
        }
        $this$taskJson_u24lambda_u2423.put("enabled", t.getEnabled());
        Long lNextTriggerMs$default = ScheduledTask.nextTriggerMs$default(t, 0L, 1, null);
        if (lNextTriggerMs$default != null) {
            $this$taskJson_u24lambda_u2423.put("nextTriggerMs", lNextTriggerMs$default.longValue());
        }
        if (t.getStartDateMs() != null) {
            $this$taskJson_u24lambda_u2423.put("startDateMs", t.getStartDateMs().longValue());
        }
        if (t.getEndDateMs() != null) {
            $this$taskJson_u24lambda_u2423.put("endDateMs", t.getEndDateMs().longValue());
        }
        if (t.getLastFiredAt() != null) {
            $this$taskJson_u24lambda_u2423.put("lastFiredAt", t.getLastFiredAt().longValue());
        }
        if (t.getLastResultPreview() != null) {
            $this$taskJson_u24lambda_u2423.put("lastResultPreview", t.getLastResultPreview());
        }
        if (t.getLastResultSessionId() != null) {
            $this$taskJson_u24lambda_u2423.put("lastResultSessionId", t.getLastResultSessionId());
        }
        return $this$taskJson_u24lambda_u2423;
    }

    /* JADX INFO: compiled from: ScheduledTaskOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rH\u0000¢\u0006\u0002\b\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u001f\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0005H\u0000¢\u0006\u0002\b J\u0019\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0000¢\u0006\u0002\b'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/sandbox/offload/ScheduledTaskOffloadHandler$Companion;", "", "<init>", "()V", "TAG", "", "MIN_INTERVAL_SEC", "", "parseTrigger", "Lcom/openminis/app/sandbox/offload/ScheduledTaskOffloadHandler$Trigger;", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "resolveOf", "Lkotlin/Function1;", "parseTrigger$app_githubDebug", "calendar", "defaultRepeat", "Lcom/openminis/app/scheduled/ScheduledRepeatMode;", "parseThinking", "Lcom/openminis/app/data/model/ThinkingLevel;", "raw", "parseThinking$app_githubDebug", "parseTime", "Lkotlin/Pair;", "", "s", "parseRepeat", "parseDays", "", "parsePrefill", "Lcom/openminis/app/scheduled/PrefilledToolCall;", "label", "parsePrefill$app_githubDebug", "parseDurationSec", "parseDurationSec$app_githubDebug", "(Ljava/lang/String;)Ljava/lang/Integer;", "saturatingSeconds", "value", "", "saturatingSeconds$app_githubDebug", "HELP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:104:0x0242  */
        /* JADX WARN: Code duplicated, block: B:15:0x008e  */
        /* JADX WARN: Code duplicated, block: B:17:0x0099  */
        /* JADX WARN: Code duplicated, block: B:18:0x009b  */
        /* JADX WARN: Code duplicated, block: B:20:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:21:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x0239, code lost:
        
            throw new java.lang.IllegalArgumentException("--of <taskId|jobId> required for the on-completion trigger");
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00d2, code lost:
        
            if (r2.equals("oncompletion") != false) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x01fe, code lost:
        
            if (r2.equals("on_completion") != false) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0205, code lost:
        
            if (r2.equals("on-completion") != false) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0207, code lost:
        
            r3 = r21.get("of");
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0210, code lost:
        
            if (r3 == null) goto L100;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x0231, code lost:
        
            return new com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler.Trigger(com.openminis.app.scheduled.ScheduledTriggerKind.ON_COMPLETION, 0, 0, null, null, null, null, null, r22.invoke(r3), 254, null);
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Trigger parseTrigger$app_githubDebug(OffloadArgs args, Function1<? super String, String> resolveOf) {
            String lowerCase;
            Integer durationSec$app_githubDebug;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(resolveOf, "resolveOf");
            for (String name : CollectionsKt.listOf((Object[]) new String[]{"after", "interval", "count", "of", "trigger"})) {
                if (args.hasFlag(name)) {
                    throw new IllegalArgumentException("--" + name + " needs a value");
                }
            }
            String str = args.get("trigger");
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    if (args.get("after") != null) {
                        lowerCase = "once";
                    } else if (args.get("interval") != null) {
                        lowerCase = "loop";
                    } else if (args.get("time", "t") != null) {
                        lowerCase = "calendar";
                    } else {
                        if (args.get("of") != null) {
                            throw new IllegalArgumentException("give a trigger: --after <dur> (once), --interval <dur> [--count N] (loop), --time HH:MM [--repeat ...] (at a time of day), or --trigger on-completion --of <taskId|jobId>");
                        }
                        lowerCase = "on-completion";
                    }
                }
            } else if (args.get("after") != null) {
                lowerCase = "once";
            } else if (args.get("interval") != null) {
                lowerCase = "loop";
            } else if (args.get("time", "t") != null) {
                lowerCase = "calendar";
            } else {
                if (args.get("of") != null) {
                    throw new IllegalArgumentException("give a trigger: --after <dur> (once), --interval <dur> [--count N] (loop), --time HH:MM [--repeat ...] (at a time of day), or --trigger on-completion --of <taskId|jobId>");
                }
                lowerCase = "on-completion";
            }
            String kind = lowerCase;
            switch (kind.hashCode()) {
                case -988401526:
                    break;
                case -641656260:
                    break;
                case -178324674:
                    if (kind.equals("calendar")) {
                        return calendar(args, ScheduledRepeatMode.ONCE);
                    }
                    throw new IllegalArgumentException("--trigger must be once|loop|cron|on-completion");
                case 3062414:
                    if (kind.equals("cron")) {
                        return calendar(args, ScheduledRepeatMode.DAILY);
                    }
                    throw new IllegalArgumentException("--trigger must be once|loop|cron|on-completion");
                case 3327652:
                    if (kind.equals("loop")) {
                        String it = args.get("interval");
                        if (it != null && (durationSec$app_githubDebug = ScheduledTaskOffloadHandler.INSTANCE.parseDurationSec$app_githubDebug(it)) != null) {
                            if ((((long) durationSec$app_githubDebug.intValue()) >= 60 ? 1 : 0) == 0) {
                                durationSec$app_githubDebug = null;
                            }
                            if (durationSec$app_githubDebug != null) {
                                int secs = durationSec$app_githubDebug.intValue();
                                String it2 = args.get("count");
                                if (it2 != null) {
                                    Integer intOrNull = StringsKt.toIntOrNull(it2);
                                    if (intOrNull != null) {
                                        int n = intOrNull.intValue();
                                        numValueOf = n >= 1 ? intOrNull : null;
                                        numValueOf = numValueOf != null ? Integer.valueOf(numValueOf.intValue()) : null;
                                    }
                                    throw new IllegalArgumentException("--count must be a positive integer");
                                }
                                Integer count = numValueOf;
                                return new Trigger(ScheduledTriggerKind.INTERVAL, 0, 0, null, null, null, Long.valueOf(secs), count, null, 318, null);
                            }
                        }
                        throw new IllegalArgumentException("--interval must be a duration of at least 60s (e.g. 10m)");
                    }
                    throw new IllegalArgumentException("--trigger must be once|loop|cron|on-completion");
                case 3415681:
                    if (kind.equals("once")) {
                        String after = args.get("after");
                        if (after == null) {
                            if (args.get("time", "t") != null) {
                                return calendar(args, ScheduledRepeatMode.ONCE);
                            }
                            throw new IllegalArgumentException("once needs --after <duration> or --time HH:MM");
                        }
                        Integer durationSec$app_githubDebug2 = parseDurationSec$app_githubDebug(after);
                        if (durationSec$app_githubDebug2 != null) {
                            numValueOf = durationSec$app_githubDebug2.intValue() >= 1 ? durationSec$app_githubDebug2 : null;
                            if (numValueOf != null) {
                                int secs2 = numValueOf.intValue();
                                return new Trigger(ScheduledTriggerKind.AFTER, 0, 0, null, null, Long.valueOf(secs2), null, null, null, 478, null);
                            }
                        }
                        throw new IllegalArgumentException("--after must be a duration like 30m, 2h, 90s");
                    }
                    throw new IllegalArgumentException("--trigger must be once|loop|cron|on-completion");
                case 805922555:
                    break;
                default:
                    throw new IllegalArgumentException("--trigger must be once|loop|cron|on-completion");
            }
        }

        private final Trigger calendar(OffloadArgs args, ScheduledRepeatMode defaultRepeat) {
            ScheduledRepeatMode repeat;
            Set<Integer> setEmptySet;
            String str = args.get("time", "t");
            if (str != null) {
                Pair<Integer, Integer> time = parseTime(str);
                int hour = time.component1().intValue();
                int minute = time.component2().intValue();
                String it = args.get("repeat", "r");
                if (it == null || (repeat = ScheduledTaskOffloadHandler.INSTANCE.parseRepeat(it)) == null) {
                    repeat = defaultRepeat;
                }
                if (repeat == ScheduledRepeatMode.CUSTOM) {
                    String str2 = args.get("days");
                    if (str2 == null) {
                        throw new IllegalArgumentException("--days required for custom repeat");
                    }
                    setEmptySet = parseDays(str2);
                } else {
                    setEmptySet = SetsKt.emptySet();
                }
                return new Trigger(ScheduledTriggerKind.CALENDAR, hour, minute, repeat, setEmptySet, null, null, null, null, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
            }
            throw new IllegalArgumentException("--time HH:MM required");
        }

        public final ThinkingLevel parseThinking$app_githubDebug(String raw) {
            if (raw == null) {
                return null;
            }
            ThinkingLevel orNull = ThinkingLevel.INSTANCE.parseOrNull(raw);
            if (orNull != null) {
                return orNull;
            }
            throw new IllegalArgumentException("--thinking must be one of: " + CollectionsKt.joinToString$default(ThinkingLevel.getEntries(), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduledTaskOffloadHandler.Companion.parseThinking$lambda$6((ThinkingLevel) obj);
                }
            }, 30, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence parseThinking$lambda$6(ThinkingLevel it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String lowerCase = it.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }

        private final Pair<Integer, Integer> parseTime(String s) {
            List parts = StringsKt.split$default((CharSequence) s, new String[]{":"}, false, 0, 6, (Object) null);
            if (!(parts.size() == 2)) {
                throw new IllegalArgumentException("--time must be HH:MM".toString());
            }
            Integer intOrNull = StringsKt.toIntOrNull((String) parts.get(0));
            if (intOrNull != null) {
                int it = intOrNull.intValue();
                if (((it < 0 || it >= 24) ? 0 : 1) == 0) {
                    intOrNull = null;
                }
                if (intOrNull != null) {
                    int h = intOrNull.intValue();
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) parts.get(1));
                    if (intOrNull2 != null) {
                        int it2 = intOrNull2.intValue();
                        Integer num = it2 >= 0 && it2 < 60 ? intOrNull2 : null;
                        if (num != null) {
                            int m = num.intValue();
                            return TuplesKt.to(Integer.valueOf(h), Integer.valueOf(m));
                        }
                    }
                    throw new IllegalArgumentException("bad minute in --time");
                }
            }
            throw new IllegalArgumentException("bad hour in --time");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            if (r0.equals("once") != false) goto L23;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final ScheduledRepeatMode parseRepeat(String s) {
            String lowerCase;
            if (s != null) {
                lowerCase = s.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                switch (lowerCase.hashCode()) {
                    case -1349088399:
                        if (lowerCase.equals("custom")) {
                            return ScheduledRepeatMode.CUSTOM;
                        }
                        throw new IllegalArgumentException("--repeat must be once|daily|weekdays|custom");
                    case -621971893:
                        if (lowerCase.equals("weekdays")) {
                            return ScheduledRepeatMode.WEEKDAYS;
                        }
                        throw new IllegalArgumentException("--repeat must be once|daily|weekdays|custom");
                    case 3415681:
                        break;
                    case 95346201:
                        if (lowerCase.equals("daily")) {
                            return ScheduledRepeatMode.DAILY;
                        }
                        throw new IllegalArgumentException("--repeat must be once|daily|weekdays|custom");
                    default:
                        throw new IllegalArgumentException("--repeat must be once|daily|weekdays|custom");
                }
            }
            return ScheduledRepeatMode.ONCE;
        }

        private final Set<Integer> parseDays(String s) {
            Map map = MapsKt.mapOf(TuplesKt.to(LocalePreferences.FirstDayOfWeek.SUNDAY, 1), TuplesKt.to(LocalePreferences.FirstDayOfWeek.MONDAY, 2), TuplesKt.to(LocalePreferences.FirstDayOfWeek.TUESDAY, 3), TuplesKt.to(LocalePreferences.FirstDayOfWeek.WEDNESDAY, 4), TuplesKt.to(LocalePreferences.FirstDayOfWeek.THURSDAY, 5), TuplesKt.to(LocalePreferences.FirstDayOfWeek.FRIDAY, 6), TuplesKt.to(LocalePreferences.FirstDayOfWeek.SATURDAY, 7));
            Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) s, new String[]{","}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String it = (String) element$iv$iv$iv;
                String lowerCase = StringsKt.trim((CharSequence) it).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Integer num = (Integer) map.get(StringsKt.take(lowerCase, 3));
                if (num != null) {
                    destination$iv$iv.add(num);
                }
            }
            return CollectionsKt.toSet((List) destination$iv$iv);
        }

        public final PrefilledToolCall parsePrefill$app_githubDebug(OffloadArgs args, String label) throws JSONException {
            String it;
            Integer numValueOf;
            boolean z;
            String str;
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(label, "label");
            List<String> names = CollectionsKt.listOf((Object[]) new String[]{ShellTransparentNet.SHELL_TAG, DshToolRegistry.COMMAND_TOOL, "shell-timeout", "command-timeout", "tool", "tool-args"});
            for (String name : names) {
                if (args.hasFlag(name)) {
                    throw new IllegalArgumentException("--" + name + " needs a value (write --" + name + "=<value> if it starts with '-')");
                }
            }
            String command = args.get(ShellTransparentNet.SHELL_TAG, DshToolRegistry.COMMAND_TOOL);
            String timeoutRaw = args.get("shell-timeout", "command-timeout");
            String tool = args.get("tool");
            String toolArgs = args.get("tool-args");
            if (command == null && timeoutRaw == null && tool == null && toolArgs == null) {
                return null;
            }
            if (command != null && toolArgs != null) {
                throw new IllegalArgumentException("use either --command or --tool/--tool-args, not both");
            }
            if (tool == null || (it = PrefilledToolCall.INSTANCE.canonicalToolName(tool)) == null) {
                it = PrefilledToolCall.SHELL_TOOL;
            }
            if (!PrefilledToolCall.INSTANCE.getSUPPORTED_TOOLS().contains(it)) {
                throw new IllegalArgumentException("--tool " + tool + " is not supported as a prefilled tool yet; only shell_execute (alias: shell) is");
            }
            if (timeoutRaw != null) {
                Integer durationSec$app_githubDebug = ScheduledTaskOffloadHandler.INSTANCE.parseDurationSec$app_githubDebug(timeoutRaw);
                if (durationSec$app_githubDebug == null) {
                    throw new IllegalArgumentException("--command-timeout must be a duration like 90s, 2m, 1h");
                }
                numValueOf = Integer.valueOf(durationSec$app_githubDebug.intValue());
            } else {
                numValueOf = null;
            }
            Integer timeoutSec = numValueOf;
            String cmd = command;
            String title = null;
            if (toolArgs != null) {
                try {
                    JSONObject obj = new JSONObject(toolArgs);
                    Iterator<String> itKeys = obj.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    z = true;
                    Set unknown = SetsKt.minus(SequencesKt.toSet(SequencesKt.asSequence(itKeys)), (Iterable) SetsKt.setOf((Object[]) new String[]{DshToolRegistry.COMMAND_TOOL, "timeout", DshToolRegistry.TITLE}));
                    if (!unknown.isEmpty()) {
                        throw new IllegalArgumentException("--tool-args: unsupported key(s) " + CollectionsKt.joinToString$default(CollectionsKt.sorted(unknown), null, null, null, 0, null, null, 63, null) + " for shell_execute (allowed: command, timeout)");
                    }
                    Object objOpt = obj.opt(DshToolRegistry.COMMAND_TOOL);
                    String str2 = objOpt instanceof String ? (String) objOpt : null;
                    if (str2 == null) {
                        throw new IllegalArgumentException("--tool-args needs a \"command\" string");
                    }
                    cmd = str2;
                    if (obj.has("timeout")) {
                        Object objOpt2 = obj.opt("timeout");
                        Number t = objOpt2 instanceof Number ? (Number) objOpt2 : null;
                        if (t == null) {
                            throw new IllegalArgumentException("--tool-args \"timeout\" must be a number of seconds");
                        }
                        if (timeoutSec == null) {
                            timeoutSec = Integer.valueOf(saturatingSeconds$app_githubDebug(t.doubleValue()));
                        }
                    }
                    String strOptString = obj.optString(DshToolRegistry.TITLE, "");
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    String title2 = strOptString;
                    title = title2;
                } catch (Exception e) {
                    throw new IllegalArgumentException("--tool-args must be a JSON object, e.g. '{\"command\":\"date\"}'");
                }
            } else {
                z = true;
            }
            String str3 = cmd;
            if ((str3 == null || StringsKt.isBlank(str3)) ? z : false) {
                throw new IllegalArgumentException("--command needs a shell command");
            }
            Integer t2 = timeoutSec;
            if (t2 != null && !PrefilledToolCall.INSTANCE.getTIMEOUT_RANGE_SEC().contains(t2.intValue())) {
                throw new IllegalArgumentException("--command-timeout must be between 1s and 1h");
            }
            PrefilledToolCall.Companion companion = PrefilledToolCall.INSTANCE;
            if (title == null) {
                String str4 = label;
                str = StringsKt.isBlank(str4) ? null : str4;
            } else {
                str = title;
            }
            PrefilledToolCall call = companion.shell(cmd, str, t2);
            String it2 = call.validationError();
            if (it2 == null) {
                return call;
            }
            throw new IllegalArgumentException(it2);
        }

        public final Integer parseDurationSec$app_githubDebug(String raw) {
            Double doubleOrNull;
            double mult;
            Intrinsics.checkNotNullParameter(raw, "raw");
            Regex regex = new Regex("^\\s*(\\d+(?:\\.\\d+)?)\\s*([smh]?)\\s*$");
            String lowerCase = raw.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            MatchResult m = Regex.find$default(regex, lowerCase, 0, 2, null);
            if (m == null || (doubleOrNull = StringsKt.toDoubleOrNull(m.getGroupValues().get(1))) == null) {
                return null;
            }
            double n = doubleOrNull.doubleValue();
            String str = m.getGroupValues().get(2);
            if (Intrinsics.areEqual(str, "m")) {
                mult = 60.0d;
            } else {
                mult = Intrinsics.areEqual(str, "h") ? 3600.0d : 1.0d;
            }
            return Integer.valueOf(saturatingSeconds$app_githubDebug(n * mult));
        }

        public final int saturatingSeconds$app_githubDebug(double value) {
            if (Double.isNaN(value)) {
                return Integer.MIN_VALUE;
            }
            if (value >= 2.147483647E9d) {
                return Integer.MAX_VALUE;
            }
            if (value <= -2.147483648E9d) {
                return Integer.MIN_VALUE;
            }
            return (int) Math.round(value);
        }
    }
}
