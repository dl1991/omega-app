package com.openminis.app.sandbox.offload;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.ConfigBridge;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.PRootKernel;
import java.io.File;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J2\u0010\u0018\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0002¨\u0006\""}, d2 = {"Lcom/openminis/app/sandbox/offload/ConfigOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "<init>", "()V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "cmdListTopics", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "cmdTopicHelp", "cmdGet", "cmdSet", "cmdAdd", "cmdSetBatch", "cmdAuditList", "cmdAuditGet", "cmdAuditRevert", "envelopeResult", "envelope", "Lorg/json/JSONObject;", "exitCodeFromEnvelope", "", "errorResult", "exitCode", "code", "", HelperHandoff.KEY_REASON, "appendHelp", "", "readLinuxPath", "linuxPath", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigOffloadHandler implements NativeOffloadHandler {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int EXIT_INVALID_ARGS = 1;

    @Deprecated
    public static final int EXIT_OK = 0;

    @Deprecated
    public static final int EXIT_PERMISSION_DENIED = 126;

    @Deprecated
    public static final int EXIT_TIMEOUT = 124;

    @Deprecated
    public static final int EXIT_USER_REJECTED = 125;

    @Deprecated
    public static final String HELP_TEXT = "omega-config - read or change Omega app settings (logged + revertable)\n\nUSAGE:\n  omega-config <subcommand> [args]\n\nDISCOVERY:\n  list-topics                  Show all configurable topics.\n  topic-help <topic>           Show fields under one topic.\n                               Besides providers / models / groups, topics\n                               cover app preferences (appearance, chat,\n                               background, speech, scheduled, updates,\n                               backup), the agent's optional tools\n                               (chat.tools.*, agentTools.userAsk.*) and the\n                               sub agent roster (subagents).\n\nPATHS:\n  <topic>.<field> or <topic>.<entry_id>.<field>. Use entry_id exactly as\n  `get <topic>` prints it — dots and slashes are fine, no escaping, e.g.\n    get models.<uuid>/glm-5.1.contextWindow\n\nFIELD I/O:\n  get <path> [--filter <kw>] [--page N] [--page-size N]\n                               Read one field. --filter (-f) does\n                               case-insensitive AND matching on\n                               whitespace-separated keywords against the\n                               JSON form of each array element. --page\n                               (-p, default 1) and --page-size (-s,\n                               default 20, max 100) paginate array\n                               results. Filter runs first; pagination\n                               total reflects the post-filter count.\n  set <path> <value-json>      Write one field. Triggers user confirm.\n  set <path> --file <f>        Read value-json from file <f> instead of an\n                               argv positional. Use this when the value\n                               contains quotes / backslashes / newlines /\n                               $ / backticks (e.g. soul.body) — it bypasses\n                               shell escaping. Write the JSON to a temp file\n                               first, then: set <path> --file /tmp/v.json\n  set <path>.append <elem>     Append one element to an array-typed field,\n                               or — when <path> is a collection (e.g.\n                               `models`) — add a new custom child. Payload\n                               for collections is a JSON object, e.g.\n                                 set models.append '{\"provider_id\":\"<uuid>\",\n                                   \"model_id\":\"gpt-foo\",\"display_name\":\"GPT Foo\"}'\n  set <path>.remove <elem>     Drop every occurrence of <elem> from an\n                               array-typed field, or — for collections —\n                               remove a custom child by its entry id, e.g.\n                                 set models.remove '\"<entry-uuid>\"'\n                               Built-in / API-reported entries cannot be\n                               removed (use `set models.<entryId>.isHidden\n                               true` to hide instead).\n  add <topic> <value-json>     Create a new child in an addable collection\n                               (e.g. providers, groups, subagents). The app generates\n                               its UUID (returned in applied[0].new). Same\n                               as `set <topic>.append <value-json>`. Supports\n                               --file like `set`. e.g.\n                               add groups '{\"name\":\"Light\",\"entries\":[...]}'\n                               add subagents '{\"name\":\"Translator\",\n                                 \"description\":\"Use for zh/en translation.\"}'\n  set-batch                    Read JSON array of {path,value_json} from\n                               stdin. One confirm dialog for the batch.\n                               Each item may use the .append/.remove suffix.\n\nAUDIT:\n  audit-list [--limit N] [--scope <topic>]\n  audit-get  <audit-id>\n  audit-revert <audit-id>      Roll back a previous applied entry.\n\nFLAGS:\n  --session <id>               Tag the audit row with the active session.\n  --actor agent|user|...       Override audit actor (default: agent).\n  --caption <text>             Caption shown above the confirm dialog.\n  --help, -h                   Show this help.\n\nEXIT CODES:\n  0    success\n  1    invalid args / validation failed\n  124  confirmation timed out (30 s)\n  125  user rejected\n  126  permission denied (master switch off, or hidden field)\n\nEvery write requires user confirmation in-app. The response includes\na `user_message` field — relay it to the user so they know how to\nreview or revert via Logs → Config Changes.\n";

    @Deprecated
    public static final String TAG = "ConfigOffload";

    /* JADX INFO: compiled from: ConfigOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/sandbox/offload/ConfigOffloadHandler$Companion;", "", "<init>", "()V", "TAG", "", "EXIT_OK", "", "EXIT_INVALID_ARGS", "EXIT_TIMEOUT", "EXIT_USER_REJECTED", "EXIT_PERMISSION_DENIED", "HELP_TEXT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        NativeOffloadResult nativeOffloadResultCmdTopicHelp;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(HELP_TEXT, args) + StringUtils.LF);
        }
        String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
        if (sub == null) {
            return cmdListTopics(args);
        }
        try {
            switch (sub.hashCode()) {
                case -937671373:
                    nativeOffloadResultCmdTopicHelp = !sub.equals("list-topics") ? errorResult(args, 1, "INVALID_ARGS", "Unknown subcommand '" + sub + "'. Use --help.", true) : cmdListTopics(args);
                    break;
                case -880801505:
                    if (sub.equals("topic-help")) {
                        nativeOffloadResultCmdTopicHelp = cmdTopicHelp(args);
                    }
                    break;
                case -515615217:
                    if (sub.equals("set-batch")) {
                        nativeOffloadResultCmdTopicHelp = cmdSetBatch(args, request);
                    }
                    break;
                case 96417:
                    if (sub.equals("add")) {
                        nativeOffloadResultCmdTopicHelp = cmdAdd(args);
                    }
                    break;
                case 102230:
                    if (sub.equals("get")) {
                        nativeOffloadResultCmdTopicHelp = cmdGet(args);
                    }
                    break;
                case 113762:
                    if (sub.equals("set")) {
                        nativeOffloadResultCmdTopicHelp = cmdSet(args);
                    }
                    break;
                case 191642212:
                    if (sub.equals("audit-get")) {
                        nativeOffloadResultCmdTopicHelp = cmdAuditGet(args);
                    }
                    break;
                case 1516682262:
                    if (sub.equals("audit-revert")) {
                        nativeOffloadResultCmdTopicHelp = cmdAuditRevert(args);
                    }
                    break;
                case 1646094160:
                    if (sub.equals("audit-list")) {
                        nativeOffloadResultCmdTopicHelp = cmdAuditList(args);
                    }
                    break;
                default:
                    break;
            }
            return nativeOffloadResultCmdTopicHelp;
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e.getMessage());
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            return errorResult$default(this, args, 1, "INTERNAL", message, false, 16, null);
        }
    }

    private final NativeOffloadResult cmdListTopics(OffloadArgs args) throws JSONException {
        if (!ConfigBridge.INSTANCE.isEnabled()) {
            return envelopeResult(args, ConfigBridge.INSTANCE.disabledErrorEnvelope());
        }
        JSONObject out = new JSONObject();
        out.put("ok", true);
        out.put("tool", "minis-config");
        out.put("subcommand", "list-topics");
        JSONObject $this$cmdListTopics_u24lambda_u241_u24lambda_u240 = new JSONObject();
        $this$cmdListTopics_u24lambda_u241_u24lambda_u240.put("topics", ConfigBridge.INSTANCE.allTopics());
        Unit unit = Unit.INSTANCE;
        out.put("data", $this$cmdListTopics_u24lambda_u241_u24lambda_u240);
        return envelopeResult(args, out);
    }

    private final NativeOffloadResult cmdTopicHelp(OffloadArgs args) throws JSONException {
        String topic = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        String str = topic;
        if (str == null || str.length() == 0) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "topic-help <topic> requires a topic name. Use list-topics to see available topics.", false, 16, null);
        }
        if (!ConfigBridge.INSTANCE.isEnabled()) {
            return envelopeResult(args, ConfigBridge.INSTANCE.disabledErrorEnvelope());
        }
        JSONObject $this$cmdTopicHelp_u24lambda_u244 = new JSONObject();
        $this$cmdTopicHelp_u24lambda_u244.put("ok", true);
        $this$cmdTopicHelp_u24lambda_u244.put("tool", "minis-config");
        $this$cmdTopicHelp_u24lambda_u244.put("subcommand", "topic-help");
        JSONObject $this$cmdTopicHelp_u24lambda_u244_u24lambda_u243 = new JSONObject();
        $this$cmdTopicHelp_u24lambda_u244_u24lambda_u243.put("topic", topic);
        $this$cmdTopicHelp_u24lambda_u244_u24lambda_u243.put("fields", ConfigBridge.INSTANCE.fieldsForTopic(topic));
        String it = ConfigBridge.INSTANCE.pathNoteForTopic(topic);
        if (it != null) {
            $this$cmdTopicHelp_u24lambda_u244_u24lambda_u243.put("path_note", it);
        }
        Unit unit = Unit.INSTANCE;
        $this$cmdTopicHelp_u24lambda_u244.put("data", $this$cmdTopicHelp_u24lambda_u244_u24lambda_u243);
        return envelopeResult(args, $this$cmdTopicHelp_u24lambda_u244);
    }

    private final NativeOffloadResult cmdGet(OffloadArgs args) throws JSONException {
        String path = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (path == null) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "get <path> requires a field path.", false, 16, null);
        }
        String filter = args.get("filter", "f");
        Integer num = args.getInt("page", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX);
        int page = num != null ? RangesKt.coerceAtLeast(num.intValue(), 0) : 0;
        Integer num2 = args.getInt("page-size", "s");
        int pageSize = num2 != null ? RangesKt.coerceAtLeast(num2.intValue(), 0) : 0;
        JSONObject envelope = ConfigBridge.INSTANCE.readField(path, filter, page, pageSize);
        return envelopeResult(args, envelope);
    }

    private final NativeOffloadResult cmdSet(OffloadArgs args) throws JSONException {
        String linuxPath;
        String path = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        String fileArg = args.get("file");
        if (fileArg != null) {
            linuxPath = readLinuxPath(fileArg);
            if (linuxPath == null) {
                return errorResult$default(this, args, 1, "INVALID_ARGS", "--file: could not read value from '" + fileArg + "'.", false, 16, null);
            }
        } else {
            linuxPath = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        }
        String valueJSON = linuxPath;
        if (path == null || valueJSON == null) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "set <path> <value-json> requires both arguments (or use: set <path> --file <path-to-value-json>).", false, 16, null);
        }
        String caption = args.get("caption");
        String actor = args.get("actor");
        if (actor == null) {
            actor = "agent";
        }
        String sessionId = args.get("session");
        JSONArray jSONArray = new JSONArray();
        JSONObject $this$cmdSet_u24lambda_u245 = new JSONObject();
        $this$cmdSet_u24lambda_u245.put("path", path);
        $this$cmdSet_u24lambda_u245.put("value_json", valueJSON);
        JSONArray items = jSONArray.put($this$cmdSet_u24lambda_u245);
        ConfigBridge configBridge = ConfigBridge.INSTANCE;
        Intrinsics.checkNotNull(items);
        JSONObject envelope = configBridge.writeFields(items, caption, actor, sessionId);
        return envelopeResult(args, envelope);
    }

    private final NativeOffloadResult cmdAdd(OffloadArgs args) throws JSONException {
        String linuxPath;
        String topic = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        String fileArg = args.get("file");
        if (fileArg != null) {
            linuxPath = readLinuxPath(fileArg);
            if (linuxPath == null) {
                return errorResult$default(this, args, 1, "INVALID_ARGS", "--file: could not read value from '" + fileArg + "'.", false, 16, null);
            }
        } else {
            linuxPath = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        }
        String valueJSON = linuxPath;
        if (topic == null || valueJSON == null) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "add <topic> <value-json> requires both arguments (or use: add <topic> --file <path-to-value-json>). Example: add groups '{\"name\":\"Light\",\"entries\":[...]}'.", false, 16, null);
        }
        String caption = args.get("caption");
        String actor = args.get("actor");
        if (actor == null) {
            actor = "agent";
        }
        String sessionId = args.get("session");
        JSONArray jSONArray = new JSONArray();
        JSONObject $this$cmdAdd_u24lambda_u246 = new JSONObject();
        $this$cmdAdd_u24lambda_u246.put("path", topic + ".append");
        $this$cmdAdd_u24lambda_u246.put("value_json", valueJSON);
        JSONArray items = jSONArray.put($this$cmdAdd_u24lambda_u246);
        ConfigBridge configBridge = ConfigBridge.INSTANCE;
        Intrinsics.checkNotNull(items);
        JSONObject envelope = configBridge.writeFields(items, caption, actor, sessionId);
        return envelopeResult(args, envelope);
    }

    private final NativeOffloadResult cmdSetBatch(OffloadArgs args, NativeOffloadRequest request) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null && (str = args.get("batch")) == null) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "set-batch expects a JSON array argument with elements {\"path\":..., \"value_json\":...}.", false, 16, null);
        }
        String raw = str;
        try {
            JSONArray parsed = new JSONArray(raw);
            if (parsed.length() == 0) {
                return errorResult$default(this, args, 1, "INVALID_ARGS", "Empty batch.", false, 16, null);
            }
            if (parsed.length() > 50) {
                return errorResult$default(this, args, 1, "INVALID_ARGS", "Batch capped at 50 items.", false, 16, null);
            }
            String caption = args.get("caption");
            String actor = args.get("actor");
            if (actor == null) {
                actor = "agent";
            }
            String sessionId = args.get("session");
            JSONObject envelope = ConfigBridge.INSTANCE.writeFields(parsed, caption, actor, sessionId);
            return envelopeResult(args, envelope);
        } catch (Throwable th) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "set-batch payload is not a JSON array.", false, 16, null);
        }
    }

    private final NativeOffloadResult cmdAuditList(OffloadArgs args) throws JSONException {
        Integer num = args.getInt("limit");
        int limit = num != null ? RangesKt.coerceIn(num.intValue(), 1, 1000) : 100;
        String scope = args.get("scope");
        JSONObject envelope = ConfigBridge.INSTANCE.auditList(limit, scope);
        return envelopeResult(args, envelope);
    }

    private final NativeOffloadResult cmdAuditGet(OffloadArgs args) throws JSONException {
        String id = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (id == null) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "audit-get <audit-id> requires an id.", false, 16, null);
        }
        JSONObject envelope = ConfigBridge.INSTANCE.auditGet(id);
        return envelopeResult(args, envelope);
    }

    private final NativeOffloadResult cmdAuditRevert(OffloadArgs args) throws JSONException {
        String id = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (id == null) {
            return errorResult$default(this, args, 1, "INVALID_ARGS", "audit-revert <audit-id> requires an id.", false, 16, null);
        }
        String actor = args.get("actor");
        if (actor == null) {
            actor = "agent-revert";
        }
        String sessionId = args.get("session");
        JSONObject envelope = ConfigBridge.INSTANCE.auditRevert(id, actor, sessionId, false);
        return envelopeResult(args, envelope);
    }

    private final NativeOffloadResult envelopeResult(OffloadArgs args, JSONObject envelope) throws JSONException {
        int exit = exitCodeFromEnvelope(envelope);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = envelope.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String body = offloadOutput.formatBody(string, args) + StringUtils.LF;
        return new NativeOffloadResult(exit, body);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f A[RETURN, SYNTHETIC] */
    private final int exitCodeFromEnvelope(JSONObject envelope) {
        if (envelope.optBoolean("ok", false)) {
            return 0;
        }
        String strOptString = envelope.optString("error");
        if (strOptString == null) {
            return 1;
        }
        switch (strOptString.hashCode()) {
            case -1427697316:
                if (strOptString.equals("all_rejected")) {
                    return EXIT_USER_REJECTED;
                }
                return 1;
            case -1313911455:
                if (strOptString.equals("timeout")) {
                    return EXIT_TIMEOUT;
                }
                return 1;
            case -557945230:
                if (strOptString.equals("user_rejected")) {
                    return EXIT_USER_REJECTED;
                }
                return 1;
            case 330128395:
                return !strOptString.equals("permission_denied") ? 1 : 126;
            case 1211739683:
                if (!strOptString.equals("already_exists")) {
                }
                return 1;
            default:
                return 1;
        }
    }

    static /* synthetic */ NativeOffloadResult errorResult$default(ConfigOffloadHandler configOffloadHandler, OffloadArgs offloadArgs, int i, String str, String str2, boolean z, int i2, Object obj) {
        boolean z2;
        if ((i2 & 16) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        return configOffloadHandler.errorResult(offloadArgs, i, str, str2, z2);
    }

    private final NativeOffloadResult errorResult(OffloadArgs args, int exitCode, String code, String reason, boolean appendHelp) throws JSONException {
        JSONObject obj = new JSONObject();
        obj.put("ok", false);
        String lowerCase = code.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        obj.put("error", lowerCase);
        obj.put(HelperHandoff.KEY_REASON, reason);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = obj.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String body = offloadOutput.formatBody(string, args) + StringUtils.LF + (appendHelp ? HELP_TEXT : "");
        return new NativeOffloadResult(exitCode, body);
    }

    private final String readLinuxPath(String linuxPath) {
        File hostFile = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
        if (hostFile == null || !hostFile.exists() || !hostFile.isFile()) {
            return null;
        }
        try {
            return FilesKt.readText$default(hostFile, null, 1, null);
        } catch (Throwable th) {
            return null;
        }
    }
}
