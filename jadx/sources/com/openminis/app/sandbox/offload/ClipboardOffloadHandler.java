package com.openminis.app.sandbox.offload;

import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.oauth.OpenRouterAuth;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClipboardOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/offload/ClipboardOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "doGet", "cm", "Landroid/content/ClipboardManager;", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "doSet", "doClear", "doStatus", "isAppForeground", "", "backgroundError", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClipboardOffloadHandler implements NativeOffloadHandler {
    private static final String ClipDescription_MIMETYPE_TEXT_PLAIN = "text/plain";
    private static final String ClipDescription_MIMETYPE_TEXT_URILIST = "text/uri-list";
    private static final String HELP = "android-clipboard — access the device clipboard\n\nUsage:\n  android-clipboard <command> [options]\n\nRunning without a subcommand is the same as `get` (default subcommand).\n\nCOMMANDS:\n  get                  Print current clipboard text\n  set --text \"<text>\"  Copy text to clipboard (preferred form)\n  set <text...>        Copy text to clipboard (legacy positional form)\n  clear                Empty the clipboard\n  status               Print clipboard content types + item count\n\nOPTIONS:\n  --text <value>       Text to write (for `set`)\n  --label <name>       Optional ClipData label (default: Minis)\n  --help, -h           Show this help message\n  --compact            Minimize JSON output\n  -q, --quiet          Output only data field\n\nEXAMPLES:\n  android-clipboard get\n  android-clipboard set --text \"Hello world\"\n  android-clipboard set Hello world\n  android-clipboard clear\n  android-clipboard status\n\nAndroid 10+ blocks clipboard access in the background — errors include\n{\"error\":\"clipboard_requires_foreground\"} when the app is not focused.\n";
    private static final String TAG = "ClipboardOffload";
    private final Context context;
    public static final int $stable = 8;

    public ClipboardOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.openminis.app.sandbox.NativeOffloadResult] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        String nativeOffloadResult = TAG;
        Intrinsics.checkNotNullParameter(request, "request");
        ClipboardManager clipboardManager = null;
        OffloadArgs offloadArgs = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (offloadArgs.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        NativeOffloadResult nativeOffloadResultEnforce = OffloadGate.INSTANCE.enforce("clipboard", "android-clipboard", offloadArgs, request);
        if (nativeOffloadResultEnforce != null) {
            return nativeOffloadResultEnforce;
        }
        try {
            Object systemService = this.context.getSystemService("clipboard");
            if (systemService instanceof ClipboardManager) {
                clipboardManager = (ClipboardManager) systemService;
            }
        } catch (Throwable th) {
        }
        if (clipboardManager == null) {
            String string = new JSONObject().put("error", "service_unavailable").put("message", "ClipboardManager not available on this device.").toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(string, offloadArgs) + StringUtils.LF);
        }
        try {
            String str = (String) CollectionsKt.firstOrNull((List) offloadArgs.getPositional());
            if (str == null) {
                str = "get";
            }
            switch (str.hashCode()) {
                case -892481550:
                    nativeOffloadResult = !str.equals(NotificationCompat.CATEGORY_STATUS) ? new NativeOffloadResult(2, "android-clipboard: unknown subcommand '" + str + "'\nandroid-clipboard — access the device clipboard\n\nUsage:\n  android-clipboard <command> [options]\n\nRunning without a subcommand is the same as `get` (default subcommand).\n\nCOMMANDS:\n  get                  Print current clipboard text\n  set --text \"<text>\"  Copy text to clipboard (preferred form)\n  set <text...>        Copy text to clipboard (legacy positional form)\n  clear                Empty the clipboard\n  status               Print clipboard content types + item count\n\nOPTIONS:\n  --text <value>       Text to write (for `set`)\n  --label <name>       Optional ClipData label (default: Minis)\n  --help, -h           Show this help message\n  --compact            Minimize JSON output\n  -q, --quiet          Output only data field\n\nEXAMPLES:\n  android-clipboard get\n  android-clipboard set --text \"Hello world\"\n  android-clipboard set Hello world\n  android-clipboard clear\n  android-clipboard status\n\nAndroid 10+ blocks clipboard access in the background — errors include\n{\"error\":\"clipboard_requires_foreground\"} when the app is not focused.\n") : doStatus(clipboardManager, offloadArgs);
                    break;
                case 102230:
                    if (str.equals("get")) {
                        nativeOffloadResult = doGet(clipboardManager, offloadArgs);
                    }
                    break;
                case 113762:
                    if (str.equals("set")) {
                        nativeOffloadResult = doSet(clipboardManager, offloadArgs);
                    }
                    break;
                case 94746189:
                    if (str.equals("clear")) {
                        nativeOffloadResult = doClear(clipboardManager, offloadArgs);
                    }
                    break;
                default:
                    break;
            }
            return nativeOffloadResult;
        } catch (SecurityException e) {
            Log.w(nativeOffloadResult, "SecurityException: " + e.getMessage());
            String string2 = new JSONObject().put("error", "clipboard_denied").put("message", "Clipboard access was denied by the system. On MIUI/HyperOS the user may have revoked clipboard permission in the privacy panel.").toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(string2, offloadArgs) + StringUtils.LF);
        } catch (Throwable th2) {
            Log.w(nativeOffloadResult, "uncaught: " + th2.getMessage(), th2);
            JSONObject jSONObjectPut = new JSONObject().put("error", "internal");
            String message = th2.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String string3 = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(string3, offloadArgs) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult doGet(ClipboardManager cm, OffloadArgs args) {
        if (!isAppForeground() && Build.VERSION.SDK_INT >= 29) {
            return backgroundError(args);
        }
        ClipData clip = cm.getPrimaryClip();
        String text = "";
        if (clip == null || clip.getItemCount() == 0) {
            return new NativeOffloadResult(0, "");
        }
        try {
            text = clip.getItemAt(0).coerceToText(this.context).toString();
        } catch (Throwable th) {
        }
        String body = OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(text, '\n'), args);
        return new NativeOffloadResult(0, body + StringUtils.LF);
    }

    private final NativeOffloadResult doSet(ClipboardManager cm, OffloadArgs args) {
        String text = args.get("text");
        if (text == null) {
            text = CollectionsKt.joinToString$default(CollectionsKt.drop(args.getPositional(), 1), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        }
        if (StringsKt.isBlank(text)) {
            return new NativeOffloadResult(2, "android-clipboard set: missing <text> (use --text \"...\" or pass positional args)\n");
        }
        if (!isAppForeground() && Build.VERSION.SDK_INT >= 29) {
            return backgroundError(args);
        }
        String label = args.get("label");
        if (label == null) {
            label = OpenRouterAuth.KEY_LABEL;
        }
        cm.setPrimaryClip(ClipData.newPlainText(label, text));
        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody("Copied " + text.length() + " characters to clipboard.", args) + StringUtils.LF);
    }

    private final NativeOffloadResult doClear(ClipboardManager cm, OffloadArgs args) {
        if (!isAppForeground()) {
            return backgroundError(args);
        }
        cm.setPrimaryClip(ClipData.newPlainText("", ""));
        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody("Clipboard cleared.", args) + StringUtils.LF);
    }

    private final NativeOffloadResult doStatus(ClipboardManager cm, OffloadArgs args) {
        if (!isAppForeground() && Build.VERSION.SDK_INT >= 29) {
            return backgroundError(args);
        }
        ClipData clip = cm.getPrimaryClip();
        ClipDescription description = cm.getPrimaryClipDescription();
        int itemCount = clip != null ? clip.getItemCount() : 0;
        JSONArray mimeTypes = new JSONArray();
        JSONArray categories = new JSONArray();
        boolean hasStrings = false;
        boolean hasUrls = false;
        boolean hasImages = false;
        if (description != null) {
            int mimeTypeCount = description.getMimeTypeCount();
            for (int i = 0; i < mimeTypeCount; i++) {
                String mime = description.getMimeType(i);
                mimeTypes.put(mime);
                Intrinsics.checkNotNull(mime);
                if (StringsKt.startsWith$default(mime, "text/", false, 2, (Object) null) || Intrinsics.areEqual(mime, "text/plain")) {
                    hasStrings = true;
                } else if (Intrinsics.areEqual(mime, ClipDescription_MIMETYPE_TEXT_URILIST)) {
                    hasUrls = true;
                } else if (StringsKt.startsWith$default(mime, "image/", false, 2, (Object) null)) {
                    hasImages = true;
                }
            }
        }
        if (hasStrings) {
            categories.put("strings");
        }
        if (hasUrls) {
            categories.put("urls");
        }
        if (hasImages) {
            categories.put("images");
        }
        boolean hasContent = itemCount > 0 && (hasStrings || hasUrls || hasImages || mimeTypes.length() > 0);
        String body = new JSONObject().put("has_content", hasContent).put("has_strings", hasStrings).put("has_urls", hasUrls).put("has_images", hasImages).put("types", categories).put("mime_types", mimeTypes).put("item_count", itemCount).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }

    private final boolean isAppForeground() {
        try {
            Object systemService = this.context.getSystemService(MainScreenWatch.KEY_ACTIVITY);
            ActivityManager am = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (am == null) {
                return true;
            }
            List procs = am.getRunningAppProcesses();
            if (procs == null) {
                procs = CollectionsKt.emptyList();
            }
            int pid = Process.myPid();
            List $this$any$iv = procs;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                ActivityManager.RunningAppProcessInfo it = (ActivityManager.RunningAppProcessInfo) element$iv;
                if (it.pid == pid && it.importance == 100) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            return true;
        }
    }

    private final NativeOffloadResult backgroundError(OffloadArgs args) {
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = new JSONObject().put("error", "clipboard_requires_foreground").put("message", "Android 10+ blocks clipboard access when the app is not in the foreground. Ask the user to bring Omega to the foreground and retry.").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(1, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }
}
