package com.openminis.app.sandbox.offload;

import android.util.Base64;
import android.util.Log;
import com.openminis.app.MinisApp;
import com.openminis.app.browser.BrowserAction;
import com.openminis.app.browser.BrowserActionInput;
import com.openminis.app.browser.BrowserActionResult;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.sandbox.ExecutionCoordinator;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.SessionMounts;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.tools.AgentToolSwitch;
import java.io.File;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.TimeoutCancellationException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserUseOffloadHandler.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J \u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J8\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"H\u0002J(\u0010#\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016H\u0002J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\b\u0010'\u001a\u00020\u0011H\u0002J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/sandbox/offload/BrowserUseOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "app", "Lcom/openminis/app/MinisApp;", "<init>", "(Lcom/openminis/app/MinisApp;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "buildInputJson", "Lorg/json/JSONObject;", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "parseNetscapeCookies", "Lorg/json/JSONArray;", "text", "", "encodeData", "r", "Lcom/openminis/app/browser/BrowserActionResult;", "withBase64", "", "filesSid", "envelope", "action", "data", "errorEnvelope", "code", "message", "emitError", "compact", "quiet", "exit", "", "emit", "serialize", "payload", "", "isoTimestamp", "statusForBrowserAction", "input", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserUseOffloadHandler implements NativeOffloadHandler {
    private static final String ERR_DISABLED = "tool_disabled";
    private static final String ERR_INTERNAL = "internal_error";
    private static final String ERR_INVALID_ARGS = "invalid_args";
    private static final long EXECUTE_TIMEOUT_MS = 90000;
    private static final String TAG = "BrowserUseOffload";
    private static final String TOOL_NAME = "minis-browser-use";
    private static final String VAR_MINIS_BROWSER = "/var/minis/browser";
    private final MinisApp app;
    public static final int $stable = 8;
    private static final Set<String> BOOLEAN_FLAGS = SetsKt.setOf(new String[]{"compact", "quiet", "with-base64", "with_base64", "reset", "fuzzy", "help"});
    private static final String HELP = "omega-browser-use - Drive the in-app WebView from the shell\n\nUSAGE:\n  omega-browser-use <action> [options]\n  omega-browser-use --json '<json>'\n  omega-browser-use --help\n\nACTIONS:\n  navigate        --url <url>\n  screenshot\n  click           --selector <css> | --coordinate-x <n> --coordinate-y <n>\n  type            --selector <css> --text <text>\n  get_text        --selector <css>\n  scroll          [--selector <css>] [--direction up|down] [--amount <px>]\n  get_page_info\n  execute_js      --script <js>\n  find_elements   --selector <css>\n  hover           --selector <css>\n  get_readable\n  set_user_agent  --user-agent mobile_chrome|desktop_chrome   (this tab only; aliases mobile, desktop)\n  set_viewport    --width <n> --height <n> | --reset\n  get_backbone    [--max-depth <n>]\n  fetch           --url <url>\n  new_tab         [--url <url>]\n  close_tab       [--tab-id <n>]\n  list_tabs\n  get_cookies     --keywords <list> [--fuzzy]\n  set_cookies     --cookies <json-array> | --cookies-file <path>\n                  Content (for both: the file holds the SAME JSON array):\n                    [{\"name\":\"n\",\"value\":\"v\",            // required\n                      \"domain\":\".x.com\",\"path\":\"/\",       // optional\n                      \"secure\":true,\"http_only\":true,     // optional\n                      \"expires\":1893456000}]              // optional unix secs\n                  domain defaults to the current page host, path to \"/\".\n                  Aliases accepted: httpOnly, expirationDate, sameSite.\n                  --cookies-file also accepts a Netscape cookies.txt\n                  (curl/wget/browser export, TAB-separated).\n                  Prefer --cookies-file: the JSON's quotes/braces survive\n                  the shell intact — write the array to a temp file first.\n  scroll_and_collect --scroll-count <n> --item-selector <css> [--keywords <list>]\n  wait_for_dom_stable [--timeout <ms>]\n\nCOMMON OPTIONS:\n  --tab-id <n>     Route the action to a specific tab (default: active tab)\n  --json '<s>'     Pass the full input object as JSON (matches browser_use schema)\n  --with-base64    Also include image_base64 in the screenshot output. Off by\n                   default — screenshots are persisted to /var/minis/browser/\n                   and referenced via image_path + minis_url.\n  --compact        Minimize JSON output\n  -q, --quiet      Output only the data field\n  -h, --help       Show this help message\n\nOUTPUT:\n  JSON envelope with a `data` object containing:\n    text              Human-readable result the agent would see\n    success           true / false\n    page_url          URL after the action (when applicable)\n    image_path        Linux path of the persisted JPEG under /var/minis/browser/\n    minis_url         minis://browser/<filename> — stable reference for\n                      read_image / downstream tools\n    image_base64      Base64 JPEG (only when --with-base64 is set)\n    fetched_file      Filename of the downloaded resource (fetch action)\n    fetched_path      Linux path of the persisted download under /var/minis/browser/\n    fetched_minis_url minis://browser/<filename> for the download\n\nEXAMPLES:\n  omega-browser-use navigate --url https://example.com\n  omega-browser-use screenshot\n  omega-browser-use click --selector '.btn-primary'\n  omega-browser-use type --selector 'input[name=q]' --text 'hello'\n  omega-browser-use execute_js --script 'return document.title'\n  omega-browser-use --json '{\"action\":\"navigate\",\"url\":\"https://x.com\"}'\n";

    public BrowserUseOffloadHandler(MinisApp app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException, NoWhenBranchMatchedException {
        String str = "browser action failed";
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), BOOLEAN_FLAGS);
        boolean compact = args.hasFlag("compact");
        boolean quiet = args.hasFlag("q", "quiet");
        boolean withBase64 = args.hasFlag("with-base64", "with_base64");
        if (request.getArgv().size() <= 1 || args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        if (!AgentToolSwitch.BROWSER.isEnabled(this.app)) {
            return emitError("execute", ERR_DISABLED, "The browser tool is turned off in Settings > Tools.", compact, quiet, 2);
        }
        try {
            JSONObject inputJson = buildInputJson(args);
            BrowserActionInput.Companion companion = BrowserActionInput.Companion;
            String string = inputJson.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            BrowserActionInput input = companion.parse(string);
            if (input == null) {
                return emitError("execute", ERR_INVALID_ARGS, "Invalid browser_use input. Required: 'action' (one of " + CollectionsKt.joinToString$default(BrowserAction.Companion.getAllValues(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")", compact, quiet, 2);
            }
            String actionName = input.getAction().getValue();
            BrowserCliPools.Resolution<BrowserTabPool> resolutionResolve = BrowserCliPools.INSTANCE.resolve(this.app, request.getSessionId());
            if (!(resolutionResolve instanceof BrowserCliPools.Resolution.Found)) {
                if (!(resolutionResolve instanceof BrowserCliPools.Resolution.SessionGone)) {
                    throw new NoWhenBranchMatchedException();
                }
                return emitError(actionName, ERR_INTERNAL, "session " + ((BrowserCliPools.Resolution.SessionGone) resolutionResolve).getSessionId() + " no longer exists; cannot run browser_use.", compact, quiet, 1);
            }
            String sessionId = request.getSessionId();
            Log.i(TAG, "action=" + actionName + " sid=" + (sessionId != null ? StringsKt.take(sessionId, 8) : null) + " pool=" + ((BrowserCliPools.Resolution.Found) resolutionResolve).getVia());
            BrowserTabPool pool = (BrowserTabPool) ((BrowserCliPools.Resolution.Found) resolutionResolve).getPool();
            String it = request.getSessionId();
            String filesSid = it != null ? ExecutionCoordinator.INSTANCE.mountedSessionIdFor(it) : null;
            SessionActivityTracker.INSTANCE.updateToolStatus(statusForBrowserAction(actionName, inputJson));
            try {
                try {
                    try {
                        BrowserActionResult result = (BrowserActionResult) BuildersKt.runBlocking$default((CoroutineContext) null, new BrowserUseOffloadHandler$handle$result$1(pool, input, null), 1, (Object) null);
                        if (!result.getSuccess()) {
                            String text = result.getText();
                            if (!(text.length() == 0)) {
                                str = text;
                            }
                            return emitError(actionName, ERR_INTERNAL, str, compact, quiet, 1);
                        }
                        JSONObject data = encodeData(result, withBase64, filesSid);
                        JSONObject envelope = envelope(actionName, data);
                        return new NativeOffloadResult(0, emit(envelope, data, compact, quiet));
                    } catch (TimeoutCancellationException e) {
                        return emitError(actionName, ERR_INTERNAL, "browser action timed out after 90s", compact, quiet, 1);
                    }
                } catch (Throwable e2) {
                    Log.w(TAG, "execute failed: " + e2.getMessage(), e2);
                    String message = e2.getMessage();
                    return emitError(actionName, ERR_INTERNAL, message == null ? "browser action failed" : message, compact, quiet, 1);
                }
            } catch (TimeoutCancellationException e3) {
            }
        } catch (IllegalArgumentException e4) {
            String message2 = e4.getMessage();
            if (message2 == null) {
                message2 = "invalid arguments";
            }
            return emitError("execute", ERR_INVALID_ARGS, message2, compact, quiet, 2);
        }
    }

    private final JSONObject buildInputJson(OffloadArgs args) throws JSONException {
        String str;
        Object obj;
        Object obj2;
        String raw = args.get("json");
        if (raw != null) {
            try {
                return new JSONObject(raw);
            } catch (Exception e) {
                throw new IllegalArgumentException("--json is not valid JSON: " + e.getMessage());
            }
        }
        String action = (String) CollectionsKt.firstOrNull(args.getPositional());
        if (action == null) {
            throw new IllegalArgumentException("missing <action>. Use --help for usage.");
        }
        JSONObject obj3 = new JSONObject().put("action", action);
        String it = args.get("url");
        if (it != null) {
            obj3.put("url", it);
        }
        String it2 = args.get("selector");
        if (it2 != null) {
            obj3.put("selector", it2);
        }
        String it3 = args.get("text");
        if (it3 != null) {
            obj3.put("text", it3);
        }
        Integer num = args.getInt("coordinate-x", "coordinate_x", "x");
        if (num != null) {
            obj3.put("coordinate_x", num.intValue());
        }
        Integer num2 = args.getInt("coordinate-y", "coordinate_y", "y");
        if (num2 != null) {
            obj3.put("coordinate_y", num2.intValue());
        }
        String it4 = args.get("direction");
        if (it4 != null) {
            obj3.put("direction", it4);
        }
        Integer num3 = args.getInt("amount");
        if (num3 != null) {
            obj3.put("amount", num3.intValue());
        }
        String it5 = args.get("script");
        if (it5 != null) {
            obj3.put("script", it5);
        }
        String it6 = args.get("user-agent", "user_agent", "ua");
        if (it6 != null) {
            obj3.put("user_agent", it6);
        }
        Integer num4 = args.getInt("max-depth", "max_depth");
        if (num4 != null) {
            obj3.put("max_depth", num4.intValue());
        }
        Integer num5 = args.getInt("tab-id", "tab_id");
        if (num5 != null) {
            obj3.put("tab_id", num5.intValue());
        }
        Integer num6 = args.getInt("width");
        if (num6 != null) {
            obj3.put("viewport_width", num6.intValue());
        }
        Integer num7 = args.getInt("height");
        if (num7 != null) {
            obj3.put("viewport_height", num7.intValue());
        }
        if (args.hasFlag("reset")) {
            obj3.put("reset", true);
        }
        String it7 = args.get("item-selector", "item_selector");
        if (it7 != null) {
            obj3.put("item_selector", it7);
        }
        Integer num8 = args.getInt("scroll-count", "scroll_count");
        if (num8 != null) {
            obj3.put("scroll_count", num8.intValue());
        }
        Integer num9 = args.getInt("timeout");
        if (num9 != null) {
            obj3.put("timeout", num9.intValue());
        }
        if (args.hasFlag("fuzzy")) {
            obj3.put("fuzzy", true);
        }
        String raw2 = args.get("keywords");
        if (raw2 != null) {
            Iterable $this$map$iv = new Regex("[,\\s]+").split(raw2, 0);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(StringsKt.trim((String) item$iv$iv).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (((String) element$iv$iv).length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            List tokens = (List) destination$iv$iv2;
            if (!tokens.isEmpty()) {
                obj3.put("keywords", new JSONArray((Collection) tokens));
            }
        }
        String cookiesFile = args.get("cookies-file", "cookies_file");
        if (cookiesFile != null) {
            File host = PRootKernel.INSTANCE.resolveHostPath(cookiesFile);
            if (host == null) {
                throw new IllegalArgumentException("--cookies-file: cannot resolve path '" + cookiesFile + "'");
            }
            try {
                Result.Companion companion = Result.Companion;
                BrowserUseOffloadHandler browserUseOffloadHandler = this;
                obj2 = Result.constructor-impl(FilesKt.readText$default(host, (Charset) null, 1, (Object) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            str = (String) obj2;
            if (str == null) {
                throw new IllegalArgumentException("--cookies-file: could not read '" + cookiesFile + "'");
            }
        } else {
            str = args.get("cookies");
        }
        String cookiesRaw = str;
        if (cookiesRaw != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                BrowserUseOffloadHandler browserUseOffloadHandler2 = this;
                obj = Result.constructor-impl(new JSONArray(cookiesRaw));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            JSONArray netscapeCookies = (JSONArray) (Result.isFailure-impl(obj) ? null : obj);
            if (netscapeCookies == null && (netscapeCookies = parseNetscapeCookies(cookiesRaw)) == null) {
                throw new IllegalArgumentException("--cookies (or --cookies-file content) must be a JSON ARRAY of cookie objects, or a Netscape cookies.txt file. JSON object fields: name + value (required); optional domain (defaults to current page host), path (defaults to \"/\"), secure (bool), http_only (bool, alias httpOnly), expires (unix seconds, alias expirationDate), sameSite. e.g. '[{\"name\":\"sid\",\"value\":\"abc\",\"domain\":\".x.com\",\"secure\":true}]'. If the shell is mangling the quotes, write the JSON array to a file and pass --cookies-file <path>.");
            }
            JSONArray arr = netscapeCookies;
            obj3.put("cookies", arr);
        }
        Intrinsics.checkNotNull(obj3);
        return obj3;
    }

    private final JSONArray parseNetscapeCookies(String text) throws JSONException {
        JSONArray out = new JSONArray();
        for (String line : StringsKt.lineSequence(text)) {
            String t = StringsKt.trim(line).toString();
            if (!(t.length() == 0)) {
                boolean httpOnly = false;
                String work = t;
                if (StringsKt.startsWith$default(work, "#HttpOnly_", false, 2, (Object) null)) {
                    httpOnly = true;
                    work = StringsKt.removePrefix(work, "#HttpOnly_");
                } else if (!StringsKt.startsWith$default(work, "#", false, 2, (Object) null)) {
                }
                List f = StringsKt.split$default(work, new String[]{"\t"}, false, 0, 6, (Object) null);
                if (f.size() >= 7) {
                    String name = (String) f.get(5);
                    if (!(name.length() == 0)) {
                        JSONObject $this$parseNetscapeCookies_u24lambda_u2427 = new JSONObject();
                        $this$parseNetscapeCookies_u24lambda_u2427.put("name", name);
                        $this$parseNetscapeCookies_u24lambda_u2427.put("value", f.get(6));
                        $this$parseNetscapeCookies_u24lambda_u2427.put("domain", f.get(0));
                        $this$parseNetscapeCookies_u24lambda_u2427.put("path", f.get(2));
                        if (StringsKt.equals((String) f.get(3), "TRUE", true)) {
                            $this$parseNetscapeCookies_u24lambda_u2427.put("secure", true);
                        }
                        if (httpOnly) {
                            $this$parseNetscapeCookies_u24lambda_u2427.put("http_only", true);
                        }
                        Long longOrNull = StringsKt.toLongOrNull((String) f.get(4));
                        if (longOrNull != null) {
                            long it = longOrNull.longValue();
                            if (!(it > 0)) {
                                longOrNull = null;
                            }
                            if (longOrNull != null) {
                                long it2 = longOrNull.longValue();
                                $this$parseNetscapeCookies_u24lambda_u2427.put("expires", it2);
                            }
                        }
                        out.put($this$parseNetscapeCookies_u24lambda_u2427);
                    }
                }
            }
        }
        if (out.length() > 0) {
            return out;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    private final JSONObject encodeData(BrowserActionResult r, boolean withBase64, String filesSid) throws JSONException {
        File browserHostDir;
        Object obj;
        String it;
        byte[] bArrDecode;
        Object obj2;
        JSONObject out = new JSONObject();
        out.put("text", r.getText());
        out.put("success", r.getSuccess());
        String it2 = r.getPageURL();
        if (it2 != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                out.put("page_url", it2);
            }
        }
        if (filesSid != null) {
            SessionMounts sessionMounts = SessionMounts.INSTANCE;
            File filesDir = this.app.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            File fileSessionDir = sessionMounts.sessionDir(filesDir, filesSid, "browser");
            if (fileSessionDir == null) {
                browserHostDir = PRootKernel.INSTANCE.resolveHostPath(VAR_MINIS_BROWSER);
            } else {
                browserHostDir = fileSessionDir;
            }
        } else {
            browserHostDir = PRootKernel.INSTANCE.resolveHostPath(VAR_MINIS_BROWSER);
        }
        if (browserHostDir != null) {
            try {
                browserHostDir.mkdirs();
            } catch (Throwable th) {
            }
        } else {
            browserHostDir = null;
        }
        String persistedImagePath = null;
        String base64 = r.getBase64Image();
        String str = base64;
        if ((str == null || str.length() == 0) || browserHostDir == null) {
            String str2 = base64;
            if (!(str2 == null || str2.length() == 0)) {
                Log.w(TAG, "No /var/minis/browser mount — falling back to base64-only output");
            }
        } else {
            try {
                bArrDecode = Base64.decode(base64, 0);
            } catch (Exception e) {
                bArrDecode = null;
            }
            byte[] bytes = bArrDecode;
            if (bytes != null) {
                String filename = "screenshot_" + System.currentTimeMillis() + ".jpg";
                File dest = new File(browserHostDir, filename);
                try {
                    Result.Companion companion = Result.Companion;
                    BrowserUseOffloadHandler browserUseOffloadHandler = this;
                    FilesKt.writeBytes(dest, bytes);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isSuccess-impl(obj2)) {
                    String linuxPath = "/var/minis/browser/" + filename;
                    persistedImagePath = linuxPath;
                    out.put("image_path", linuxPath);
                    out.put("minis_url", "minis://browser/" + filename);
                } else {
                    Integer.valueOf(Log.w(TAG, "Failed to persist screenshot to " + dest.getAbsolutePath()));
                }
            }
        }
        if (persistedImagePath == null && (it = r.getImageFilePath()) != null) {
            String it3 = it.length() > 0 ? it : null;
            if (it3 != null) {
                out.put("image_path", it3);
            }
        }
        if (withBase64) {
            String str3 = base64;
            if (!(str3 == null || str3.length() == 0)) {
                out.put("image_base64", base64);
            }
        }
        String fname = r.getFetchedFileName();
        String str4 = fname;
        if (!(str4 == null || str4.length() == 0)) {
            out.put("fetched_file", fname);
            byte[] data = r.getFetchedFileData();
            if (data != null) {
                out.put("fetched_bytes", data.length);
                if (browserHostDir != null) {
                    File dest2 = new File(browserHostDir, fname);
                    try {
                        Result.Companion companion3 = Result.Companion;
                        BrowserUseOffloadHandler browserUseOffloadHandler2 = this;
                        FilesKt.writeBytes(dest2, data);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    if (Result.isSuccess-impl(obj)) {
                        out.put("fetched_path", "/var/minis/browser/" + fname);
                        out.put("fetched_minis_url", "minis://browser/" + fname);
                    } else {
                        Integer.valueOf(Log.w(TAG, "Failed to persist fetched file to " + dest2.getAbsolutePath()));
                    }
                }
            }
        }
        return out;
    }

    private final JSONObject envelope(String action, JSONObject data) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("ok", true).put("tool", TOOL_NAME).put("action", action).put("data", data).put("timestamp", isoTimestamp());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final JSONObject errorEnvelope(String action, String code, String message) throws JSONException {
        JSONObject err = new JSONObject().put("code", code).put("message", message);
        JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("tool", TOOL_NAME).put("action", action).put("error", err).put("timestamp", isoTimestamp());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final NativeOffloadResult emitError(String action, String code, String message, boolean compact, boolean quiet, int exit) throws JSONException {
        JSONObject payload;
        JSONObject env = errorEnvelope(action, code, message);
        if (!quiet || (payload = env.optJSONObject("error")) == null) {
            payload = env;
        }
        return new NativeOffloadResult(exit, serialize(payload, compact) + "\n");
    }

    private final String emit(JSONObject envelope, JSONObject data, boolean compact, boolean quiet) {
        Object payload = quiet ? data : envelope;
        return serialize(payload, compact) + "\n";
    }

    private final String serialize(Object payload, boolean compact) throws JSONException {
        String string;
        if (((payload instanceof JSONObject) || (payload instanceof JSONArray)) && !compact) {
            JSONObject jSONObject = payload instanceof JSONObject ? (JSONObject) payload : null;
            if (jSONObject == null || (string = jSONObject.toString(2)) == null) {
                string = ((JSONArray) payload).toString(2);
            }
            Intrinsics.checkNotNull(string);
            return string;
        }
        return payload.toString();
    }

    private final String isoTimestamp() {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        fmt.setTimeZone(TimeZone.getDefault());
        String str = fmt.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f1, code lost:
    
        if (r10.equals("go_back") == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0194, code lost:
    
        if (r10.equals("back") == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0198, code lost:
    
        return "browser: go back";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String statusForBrowserAction(String action, JSONObject input) {
        String str = "";
        String url = input.optString("url", "");
        Intrinsics.checkNotNull(url);
        if (StringsKt.isBlank(url)) {
            url = null;
        }
        String sel = input.optString("selector", "");
        Intrinsics.checkNotNull(sel);
        if (StringsKt.isBlank(sel)) {
            sel = null;
        }
        String txt = input.optString("text", "");
        Intrinsics.checkNotNull(txt);
        if (StringsKt.isBlank(txt)) {
            txt = null;
        }
        String it = input.optString("direction", "");
        Intrinsics.checkNotNull(it);
        String dir = StringsKt.isBlank(it) ? null : it;
        switch (action.hashCode()) {
            case -1104268208:
                if (action.equals("scroll_and_collect")) {
                    return "browser: scroll & collect";
                }
                return "browser: " + action;
            case -934641255:
                if (action.equals("reload")) {
                    return "browser: reload";
                }
                return "browser: " + action;
            case -907680051:
                if (action.equals("scroll")) {
                    if (dir != null) {
                        String it2 = " " + dir;
                        if (it2 != null) {
                            str = it2;
                        }
                    }
                    return "browser: scroll" + str;
                }
                return "browser: " + action;
            case -416447130:
                if (action.equals("screenshot")) {
                    return "browser: screenshot";
                }
                return "browser: " + action;
            case 3015911:
                break;
            case 3143097:
                if (action.equals("find")) {
                    if (txt != null) {
                        str = txt;
                    } else if (sel != null) {
                        str = sel;
                    }
                    return StringsKt.trim("browser: find " + str).toString();
                }
                return "browser: " + action;
            case 3575610:
                if (action.equals("type")) {
                    return "browser: type";
                }
                return "browser: " + action;
            case 94750088:
                if (action.equals("click")) {
                    return StringsKt.trim("browser: click " + (sel != null ? sel : "")).toString();
                }
                return "browser: " + action;
            case 97322682:
                if (action.equals("fetch")) {
                    return StringsKt.trim("browser: fetch " + (url != null ? url : "")).toString();
                }
                return "browser: " + action;
            case 192184798:
                break;
            case 198309620:
                if (action.equals("get_backbone")) {
                    return "browser: extract structure";
                }
                return "browser: " + action;
            case 539380307:
                if (action.equals("execute_js")) {
                    return "browser: run JS";
                }
                return "browser: " + action;
            case 822623203:
                if (action.equals("set_viewport")) {
                    return "browser: set viewport";
                }
                return "browser: " + action;
            case 940123058:
                if (action.equals("set_cookies")) {
                    return "browser: write cookies";
                }
                return "browser: " + action;
            case 1028702886:
                if (action.equals("get_cookies")) {
                    return "browser: read cookies";
                }
                return "browser: " + action;
            case 1504753337:
                if (action.equals("get_readable")) {
                    return "browser: extract readable";
                }
                return "browser: " + action;
            case 1976669302:
                if (action.equals("get_text")) {
                    return "browser: read text";
                }
                return "browser: " + action;
            case 2102494577:
                if (action.equals("navigate")) {
                    return StringsKt.trim("browser: navigate " + (url != null ? url : "")).toString();
                }
                return "browser: " + action;
            default:
                return "browser: " + action;
        }
    }
}
