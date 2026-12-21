package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.Base64;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import androidx.navigation.compose.DialogNavigator;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.access.AppAccessDenied;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.UiStates;
import com.mibot.settings.AppAccessStore;
import com.openminis.app.BuildConfig;
import com.openminis.app.MinisApp;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.accessibility.NodeRegistry;
import com.openminis.app.accessibility.RestrictedSettingsManager;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.ExecutionCoordinator;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.ui.chat.ToolDurationWire;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccessibilityOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u0000 p2\u00020\u0001:\u0002pqB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002JB\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010\u001f\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J@\u0010#\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0006\u0010%\u001a\u00020\u0018H\u0002J\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010)\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010+\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J(\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u00102\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J@\u00103\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160$H\u0002J\u0010\u00106\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J8\u00107\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u00108\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160$H\u0002J\u0010\u00109\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010:\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010<\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010=\u001a\u0004\u0018\u00010\u00162\u0006\u0010.\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010>\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010?\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010@\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010A\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J$\u0010B\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010C\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010E\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010F\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010G\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010H\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010I\u001a\u00020\u001bH\u0002J8\u0010J\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160$H\u0002J\u0010\u0010L\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010M\u001a\u00020\u00182\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u0010N\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010O\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010P\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\u001bH\u0002J\u0010\u0010R\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010S\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010T\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J,\u0010U\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010V\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J2\u0010W\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J.\u0010X\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\n\u0010\u001d\u001a\u00060Yj\u0002`ZH\u0002J\u0010\u0010[\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\\\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010]\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J>\u0010^\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010_\u001a\u00020\u001e2\n\u0010`\u001a\u00060Yj\u0002`Z2\u0006\u0010a\u001a\u00020\u000fH\u0002J\u0010\u0010b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J2\u0010d\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010_\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010e\u001a\u00020/H\u0002J\u0018\u0010f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010g\u001a\u00020hH\u0002J*\u0010i\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010j\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020\u000f2\b\b\u0002\u0010l\u001a\u00020\u0018H\u0002J\"\u0010m\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020\u000f2\b\u0010o\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006r"}, d2 = {"Lcom/openminis/app/sandbox/offload/AccessibilityOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "serviceSub", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "uiSub", "sessionId", "", "uiDump", "walkNode", "", "registry", "Lcom/openminis/app/accessibility/NodeRegistry;", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "depth", "", "maxDepth", "visibleOnly", "", "compact", "out", "Lorg/json/JSONArray;", "nodeToJson", "Lorg/json/JSONObject;", "n", "uiFind", "findMatching", "", "limit", "matchesPredicate", "uiInfo", "uiNode", "uiScreenshot", "tapSub", "tapNode", "tapXY", "tapXYRaw", "svc", "Lcom/openminis/app/accessibility/MinisAccessibilityService;", "x", "y", "tapText", "findByTextOrDesc", "target", "contains", "tapId", "findByResourceId", "rid", "inputSub", "inputText", "inputClear", "inputKey", "resolveTargetEditable", "scrollSub", "scrollNode", "scrollXY", "scrollToText", "firstScrollable", "gestureSub", "gestureSwipe", "gesturePinch", "gesturePath", "waitSub", "waitAppear", "present", "findByClassName", "cls", "waitStable", "treeSignature", "waitActivity", "eventSub", "eventWatch", "once", "notifySub", "dialogSub", "dialogDetect", "findFirstByClassNameContains", "frag", "collectClickableTexts", "collectText", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "dialogDismiss", "extractSub", "extractText", "collectVisibleText", "arr", "sb", "sep", "extractList", "extractForm", "collectFormFields", "svcOrThrow", "ok", "data", "", NotificationCompat.CATEGORY_ERROR, "code", "message", "exit", "statusForSubAction", "sub", "verb", "Companion", "NotRunning", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccessibilityOffloadHandler implements NativeOffloadHandler {
    private static final String A11Y_SHOT_SUBDIR = "screenshots";
    private static final String DIALOG_HELP = "dialog detect | dialog dismiss [--confirm|--deny|--button TEXT]\n";
    private static final String EVENT_HELP = "event watch [--type T] [--package P] [--duration ms] | event once [--type T] [--timeout ms]\n";
    private static final String EXTRACT_HELP = "extract text | list [--auto-scroll] | form\n";
    private static final String GESTURE_HELP = "gesture swipe <x1> <y1> <x2> <y2> | gesture pinch <cx> <cy> [--scale f] | gesture path \"x,y:x,y\"\n";
    private static final String INPUT_HELP = "input text <s> [--node id] [--clear|--append] | input clear | input key BACK|HOME|RECENTS|NOTIFICATIONS\n";
    private static final String NOTIFY_HELP = "notify watch [--package P] [--text-contains S] [--duration ms] | notify once [--timeout ms]\n";
    private static final String SCROLL_HELP = "scroll node <id> [--direction up|down|left|right] [--times n] | scroll xy <x> <y> | scroll to-text <s>\n";
    private static final String SERVICE_HELP = "service status | ping\n";
    private static final String TAG = "A11yOffload";
    private static final String TAP_HELP = "tap node <id> | tap xy <x> <y> | tap text <s> | tap id <res>\n";
    private static final String TOOL = "android-a11y-cli";
    private static final String TOP_HELP = "android-a11y-cli — UI-layer automation via Android AccessibilityService.\n\nUsage:\n  android-a11y-cli <group> <subcommand> [flags]\n\nGroups:\n  ui        dump | find | info | node | screenshot\n  tap       node | xy | text | id\n  input     text | clear | key\n  scroll    node | xy | to-text\n  gesture   swipe | pinch | path\n  wait      appear | disappear | stable | activity\n  event     watch | once\n  notify    watch | once\n  dialog    detect | dismiss\n  extract   text | list | form\n  service   status | ping\n\nOutput: JSON envelope { ok, data | error: { code, message } }.\nUse --compact to emit on a single line; --quiet to strip the envelope.\n\nFirst-run: enable \"Omega\" under Settings → Accessibility, then `service ping`.\n";
    private static final String UI_HELP = "ui dump | find | info | node | screenshot\n\n  ui screenshot                Capture a system-wide screenshot via\n                               AccessibilityService.takeScreenshot (API 30+).\n    --scale <float>            Scale factor applied to the captured bitmap\n                               (default 0.5; e.g. 1.0 = native, 0.25 = quarter).\n    --display <int>            Display id to capture (default 0 = default).\n    --inline | -b              Return base64 PNG inline instead of writing\n                               to a file. Otherwise the PNG is written to\n                               /var/minis/attachments/screenshots/a11y_<ts>.png\n                               and the reply carries `path` (that Linux path,\n                               ready for read_image), `minis_url`\n                               (minis://attachments/screenshots/<file>) and\n                               `host_path` (the Android-side path, for\n                               debugging only — tools cannot read it).\n";
    private static final String VAR_MINIS_ATTACHMENTS = "/var/minis/attachments";
    private static final String WAIT_HELP = "wait appear | disappear | stable | activity\n";
    private final Context context;
    public static final int $stable = 8;

    public AccessibilityOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        AppAccessStore appAccess;
        AppAccessState appAccessStateCurrent;
        Pair<String, String> pairForegroundPackage;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), SetsKt.setOf((Object[]) new String[]{"help", "h", "long", "double", "clear", "append", "annotate", "compact", "inline", "b", "clickable", "editable", "scrollable", UiStates.CHECKED, "enabled", "visible-only", "auto-scroll", "auto-dismiss", "auto-confirm", PageDialog.CONFIRM, "deny", "children", "ancestors"}));
        if (args.hasFlag("h", "help") || args.getPositional().isEmpty()) {
            return new NativeOffloadResult(args.getPositional().isEmpty() ? 2 : 0, TOP_HELP);
        }
        String sub = args.getPositional().get(0);
        if (!Intrinsics.areEqual(sub, NotificationCompat.CATEGORY_SERVICE) && !Intrinsics.areEqual(sub, "--version") && !OffloadGate.INSTANCE.allow("a11y_cli", TOOL, request)) {
            return err$default(this, args, "PERMISSION_DENIED", "Agent is not allowed to use android-a11y-cli. Open Settings → Permissions → Integrations to change.", 0, 8, null);
        }
        if (!Intrinsics.areEqual(sub, NotificationCompat.CATEGORY_SERVICE) && !Intrinsics.areEqual(sub, "--version")) {
            boolean usable = ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new AccessibilityOffloadHandler$handle$usable$1(this, null), 1, null)).booleanValue();
            if (!usable) {
                boolean restricted = RestrictedSettingsManager.INSTANCE.isRestricted(this.context);
                return err(args, "SERVICE_NOT_RUNNING", restricted ? "Android is blocking the accessibility toggle for this install (\"Restricted setting\" — applies to apps installed from a downloaded APK). Allow it via App info → ⋮ → Allow restricted settings, then enable Omega under Settings → Accessibility. Settings → Permissions → System Permissions has a one-tap fix when Shizuku is available." : "Accessibility permission was revoked (this happens after a force-stop). Re-enable Omega under Settings → Accessibility, or use Settings → Permissions → Integrations to repair it with Shizuku.", 77);
            }
        }
        SessionActivityTracker.INSTANCE.updateToolStatus(statusForSubAction(sub, (String) CollectionsKt.getOrNull(args.getPositional(), 1), args));
        if (SetsKt.setOf((Object[]) new String[]{"tap", "input", "scroll", "gesture"}).contains(sub)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                AccessibilityOffloadHandler accessibilityOffloadHandler = this;
                MinisAccessibilityService companion2 = MinisAccessibilityService.INSTANCE.getInstance();
                objM13175constructorimpl = Result.m13175constructorimpl((companion2 == null || (pairForegroundPackage = companion2.foregroundPackage()) == null) ? null : pairForegroundPackage.getFirst());
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String fg = (String) objM13175constructorimpl;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                AccessibilityOffloadHandler $this$handle_u24lambda_u241 = this;
                Context applicationContext = $this$handle_u24lambda_u241.context.getApplicationContext();
                MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
                objM13175constructorimpl2 = Result.m13175constructorimpl((minisApp == null || (appAccess = minisApp.getAppAccess()) == null || (appAccessStateCurrent = appAccess.current()) == null) ? null : appAccessStateCurrent.denial(fg));
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            AppAccessDenied denial = (AppAccessDenied) objM13175constructorimpl2;
            if (denial != null && !Intrinsics.areEqual(fg, this.context.getPackageName())) {
                return err$default(this, args, "APP_BLOCKED", "The user blocked Omega from operating " + (fg == null ? "this app" : fg) + " in 我的 › 权限与自动化 › 应用接入 (" + denial.getCode() + "). Tell the user; do not work around it.", 0, 8, null);
            }
        }
        try {
            switch (sub.hashCode()) {
                case -1332085432:
                    if (sub.equals(DialogNavigator.NAME)) {
                        return dialogSub(args);
                    }
                    break;
                case -1305289599:
                    if (sub.equals("extract")) {
                        return extractSub(args);
                    }
                    break;
                case -1039689911:
                    if (sub.equals("notify")) {
                        return notifySub(args);
                    }
                    break;
                case -907680051:
                    if (sub.equals("scroll")) {
                        return scrollSub(args);
                    }
                    break;
                case -75080375:
                    if (sub.equals("gesture")) {
                        return gestureSub(args);
                    }
                    break;
                case 3732:
                    if (sub.equals("ui")) {
                        String it = request.getSessionId();
                        return uiSub(args, it != null ? ExecutionCoordinator.INSTANCE.mountedSessionIdFor(it) : null);
                    }
                    break;
                case 114595:
                    if (sub.equals("tap")) {
                        return tapSub(args);
                    }
                    break;
                case 3641717:
                    if (sub.equals("wait")) {
                        return waitSub(args);
                    }
                    break;
                case 96891546:
                    if (sub.equals(NotificationCompat.CATEGORY_EVENT)) {
                        return eventSub(args);
                    }
                    break;
                case 100358090:
                    if (sub.equals("input")) {
                        return inputSub(args);
                    }
                    break;
                case 1737589560:
                    if (sub.equals("--version")) {
                        return new NativeOffloadResult(0, "android-a11y-cli 0.1\n");
                    }
                    break;
                case 1984153269:
                    if (sub.equals(NotificationCompat.CATEGORY_SERVICE)) {
                        return serviceSub(args);
                    }
                    break;
            }
            return new NativeOffloadResult(2, "android-a11y-cli: unknown subcommand '" + sub + "'\nandroid-a11y-cli — UI-layer automation via Android AccessibilityService.\n\nUsage:\n  android-a11y-cli <group> <subcommand> [flags]\n\nGroups:\n  ui        dump | find | info | node | screenshot\n  tap       node | xy | text | id\n  input     text | clear | key\n  scroll    node | xy | to-text\n  gesture   swipe | pinch | path\n  wait      appear | disappear | stable | activity\n  event     watch | once\n  notify    watch | once\n  dialog    detect | dismiss\n  extract   text | list | form\n  service   status | ping\n\nOutput: JSON envelope { ok, data | error: { code, message } }.\nUse --compact to emit on a single line; --quiet to strip the envelope.\n\nFirst-run: enable \"Omega\" under Settings → Accessibility, then `service ping`.\n");
        } catch (NotRunning e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Accessibility service is not running. Enable Omega under Settings → Accessibility.";
            }
            return err(args, "SERVICE_NOT_RUNNING", message, 77);
        } catch (Throwable e2) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e2.getClass().getSimpleName() + StringUtils.SPACE + e2.getMessage());
            String simpleName = e2.getClass().getSimpleName();
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            return err$default(this, args, "INTERNAL", simpleName + ": " + message2, 0, 8, null);
        }
    }

    private final NativeOffloadResult serviceSub(OffloadArgs args) throws JSONException {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, SERVICE_HELP);
        }
        if (Intrinsics.areEqual(str, NotificationCompat.CATEGORY_STATUS)) {
            MinisAccessibilityService svc = MinisAccessibilityService.INSTANCE.getInstance();
            JSONObject jSONObjectPut = new JSONObject().put("running", svc != null).put("serviceName", MinisAccessibilityService.INSTANCE.getSERVICE_ID());
            JSONArray $this$serviceSub_u24lambda_u243 = new JSONArray();
            $this$serviceSub_u24lambda_u243.put("retrieveWindowContent");
            $this$serviceSub_u24lambda_u243.put("performGestures");
            $this$serviceSub_u24lambda_u243.put("watchEvents");
            Unit unit = Unit.INSTANCE;
            JSONObject data = jSONObjectPut.put("capabilities", $this$serviceSub_u24lambda_u243).put("androidVersion", Build.VERSION.SDK_INT).put("restrictedSettings", RestrictedSettingsManager.INSTANCE.isRestricted(this.context));
            Intrinsics.checkNotNull(data);
            return ok(args, data);
        }
        if (Intrinsics.areEqual(str, "ping")) {
            if (MinisAccessibilityService.INSTANCE.getInstance() != null) {
                return new NativeOffloadResult(0, "✓ Accessibility service is running\n");
            }
            if (RestrictedSettingsManager.INSTANCE.isRestricted(this.context)) {
                return new NativeOffloadResult(77, "✗ Accessibility service is not running — Android has flagged this install as \"Restricted setting\" and the toggle is greyed out. Allow it via App info → ⋮ → Allow restricted settings first.\n");
            }
            return new NativeOffloadResult(77, "✗ Accessibility service is not running — go to Settings → Accessibility → Omega to enable\n");
        }
        return new NativeOffloadResult(2, "android-a11y-cli service: unknown action\nservice status | ping\n");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult uiSub(OffloadArgs args, String sessionId) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, UI_HELP);
        }
        switch (str.hashCode()) {
            case -416447130:
                if (str.equals("screenshot")) {
                    return uiScreenshot(args, sessionId);
                }
                break;
            case 3095028:
                if (str.equals(ArchiveStreamFactory.DUMP)) {
                    return uiDump(args);
                }
                break;
            case 3143097:
                if (str.equals("find")) {
                    return uiFind(args);
                }
                break;
            case 3237038:
                if (str.equals("info")) {
                    return uiInfo(args);
                }
                break;
            case 3386882:
                if (str.equals("node")) {
                    return uiNode(args);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli ui: unknown action\nui dump | find | info | node | screenshot\n\n  ui screenshot                Capture a system-wide screenshot via\n                               AccessibilityService.takeScreenshot (API 30+).\n    --scale <float>            Scale factor applied to the captured bitmap\n                               (default 0.5; e.g. 1.0 = native, 0.25 = quarter).\n    --display <int>            Display id to capture (default 0 = default).\n    --inline | -b              Return base64 PNG inline instead of writing\n                               to a file. Otherwise the PNG is written to\n                               /var/minis/attachments/screenshots/a11y_<ts>.png\n                               and the reply carries `path` (that Linux path,\n                               ready for read_image), `minis_url`\n                               (minis://attachments/screenshots/<file>) and\n                               `host_path` (the Android-side path, for\n                               debugging only — tools cannot read it).\n");
    }

    private final NativeOffloadResult uiDump(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        Integer num = args.getInt("depth");
        int maxDepth = num != null ? num.intValue() : 10;
        boolean compact = args.hasFlag("compact");
        Boolean bool = args.getBool("visible-only");
        boolean visibleOnly = bool != null ? bool.booleanValue() : true;
        JSONArray arr = new JSONArray();
        for (AccessibilityNodeInfo root : svc.rootNodes()) {
            walkNode(svc.getNodeRegistry(), root, 0, maxDepth, visibleOnly, compact, arr);
        }
        JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("nodes", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final void walkNode(NodeRegistry registry, AccessibilityNodeInfo node, int depth, int maxDepth, boolean visibleOnly, boolean compact, JSONArray out) {
        if (node != null && depth <= maxDepth) {
            if (!visibleOnly || node.isVisibleToUser()) {
                out.put(nodeToJson(registry, node, depth, compact));
            }
            int childCount = node.getChildCount();
            for (int i = 0; i < childCount; i++) {
                walkNode(registry, node.getChild(i), depth + 1, maxDepth, visibleOnly, compact, out);
            }
        }
    }

    private final JSONObject nodeToJson(NodeRegistry registry, AccessibilityNodeInfo n, int depth, boolean compact) throws JSONException {
        String string;
        String string2;
        String id = registry.put(n);
        Rect rect = new Rect();
        n.getBoundsInScreen(rect);
        CharSequence text = n.getText();
        String text2 = text != null ? text.toString() : null;
        CharSequence contentDescription = n.getContentDescription();
        String desc = contentDescription != null ? contentDescription.toString() : null;
        JSONObject obj = new JSONObject().put("nodeId", id);
        if (compact) {
            String str = text2;
            if (!(str == null || str.length() == 0)) {
                obj.put("text", text2);
            }
            String str2 = desc;
            if (!(str2 == null || str2.length() == 0)) {
                obj.put("contentDesc", desc);
            }
            obj.put("clickable", n.isClickable());
            obj.put("center", new JSONObject().put("x", rect.centerX()).put("y", rect.centerY()));
        } else {
            CharSequence className = n.getClassName();
            String str3 = "";
            if (className == null || (string = className.toString()) == null) {
                string = "";
            }
            obj.put("className", string);
            obj.put("text", text2 == null ? "" : text2);
            obj.put("contentDesc", desc == null ? "" : desc);
            String viewIdResourceName = n.getViewIdResourceName();
            if (viewIdResourceName == null) {
                viewIdResourceName = "";
            }
            obj.put("resourceId", viewIdResourceName);
            CharSequence packageName = n.getPackageName();
            if (packageName != null && (string2 = packageName.toString()) != null) {
                str3 = string2;
            }
            obj.put("packageName", str3);
            obj.put("bounds", new JSONObject().put("left", rect.left).put("top", rect.top).put("right", rect.right).put("bottom", rect.bottom));
            obj.put("center", new JSONObject().put("x", rect.centerX()).put("y", rect.centerY()));
            obj.put("clickable", n.isClickable());
            obj.put("longClickable", n.isLongClickable());
            obj.put("scrollable", n.isScrollable());
            obj.put("editable", n.isEditable());
            obj.put("checkable", n.isCheckable());
            obj.put(UiStates.CHECKED, n.isChecked());
            obj.put("focusable", n.isFocusable());
            obj.put("focused", n.isFocused());
            obj.put(UiStates.SELECTED, n.isSelected());
            obj.put("enabled", n.isEnabled());
            obj.put("visible", n.isVisibleToUser());
            obj.put("depth", depth);
            obj.put("childCount", n.getChildCount());
        }
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    private final NativeOffloadResult uiFind(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        Integer num = args.getInt("limit");
        int limit = num != null ? num.intValue() : 50;
        Integer num2 = args.getInt("depth");
        int depth = num2 != null ? num2.intValue() : 30;
        ArrayList matches = new ArrayList();
        for (AccessibilityNodeInfo root : svc.rootNodes()) {
            findMatching(root, args, depth, 0, matches, limit);
            if (matches.size() >= limit) {
                break;
            }
        }
        Integer index = args.getInt("index");
        JSONArray arr = new JSONArray();
        if (index != null) {
            AccessibilityNodeInfo it = (AccessibilityNodeInfo) CollectionsKt.getOrNull(matches, index.intValue());
            if (it != null) {
                arr.put(nodeToJson(svc.getNodeRegistry(), it, 0, false));
            }
        } else {
            Iterator it2 = matches.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AccessibilityNodeInfo m = (AccessibilityNodeInfo) next;
                arr.put(nodeToJson(svc.getNodeRegistry(), m, 0, false));
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("data", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final void findMatching(AccessibilityNodeInfo node, OffloadArgs args, int maxDepth, int depth, List<AccessibilityNodeInfo> out, int limit) {
        if (node == null || depth > maxDepth || out.size() >= limit) {
            return;
        }
        if (matchesPredicate(node, args)) {
            out.add(node);
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            findMatching(node.getChild(i), args, maxDepth, depth + 1, out, limit);
        }
    }

    private final boolean matchesPredicate(AccessibilityNodeInfo n, OffloadArgs args) {
        String string;
        String string2;
        String it = args.get("text");
        if (it != null) {
            CharSequence text = n.getText();
            if (!Intrinsics.areEqual(text != null ? text.toString() : null, it)) {
                return false;
            }
        }
        String it2 = args.get("text-contains");
        if (it2 != null) {
            CharSequence text2 = n.getText();
            if (!((text2 == null || (string2 = text2.toString()) == null || !StringsKt.contains$default((CharSequence) string2, (CharSequence) it2, false, 2, (Object) null)) ? false : true)) {
                return false;
            }
        }
        String it3 = args.get("desc");
        if (it3 != null) {
            CharSequence contentDescription = n.getContentDescription();
            if (!Intrinsics.areEqual(contentDescription != null ? contentDescription.toString() : null, it3)) {
                return false;
            }
        }
        String it4 = args.get("desc-contains");
        if (it4 != null) {
            CharSequence contentDescription2 = n.getContentDescription();
            if (!((contentDescription2 == null || (string = contentDescription2.toString()) == null || !StringsKt.contains$default((CharSequence) string, (CharSequence) it4, false, 2, (Object) null)) ? false : true)) {
                return false;
            }
        }
        String it5 = args.get("id");
        if (it5 != null && !Intrinsics.areEqual(n.getViewIdResourceName(), it5)) {
            return false;
        }
        String it6 = args.get("class");
        if (it6 != null) {
            CharSequence className = n.getClassName();
            if (!Intrinsics.areEqual(className != null ? className.toString() : null, it6)) {
                return false;
            }
        }
        String it7 = args.get(MainScreenWatch.KEY_PACKAGE);
        if (it7 != null) {
            CharSequence packageName = n.getPackageName();
            if (!Intrinsics.areEqual(packageName != null ? packageName.toString() : null, it7)) {
                return false;
            }
        }
        if (args.hasFlag("clickable") && !n.isClickable()) {
            return false;
        }
        if (args.hasFlag("editable") && !n.isEditable()) {
            return false;
        }
        if (args.hasFlag("scrollable") && !n.isScrollable()) {
            return false;
        }
        if (!args.hasFlag(UiStates.CHECKED) || n.isChecked()) {
            return !args.hasFlag("enabled") || n.isEnabled();
        }
        return false;
    }

    private final NativeOffloadResult uiInfo(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        Pair<String, String> pairForegroundPackage = svc.foregroundPackage();
        String pkg = pairForegroundPackage.component1();
        String cls = pairForegroundPackage.component2();
        List<Map<String, Object>> listWindowInfos = svc.windowInfos();
        JSONArray winArr = new JSONArray();
        for (Map<String, Object> map : listWindowInfos) {
            JSONObject $this$uiInfo_u24lambda_u2412 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String k = entry.getKey();
                Object v = entry.getValue();
                $this$uiInfo_u24lambda_u2412.put(k, v == null ? JSONObject.NULL : v);
            }
            winArr.put($this$uiInfo_u24lambda_u2412);
        }
        JSONObject jSONObjectPut = new JSONObject().put("packageName", pkg == null ? "" : pkg).put("activityName", cls != null ? cls : "").put("windowCount", listWindowInfos.size()).put("windows", winArr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final NativeOffloadResult uiNode(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String nodeId = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (nodeId == null) {
            return new NativeOffloadResult(2, "android-a11y-cli ui node: missing <nodeId>\n");
        }
        AccessibilityNodeInfo n = svc.getNodeRegistry().get(nodeId);
        if (n == null) {
            return err$default(this, args, "NODE_NOT_FOUND", "no live node with id=" + nodeId + "; re-run `ui dump`", 0, 8, null);
        }
        JSONObject data = nodeToJson(svc.getNodeRegistry(), n, 0, false);
        if (args.hasFlag("children")) {
            JSONArray ch = new JSONArray();
            int childCount = n.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo it = n.getChild(i);
                if (it != null) {
                    ch.put(nodeToJson(svc.getNodeRegistry(), it, 1, false));
                }
            }
            data.put("children", ch);
        }
        if (args.hasFlag("ancestors")) {
            JSONArray anc = new JSONArray();
            for (AccessibilityNodeInfo cur = n.getParent(); cur != null; cur = cur.getParent()) {
                anc.put(nodeToJson(svc.getNodeRegistry(), cur, 0, true));
            }
            data.put("ancestors", anc);
        }
        return ok(args, data);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x024e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.openminis.app.sandbox.offload.AccessibilityOffloadHandler] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private final NativeOffloadResult uiScreenshot(OffloadArgs args, String sessionId) throws JSONException {
        Bitmap bitmapCreateScaledBitmap;
        ?? r4;
        File fileResolveHostPath;
        ?? r5;
        String message;
        Throwable th;
        PRootKernel pRootKernel;
        if (Build.VERSION.SDK_INT < 30) {
            return err$default(this, args, "NOT_SUPPORTED", "ui screenshot requires Android 11 (API 30); use `android-shizuku-cli exec screencap` instead.", 0, 8, null);
        }
        MinisAccessibilityService minisAccessibilityServiceSvcOrThrow = svcOrThrow();
        Double d = args.getDouble("scale");
        float fCoerceIn = RangesKt.coerceIn((float) (d != null ? d.doubleValue() : 0.5d), 0.05f, 1.0f);
        Integer num = args.getInt("display");
        int iIntValue = num != null ? num.intValue() : 0;
        boolean zHasFlag = args.hasFlag("inline", "b");
        MinisAccessibilityService.ShotResult shotResultCaptureScreenshot$default = MinisAccessibilityService.captureScreenshot$default(minisAccessibilityServiceSvcOrThrow, iIntValue, 0L, 2, null);
        Bitmap bitmap = shotResultCaptureScreenshot$default.getBitmap();
        if (bitmap == null) {
            String errorCode = shotResultCaptureScreenshot$default.getErrorCode();
            if (errorCode == null) {
                errorCode = "TAKE_SCREENSHOT_FAILED";
            }
            String str = errorCode;
            String errorMessage = shotResultCaptureScreenshot$default.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = "takeScreenshot failed";
            }
            return err$default(this, args, str, errorMessage, 0, 8, null);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (fCoerceIn == 1.0f) {
            bitmapCreateScaledBitmap = bitmap;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, RangesKt.coerceAtLeast((int) (width * fCoerceIn), 1), RangesKt.coerceAtLeast((int) (height * fCoerceIn), 1), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmap.recycle();
            }
        }
        Bitmap bitmap2 = bitmapCreateScaledBitmap;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        bitmap2.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        JSONObject jSONObjectPut = new JSONObject().put("displayId", iIntValue).put("originalWidth", width).put("originalHeight", height).put("scaledWidth", width2).put("scaledHeight", height2).put("scale", fCoerceIn).put("sizeBytes", byteArray.length);
        if (zHasFlag) {
            jSONObjectPut.put("encoding", "png+base64");
            jSONObjectPut.put("base64", Base64.encodeToString(byteArray, 2));
            Intrinsics.checkNotNull(jSONObjectPut);
            return ok(args, jSONObjectPut);
        }
        if (sessionId == null || (fileResolveHostPath = (pRootKernel = PRootKernel.INSTANCE).resolveSessionHostPath(sessionId, VAR_MINIS_ATTACHMENTS, this.context)) == null) {
            r4 = height;
            r5 = pRootKernel;
            r4 = pRootKernel;
            r4 = height;
            fileResolveHostPath = PRootKernel.INSTANCE.resolveHostPath(VAR_MINIS_ATTACHMENTS);
            r5 = r4;
        }
        r4 = height;
        r5 = pRootKernel;
        r4 = pRootKernel;
        File file = fileResolveHostPath;
        if (file == null) {
            return err$default(this, args, "NO_ATTACHMENTS_MOUNT", "cannot resolve /var/minis/attachments; run from an agent shell, or pass --inline for base64", 0, 8, null);
        }
        File file2 = new File(file, A11Y_SHOT_SUBDIR);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String str2 = "a11y_" + System.currentTimeMillis() + ".png";
        File file3 = new File(file2, str2);
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    byte[] bArr = byteArray;
                    try {
                        fileOutputStream.write(bArr);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        jSONObjectPut.put("path", "/var/minis/attachments/screenshots/" + str2);
                        jSONObjectPut.put("minis_url", "minis://attachments/screenshots/" + str2);
                        jSONObjectPut.put("host_path", file3.getAbsolutePath());
                        Intrinsics.checkNotNull(jSONObjectPut);
                        return ok(args, jSONObjectPut);
                    } catch (Throwable th2) {
                        th = th2;
                        r5 = bArr;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    r5 = byteArray;
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                AppLogger.INSTANCE.warning(TAG, "screenshot write failed: " + th.getMessage());
                String simpleName = th.getClass().getSimpleName();
                message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                return err$default(this, args, "WRITE_FAILED", "failed to write PNG: " + simpleName + ": " + message, 0, 8, null);
            }
        } catch (Throwable th6) {
            th = th6;
            r5 = byteArray;
            AppLogger.INSTANCE.warning(TAG, "screenshot write failed: " + th.getMessage());
            String simpleName2 = th.getClass().getSimpleName();
            message = th.getMessage();
            if (message == null) {
                message = "";
            }
            return err$default(this, args, "WRITE_FAILED", "failed to write PNG: " + simpleName2 + ": " + message, 0, 8, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult tapSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, TAP_HELP);
        }
        switch (str.hashCode()) {
            case 3355:
                if (str.equals("id")) {
                    return tapId(args);
                }
                break;
            case 3841:
                if (str.equals("xy")) {
                    return tapXY(args);
                }
                break;
            case 3386882:
                if (str.equals("node")) {
                    return tapNode(args);
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    return tapText(args);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli tap: unknown action\ntap node <id> | tap xy <x> <y> | tap text <s> | tap id <res>\n");
    }

    private final NativeOffloadResult tapNode(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String nodeId = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (nodeId == null) {
            return new NativeOffloadResult(2, "android-a11y-cli tap node: missing <nodeId>\n");
        }
        AccessibilityNodeInfo n = svc.getNodeRegistry().get(nodeId);
        if (n == null) {
            return err$default(this, args, "NODE_NOT_FOUND", "no live node with id=" + nodeId, 0, 8, null);
        }
        int action = args.hasFlag("long") ? 32 : 16;
        if (!n.isClickable() && !args.hasFlag("long")) {
            Rect r = new Rect();
            n.getBoundsInScreen(r);
            return tapXYRaw(svc, r.centerX(), r.centerY(), args);
        }
        if (n.performAction(action)) {
            JSONObject jSONObjectPut = new JSONObject().put("nodeId", nodeId).put("action", "click");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        return err$default(this, args, "ACTION_FAILED", "performAction(" + action + ") returned false", 0, 8, null);
    }

    private final NativeOffloadResult tapXY(OffloadArgs args) {
        Integer intOrNull;
        Integer intOrNull2;
        MinisAccessibilityService svc = svcOrThrow();
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli tap xy: missing <x>\n");
        }
        int x = intOrNull.intValue();
        String str2 = (String) CollectionsKt.getOrNull(args.getPositional(), 3);
        if (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli tap xy: missing <y>\n");
        }
        int y = intOrNull2.intValue();
        return tapXYRaw(svc, x, y, args);
    }

    private final NativeOffloadResult tapXYRaw(MinisAccessibilityService svc, int x, int y, OffloadArgs args) throws JSONException, InterruptedException {
        long jLongValue;
        Long l = args.getLong(ToolDurationWire.KEY);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = args.hasFlag("long") ? 1000L : 50L;
        }
        long duration = jLongValue;
        Path path = new Path();
        path.moveTo(x, y);
        path.lineTo(x + 0.1f, y + 0.1f);
        boolean gestureOk = svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L);
        if (args.hasFlag("double")) {
            Thread.sleep(80L);
            svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L);
        }
        if (!gestureOk) {
            return err$default(this, args, "GESTURE_FAILED", "dispatchGesture returned cancelled / timed out", 0, 8, null);
        }
        JSONObject jSONObjectPut = new JSONObject().put("x", x).put("y", y).put("action", "tap");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final NativeOffloadResult tapText(OffloadArgs args) throws JSONException, InterruptedException {
        MinisAccessibilityService svc = svcOrThrow();
        String text = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (text == null) {
            return new NativeOffloadResult(2, "android-a11y-cli tap text: missing <text>\n");
        }
        boolean contains = args.hasFlag("contains");
        Integer num = args.getInt("index");
        int index = num != null ? num.intValue() : 0;
        ArrayList matches = new ArrayList();
        for (AccessibilityNodeInfo root : svc.rootNodes()) {
            findByTextOrDesc(root, text, contains, 30, 0, matches);
        }
        AccessibilityNodeInfo n = (AccessibilityNodeInfo) CollectionsKt.getOrNull(matches, index);
        if (n == null) {
            return err$default(this, args, "NODE_NOT_FOUND", "no node with text" + (contains ? " containing " : "=") + "\"" + text + "\" (matches: " + matches.size() + ")", 0, 8, null);
        }
        if (n.isClickable()) {
            Boolean.valueOf(n.performAction(16));
        } else {
            Rect r = new Rect();
            n.getBoundsInScreen(r);
            tapXYRaw(svc, r.centerX(), r.centerY(), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("text", text).put("action", "click");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final void findByTextOrDesc(AccessibilityNodeInfo node, String target, boolean contains, int maxDepth, int depth, List<AccessibilityNodeInfo> out) {
        if (node != null && depth <= maxDepth) {
            CharSequence text = node.getText();
            String t = text != null ? text.toString() : null;
            CharSequence contentDescription = node.getContentDescription();
            String d = contentDescription != null ? contentDescription.toString() : null;
            boolean z = false;
            if (contains) {
                if ((t != null && StringsKt.contains$default((CharSequence) t, (CharSequence) target, false, 2, (Object) null)) || (d != null && StringsKt.contains$default((CharSequence) d, (CharSequence) target, false, 2, (Object) null))) {
                    z = true;
                }
            } else if (Intrinsics.areEqual(t, target) || Intrinsics.areEqual(d, target)) {
                z = true;
            }
            boolean match = z;
            if (match) {
                out.add(node);
            }
            int childCount = node.getChildCount();
            for (int i = 0; i < childCount; i++) {
                findByTextOrDesc(node.getChild(i), target, contains, maxDepth, depth + 1, out);
            }
        }
    }

    private final NativeOffloadResult tapId(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String rid = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (rid == null) {
            return new NativeOffloadResult(2, "android-a11y-cli tap id: missing <resourceId>\n");
        }
        ArrayList matches = new ArrayList();
        for (AccessibilityNodeInfo root : svc.rootNodes()) {
            findByResourceId(root, rid, 30, 0, matches);
        }
        AccessibilityNodeInfo n = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) matches);
        if (n == null) {
            return err$default(this, args, "NODE_NOT_FOUND", "no node with resource-id=" + rid, 0, 8, null);
        }
        if (n.performAction(16)) {
            JSONObject jSONObjectPut = new JSONObject().put("resourceId", rid).put("action", "click");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        return err$default(this, args, "ACTION_FAILED", "performAction(CLICK) returned false", 0, 8, null);
    }

    private final void findByResourceId(AccessibilityNodeInfo node, String rid, int maxDepth, int depth, List<AccessibilityNodeInfo> out) {
        if (node == null || depth > maxDepth) {
            return;
        }
        if (Intrinsics.areEqual(node.getViewIdResourceName(), rid)) {
            out.add(node);
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            findByResourceId(node.getChild(i), rid, maxDepth, depth + 1, out);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult inputSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, INPUT_HELP);
        }
        switch (str.hashCode()) {
            case 106079:
                if (str.equals("key")) {
                    return inputKey(args);
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    return inputText(args);
                }
                break;
            case 94746189:
                if (str.equals("clear")) {
                    return inputClear(args);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli input: unknown action\ninput text <s> [--node id] [--clear|--append] | input clear | input key BACK|HOME|RECENTS|NOTIFICATIONS\n");
    }

    private final NativeOffloadResult inputText(OffloadArgs args) throws JSONException {
        String finalText;
        String string;
        MinisAccessibilityService svc = svcOrThrow();
        String text = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (text == null) {
            return new NativeOffloadResult(2, "android-a11y-cli input text: missing <text>\n");
        }
        AccessibilityNodeInfo node = resolveTargetEditable(svc, args);
        if (node == null) {
            return err$default(this, args, "NODE_NOT_FOUND", "no editable focus and no --node specified", 0, 8, null);
        }
        if (!args.hasFlag("clear") && args.hasFlag("append")) {
            CharSequence text2 = node.getText();
            if (text2 == null || (string = text2.toString()) == null) {
                string = "";
            }
            finalText = string + text;
        } else {
            finalText = text;
        }
        if (svc.setNodeText(node, finalText)) {
            JSONObject jSONObjectPut = new JSONObject().put("text", finalText).put("action", "setText");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        return err$default(this, args, "ACTION_FAILED", "ACTION_SET_TEXT failed (node may not be editable)", 0, 8, null);
    }

    private final NativeOffloadResult inputClear(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        AccessibilityNodeInfo node = resolveTargetEditable(svc, args);
        if (node == null) {
            return err$default(this, args, "NODE_NOT_FOUND", "no editable focus and no --node specified", 0, 8, null);
        }
        if (svc.setNodeText(node, "")) {
            JSONObject jSONObjectPut = new JSONObject().put("action", "clear");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        return err$default(this, args, "ACTION_FAILED", "ACTION_SET_TEXT('') failed", 0, 8, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult inputKey(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String keyName = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (keyName == null) {
            return new NativeOffloadResult(2, "android-a11y-cli input key: missing <keycode>\n");
        }
        String upperCase = keyName.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 2030823:
                if (upperCase.equals("BACK")) {
                    svc.performGlobalAction(1);
                    JSONObject jSONObjectPut = new JSONObject().put("key", "BACK");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return ok(args, jSONObjectPut);
                }
                break;
            case 2223327:
                if (upperCase.equals("HOME")) {
                    svc.performGlobalAction(2);
                    JSONObject jSONObjectPut2 = new JSONObject().put("key", "HOME");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                    return ok(args, jSONObjectPut2);
                }
                break;
            case 93629640:
                if (upperCase.equals("NOTIFICATIONS")) {
                    svc.performGlobalAction(4);
                    JSONObject jSONObjectPut3 = new JSONObject().put("key", "NOTIFICATIONS");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                    return ok(args, jSONObjectPut3);
                }
                break;
            case 1800278360:
                if (upperCase.equals("RECENTS")) {
                    svc.performGlobalAction(3);
                    JSONObject jSONObjectPut4 = new JSONObject().put("key", "RECENTS");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                    return ok(args, jSONObjectPut4);
                }
                break;
        }
        return err$default(this, args, "INVALID_ARGS", "key '" + keyName + "' not supported via accessibility (try BACK/HOME/RECENTS/NOTIFICATIONS; for ENTER/DPAD use shizuku-cli `input keyevent`)", 0, 8, null);
    }

    private final AccessibilityNodeInfo resolveTargetEditable(MinisAccessibilityService svc, OffloadArgs args) {
        String id = args.get("node");
        if (id != null) {
            return svc.getNodeRegistry().get(id);
        }
        for (AccessibilityNodeInfo root : svc.rootNodes()) {
            AccessibilityNodeInfo focused = root.findFocus(1);
            if (focused != null) {
                return focused;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult scrollSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, SCROLL_HELP);
        }
        switch (str.hashCode()) {
            case -1200804545:
                if (str.equals("to-text")) {
                    return scrollToText(args);
                }
                break;
            case 3841:
                if (str.equals("xy")) {
                    return scrollXY(args);
                }
                break;
            case 3386882:
                if (str.equals("node")) {
                    return scrollNode(args);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli scroll: unknown action\nscroll node <id> [--direction up|down|left|right] [--times n] | scroll xy <x> <y> | scroll to-text <s>\n");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (r10.equals("right") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r10.equals("left") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
    
        if (r10.equals("down") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        r0 = 4096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        if (r10.equals("up") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
    
        r0 = 8192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        if (r2 >= r11) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        if (r0.performAction(r0) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a5, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
    
        r2 = new org.json.JSONObject().put("scrolled", r1).put("direction", r10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "put(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        return ok(r13, r2);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult scrollNode(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String nodeId = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (nodeId != null) {
            AccessibilityNodeInfo n = svc.getNodeRegistry().get(nodeId);
            if (n == null) {
                return err$default(this, args, "NODE_NOT_FOUND", "no live node with id=" + nodeId, 0, 8, null);
            }
            int i = 0;
            String str = args.get("direction");
            if (str == null) {
                str = "down";
            }
            String direction = str;
            Integer num = args.getInt("times");
            int times = num != null ? num.intValue() : 1;
            switch (direction.hashCode()) {
                case 3739:
                    break;
                case 3089570:
                    break;
                case 3317767:
                    break;
                case 108511772:
                    break;
                default:
                    return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
            }
        } else {
            return new NativeOffloadResult(2, "android-a11y-cli scroll node: missing <nodeId>\n");
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x011b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult scrollXY(OffloadArgs args) throws JSONException {
        Integer intOrNull;
        Integer intOrNull2;
        Pair pair;
        Path path;
        MinisAccessibilityService svc = svcOrThrow();
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli scroll xy: missing <x>\n");
        }
        int x = intOrNull.intValue();
        String str2 = (String) CollectionsKt.getOrNull(args.getPositional(), 3);
        if (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli scroll xy: missing <y>\n");
        }
        int y = intOrNull2.intValue();
        String direction = args.get("direction");
        if (direction == null) {
            direction = "down";
        }
        Integer num = args.getInt("distance");
        int distance = num != null ? num.intValue() : 500;
        Long l = args.getLong(ToolDurationWire.KEY);
        long duration = l != null ? l.longValue() : 300L;
        switch (direction.hashCode()) {
            case 3739:
                if (direction.equals("up")) {
                    pair = TuplesKt.to(0, Integer.valueOf(distance));
                    int dx = ((Number) pair.component1()).intValue();
                    int dy = ((Number) pair.component2()).intValue();
                    path = new Path();
                    path.moveTo(x, y);
                    path.lineTo(x + dx, y + dy);
                    if (svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L)) {
                        return err$default(this, args, "GESTURE_FAILED", "scroll gesture cancelled", 0, 8, null);
                    }
                    JSONObject jSONObjectPut = new JSONObject().put("direction", direction).put("distance", distance);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return ok(args, jSONObjectPut);
                }
                return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
            case 3089570:
                if (direction.equals("down")) {
                    pair = TuplesKt.to(0, Integer.valueOf(-distance));
                    int dx2 = ((Number) pair.component1()).intValue();
                    int dy2 = ((Number) pair.component2()).intValue();
                    path = new Path();
                    path.moveTo(x, y);
                    path.lineTo(x + dx2, y + dy2);
                    if (svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L)) {
                        return err$default(this, args, "GESTURE_FAILED", "scroll gesture cancelled", 0, 8, null);
                    }
                    JSONObject jSONObjectPut2 = new JSONObject().put("direction", direction).put("distance", distance);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                    return ok(args, jSONObjectPut2);
                }
                return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
            case 3317767:
                if (direction.equals("left")) {
                    pair = TuplesKt.to(Integer.valueOf(distance), 0);
                    int dx3 = ((Number) pair.component1()).intValue();
                    int dy3 = ((Number) pair.component2()).intValue();
                    path = new Path();
                    path.moveTo(x, y);
                    path.lineTo(x + dx3, y + dy3);
                    if (svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L)) {
                        return err$default(this, args, "GESTURE_FAILED", "scroll gesture cancelled", 0, 8, null);
                    }
                    JSONObject jSONObjectPut3 = new JSONObject().put("direction", direction).put("distance", distance);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                    return ok(args, jSONObjectPut3);
                }
                return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
            case 108511772:
                if (direction.equals("right")) {
                    pair = TuplesKt.to(Integer.valueOf(-distance), 0);
                    int dx4 = ((Number) pair.component1()).intValue();
                    int dy4 = ((Number) pair.component2()).intValue();
                    path = new Path();
                    path.moveTo(x, y);
                    path.lineTo(x + dx4, y + dy4);
                    if (svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L)) {
                        return err$default(this, args, "GESTURE_FAILED", "scroll gesture cancelled", 0, 8, null);
                    }
                    JSONObject jSONObjectPut4 = new JSONObject().put("direction", direction).put("distance", distance);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                    return ok(args, jSONObjectPut4);
                }
                return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
            default:
                return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r14.equals("right") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r14.equals("left") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r14.equals("down") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        r0 = 4096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r14.equals("up") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        r0 = 8192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
    
        r6 = r0;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        r4 = "put(...)";
        r3 = "found";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        if (r5 >= r13) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        r0 = new java.util.ArrayList();
        r19 = r12.rootNodes().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b1, code lost:
    
        if (r19.hasNext() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b3, code lost:
    
        r20 = r19.next();
        findByTextOrDesc(r20, r2, true, 30, 0, r0);
        r3 = r3;
        r5 = r5;
        r4 = r4;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e4, code lost:
    
        r8 = r3;
        r25 = r4;
        r23 = r5;
        r26 = r6;
        r0 = (android.view.accessibility.AccessibilityNodeInfo) kotlin.collections.CollectionsKt.firstOrNull((java.util.List) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f5, code lost:
    
        if (r0 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f7, code lost:
    
        r1 = new org.json.JSONObject().put(r8, r7).put("node", nodeToJson(r12.getNodeRegistry(), r0, 0, r7));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0118, code lost:
    
        return ok(r28, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011b, code lost:
    
        if (r9 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011d, code lost:
    
        r1 = r26;
        r4 = r9.performAction(r1);
        r22 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0128, code lost:
    
        r1 = r26;
        r4 = r27;
        r19 = r12.rootNodes().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013b, code lost:
    
        if (r19.hasNext() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013d, code lost:
    
        r7 = r19.next();
        r20 = r0;
        r22 = r2;
        r0 = r4.firstScrollable(r7, 30, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0150, code lost:
    
        if (r0 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0152, code lost:
    
        r2 = r0.performAction(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0157, code lost:
    
        r0 = r20;
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015d, code lost:
    
        r22 = r2;
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0162, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0164, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0165, code lost:
    
        if (r0 != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0167, code lost:
    
        r2 = new org.json.JSONObject().put(r8, false).put(com.mibot.core.shell.HelperHandoff.KEY_REASON, "scroll_action_rejected");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0180, code lost:
    
        return ok(r28, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0181, code lost:
    
        java.lang.Thread.sleep(400);
        r5 = r23 + 1;
        r6 = r1;
        r2 = r22;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0190, code lost:
    
        r0 = new org.json.JSONObject().put("found", false);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "put(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a5, code lost:
    
        return ok(r28, r0);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult scrollToText(OffloadArgs args) throws JSONException, InterruptedException {
        MinisAccessibilityService svc = svcOrThrow();
        String text = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (text == null) {
            return new NativeOffloadResult(2, "android-a11y-cli scroll to-text: missing <text>\n");
        }
        boolean z = true;
        Integer num = args.getInt("max-scrolls");
        int maxScrolls = num != null ? num.intValue() : 10;
        String str = args.get("direction");
        if (str == null) {
            str = "down";
        }
        String direction = str;
        String containerId = args.get("container");
        AccessibilityNodeInfo container = containerId != null ? svc.getNodeRegistry().get(containerId) : null;
        switch (direction.hashCode()) {
            case 3739:
                break;
            case 3089570:
                break;
            case 3317767:
                break;
            case 108511772:
                break;
            default:
                return err$default(this, args, "INVALID_ARGS", "--direction must be up|down|left|right", 0, 8, null);
        }
    }

    private final AccessibilityNodeInfo firstScrollable(AccessibilityNodeInfo node, int maxDepth, int depth) {
        if (node == null || depth > maxDepth) {
            return null;
        }
        if (node.isScrollable()) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo it = firstScrollable(node.getChild(i), maxDepth, depth + 1);
            if (it != null) {
                return it;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult gestureSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, GESTURE_HELP);
        }
        switch (str.hashCode()) {
            case 3433509:
                if (str.equals("path")) {
                    return gesturePath(args);
                }
                break;
            case 106671290:
                if (str.equals("pinch")) {
                    return gesturePinch(args);
                }
                break;
            case 109854522:
                if (str.equals("swipe")) {
                    return gestureSwipe(args);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli gesture: unknown action\ngesture swipe <x1> <y1> <x2> <y2> | gesture pinch <cx> <cy> [--scale f] | gesture path \"x,y:x,y\"\n");
    }

    private final NativeOffloadResult gestureSwipe(OffloadArgs args) throws JSONException {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        MinisAccessibilityService svc = svcOrThrow();
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture swipe: missing <x1>\n");
        }
        int x1 = intOrNull.intValue();
        String str2 = (String) CollectionsKt.getOrNull(args.getPositional(), 3);
        if (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture swipe: missing <y1>\n");
        }
        int y1 = intOrNull2.intValue();
        String str3 = (String) CollectionsKt.getOrNull(args.getPositional(), 4);
        if (str3 == null || (intOrNull3 = StringsKt.toIntOrNull(str3)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture swipe: missing <x2>\n");
        }
        int x2 = intOrNull3.intValue();
        String str4 = (String) CollectionsKt.getOrNull(args.getPositional(), 5);
        if (str4 == null || (intOrNull4 = StringsKt.toIntOrNull(str4)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture swipe: missing <y2>\n");
        }
        int y2 = intOrNull4.intValue();
        Long l = args.getLong(ToolDurationWire.KEY);
        long duration = l != null ? l.longValue() : 300L;
        Path path = new Path();
        path.moveTo(x1, y1);
        path.lineTo(x2, y2);
        if (!svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L)) {
            return err$default(this, args, "GESTURE_FAILED", "swipe cancelled", 0, 8, null);
        }
        JSONObject jSONObjectPut = new JSONObject().put(MainScreenWatch.KEY_FROM, new JSONArray().put(x1).put(y1)).put("to", new JSONArray().put(x2).put(y2));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final NativeOffloadResult gesturePinch(OffloadArgs args) throws JSONException {
        Float floatOrNull;
        Float floatOrNull2;
        MinisAccessibilityService svc = svcOrThrow();
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (str == null || (floatOrNull = StringsKt.toFloatOrNull(str)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture pinch: missing <cx>\n");
        }
        float cx = floatOrNull.floatValue();
        String str2 = (String) CollectionsKt.getOrNull(args.getPositional(), 3);
        if (str2 == null || (floatOrNull2 = StringsKt.toFloatOrNull(str2)) == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture pinch: missing <cy>\n");
        }
        float cy = floatOrNull2.floatValue();
        Double d = args.getDouble("scale");
        float scale = d != null ? (float) d.doubleValue() : 0.5f;
        Long l = args.getLong(ToolDurationWire.KEY);
        long duration = l != null ? l.longValue() : 300L;
        if (svc.dispatchPinch(cx, cy, scale, duration)) {
            JSONObject jSONObjectPut = new JSONObject().put("center", new JSONArray().put(Float.valueOf(cx)).put(Float.valueOf(cy))).put("scale", Float.valueOf(scale));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        return err$default(this, args, "GESTURE_FAILED", "pinch cancelled", 0, 8, null);
    }

    private final NativeOffloadResult gesturePath(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String pointsStr = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (pointsStr == null) {
            return new NativeOffloadResult(2, "android-a11y-cli gesture path: missing <points>\n");
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) pointsStr, new String[]{":"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            List xy = StringsKt.split$default((CharSequence) it, new String[]{","}, false, 0, 6, (Object) null);
            if (xy.size() != 2) {
                return err$default(this, args, "INVALID_ARGS", "bad points: " + it, 0, 8, null);
            }
            destination$iv$iv.add(TuplesKt.to(Float.valueOf(Float.parseFloat((String) xy.get(0))), Float.valueOf(Float.parseFloat((String) xy.get(1)))));
            $this$map$iv = $this$map$iv;
        }
        List pts = (List) destination$iv$iv;
        if (pts.size() < 2) {
            return err$default(this, args, "INVALID_ARGS", "need >= 2 points", 0, 8, null);
        }
        Path path = new Path();
        path.moveTo(((Number) ((Pair) pts.get(0)).getFirst()).floatValue(), ((Number) ((Pair) pts.get(0)).getSecond()).floatValue());
        int size = pts.size();
        for (int i = 1; i < size; i++) {
            path.lineTo(((Number) ((Pair) pts.get(i)).getFirst()).floatValue(), ((Number) ((Pair) pts.get(i)).getSecond()).floatValue());
        }
        Long l = args.getLong(ToolDurationWire.KEY);
        long duration = l != null ? l.longValue() : ((long) pts.size()) * 100;
        if (!svc.dispatchSimpleGesture(path, 0L, duration, (8 & 8) != 0 ? 5000L : 0L)) {
            return err$default(this, args, "GESTURE_FAILED", "path cancelled", 0, 8, null);
        }
        JSONObject jSONObjectPut = new JSONObject().put("points", pts.size());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult waitSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, WAIT_HELP);
        }
        switch (str.hashCode()) {
            case -1655966961:
                if (str.equals(MainScreenWatch.KEY_ACTIVITY)) {
                    return waitActivity(args);
                }
                break;
            case -1411068523:
                if (str.equals("appear")) {
                    return waitAppear(args, true);
                }
                break;
            case -892499141:
                if (str.equals(BuildConfig.UPDATE_CHANNEL)) {
                    return waitStable(args);
                }
                break;
            case -177721437:
                if (str.equals("disappear")) {
                    return waitAppear(args, false);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli wait: unknown action\nwait appear | disappear | stable | activity\n");
    }

    private final NativeOffloadResult waitAppear(OffloadArgs args, boolean present) throws JSONException, InterruptedException {
        MinisAccessibilityService svc = svcOrThrow();
        Long l = args.getLong("timeout");
        long timeout = l != null ? l.longValue() : 10000L;
        long deadline = System.currentTimeMillis() + timeout;
        String str = args.get("text");
        if (str == null) {
            str = args.get("text-contains");
        }
        String targetText = str;
        boolean containsOnly = args.get("text-contains") != null;
        String targetId = args.get("id");
        String targetClass = args.get("class");
        while (true) {
            String str2 = "found";
            String str3 = "put(...)";
            if (System.currentTimeMillis() >= deadline) {
                JSONObject jSONObjectPut = new JSONObject().put("found", false).put("timedOut", true);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return ok(args, jSONObjectPut);
            }
            for (AccessibilityNodeInfo root : svc.rootNodes()) {
                ArrayList matches = new ArrayList();
                if (targetText != null) {
                    findByTextOrDesc(root, targetText, containsOnly, 30, 0, matches);
                }
                if (targetId != null) {
                    findByResourceId(root, targetId, 30, 0, matches);
                }
                if (targetClass != null) {
                    findByClassName(root, targetClass, 30, 0, matches);
                }
                boolean found = !matches.isEmpty();
                if (found != present) {
                    str2 = str2;
                    str3 = str3;
                } else {
                    if (present) {
                        JSONObject jSONObjectPut2 = new JSONObject().put(str2, true).put("node", nodeToJson(svc.getNodeRegistry(), (AccessibilityNodeInfo) CollectionsKt.first((List) matches), 0, true));
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, str3);
                        return ok(args, jSONObjectPut2);
                    }
                    JSONObject jSONObjectPut3 = new JSONObject().put("disappeared", true);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, str3);
                    return ok(args, jSONObjectPut3);
                }
            }
            Thread.sleep(200L);
        }
    }

    private final void findByClassName(AccessibilityNodeInfo node, String cls, int maxDepth, int depth, List<AccessibilityNodeInfo> out) {
        if (node == null || depth > maxDepth) {
            return;
        }
        CharSequence className = node.getClassName();
        if (Intrinsics.areEqual(className != null ? className.toString() : null, cls)) {
            out.add(node);
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            findByClassName(node.getChild(i), cls, maxDepth, depth + 1, out);
        }
    }

    private final NativeOffloadResult waitStable(OffloadArgs args) throws JSONException, InterruptedException {
        MinisAccessibilityService svc = svcOrThrow();
        Long l = args.getLong("interval");
        long interval = l != null ? l.longValue() : 200L;
        Long l2 = args.getLong(ToolDurationWire.KEY);
        long stableDuration = l2 != null ? l2.longValue() : 500L;
        Long l3 = args.getLong("timeout");
        long timeout = l3 != null ? l3.longValue() : 8000L;
        long start = System.currentTimeMillis();
        long deadline = start + timeout;
        int lastSig = treeSignature(svc);
        long stableSince = System.currentTimeMillis();
        while (System.currentTimeMillis() < deadline) {
            Thread.sleep(interval);
            interval = interval;
            int sig = treeSignature(svc);
            if (sig != lastSig) {
                lastSig = sig;
                stableSince = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - stableSince >= stableDuration) {
                JSONObject jSONObjectPut = new JSONObject().put(BuildConfig.UPDATE_CHANNEL, true).put("waitedMs", System.currentTimeMillis() - start);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return ok(args, jSONObjectPut);
            }
        }
        JSONObject jSONObjectPut2 = new JSONObject().put(BuildConfig.UPDATE_CHANNEL, false).put("timedOut", true);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return ok(args, jSONObjectPut2);
    }

    private final int treeSignature(MinisAccessibilityService svc) {
        int h = 0;
        Iterator<AccessibilityNodeInfo> it = svc.rootNodes().iterator();
        while (true) {
            int iHashCode = 0;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityNodeInfo root = it.next();
            int i = h * 31;
            CharSequence text = root.getText();
            if (text != null) {
                iHashCode = text.hashCode();
            }
            int h2 = i + iHashCode;
            h = (((h2 * 31) + root.getChildCount()) * 31) + root.getWindowId();
        }
        Pair<String, String> pairForegroundPackage = svc.foregroundPackage();
        String pkg = pairForegroundPackage.component1();
        String cls = pairForegroundPackage.component2();
        return (((h * 31) + (pkg != null ? pkg.hashCode() : 0)) * 31) + (cls != null ? cls.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x00af A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private final NativeOffloadResult waitActivity(OffloadArgs args) throws JSONException, InterruptedException {
        MinisAccessibilityService svc;
        boolean z;
        MinisAccessibilityService svc2 = svcOrThrow();
        boolean z2 = true;
        Long l = args.getLong("timeout");
        long timeout = l != null ? l.longValue() : 10000L;
        String pkg = args.get(MainScreenWatch.KEY_PACKAGE);
        String act = args.get(MainScreenWatch.KEY_ACTIVITY);
        long deadline = System.currentTimeMillis() + timeout;
        while (System.currentTimeMillis() < deadline) {
            Pair<String, String> pairForegroundPackage = svc2.foregroundPackage();
            String p = pairForegroundPackage.component1();
            String c = pairForegroundPackage.component2();
            boolean pkgOk = (pkg == null || Intrinsics.areEqual(p, pkg)) ? z2 : false;
            if (act == null || Intrinsics.areEqual(c, act)) {
                svc = svc2;
            } else {
                svc = svc2;
                if (StringsKt.startsWith$default(act, ".", false, 2, (Object) null)) {
                    if (c != null && StringsKt.endsWith$default(c, act, false, 2, (Object) null)) {
                    }
                    boolean actOk = z;
                    if (!pkgOk && actOk) {
                        JSONObject jSONObjectPut = new JSONObject().put("packageName", p == null ? "" : p).put("activityName", c != null ? c : "");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                        return ok(args, jSONObjectPut);
                    }
                    Thread.sleep(200L);
                    svc2 = svc;
                    z2 = true;
                }
                z = false;
                boolean actOk2 = z;
                if (!pkgOk) {
                }
                Thread.sleep(200L);
                svc2 = svc;
                z2 = true;
            }
            z = true;
            boolean actOk3 = z;
            if (!pkgOk) {
            }
            Thread.sleep(200L);
            svc2 = svc;
            z2 = true;
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("timedOut", true);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return ok(args, jSONObjectPut2);
    }

    private final NativeOffloadResult eventSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, EVENT_HELP);
        }
        if (Intrinsics.areEqual(str, "watch")) {
            return eventWatch(args, false);
        }
        return Intrinsics.areEqual(str, "once") ? eventWatch(args, true) : new NativeOffloadResult(2, "android-a11y-cli event: unknown action\nevent watch [--type T] [--package P] [--duration ms] | event once [--type T] [--timeout ms]\n");
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0187 A[SYNTHETIC] */
    private final NativeOffloadResult eventWatch(OffloadArgs args, boolean once) throws Throwable {
        Set typeFilter;
        Function1<? super MinisAccessibilityService.RecordedEvent, Unit> function1;
        String str;
        long duration;
        ConcurrentLinkedQueue collected;
        Set typeFilter2;
        String str2;
        JSONObject jSONObjectPut;
        boolean z;
        Iterable iterableSplit$default;
        String str3 = "toLowerCase(...)";
        MinisAccessibilityService svc = svcOrThrow();
        long duration2 = 30000;
        if (once) {
            Long l = args.getLong("timeout");
            if (l != null) {
                duration2 = l.longValue();
            }
        } else {
            Long l2 = args.getLong(ToolDurationWire.KEY);
            if (l2 != null) {
                duration2 = l2.longValue();
            }
        }
        String str4 = args.get(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (str4 == null || (iterableSplit$default = StringsKt.split$default((CharSequence) str4, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            typeFilter = null;
        } else {
            Iterable $this$map$iv = iterableSplit$default;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim((CharSequence) p0).toString());
            }
            typeFilter = CollectionsKt.toSet((List) destination$iv$iv);
        }
        String pkgFilter = args.get(MainScreenWatch.KEY_PACKAGE);
        String textContains = args.get("text-contains");
        StringBuilder sb = new StringBuilder();
        long deadline = System.currentTimeMillis() + RangesKt.coerceAtMost(duration2, 120000L);
        final ConcurrentLinkedQueue collected2 = new ConcurrentLinkedQueue();
        Function1<? super MinisAccessibilityService.RecordedEvent, Unit> function2 = new Function1() { // from class: com.openminis.app.sandbox.offload.AccessibilityOffloadHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessibilityOffloadHandler.eventWatch$lambda$27(collected2, (MinisAccessibilityService.RecordedEvent) obj);
            }
        };
        svc.addEventListener(function2);
        while (System.currentTimeMillis() < deadline) {
            try {
                while (true) {
                    MinisAccessibilityService.RecordedEvent ev = (MinisAccessibilityService.RecordedEvent) collected2.poll();
                    if (ev == null) {
                        break;
                    }
                    String lowerCase = ev.getType().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, str3);
                    String typeName = StringsKt.removePrefix(StringsKt.removePrefix(lowerCase, (CharSequence) "typeview"), (CharSequence) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    try {
                        try {
                            if (typeFilter != null) {
                                try {
                                    Set $this$none$iv = typeFilter;
                                    duration = duration2;
                                    try {
                                        if ($this$none$iv instanceof Collection) {
                                            try {
                                                if ($this$none$iv.isEmpty()) {
                                                    str = str3;
                                                    collected = collected2;
                                                    typeFilter2 = typeFilter;
                                                    z = true;
                                                }
                                                if (!z) {
                                                    duration2 = duration;
                                                    str3 = str;
                                                    collected2 = collected;
                                                    typeFilter = typeFilter2;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                function1 = function2;
                                            }
                                        }
                                        Iterator it = $this$none$iv.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                str = str3;
                                                collected = collected2;
                                                typeFilter2 = typeFilter;
                                                z = true;
                                                break;
                                            }
                                            Object element$iv = it.next();
                                            String it2 = (String) element$iv;
                                            Iterator it3 = it;
                                            String str5 = typeName;
                                            collected = collected2;
                                            try {
                                                String lowerCase2 = it2.toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue(lowerCase2, str3);
                                                str = str3;
                                                typeFilter2 = typeFilter;
                                                if (StringsKt.contains$default((CharSequence) str5, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                                                    z = false;
                                                    break;
                                                }
                                                str3 = str;
                                                it = it3;
                                                collected2 = collected;
                                                typeFilter = typeFilter2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                function1 = function2;
                                            }
                                        }
                                        if (!z) {
                                            duration2 = duration;
                                            str3 = str;
                                            collected2 = collected;
                                            typeFilter = typeFilter2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        function1 = function2;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    function1 = function2;
                                }
                            } else {
                                str = str3;
                                duration = duration2;
                                collected = collected2;
                                typeFilter2 = typeFilter;
                            }
                            if (pkgFilter != null) {
                                try {
                                    if (!Intrinsics.areEqual(ev.getPackageName(), pkgFilter)) {
                                        duration2 = duration;
                                        str3 = str;
                                        collected2 = collected;
                                        typeFilter = typeFilter2;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    function1 = function2;
                                }
                            }
                            if (textContains != null) {
                                String text = ev.getText();
                                if (!(text != null && StringsKt.contains$default((CharSequence) text, (CharSequence) textContains, false, 2, (Object) null))) {
                                    duration2 = duration;
                                    str3 = str;
                                    collected2 = collected;
                                    typeFilter = typeFilter2;
                                }
                            }
                            JSONObject obj = jSONObjectPut.put("text", str2).put("timestamp", ev.getTimestamp());
                            sb.append(obj.toString()).append('\n');
                            if (once) {
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                NativeOffloadResult nativeOffloadResult = new NativeOffloadResult(0, string);
                                svc.removeEventListener(function1);
                                return nativeOffloadResult;
                            }
                            function2 = function1;
                            duration2 = duration;
                            str3 = str;
                            collected2 = collected;
                            typeFilter = typeFilter2;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        JSONObject jSONObjectPut2 = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, typeName);
                        String packageName = ev.getPackageName();
                        str2 = "";
                        if (packageName == null) {
                            packageName = "";
                        }
                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("packageName", packageName);
                        String className = ev.getClassName();
                        if (className == null) {
                            className = "";
                        }
                        jSONObjectPut = jSONObjectPut3.put("className", className);
                        String text2 = ev.getText();
                        if (text2 != null) {
                            str2 = text2;
                        }
                        function1 = function2;
                    } catch (Throwable th7) {
                        th = th7;
                        function1 = function2;
                    }
                    svc.removeEventListener(function1);
                    throw th;
                }
                try {
                    Thread.sleep(50L);
                } catch (Throwable th8) {
                    th = th8;
                    function1 = function2;
                }
            } catch (Throwable th9) {
                th = th9;
                function1 = function2;
            }
        }
        svc.removeEventListener(function2);
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new NativeOffloadResult(0, string2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit eventWatch$lambda$27(ConcurrentLinkedQueue $collected, MinisAccessibilityService.RecordedEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $collected.offer(it);
        return Unit.INSTANCE;
    }

    private final NativeOffloadResult notifySub(OffloadArgs args) {
        String sub = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (!Intrinsics.areEqual(sub, "watch") && !Intrinsics.areEqual(sub, "once")) {
            return new NativeOffloadResult(2, "android-a11y-cli notify: unknown action\nnotify watch [--package P] [--text-contains S] [--duration ms] | notify once [--timeout ms]\n");
        }
        List newArgv = CollectionsKt.mutableListOf(NotificationCompat.CATEGORY_EVENT, sub);
        String it = args.get(MainScreenWatch.KEY_PACKAGE);
        if (it != null) {
            CollectionsKt.addAll(newArgv, CollectionsKt.listOf((Object[]) new String[]{"--package", it}));
        }
        String it2 = args.get("text-contains");
        if (it2 != null) {
            CollectionsKt.addAll(newArgv, CollectionsKt.listOf((Object[]) new String[]{"--text-contains", it2}));
        }
        String it3 = args.get(ToolDurationWire.KEY);
        if (it3 != null) {
            CollectionsKt.addAll(newArgv, CollectionsKt.listOf((Object[]) new String[]{"--duration", it3}));
        }
        String it4 = args.get("timeout");
        if (it4 != null) {
            CollectionsKt.addAll(newArgv, CollectionsKt.listOf((Object[]) new String[]{"--timeout", it4}));
        }
        CollectionsKt.addAll(newArgv, CollectionsKt.listOf((Object[]) new String[]{"--type", "notification_state_changed"}));
        if (args.hasFlag("compact")) {
            newArgv.add("--compact");
        }
        return eventWatch(new OffloadArgs(newArgv, null, 2, null), Intrinsics.areEqual(sub, "once"));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult dialogSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, DIALOG_HELP);
        }
        switch (str.hashCode()) {
            case -1335220573:
                if (str.equals("detect")) {
                    return dialogDetect(args);
                }
                break;
            case 112903375:
                if (str.equals("watch")) {
                    return err$default(this, args, "NOT_IMPLEMENTED", "dialog watch: not implemented in v1; poll `dialog detect` instead", 0, 8, null);
                }
                break;
            case 1671672458:
                if (str.equals("dismiss")) {
                    return dialogDismiss(args);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli dialog: unknown action\ndialog detect | dialog dismiss [--confirm|--deny|--button TEXT]\n");
    }

    private final NativeOffloadResult dialogDetect(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        AccessibilityNodeInfo dialog = null;
        for (AccessibilityNodeInfo root : svc.rootNodes()) {
            dialog = findFirstByClassNameContains(root, "Dialog", 30, 0);
            if (dialog != null) {
                break;
            }
        }
        if (dialog == null) {
            JSONObject jSONObjectPut = new JSONObject().put("hasDialog", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        JSONArray buttons = new JSONArray();
        collectClickableTexts(dialog, 10, 0, buttons, svc.getNodeRegistry());
        StringBuilder msg = new StringBuilder();
        collectText(dialog, 5, 0, msg);
        JSONObject jSONObjectPut2 = new JSONObject().put("hasDialog", true).put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "app_dialog").put(ChatSearchUnits.TITLE, "");
        String string = msg.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("message", StringsKt.trim((CharSequence) string).toString()).put("buttons", buttons);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return ok(args, jSONObjectPut3);
    }

    private final AccessibilityNodeInfo findFirstByClassNameContains(AccessibilityNodeInfo node, String frag, int maxDepth, int depth) {
        String string;
        if (node == null || depth > maxDepth) {
            return null;
        }
        CharSequence className = node.getClassName();
        boolean z = false;
        if (className != null && (string = className.toString()) != null && StringsKt.contains$default((CharSequence) string, (CharSequence) frag, false, 2, (Object) null)) {
            z = true;
        }
        if (z) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo it = findFirstByClassNameContains(node.getChild(i), frag, maxDepth, depth + 1);
            if (it != null) {
                return it;
            }
        }
        return null;
    }

    private final void collectClickableTexts(AccessibilityNodeInfo node, int maxDepth, int depth, JSONArray out, NodeRegistry registry) {
        if (node == null || depth > maxDepth) {
            return;
        }
        CharSequence text = node.getText();
        String t = text != null ? text.toString() : null;
        if (node.isClickable()) {
            String str = t;
            if (!(str == null || str.length() == 0)) {
                out.put(new JSONObject().put("text", t).put("nodeId", registry.put(node)));
            }
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            collectClickableTexts(node.getChild(i), maxDepth, depth + 1, out, registry);
        }
    }

    private final void collectText(AccessibilityNodeInfo node, int maxDepth, int depth, StringBuilder out) {
        String it;
        if (node == null || depth > maxDepth) {
            return;
        }
        CharSequence text = node.getText();
        if (text != null && (it = text.toString()) != null) {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                out.append(it).append(' ');
            }
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            collectText(node.getChild(i), maxDepth, depth + 1, out);
        }
    }

    private final NativeOffloadResult dialogDismiss(OffloadArgs args) throws JSONException {
        List listListOf;
        Object element$iv;
        boolean clicked;
        AccessibilityNodeInfo it;
        MinisAccessibilityService svc = svcOrThrow();
        boolean confirm = args.hasFlag(PageDialog.CONFIRM);
        boolean deny = args.hasFlag("deny");
        String explicit = args.get("button");
        if (explicit != null) {
            listListOf = CollectionsKt.listOf(explicit);
        } else if (confirm) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"确认", "确定", "允许", "好", "是", "OK", HttpHeaders.ALLOW, "Confirm", "Yes"});
        } else if (deny) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"拒绝", "取消", "否", "不允许", "Cancel", "Deny", "No"});
        } else {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"取消", "关闭", "否", "Cancel", "Close"});
        }
        List<String> candidates = listListOf;
        for (String label : candidates) {
            Iterable matches = new ArrayList();
            for (AccessibilityNodeInfo root : svc.rootNodes()) {
                findByTextOrDesc(root, label, false, 30, 0, (List) matches);
            }
            Iterable $this$firstOrNull$iv = matches;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (AccessibilityNodeInfo) element$iv;
            } while (!it.isClickable());
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) element$iv;
            if (accessibilityNodeInfo == null) {
                accessibilityNodeInfo = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) matches);
            }
            AccessibilityNodeInfo btn = accessibilityNodeInfo;
            if (btn != null) {
                if (btn.isClickable()) {
                    clicked = btn.performAction(16);
                } else {
                    Rect r = new Rect();
                    btn.getBoundsInScreen(r);
                    Path $this$dialogDismiss_u24lambda_u2437 = new Path();
                    $this$dialogDismiss_u24lambda_u2437.moveTo(r.exactCenterX(), r.exactCenterY());
                    $this$dialogDismiss_u24lambda_u2437.lineTo(r.exactCenterX() + 0.1f, r.exactCenterY() + 0.1f);
                    clicked = svc.dispatchSimpleGesture($this$dialogDismiss_u24lambda_u2437, 0L, 50L, (8 & 8) != 0 ? 5000L : 0L);
                }
                if (clicked) {
                    JSONObject jSONObjectPut = new JSONObject().put("dismissed", true).put("button", label);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return ok(args, jSONObjectPut);
                }
            }
        }
        return err$default(this, args, "NODE_NOT_FOUND", "no matching dismiss button found (looked for: " + CollectionsKt.joinToString$default(candidates, null, null, null, 0, null, null, 63, null) + ")", 0, 8, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult extractSub(OffloadArgs args) {
        String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (str == null) {
            return new NativeOffloadResult(2, EXTRACT_HELP);
        }
        switch (str.hashCode()) {
            case 3148996:
                if (str.equals("form")) {
                    return extractForm(args);
                }
                break;
            case 3322014:
                if (str.equals("list")) {
                    return extractList(args);
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    return extractText(args);
                }
                break;
            case 110115790:
                if (str.equals("table")) {
                    return err$default(this, args, "NOT_IMPLEMENTED", "extract table: not implemented in v1", 0, 8, null);
                }
                break;
        }
        return new NativeOffloadResult(2, "android-a11y-cli extract: unknown action\nextract text | list [--auto-scroll] | form\n");
    }

    private final NativeOffloadResult extractText(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String nodeId = args.get("node");
        String str = args.get("separator");
        if (str == null) {
            str = StringUtils.LF;
        }
        String sep = str;
        List<AccessibilityNodeInfo> listListOfNotNull = nodeId != null ? CollectionsKt.listOfNotNull(svc.getNodeRegistry().get(nodeId)) : svc.rootNodes();
        if (listListOfNotNull.isEmpty()) {
            return err$default(this, args, "NODE_NOT_FOUND", "no roots / node=" + nodeId, 0, 8, null);
        }
        JSONArray arr = new JSONArray();
        StringBuilder sb = new StringBuilder();
        for (AccessibilityNodeInfo root : listListOfNotNull) {
            collectVisibleText(root, 50, 0, arr, sb, sep);
        }
        if (Intrinsics.areEqual(args.get("format"), "json")) {
            JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("data", arr);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return ok(args, jSONObjectPut);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, string);
    }

    private final void collectVisibleText(AccessibilityNodeInfo node, int maxDepth, int depth, JSONArray arr, StringBuilder sb, String sep) {
        if (node == null || depth > maxDepth) {
            return;
        }
        if (node.isVisibleToUser()) {
            CharSequence text = node.getText();
            String t = text != null ? text.toString() : null;
            String str = t;
            if (!(str == null || StringsKt.isBlank(str))) {
                Rect r = new Rect();
                node.getBoundsInScreen(r);
                arr.put(new JSONObject().put("text", t).put("bounds", new JSONObject().put("left", r.left).put("top", r.top).put("right", r.right).put("bottom", r.bottom)));
                sb.append(t).append(sep);
            }
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            collectVisibleText(node.getChild(i), maxDepth, depth + 1, arr, sb, sep);
        }
    }

    private final NativeOffloadResult extractList(OffloadArgs args) throws JSONException, InterruptedException {
        AccessibilityNodeInfo found;
        AccessibilityNodeInfo container;
        MinisAccessibilityService svc = svcOrThrow();
        int i = 0;
        String nodeId = args.get("node");
        Integer num = args.getInt("max-items");
        int maxItems = num != null ? num.intValue() : 100;
        boolean autoScroll = args.hasFlag("auto-scroll");
        if (nodeId == null || (container = svc.getNodeRegistry().get(nodeId)) == null) {
            AccessibilityOffloadHandler $this$extractList_u24lambda_u2439 = this;
            AccessibilityNodeInfo found2 = null;
            Iterator<AccessibilityNodeInfo> it = svc.rootNodes().iterator();
            while (true) {
                if (!it.hasNext()) {
                    found = found2;
                    break;
                }
                AccessibilityNodeInfo root = it.next();
                found2 = $this$extractList_u24lambda_u2439.firstScrollable(root, 30, 0);
                if (found2 != null) {
                    found = found2;
                    break;
                }
            }
            if (found == null) {
                return err$default($this$extractList_u24lambda_u2439, args, "NODE_NOT_FOUND", "no scrollable container; pass --node", 0, 8, null);
            }
            container = found;
        }
        LinkedHashMap items = new LinkedHashMap();
        int iter = 0;
        while (true) {
            int i2 = 0;
            int childCount = container.getChildCount();
            while (true) {
                if (i2 >= childCount) {
                    svc = svc;
                    break;
                }
                AccessibilityNodeInfo child = container.getChild(i2);
                if (child != null) {
                    StringBuilder sb = new StringBuilder();
                    collectText(child, 5, i, sb);
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String text = StringsKt.trim((CharSequence) string).toString();
                    if (text.length() > 0) {
                        items.putIfAbsent(text, new JSONObject().put("text", text).put("nodeId", svc.getNodeRegistry().put(child)));
                    }
                    if (items.size() >= maxItems) {
                        break;
                    }
                } else {
                    svc = svc;
                }
                i2++;
                svc = svc;
                i = 0;
            }
            if (!autoScroll || items.size() >= maxItems) {
                break;
            }
            boolean scrolled = container.performAction(4096);
            if (!scrolled) {
                break;
            }
            Thread.sleep(400L);
            iter++;
            if (iter >= 30) {
                break;
            }
            svc = svc;
            i = 0;
        }
        JSONArray arr = new JSONArray();
        for (JSONObject v : items.values()) {
            arr.put(v);
        }
        JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("data", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final NativeOffloadResult extractForm(OffloadArgs args) throws JSONException {
        MinisAccessibilityService svc = svcOrThrow();
        String nodeId = args.get("node");
        List<AccessibilityNodeInfo> listListOfNotNull = nodeId != null ? CollectionsKt.listOfNotNull(svc.getNodeRegistry().get(nodeId)) : svc.rootNodes();
        JSONArray arr = new JSONArray();
        for (AccessibilityNodeInfo root : listListOfNotNull) {
            collectFormFields(root, 30, 0, arr, svc.getNodeRegistry());
        }
        JSONObject jSONObjectPut = new JSONObject().put("count", arr.length()).put("data", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return ok(args, jSONObjectPut);
    }

    private final void collectFormFields(AccessibilityNodeInfo node, int maxDepth, int depth, JSONArray arr, NodeRegistry registry) throws JSONException {
        String string;
        String string2;
        String string3;
        if (node == null || depth > maxDepth) {
            return;
        }
        if (node.isEditable() || node.isCheckable()) {
            JSONObject jSONObjectPut = new JSONObject().put("nodeId", registry.put(node));
            CharSequence className = node.getClassName();
            String str = "";
            if (className == null || (string = className.toString()) == null) {
                string = "";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, string);
            CharSequence contentDescription = node.getContentDescription();
            if (contentDescription == null || (string2 = contentDescription.toString()) == null) {
                CharSequence hintText = node.getHintText();
                string2 = hintText != null ? hintText.toString() : "";
            }
            JSONObject obj = jSONObjectPut2.put("label", string2);
            if (node.isEditable()) {
                CharSequence text = node.getText();
                if (text != null && (string3 = text.toString()) != null) {
                    str = string3;
                }
                obj.put("value", str);
            }
            if (node.isCheckable()) {
                obj.put(UiStates.CHECKED, node.isChecked());
            }
            arr.put(obj);
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            collectFormFields(node.getChild(i), maxDepth, depth + 1, arr, registry);
        }
    }

    /* JADX INFO: compiled from: AccessibilityOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/offload/AccessibilityOffloadHandler$NotRunning;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class NotRunning extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotRunning(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    private final MinisAccessibilityService svcOrThrow() {
        MinisAccessibilityService companion = MinisAccessibilityService.INSTANCE.getInstance();
        if (companion != null) {
            return companion;
        }
        throw new NotRunning("Accessibility service is not running. Enable Omega under Settings → Accessibility.");
    }

    private final NativeOffloadResult ok(OffloadArgs args, Object data) {
        String body = new JSONObject().put("ok", true).put("data", data).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }

    static /* synthetic */ NativeOffloadResult err$default(AccessibilityOffloadHandler accessibilityOffloadHandler, OffloadArgs offloadArgs, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 1;
        }
        return accessibilityOffloadHandler.err(offloadArgs, str, str2, i);
    }

    private final NativeOffloadResult err(OffloadArgs args, String code, String message, int exit) {
        String body = new JSONObject().put("ok", false).put("error", new JSONObject().put("code", code).put("message", message)).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(exit, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x01f4 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0255, code lost:
    
        if (r1.equals("backward") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x025e, code lost:
    
        if (r1.equals("down") != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0267, code lost:
    
        if (r1.equals("up") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0270, code lost:
    
        if (r1.equals("forward") == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:?, code lost:
    
        return "a11y_cli: scroll " + r1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String statusForSubAction(String sub, String verb, OffloadArgs args) {
        String it;
        String str = "";
        String v = verb == null ? "" : verb;
        String target = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
        if (target == null || StringsKt.isBlank(target)) {
            target = null;
        }
        switch (sub.hashCode()) {
            case -1332085432:
                if (sub.equals(DialogNavigator.NAME)) {
                    return "a11y_cli: dialog " + v;
                }
                break;
            case -1305289599:
                if (sub.equals("extract")) {
                    String str2 = v;
                    if (StringsKt.isBlank(str2)) {
                        str2 = "text";
                    }
                    return "a11y_cli: extracting " + ((Object) str2);
                }
                break;
            case -1039689911:
                if (sub.equals("notify")) {
                    return Intrinsics.areEqual(v, "watch") ? "a11y_cli: watching notifications" : "a11y_cli: notify " + v;
                }
                break;
            case -907680051:
                if (sub.equals("scroll")) {
                    switch (v.hashCode()) {
                        case -1200804545:
                            if (v.equals("to-text")) {
                                return "a11y_cli: scrolling to \"" + (target != null ? target : "") + "\"";
                            }
                            return "a11y_cli: scroll";
                        case -677145915:
                            break;
                        case 3739:
                            break;
                        case 3089570:
                            break;
                        case 2121976803:
                            break;
                        default:
                            return "a11y_cli: scroll";
                    }
                }
                break;
            case -75080375:
                if (sub.equals("gesture")) {
                    String it2 = StringsKt.isBlank(v) ? null : v;
                    if (it2 != null && (it = StringUtils.SPACE + it2) != null) {
                        str = it;
                    }
                    return "a11y_cli: gesture" + str;
                }
                break;
            case 3732:
                if (sub.equals("ui")) {
                    switch (v) {
                        case "screenshot":
                            return "a11y_cli: capturing screenshot";
                        case "dump":
                            return "a11y_cli: dumping UI tree";
                        case "find":
                            return "a11y_cli: finding " + (target == null ? InterfacesKt.DESCRIBED_ELEMENT : target);
                        case "info":
                            return "a11y_cli: reading UI info";
                        case "node":
                            return StringsKt.trim((CharSequence) ("a11y_cli: reading node " + (target != null ? target : ""))).toString();
                        default:
                            return "a11y_cli: ui";
                    }
                }
                break;
            case 114595:
                if (sub.equals("tap")) {
                    switch (v.hashCode()) {
                        case 3123:
                            if (v.equals(MainScreenWatch.KEY_AT)) {
                                return "a11y_cli: tap at (" + target + ")";
                            }
                            return "a11y_cli: tap";
                        case 94156369:
                            if (v.equals("by-id")) {
                                return "a11y_cli: tap #" + (target != null ? target : "");
                            }
                            return "a11y_cli: tap";
                        case 290120120:
                            if (v.equals("by-node")) {
                                return "a11y_cli: tap node " + (target != null ? target : "");
                            }
                            return "a11y_cli: tap";
                        case 290289891:
                            if (v.equals("by-text")) {
                                return "a11y_cli: tap \"" + (target != null ? target : "") + "\"";
                            }
                            return "a11y_cli: tap";
                        default:
                            return "a11y_cli: tap";
                    }
                }
                break;
            case 3641717:
                if (sub.equals("wait")) {
                    String str3 = v;
                    if (StringsKt.isBlank(str3)) {
                        str3 = "condition";
                    }
                    return "a11y_cli: waiting for " + ((Object) str3);
                }
                break;
            case 96891546:
                if (sub.equals(NotificationCompat.CATEGORY_EVENT)) {
                    return Intrinsics.areEqual(v, "watch") ? "a11y_cli: watching events" : "a11y_cli: event " + v;
                }
                break;
            case 100358090:
                if (sub.equals("input")) {
                    if (Intrinsics.areEqual(v, "set")) {
                        return "a11y_cli: input text";
                    }
                    return Intrinsics.areEqual(v, "clear") ? "a11y_cli: clearing input" : "a11y_cli: input";
                }
                break;
            case 1984153269:
                if (sub.equals(NotificationCompat.CATEGORY_SERVICE)) {
                    return "a11y_cli: service " + v;
                }
                break;
        }
        return "Running: a11y_cli " + sub;
    }
}
