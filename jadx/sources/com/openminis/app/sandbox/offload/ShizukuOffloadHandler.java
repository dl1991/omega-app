package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.os.Build;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.SeccompFallbackPolicy;
import com.openminis.app.sandbox.ShellTimeoutPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShizukuOffloadHandler.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 x2\u00020\u0001:\u0002wxB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u0010\u0017\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u001c\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J,\u0010\u001e\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0019H\u0002J\u001e\u0010!\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010#\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010%\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010&\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010*\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010+\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010.\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010/\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010\rH\u0002J$\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\r2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J.\u00103\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\r2\b\u00102\u001a\u0004\u0018\u00010\r2\b\u00104\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u00105\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\r2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u00106\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u00107\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u00108\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u00109\u001a\u00020\u00072\b\u0010:\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010;\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010=\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u0010>\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u0019H\u0002J\u001e\u0010@\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u0010A\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u0019H\u0002J\u001a\u0010C\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010D\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u001e\u0010E\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010F\u001a\u00020\u00072\b\u0010G\u001a\u0004\u0018\u00010\r2\b\u0010H\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010I\u001a\u00020\u00072\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010K\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010L\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010N\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010O\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010P\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010Q\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010R\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010S\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J,\u0010U\u001a\u00020\u00072\b\u0010V\u001a\u0004\u0018\u00010\r2\b\u0010W\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u0019H\u0002J\u001a\u0010Y\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010Z\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010[\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\\\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010]\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010^\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\f2\u0006\u0010a\u001a\u00020\rH\u0002J\u0018\u0010b\u001a\u00020c2\u0006\u0010a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002J$\u0010d\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020f0e2\u0006\u0010g\u001a\u00020\r2\u0006\u0010h\u001a\u00020iH\u0002J*\u0010j\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0e0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020\rH\u0002J\u0010\u0010l\u001a\u00020\u00072\u0006\u0010m\u001a\u00020\rH\u0002J\u0018\u0010n\u001a\u00020\u00072\u0006\u0010o\u001a\u00020p2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010q\u001a\u00020\r2\u0006\u0010r\u001a\u00020s2\u0006\u0010\u0002\u001a\u00020\rH\u0002J\u0010\u0010q\u001a\u00020\r2\u0006\u0010r\u001a\u00020sH\u0002J \u0010t\u001a\u00020\u00072\u0006\u0010u\u001a\u00020\r2\u0006\u0010v\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/openminis/app/sandbox/offload/ShizukuOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleService", "rest", "", "", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "handlePackage", "packageList", "packageInfo", "pkg", "packageInstall", "apk", "packageUninstall", "packageEnableDisable", "enable", "", "packageClear", "packagePath", "handlePermission", "permissionList", "permissionGrantRevoke", "perm", "grant", "permissionAppops", "pos", "handleActivity", "activityStart", "activityForceStop", "activityKill", "activityBroadcast", "action", "activityTop", "handleDisplay", "displayList", "displaySet", "displayReset", "handleSettings", "validNs", "ns", "settingsGet", "key", "settingsSet", "value", "settingsDelete", "settingsList", "handleUser", "userList", "userCreate", "name", "userRemove", "id", "userSwitch", "userStartStop", "start", "handleNetwork", "networkRestrict", "restrict", "networkStats", "pkgUid", "handleInput", "inputTap", "x", "y", "inputSwipe", "coords", "inputKey", "inputText", "text", "handleNotification", "notificationList", "notificationDismiss", "notificationChannel", "handleFile", "fileLs", "path", "filePullPush", "src", "dst", "pull", "fileRm", "handleDevice", "deviceInfo", "deviceBattery", "deviceUsage", "handleExec", "parseDumpsysPermissions", "Lcom/openminis/app/sandbox/offload/ShizukuOffloadHandler$PermInfo;", "s", "parseDumpsysPackage", "Lorg/json/JSONObject;", "parseNetstats", "Lkotlin/Pair;", "", "dump", "uid", "", "extras", "prefix", "ok", "body", "okEnvelope", "payload", "", "failMessage", "r", "Lcom/openminis/app/offload/ShizukuManager$ProcessResult;", "errEnvelope", "code", "message", "PermInfo", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShizukuOffloadHandler implements NativeOffloadHandler {
    private static final String ACTIVITY_HELP = "activity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n";
    private static final String DEVICE_HELP = "device — device state.\n\nUsage:\n  android-shizuku-cli device info\n  android-shizuku-cli device battery\n  android-shizuku-cli device usage [--package pkg] [--top N]\n";
    private static final String DISPLAY_HELP = "display — display & resolution.\n\nUsage:\n  android-shizuku-cli display list\n  android-shizuku-cli display set [--width N] [--height N] [--density DPI]\n  android-shizuku-cli display reset\n";
    private static final String EXEC_HELP = "exec — raw shell passthrough (T341).\n\nUsage:\n  android-shizuku-cli exec <shell command...>     [--timeout-ms N]\n\nRuns the joined argv via `sh -c` under the Shizuku service uid (same\nprivilege as `adb shell`). Returns {ok, data:{command, exitCode, stdout,\nstderr, combined}}. On non-zero exit the stdout/stderr are still\nincluded in `data` so callers can diagnose without re-running.\n\nExamples:\n  android-shizuku-cli exec pm list packages -f\n  android-shizuku-cli exec dumpsys battery\n  android-shizuku-cli exec \"settings get global airplane_mode_on\"\n  android-shizuku-cli exec \"logcat -d -t 200 | grep MyTag\"\n\nNotes:\n  - Caller owns quoting/escaping. Metacharacters (; | > backticks) work.\n  - Default timeout 30s; override via --timeout-ms.\n  - Prefer curated subcommands when they exist — they emit structured JSON.\n";
    private static final String FILE_HELP = "file — privileged file access.\n\nUsage:\n  android-shizuku-cli file ls <path> [-l] [-r]\n  android-shizuku-cli file pull <remote> <local>\n  android-shizuku-cli file push <local> <remote>\n  android-shizuku-cli file rm <path> [-r]\n";
    private static final String HELP = "android-shizuku-cli — privileged Android system control via Shizuku.\n\nUsage:\n  android-shizuku-cli <group> <subcommand> [flags]\n  android-shizuku-cli exec <any shell command>      ← fallback passthrough\n\nFallback:\n  exec         Run an arbitrary shell command with Shizuku privilege.\n               Use this when no curated subcommand fits — `exec` accepts\n               any `adb shell`-style invocation (pm, am, cmd, dumpsys,\n               settings, wm, ime, appops, input, …) and returns\n               {stdout, stderr, exitCode}. Curated groups below are\n               convenience wrappers around `exec` that return structured\n               JSON for common operations.\n\nGroups:\n  package      list / info / install / uninstall / enable / disable / clear / path\n  permission   list / grant / revoke / appops\n  activity     start / force-stop / kill / broadcast / top\n  display      list / set / reset\n  settings     get / set / delete / list\n  user         list / create / remove / switch / start / stop\n  network      restrict / allow / stats\n  input        tap / swipe / key / text\n  notification list / dismiss / channel\n  file         ls / pull / push / rm\n  device       info / battery / usage\n  service      status / ping\n\nCommon flags:\n  --format json|text|csv     output format (default text)\n  --compact                  single-line JSON\n  -q, --quiet                strip envelope (data only on success, error on failure)\n  --user <id>                target user ID\n  --help                     group / subcommand help\n\nRun `android-shizuku-cli <group> --help` for group-specific flags.\n";
    private static final String INPUT_HELP = "input — input simulation.\n\nUsage:\n  android-shizuku-cli input tap <x> <y>\n  android-shizuku-cli input swipe <x1> <y1> <x2> <y2> [--duration MS]\n  android-shizuku-cli input key <KEYCODE> [--long-press]\n  android-shizuku-cli input text <text>\n";
    private static final String NETWORK_HELP = "network — net policy & stats.\n\nUsage:\n  android-shizuku-cli network restrict <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network allow <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network stats <pkg>\n";
    private static final String NOTIFICATION_HELP = "notification — system notifications.\n\nUsage:\n  android-shizuku-cli notification list [--package pkg]\n  android-shizuku-cli notification dismiss [--all|--package pkg|--id N]\n  android-shizuku-cli notification channel list <pkg>\n  android-shizuku-cli notification channel set <pkg> <channelId>\n                                         [--block|--unblock|--importance N]\n";
    private static final String PACKAGE_HELP = "package — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n";
    private static final String PERMISSION_HELP = "permission — runtime + AppOps permissions.\n\nUsage:\n  android-shizuku-cli permission list <pkg> [--granted|--denied|--dangerous]\n  android-shizuku-cli permission grant <pkg> <permission>\n  android-shizuku-cli permission revoke <pkg> <permission>\n  android-shizuku-cli permission appops <pkg> <op> <allow|deny|ignore|default>\n";
    private static final String SERVICE_HELP = "service — Shizuku runtime status.\n\nUsage:\n  android-shizuku-cli service status        State + version + uid\n  android-shizuku-cli service ping          Quick connection check\n";
    private static final String SETTINGS_HELP = "settings — system Settings DB.\n\nUsage:\n  android-shizuku-cli settings get <global|secure|system> <key>\n  android-shizuku-cli settings set <ns> <key> <value>\n  android-shizuku-cli settings delete <ns> <key>\n  android-shizuku-cli settings list <ns> [--filter X]\n";
    private static final String TAG = "ShizukuOffload";
    private static final String USER_HELP = "user — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n";
    private final Context context;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ShizukuOffloadHandler.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShizukuManager.State.values().length];
            try {
                iArr[ShizukuManager.State.NOT_INSTALLED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ShizukuManager.State.NOT_RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ShizukuManager.State.NEED_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ShizukuManager.State.READY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ShizukuOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws NoWhenBranchMatchedException {
        NativeOffloadResult nativeOffloadResultHandleActivity;
        Intrinsics.checkNotNullParameter(request, "request");
        List argv = CollectionsKt.drop(request.getArgv(), 1);
        if (argv.isEmpty() || Intrinsics.areEqual(argv.get(0), "--help") || Intrinsics.areEqual(argv.get(0), "-h") || Intrinsics.areEqual(argv.get(0), "help")) {
            return ok(HELP);
        }
        if (Intrinsics.areEqual(argv.get(0), "--version")) {
            return ok("android-shizuku-cli 1.0 (T322)");
        }
        String group = (String) argv.get(0);
        List<String> listDrop = CollectionsKt.drop(argv, 1);
        OffloadArgs args = new OffloadArgs(listDrop, null, 2, null);
        if (Intrinsics.areEqual(group, "service")) {
            return handleService(listDrop, args);
        }
        if (!OffloadGate.INSTANCE.allow("shizuku_cli", "android-shizuku-cli", request)) {
            return errEnvelope("PERMISSION_DENIED", "Agent is not allowed to use android-shizuku-cli. Open Settings → Permissions → Integrations to change.", args);
        }
        ShizukuManager.INSTANCE.refresh();
        ShizukuManager.State st = ((ShizukuManager.Snapshot) ShizukuManager.INSTANCE.getSnapshot().getValue()).getState();
        switch (WhenMappings.$EnumSwitchMapping$0[st.ordinal()]) {
            case 1:
                return errEnvelope("SERVICE_NOT_RUNNING", "Shizuku is not installed. Open Settings → Permissions → Shizuku.", args);
            case 2:
                return errEnvelope("SERVICE_NOT_RUNNING", "Shizuku service is not running. Start it via adb or root, then retry.", args);
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                return errEnvelope("PERMISSION_DENIED", "Omega is not authorized for Shizuku. Grant permission in Settings → Permissions → Shizuku.", args);
            case 4:
                try {
                    switch (group.hashCode()) {
                        case -1655966961:
                            if (!group.equals("activity")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleActivity(listDrop, args);
                            }
                            break;
                        case -1335157162:
                            if (!group.equals("device")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleDevice(listDrop, args);
                            }
                            break;
                        case -807062458:
                            if (!group.equals("package")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handlePackage(listDrop, args);
                            }
                            break;
                        case -517618225:
                            if (!group.equals("permission")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handlePermission(listDrop, args);
                            }
                            break;
                        case 3127441:
                            if (!group.equals("exec")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleExec(listDrop, args);
                            }
                            break;
                        case 3143036:
                            if (!group.equals("file")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleFile(listDrop, args);
                            }
                            break;
                        case 3599307:
                            if (!group.equals("user")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleUser(listDrop, args);
                            }
                            break;
                        case 100358090:
                            if (!group.equals("input")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleInput(listDrop, args);
                            }
                            break;
                        case 595233003:
                            if (!group.equals("notification")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleNotification(listDrop, args);
                            }
                            break;
                        case 1434631203:
                            if (!group.equals("settings")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleSettings(listDrop, args);
                            }
                            break;
                        case 1671764162:
                            if (!group.equals("display")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleDisplay(listDrop, args);
                            }
                            break;
                        case 1843485230:
                            if (!group.equals("network")) {
                                nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            } else {
                                nativeOffloadResultHandleActivity = handleNetwork(listDrop, args);
                            }
                            break;
                        default:
                            nativeOffloadResultHandleActivity = new NativeOffloadResult(2, "android-shizuku-cli: unknown subcommand '" + group + "'.\n" + StringsKt.trimEnd("  - Try `android-shizuku-cli exec " + group + " " + CollectionsKt.joinToString$default(listDrop, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "`").toString() + " to run as a raw shell command.\n  - Run `android-shizuku-cli` with no args to see available subcommands.\n");
                            break;
                    }
                    return nativeOffloadResultHandleActivity;
                } catch (Throwable t) {
                    AppLogger.INSTANCE.warning(TAG, "group=" + group + " failed: " + t.getMessage());
                    String message = t.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    return errEnvelope("OPERATION_FAILED", message, args);
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
    
        if (r0.equals("help") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009d, code lost:
    
        if (r0.equals("-h") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r0.equals("--help") == false) goto L44;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleService(List<String> rest, OffloadArgs args) throws JSONException {
        String str;
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            sub = "status";
        }
        ShizukuManager.Snapshot snap = (ShizukuManager.Snapshot) ShizukuManager.INSTANCE.getSnapshot().getValue();
        switch (sub.hashCode()) {
            case -892481550:
                if (sub.equals("status")) {
                    JSONObject jSONObjectPut = new JSONObject().put("state", snap.getState().name()).put("running", snap.getState() == ShizukuManager.State.READY || snap.getState() == ShizukuManager.State.NEED_PERMISSION).put("authorized", snap.getState() == ShizukuManager.State.READY).put("version", snap.getVersion()).put("uid", snap.getUid());
                    switch (snap.getUid()) {
                        case 0:
                            str = "root";
                            break;
                        case 2000:
                            str = "adb";
                            break;
                        default:
                            str = "unknown";
                            break;
                    }
                    JSONObject data = jSONObjectPut.put("startup_type", str);
                    Intrinsics.checkNotNull(data);
                    return okEnvelope(data, args);
                }
                return new NativeOffloadResult(2, "service: unknown subcommand '" + sub + "'\nservice — Shizuku runtime status.\n\nUsage:\n  android-shizuku-cli service status        State + version + uid\n  android-shizuku-cli service ping          Quick connection check\n");
            case 1499:
                break;
            case 3198785:
                break;
            case 3441010:
                if (sub.equals("ping")) {
                    if (snap.getState() != ShizukuManager.State.READY) {
                        return new NativeOffloadResult(1, "FAIL Shizuku service is not READY (state=" + snap.getState() + ")\n");
                    }
                    return ok("OK Shizuku service is running (uid=" + snap.getUid() + ", version=" + snap.getVersion() + ")\n");
                }
                return new NativeOffloadResult(2, "service: unknown subcommand '" + sub + "'\nservice — Shizuku runtime status.\n\nUsage:\n  android-shizuku-cli service status        State + version + uid\n  android-shizuku-cli service ping          Quick connection check\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "service: unknown subcommand '" + sub + "'\nservice — Shizuku runtime status.\n\nUsage:\n  android-shizuku-cli service status        State + version + uid\n  android-shizuku-cli service ping          Quick connection check\n");
        }
        return ok(SERVICE_HELP);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r0.equals("--help") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        if (r0.equals("help") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r0.equals("-h") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.PACKAGE_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handlePackage(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(PACKAGE_HELP);
        }
        switch (sub.hashCode()) {
            case -1298848381:
                if (sub.equals("enable")) {
                    return packageEnableDisable((String) CollectionsKt.getOrNull(args.getPositional(), 1), args, true);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case -625596190:
                if (sub.equals("uninstall")) {
                    return packageUninstall((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case 1499:
                break;
            case 3198785:
                break;
            case 3237038:
                if (sub.equals("info")) {
                    return packageInfo((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case 3322014:
                if (sub.equals("list")) {
                    return packageList(args);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case 3433509:
                if (sub.equals("path")) {
                    return packagePath((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case 94746189:
                if (sub.equals("clear")) {
                    return packageClear((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case 1333069025:
                break;
            case 1671308008:
                if (sub.equals("disable")) {
                    return packageEnableDisable((String) CollectionsKt.getOrNull(args.getPositional(), 1), args, false);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            case 1957569947:
                if (sub.equals("install")) {
                    return packageInstall((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
            default:
                return new NativeOffloadResult(2, "package: unknown subcommand '" + sub + "'\npackage — installed-app management.\n\nUsage:\n  android-shizuku-cli package list [--system|-3|--disabled] [--filter X]\n  android-shizuku-cli package info <pkg>\n  android-shizuku-cli package install <apkPath> [--grant-permissions] [--downgrade]\n  android-shizuku-cli package uninstall <pkg> [--keep-data]\n  android-shizuku-cli package enable <pkg>\n  android-shizuku-cli package disable <pkg>\n  android-shizuku-cli package clear <pkg> [--cache-only]\n  android-shizuku-cli package path <pkg>\n");
        }
    }

    private final NativeOffloadResult packageList(OffloadArgs args) {
        List cmd = CollectionsKt.mutableListOf(new String[]{"pm", "list", "packages"});
        if (args.hasFlag("system")) {
            cmd.add("-s");
        }
        if (args.hasFlag("third-party", "3")) {
            cmd.add("-3");
        }
        if (args.hasFlag("disabled")) {
            cmd.add("-d");
        }
        String it = args.get("user");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
        }
        String it2 = args.get("filter");
        if (it2 != null) {
            cmd.add(it2);
        }
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        List<String> pkgs = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(r.getStdout()), new Function1() { // from class: com.openminis.app.sandbox.offload.ShizukuOffloadHandler$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return ShizukuOffloadHandler.packageList$lambda$2((String) obj);
            }
        }), new Function1() { // from class: com.openminis.app.sandbox.offload.ShizukuOffloadHandler$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShizukuOffloadHandler.packageList$lambda$3((String) obj));
            }
        }));
        if (!Intrinsics.areEqual(args.get("format"), "json")) {
            if (Intrinsics.areEqual(args.get("format"), "csv")) {
                String csv = "packageName\n" + CollectionsKt.joinToString$default(pkgs, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                return ok(csv + "\n");
            }
            return ok(CollectionsKt.joinToString$default(pkgs, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + (pkgs.isEmpty() ? "" : "\n"));
        }
        JSONArray arr = new JSONArray();
        for (String p : pkgs) {
            arr.put(new JSONObject().put("packageName", p));
        }
        return okEnvelope(arr, args);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String packageList$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.removePrefix(it, "package:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean packageList$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    private final NativeOffloadResult packageInfo(String pkg, OffloadArgs args) throws JSONException {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "package info <packageName>", args);
        }
        Collection cmd = CollectionsKt.mutableListOf(new String[]{"dumpsys", "package", pkg});
        Collection $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 10000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("PACKAGE_NOT_FOUND", r.getCombined(), args);
        }
        JSONObject d = parseDumpsysPackage(r.getStdout(), pkg);
        return okEnvelope(d, args);
    }

    private final NativeOffloadResult packageInstall(String apk, OffloadArgs args) throws JSONException {
        String str = apk;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "package install <apkPath>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"pm", "install"});
        args.hasFlag("replace", "r");
        cmd.add("-r");
        if (args.hasFlag("downgrade")) {
            cmd.add("-d");
        }
        if (args.hasFlag("grant-permissions")) {
            cmd.add("-g");
        }
        String it = args.get("user");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
        }
        cmd.add(apk);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : ShellTimeoutPolicy.QUICK_TIMEOUT_MS);
        if (r.getExitCode() == 0 && StringsKt.contains$default(r.getStdout(), "Success", false, 2, (Object) null)) {
            JSONObject jSONObjectPut = new JSONObject().put("installed", apk);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return okEnvelope(jSONObjectPut, args);
        }
        String combined = r.getCombined();
        if (StringsKt.isBlank(combined)) {
            combined = "install failed";
        }
        return errEnvelope("OPERATION_FAILED", combined, args);
    }

    private final NativeOffloadResult packageUninstall(String pkg, OffloadArgs args) throws JSONException {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "package uninstall <packageName>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"pm", "uninstall"});
        if (args.hasFlag("keep-data", "k")) {
            cmd.add("-k");
        }
        String it = args.get("user");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
        }
        cmd.add(pkg);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 30000L);
        if (r.getExitCode() == 0 && StringsKt.contains$default(r.getStdout(), "Success", false, 2, (Object) null)) {
            JSONObject jSONObjectPut = new JSONObject().put("uninstalled", pkg);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return okEnvelope(jSONObjectPut, args);
        }
        String combined = r.getCombined();
        if (StringsKt.isBlank(combined)) {
            combined = "uninstall failed";
        }
        return errEnvelope("OPERATION_FAILED", combined, args);
    }

    private final NativeOffloadResult packageEnableDisable(String pkg, OffloadArgs args, boolean enable) throws JSONException {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "package " + (enable ? "enable" : "disable") + " <packageName>", args);
        }
        String verb = enable ? "enable" : "disable-user";
        List cmd = CollectionsKt.mutableListOf(new String[]{"pm", verb});
        String it = args.get("user");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
        }
        cmd.add(pkg);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("package", pkg).put("state", enable ? "enabled" : "disabled");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult packageClear(String pkg, OffloadArgs args) throws JSONException {
        List cmd;
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "package clear <packageName>", args);
        }
        if (args.hasFlag("cache-only")) {
            cmd = CollectionsKt.mutableListOf(new String[]{"pm", "trim-caches", "1G"});
        } else {
            cmd = CollectionsKt.mutableListOf(new String[]{"pm", "clear"});
            String it = args.get("user");
            if (it != null) {
                cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
            }
            cmd.add(pkg);
        }
        Collection $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 15000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("cleared", pkg);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult packagePath(String pkg, OffloadArgs args) {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "package path <packageName>", args);
        }
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"pm", "path", pkg}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("PACKAGE_NOT_FOUND", r.getCombined(), args);
        }
        List paths = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(r.getStdout()), new Function1() { // from class: com.openminis.app.sandbox.offload.ShizukuOffloadHandler$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ShizukuOffloadHandler.packagePath$lambda$11((String) obj);
            }
        }), new Function1() { // from class: com.openminis.app.sandbox.offload.ShizukuOffloadHandler$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShizukuOffloadHandler.packagePath$lambda$12((String) obj));
            }
        }));
        return Intrinsics.areEqual(args.get("format"), "json") ? okEnvelope(new JSONArray((Collection) paths), args) : ok(CollectionsKt.joinToString$default(paths, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String packagePath$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.removePrefix(it, "package:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean packagePath$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r0.equals("--help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r0.equals("help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        if (r0.equals("-h") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.PERMISSION_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handlePermission(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(PERMISSION_HELP);
        }
        switch (sub.hashCode()) {
            case -1411058447:
                if (sub.equals("appops")) {
                    return permissionAppops(CollectionsKt.drop(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "permission: unknown subcommand '" + sub + "'\npermission — runtime + AppOps permissions.\n\nUsage:\n  android-shizuku-cli permission list <pkg> [--granted|--denied|--dangerous]\n  android-shizuku-cli permission grant <pkg> <permission>\n  android-shizuku-cli permission revoke <pkg> <permission>\n  android-shizuku-cli permission appops <pkg> <op> <allow|deny|ignore|default>\n");
            case -934343034:
                if (sub.equals("revoke")) {
                    return permissionGrantRevoke((String) CollectionsKt.getOrNull(args.getPositional(), 1), (String) CollectionsKt.getOrNull(args.getPositional(), 2), args, false);
                }
                return new NativeOffloadResult(2, "permission: unknown subcommand '" + sub + "'\npermission — runtime + AppOps permissions.\n\nUsage:\n  android-shizuku-cli permission list <pkg> [--granted|--denied|--dangerous]\n  android-shizuku-cli permission grant <pkg> <permission>\n  android-shizuku-cli permission revoke <pkg> <permission>\n  android-shizuku-cli permission appops <pkg> <op> <allow|deny|ignore|default>\n");
            case 1499:
                break;
            case 3198785:
                break;
            case 3322014:
                if (sub.equals("list")) {
                    return permissionList((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "permission: unknown subcommand '" + sub + "'\npermission — runtime + AppOps permissions.\n\nUsage:\n  android-shizuku-cli permission list <pkg> [--granted|--denied|--dangerous]\n  android-shizuku-cli permission grant <pkg> <permission>\n  android-shizuku-cli permission revoke <pkg> <permission>\n  android-shizuku-cli permission appops <pkg> <op> <allow|deny|ignore|default>\n");
            case 98615580:
                if (sub.equals("grant")) {
                    return permissionGrantRevoke((String) CollectionsKt.getOrNull(args.getPositional(), 1), (String) CollectionsKt.getOrNull(args.getPositional(), 2), args, true);
                }
                return new NativeOffloadResult(2, "permission: unknown subcommand '" + sub + "'\npermission — runtime + AppOps permissions.\n\nUsage:\n  android-shizuku-cli permission list <pkg> [--granted|--denied|--dangerous]\n  android-shizuku-cli permission grant <pkg> <permission>\n  android-shizuku-cli permission revoke <pkg> <permission>\n  android-shizuku-cli permission appops <pkg> <op> <allow|deny|ignore|default>\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "permission: unknown subcommand '" + sub + "'\npermission — runtime + AppOps permissions.\n\nUsage:\n  android-shizuku-cli permission list <pkg> [--granted|--denied|--dangerous]\n  android-shizuku-cli permission grant <pkg> <permission>\n  android-shizuku-cli permission revoke <pkg> <permission>\n  android-shizuku-cli permission appops <pkg> <op> <allow|deny|ignore|default>\n");
        }
    }

    private final NativeOffloadResult permissionList(String pkg, OffloadArgs args) {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "permission list <packageName>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"dumpsys", "package", pkg});
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 10000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("PACKAGE_NOT_FOUND", r.getCombined(), args);
        }
        List<PermInfo> dumpsysPermissions = parseDumpsysPermissions(r.getStdout());
        boolean onlyGranted = args.hasFlag("granted");
        boolean onlyDenied = args.hasFlag("denied");
        boolean onlyDangerous = args.hasFlag("dangerous");
        List<PermInfo> $this$filter$iv = dumpsysPermissions;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PermInfo p = (PermInfo) element$iv$iv;
            if ((!onlyGranted || p.getGranted()) && !(onlyDenied && p.getGranted()) && (!onlyDangerous || p.getDangerous())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<PermInfo> filtered = (List) destination$iv$iv;
        if (!Intrinsics.areEqual(args.get("format"), "json")) {
            String text = CollectionsKt.joinToString$default(filtered, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.sandbox.offload.ShizukuOffloadHandler$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return ShizukuOffloadHandler.permissionList$lambda$14((ShizukuOffloadHandler.PermInfo) obj);
                }
            }, 30, (Object) null);
            return ok(text + (text.length() > 0 ? "\n" : ""));
        }
        JSONArray arr = new JSONArray();
        for (PermInfo p2 : filtered) {
            arr.put(new JSONObject().put("name", p2.getName()).put("granted", p2.getGranted()).put("dangerous", p2.getDangerous()));
            cmd = cmd;
        }
        return okEnvelope(arr, args);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence permissionList$lambda$14(PermInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it.getGranted() ? "✓" : "✗") + " " + it.getName();
    }

    private final NativeOffloadResult permissionGrantRevoke(String pkg, String perm, OffloadArgs args, boolean grant) throws JSONException {
        String str = pkg;
        if (!(str == null || StringsKt.isBlank(str))) {
            String str2 = perm;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                String[] strArr = new String[2];
                strArr[0] = "pm";
                strArr[1] = grant ? "grant" : "revoke";
                List cmd = CollectionsKt.mutableListOf(strArr);
                String it = args.get("user");
                if (it != null) {
                    cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
                }
                cmd.add(pkg);
                cmd.add(perm);
                List $this$toTypedArray$iv = cmd;
                ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
                if (r.getExitCode() != 0) {
                    return errEnvelope("OPERATION_FAILED", failMessage(r), args);
                }
                JSONObject jSONObjectPut = new JSONObject().put("package", pkg).put("permission", perm).put("granted", grant);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return okEnvelope(jSONObjectPut, args);
            }
        }
        return errEnvelope("INVALID_ARGS", "permission " + (grant ? "grant" : "revoke") + " <pkg> <permission>", args);
    }

    private final NativeOffloadResult permissionAppops(List<String> pos, OffloadArgs args) throws JSONException {
        if (pos.size() < 3) {
            return errEnvelope("INVALID_ARGS", "permission appops <pkg> <op> <mode>", args);
        }
        Triple triple = new Triple(pos.get(0), pos.get(1), pos.get(2));
        String pkg = (String) triple.component1();
        String op = (String) triple.component2();
        String mode = (String) triple.component3();
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"appops", "set", pkg, op, mode}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("package", pkg).put("op", op).put("mode", mode);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r0.equals("--help") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r0.equals("help") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (r0.equals("-h") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.ACTIVITY_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleActivity(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(ACTIVITY_HELP);
        }
        switch (sub.hashCode()) {
            case -1618876223:
                if (sub.equals("broadcast")) {
                    return activityBroadcast((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "activity: unknown subcommand '" + sub + "'\nactivity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n");
            case 1499:
                break;
            case 115029:
                if (sub.equals("top")) {
                    return activityTop(args);
                }
                return new NativeOffloadResult(2, "activity: unknown subcommand '" + sub + "'\nactivity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n");
            case 3198785:
                break;
            case 3291998:
                if (sub.equals("kill")) {
                    return activityKill((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "activity: unknown subcommand '" + sub + "'\nactivity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n");
            case 88586660:
                if (sub.equals("force-stop")) {
                    return activityForceStop((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "activity: unknown subcommand '" + sub + "'\nactivity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n");
            case 109757538:
                if (sub.equals("start")) {
                    return activityStart(args);
                }
                return new NativeOffloadResult(2, "activity: unknown subcommand '" + sub + "'\nactivity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "activity: unknown subcommand '" + sub + "'\nactivity — Activity / process management.\n\nUsage:\n  android-shizuku-cli activity start [-p pkg] [-c component] [-a action] [-d uri]\n                               [--extra-string k=v;k=v] [--extra-int k=v]\n  android-shizuku-cli activity force-stop <pkg>\n  android-shizuku-cli activity kill <pkg>\n  android-shizuku-cli activity broadcast <action> [--package pkg]\n  android-shizuku-cli activity top\n");
        }
    }

    private final NativeOffloadResult activityStart(OffloadArgs args) throws JSONException {
        List cmd = CollectionsKt.mutableListOf(new String[]{"am", "start", "-W"});
        String it = args.get("action", "a");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"-a", it}));
        }
        String it2 = args.get("data", "d");
        if (it2 != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"-d", it2}));
        }
        String it3 = args.get("package", "p");
        if (it3 != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"-p", it3}));
        }
        String it4 = args.get("component", "c");
        if (it4 != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"-n", it4}));
        }
        String it5 = args.get("user");
        if (it5 != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it5}));
        }
        for (Pair<String, String> pair : extras(args, "extra-string")) {
            String k = (String) pair.component1();
            String v = (String) pair.component2();
            cmd.addAll(CollectionsKt.listOf(new String[]{"--es", k, v}));
        }
        for (Pair<String, String> pair2 : extras(args, "extra-int")) {
            String k2 = (String) pair2.component1();
            String v2 = (String) pair2.component2();
            cmd.addAll(CollectionsKt.listOf(new String[]{"--ei", k2, v2}));
        }
        for (Pair<String, String> pair3 : extras(args, "extra-bool")) {
            String k3 = (String) pair3.component1();
            String v3 = (String) pair3.component2();
            cmd.addAll(CollectionsKt.listOf(new String[]{"--ez", k3, v3}));
        }
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 15000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("status", "started").put("output", r.getStdout());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult activityForceStop(String pkg, OffloadArgs args) throws JSONException {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "activity force-stop <pkg>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"am", "force-stop"});
        String it = args.get("user");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it}));
        }
        cmd.add(pkg);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() == 0) {
            JSONObject jSONObjectPut = new JSONObject().put("stopped", pkg);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return okEnvelope(jSONObjectPut, args);
        }
        return errEnvelope("OPERATION_FAILED", failMessage(r), args);
    }

    private final NativeOffloadResult activityKill(String pkg, OffloadArgs args) throws JSONException {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "activity kill <pkg>", args);
        }
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"am", "kill", pkg}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("killed", pkg);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult activityBroadcast(String action, OffloadArgs args) throws JSONException {
        String str = action;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "activity broadcast <action>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"am", "broadcast", "-a", action});
        String it = args.get("package");
        if (it != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"-p", it}));
        }
        String it2 = args.get("component");
        if (it2 != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"-n", it2}));
        }
        String it3 = args.get("user");
        if (it3 != null) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"--user", it3}));
        }
        for (Pair<String, String> pair : extras(args, "extra-string")) {
            String k = (String) pair.component1();
            String v = (String) pair.component2();
            cmd.addAll(CollectionsKt.listOf(new String[]{"--es", k, v}));
        }
        for (Pair<String, String> pair2 : extras(args, "extra-int")) {
            String k2 = (String) pair2.component1();
            String v2 = (String) pair2.component2();
            cmd.addAll(CollectionsKt.listOf(new String[]{"--ei", k2, v2}));
        }
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() == 0) {
            JSONObject jSONObjectPut = new JSONObject().put("broadcast", action).put("output", r.getStdout());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return okEnvelope(jSONObjectPut, args);
        }
        return errEnvelope("OPERATION_FAILED", failMessage(r), args);
    }

    private final NativeOffloadResult activityTop(OffloadArgs args) {
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "activity", "activities"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 6000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        Regex regex = new Regex("topResumedActivity=ActivityRecord\\{[^ ]+ \\d+ ([^/]+)/([^ ]+)");
        MatchResult m = Regex.find$default(regex, r.getStdout(), 0, 2, (Object) null);
        JSONObject obj = m != null ? new JSONObject().put("packageName", m.getGroupValues().get(1)).put("activityName", m.getGroupValues().get(2)) : new JSONObject().put("packageName", "unknown").put("activityName", "unknown");
        Intrinsics.checkNotNull(obj);
        return okEnvelope(obj, args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r0.equals("--help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0.equals("help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r0.equals("-h") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.DISPLAY_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleDisplay(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(DISPLAY_HELP);
        }
        switch (sub.hashCode()) {
            case 1499:
                break;
            case 113762:
                if (sub.equals("set")) {
                    return displaySet(args);
                }
                return new NativeOffloadResult(2, "display: unknown subcommand '" + sub + "'\ndisplay — display & resolution.\n\nUsage:\n  android-shizuku-cli display list\n  android-shizuku-cli display set [--width N] [--height N] [--density DPI]\n  android-shizuku-cli display reset\n");
            case 3198785:
                break;
            case 3322014:
                if (sub.equals("list")) {
                    return displayList(args);
                }
                return new NativeOffloadResult(2, "display: unknown subcommand '" + sub + "'\ndisplay — display & resolution.\n\nUsage:\n  android-shizuku-cli display list\n  android-shizuku-cli display set [--width N] [--height N] [--density DPI]\n  android-shizuku-cli display reset\n");
            case 108404047:
                if (sub.equals("reset")) {
                    return displayReset(args);
                }
                return new NativeOffloadResult(2, "display: unknown subcommand '" + sub + "'\ndisplay — display & resolution.\n\nUsage:\n  android-shizuku-cli display list\n  android-shizuku-cli display set [--width N] [--height N] [--density DPI]\n  android-shizuku-cli display reset\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "display: unknown subcommand '" + sub + "'\ndisplay — display & resolution.\n\nUsage:\n  android-shizuku-cli display list\n  android-shizuku-cli display set [--width N] [--height N] [--density DPI]\n  android-shizuku-cli display reset\n");
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:56:0x012b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x014d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Multi-variable type inference failed */
    private final NativeOffloadResult displayList(OffloadArgs args) throws JSONException {
        Integer intOrNull;
        int iIntValue;
        int iIntValue2;
        double dDoubleValue;
        int iIntValue3;
        List groupValues;
        List groupValues2;
        String str;
        List groupValues3;
        String str2;
        List groupValues4;
        String str3;
        List groupValues5;
        String str4;
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        ShizukuManager.ProcessResult processResultRunProcess = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "display"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 6000L);
        if (processResultRunProcess.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(processResultRunProcess), args);
        }
        JSONArray jSONArray = new JSONArray();
        Integer num = null;
        Iterator it = Regex.findAll$default(new Regex("DisplayDeviceInfo\\{\"[^\"]*\"[^}]*\\}"), processResultRunProcess.getStdout(), 0, 2, (Object) null).iterator();
        while (it.hasNext()) {
            String value = ((MatchResult) it.next()).getValue();
            MatchResult matchResultFind$default = Regex.find$default(new Regex("(\\d+) x (\\d+)"), value, i2, i, num);
            Integer intOrNull2 = (matchResultFind$default == null || (groupValues5 = matchResultFind$default.getGroupValues()) == null || (str4 = (String) groupValues5.get(i3)) == null) ? num : StringsKt.toIntOrNull(str4);
            MatchResult matchResultFind$default2 = Regex.find$default(new Regex("(\\d+) x (\\d+)"), value, i2, i, num);
            Integer intOrNull3 = (matchResultFind$default2 == null || (groupValues4 = matchResultFind$default2.getGroupValues()) == null || (str3 = (String) groupValues4.get(i)) == null) ? num : StringsKt.toIntOrNull(str3);
            MatchResult matchResultFind$default3 = Regex.find$default(new Regex("density (\\d+)"), value, i2, i, num);
            Integer intOrNull4 = (matchResultFind$default3 == null || (groupValues3 = matchResultFind$default3.getGroupValues()) == null || (str2 = (String) groupValues3.get(i3)) == null) ? num : StringsKt.toIntOrNull(str2);
            MatchResult matchResultFind$default4 = Regex.find$default(new Regex("(\\d+(?:\\.\\d+)?) fps"), value, i2, i, num);
            Double doubleOrNull = (matchResultFind$default4 == null || (groupValues2 = matchResultFind$default4.getGroupValues()) == null || (str = (String) groupValues2.get(1)) == null) ? num : StringsKt.toDoubleOrNull(str);
            ShizukuManager.ProcessResult processResult = processResultRunProcess;
            MatchResult matchResultFind$default5 = Regex.find$default(new Regex("rotation (\\d+)"), value, i2, i, (Object) null);
            if (matchResultFind$default5 != null && (groupValues = matchResultFind$default5.getGroupValues()) != null) {
                String str5 = (String) groupValues.get(1);
                if (str5 != null) {
                    intOrNull = StringsKt.toIntOrNull(str5);
                }
                JSONObject jSONObject = new JSONObject();
                if (intOrNull2 != null) {
                    iIntValue = intOrNull2.intValue();
                } else {
                    iIntValue = -1;
                }
                JSONObject jSONObjectPut = jSONObject.put("width", iIntValue);
                if (intOrNull3 != null) {
                    iIntValue2 = intOrNull3.intValue();
                } else {
                    iIntValue2 = -1;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("height", iIntValue2).put("density", intOrNull4 != null ? intOrNull4.intValue() : -1);
                if (doubleOrNull != 0) {
                    dDoubleValue = doubleOrNull.doubleValue();
                } else {
                    dDoubleValue = -1.0d;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("refreshRate", dDoubleValue);
                if (intOrNull != null) {
                    iIntValue3 = intOrNull.intValue();
                } else {
                    iIntValue3 = 0;
                }
                jSONArray.put(jSONObjectPut3.put("rotation", iIntValue3));
                processResultRunProcess = processResult;
                num = null;
                i = 2;
                i2 = 0;
                i3 = 1;
            }
            intOrNull = null;
            JSONObject jSONObject2 = new JSONObject();
            if (intOrNull2 != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = -1;
            }
            JSONObject jSONObjectPut4 = jSONObject2.put("width", iIntValue);
            if (intOrNull3 != null) {
                iIntValue2 = intOrNull3.intValue();
            } else {
                iIntValue2 = -1;
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("height", iIntValue2).put("density", intOrNull4 != null ? intOrNull4.intValue() : -1);
            if (doubleOrNull != 0) {
                dDoubleValue = doubleOrNull.doubleValue();
            } else {
                dDoubleValue = -1.0d;
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("refreshRate", dDoubleValue);
            if (intOrNull != null) {
                iIntValue3 = intOrNull.intValue();
            } else {
                iIntValue3 = 0;
            }
            jSONArray.put(jSONObjectPut6.put("rotation", iIntValue3));
            processResultRunProcess = processResult;
            num = null;
            i = 2;
            i2 = 0;
            i3 = 1;
        }
        return okEnvelope(jSONArray, args);
    }

    private final NativeOffloadResult displaySet(OffloadArgs args) throws JSONException {
        boolean ok = true;
        JSONObject results = new JSONObject();
        Integer num = args.getInt("density");
        if (num != null) {
            int it = num.intValue();
            ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"wm", "density", String.valueOf(it)}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            results.put("density", r.getExitCode() == 0);
            ok = r.getExitCode() == 0;
        }
        Integer w = args.getInt("width");
        Integer h = args.getInt("height");
        if (w != null && h != null) {
            ShizukuManager.ProcessResult r2 = ShizukuManager.INSTANCE.runProcess(new String[]{"wm", "size", w + "x" + h}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            results.put("size", r2.getExitCode() == 0);
            ok = ok && r2.getExitCode() == 0;
        }
        return ok ? okEnvelope(results, args) : errEnvelope("OPERATION_FAILED", "one or more `wm` calls failed: " + results, args);
    }

    private final NativeOffloadResult displayReset(OffloadArgs args) throws JSONException {
        ShizukuManager.ProcessResult r1 = ShizukuManager.INSTANCE.runProcess(new String[]{"wm", "size", "reset"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        ShizukuManager.ProcessResult r2 = ShizukuManager.INSTANCE.runProcess(new String[]{"wm", "density", "reset"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r1.getExitCode() == 0 && r2.getExitCode() == 0) {
            JSONObject jSONObjectPut = new JSONObject().put("reset", true);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return okEnvelope(jSONObjectPut, args);
        }
        return errEnvelope("OPERATION_FAILED", "size:" + r1.getCombined() + " density:" + r2.getCombined(), args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r0.equals("--help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r0.equals("help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (r0.equals("-h") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.SETTINGS_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleSettings(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(SETTINGS_HELP);
        }
        String ns = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        switch (sub.hashCode()) {
            case -1335458389:
                if (sub.equals("delete")) {
                    return settingsDelete(ns, (String) CollectionsKt.getOrNull(args.getPositional(), 2), args);
                }
                return new NativeOffloadResult(2, "settings: unknown subcommand '" + sub + "'\nsettings — system Settings DB.\n\nUsage:\n  android-shizuku-cli settings get <global|secure|system> <key>\n  android-shizuku-cli settings set <ns> <key> <value>\n  android-shizuku-cli settings delete <ns> <key>\n  android-shizuku-cli settings list <ns> [--filter X]\n");
            case 1499:
                break;
            case 102230:
                if (sub.equals("get")) {
                    return settingsGet(ns, (String) CollectionsKt.getOrNull(args.getPositional(), 2), args);
                }
                return new NativeOffloadResult(2, "settings: unknown subcommand '" + sub + "'\nsettings — system Settings DB.\n\nUsage:\n  android-shizuku-cli settings get <global|secure|system> <key>\n  android-shizuku-cli settings set <ns> <key> <value>\n  android-shizuku-cli settings delete <ns> <key>\n  android-shizuku-cli settings list <ns> [--filter X]\n");
            case 113762:
                if (sub.equals("set")) {
                    return settingsSet(ns, (String) CollectionsKt.getOrNull(args.getPositional(), 2), (String) CollectionsKt.getOrNull(args.getPositional(), 3), args);
                }
                return new NativeOffloadResult(2, "settings: unknown subcommand '" + sub + "'\nsettings — system Settings DB.\n\nUsage:\n  android-shizuku-cli settings get <global|secure|system> <key>\n  android-shizuku-cli settings set <ns> <key> <value>\n  android-shizuku-cli settings delete <ns> <key>\n  android-shizuku-cli settings list <ns> [--filter X]\n");
            case 3198785:
                break;
            case 3322014:
                if (sub.equals("list")) {
                    return settingsList(ns, args);
                }
                return new NativeOffloadResult(2, "settings: unknown subcommand '" + sub + "'\nsettings — system Settings DB.\n\nUsage:\n  android-shizuku-cli settings get <global|secure|system> <key>\n  android-shizuku-cli settings set <ns> <key> <value>\n  android-shizuku-cli settings delete <ns> <key>\n  android-shizuku-cli settings list <ns> [--filter X]\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "settings: unknown subcommand '" + sub + "'\nsettings — system Settings DB.\n\nUsage:\n  android-shizuku-cli settings get <global|secure|system> <key>\n  android-shizuku-cli settings set <ns> <key> <value>\n  android-shizuku-cli settings delete <ns> <key>\n  android-shizuku-cli settings list <ns> [--filter X]\n");
        }
    }

    private final boolean validNs(String ns) {
        return CollectionsKt.contains(CollectionsKt.listOf(new String[]{"global", "secure", "system"}), ns);
    }

    private final NativeOffloadResult settingsGet(String ns, String key, OffloadArgs args) throws JSONException {
        String str;
        if (validNs(ns)) {
            String str2 = key;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
                Intrinsics.checkNotNull(ns);
                ShizukuManager.ProcessResult r = shizukuManager.runProcess(new String[]{"settings", "get", ns, key}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
                if (r.getExitCode() == 0) {
                    JSONObject jSONObjectPut = new JSONObject().put("key", key).put("value", StringsKt.trim(r.getStdout()).toString());
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return okEnvelope(jSONObjectPut, args);
                }
                String combined = r.getCombined();
                if (StringsKt.isBlank(combined)) {
                    switch (r.getExitCode()) {
                        case 1:
                            str = "settings " + ns + " key='" + key + "' does not exist or is not readable (exitCode=1). Try `android-shizuku-cli settings list " + ns + "` to see available keys.";
                            break;
                        case ConfigOffloadHandler.EXIT_TIMEOUT /* 124 */:
                            str = "settings get " + ns + " " + key + " timed out (exitCode=124); raise --timeout-ms or check Shizuku service health.";
                            break;
                        case 143:
                            str = "settings get " + ns + " " + key + " was killed mid-flight (SIGTERM/exitCode=143); the privileged process was destroyed before it could finish.";
                            break;
                        default:
                            str = "settings get " + ns + " " + key + " failed (exitCode=" + r.getExitCode() + ")";
                            break;
                    }
                    combined = str;
                }
                String hint = combined;
                return errEnvelope("OPERATION_FAILED", hint, args);
            }
        }
        return errEnvelope("INVALID_ARGS", "settings get <global|secure|system> <key>", args);
    }

    private final NativeOffloadResult settingsSet(String ns, String key, String value, OffloadArgs args) throws JSONException {
        if (validNs(ns)) {
            String str = key;
            if (!(str == null || StringsKt.isBlank(str)) && value != null) {
                ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
                Intrinsics.checkNotNull(ns);
                ShizukuManager.ProcessResult r = shizukuManager.runProcess(new String[]{"settings", "put", ns, key, value}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
                if (r.getExitCode() == 0) {
                    JSONObject jSONObjectPut = new JSONObject().put("key", key).put("value", value);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    return okEnvelope(jSONObjectPut, args);
                }
                String combined = r.getCombined();
                if (StringsKt.isBlank(combined)) {
                    combined = "settings put " + ns + " " + key + " failed (exitCode=" + r.getExitCode() + ")";
                }
                return errEnvelope("OPERATION_FAILED", combined, args);
            }
        }
        return errEnvelope("INVALID_ARGS", "settings set <ns> <key> <value>", args);
    }

    private final NativeOffloadResult settingsDelete(String ns, String key, OffloadArgs args) throws JSONException {
        if (validNs(ns)) {
            String str = key;
            if (!(str == null || StringsKt.isBlank(str))) {
                ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
                Intrinsics.checkNotNull(ns);
                ShizukuManager.ProcessResult r = shizukuManager.runProcess(new String[]{"settings", "delete", ns, key}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
                if (r.getExitCode() != 0) {
                    return errEnvelope("OPERATION_FAILED", failMessage(r, "settings delete " + ns + " " + key), args);
                }
                JSONObject jSONObjectPut = new JSONObject().put("deleted", key);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return okEnvelope(jSONObjectPut, args);
            }
        }
        return errEnvelope("INVALID_ARGS", "settings delete <ns> <key>", args);
    }

    private final NativeOffloadResult settingsList(String ns, OffloadArgs args) throws JSONException {
        if (!validNs(ns)) {
            return errEnvelope("INVALID_ARGS", "settings list <global|secure|system>", args);
        }
        ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
        Intrinsics.checkNotNull(ns);
        ShizukuManager.ProcessResult r = shizukuManager.runProcess(new String[]{"settings", "list", ns}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 8000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r, "settings list " + ns), args);
        }
        String filter = args.get("filter");
        JSONObject obj = new JSONObject();
        for (String line : StringsKt.lineSequence(r.getStdout())) {
            int eq = StringsKt.indexOf$default(line, '=', 0, false, 6, (Object) null);
            if (eq > 0) {
                String k = line.substring(0, eq);
                Intrinsics.checkNotNullExpressionValue(k, "substring(...)");
                String v = line.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(v, "substring(...)");
                if (filter == null || StringsKt.contains$default(k, filter, false, 2, (Object) null)) {
                    obj.put(k, v);
                }
            }
        }
        return okEnvelope(obj, args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r0.equals("--help") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r0.equals("help") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (r0.equals("-h") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.USER_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleUser(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(USER_HELP);
        }
        switch (sub.hashCode()) {
            case -1352294148:
                if (sub.equals("create")) {
                    return userCreate((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
            case -934610812:
                if (sub.equals("remove")) {
                    return userRemove((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
            case -889473228:
                if (sub.equals("switch")) {
                    return userSwitch((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
            case 1499:
                break;
            case 3198785:
                break;
            case 3322014:
                if (sub.equals("list")) {
                    return userList(args);
                }
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
            case 3540994:
                if (sub.equals("stop")) {
                    return userStartStop((String) CollectionsKt.getOrNull(args.getPositional(), 1), args, false);
                }
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
            case 109757538:
                if (sub.equals("start")) {
                    return userStartStop((String) CollectionsKt.getOrNull(args.getPositional(), 1), args, true);
                }
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "user: unknown subcommand '" + sub + "'\nuser — multi-user management.\n\nUsage:\n  android-shizuku-cli user list\n  android-shizuku-cli user create <name> [--managed-profile|--guest]\n  android-shizuku-cli user remove <userId>\n  android-shizuku-cli user switch <userId>\n  android-shizuku-cli user start <userId>\n  android-shizuku-cli user stop <userId>\n");
        }
    }

    private final NativeOffloadResult userList(OffloadArgs args) {
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"pm", "list", "users"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONArray users = new JSONArray();
        Regex regex = new Regex("UserInfo\\{(\\d+):([^:}]*):([\\da-fA-Fx]+)\\}\\s*(running)?");
        for (MatchResult m : Regex.findAll$default(regex, r.getStdout(), 0, 2, (Object) null)) {
            JSONObject jSONObject = new JSONObject();
            Integer intOrNull = StringsKt.toIntOrNull((String) m.getGroupValues().get(1));
            users.put(jSONObject.put("userId", intOrNull != null ? intOrNull.intValue() : -1).put("name", m.getGroupValues().get(2)).put("flags", m.getGroupValues().get(3)).put("isRunning", Intrinsics.areEqual(m.getGroupValues().get(4), "running")));
        }
        return okEnvelope(users, args);
    }

    private final NativeOffloadResult userCreate(String name, OffloadArgs args) throws JSONException {
        String str = name;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "user create <name>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"pm", "create-user"});
        if (args.hasFlag("managed-profile")) {
            cmd.add("--profileOf");
        }
        if (args.hasFlag("guest")) {
            cmd.add("--guest");
        }
        cmd.add(name);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("created", StringsKt.trim(r.getStdout()).toString());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult userRemove(String id, OffloadArgs args) throws JSONException {
        String str = id;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "user remove <userId>", args);
        }
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"pm", "remove-user", id}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("removed", id);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult userSwitch(String id, OffloadArgs args) throws JSONException {
        String str = id;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "user switch <userId>", args);
        }
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"am", "switch-user", id}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("switched", id);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult userStartStop(String id, OffloadArgs args, boolean start) throws JSONException {
        String str = id;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "user " + (start ? "start" : "stop") + " <userId>", args);
        }
        ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
        String[] strArr = new String[3];
        strArr[0] = "am";
        strArr[1] = start ? "start-user" : "stop-user";
        strArr[2] = id;
        ShizukuManager.ProcessResult r = shizukuManager.runProcess(strArr, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put(start ? "started" : "stopped", id);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r0.equals("--help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r0.equals("help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r0.equals("-h") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.NETWORK_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleNetwork(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(NETWORK_HELP);
        }
        switch (sub.hashCode()) {
            case -336545092:
                if (sub.equals("restrict")) {
                    return networkRestrict((String) CollectionsKt.getOrNull(args.getPositional(), 1), args, true);
                }
                return new NativeOffloadResult(2, "network: unknown subcommand '" + sub + "'\nnetwork — net policy & stats.\n\nUsage:\n  android-shizuku-cli network restrict <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network allow <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network stats <pkg>\n");
            case 1499:
                break;
            case 3198785:
                break;
            case 92906313:
                if (sub.equals("allow")) {
                    return networkRestrict((String) CollectionsKt.getOrNull(args.getPositional(), 1), args, false);
                }
                return new NativeOffloadResult(2, "network: unknown subcommand '" + sub + "'\nnetwork — net policy & stats.\n\nUsage:\n  android-shizuku-cli network restrict <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network allow <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network stats <pkg>\n");
            case 109757599:
                if (sub.equals("stats")) {
                    return networkStats((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "network: unknown subcommand '" + sub + "'\nnetwork — net policy & stats.\n\nUsage:\n  android-shizuku-cli network restrict <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network allow <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network stats <pkg>\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "network: unknown subcommand '" + sub + "'\nnetwork — net policy & stats.\n\nUsage:\n  android-shizuku-cli network restrict <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network allow <pkg> [--background|--wifi|--data|--all]\n  android-shizuku-cli network stats <pkg>\n");
        }
    }

    private final NativeOffloadResult networkRestrict(String pkg, OffloadArgs args, boolean restrict) throws JSONException {
        String mode;
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            mode = restrict ? "restrict" : "allow";
            return errEnvelope("INVALID_ARGS", "network " + mode + " <pkg>", args);
        }
        JSONObject results = new JSONObject();
        boolean all = args.hasFlag("all");
        if (args.hasFlag("background") || all) {
            mode = restrict ? "ignore" : "allow";
            ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"appops", "set", pkg, "RUN_ANY_IN_BACKGROUND", mode}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            results.put("background", r.getExitCode() == 0);
        }
        if (args.hasFlag("wifi") || all) {
            ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
            String[] strArr = new String[5];
            strArr[0] = "cmd";
            strArr[1] = "netpolicy";
            strArr[2] = restrict ? "add" : "remove";
            strArr[3] = "restrict-background-whitelist";
            strArr[4] = pkgUid(pkg);
            ShizukuManager.ProcessResult r2 = shizukuManager.runProcess(strArr, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            results.put("wifi", r2.getExitCode() == 0);
        }
        if (args.hasFlag("data") || all) {
            ShizukuManager shizukuManager2 = ShizukuManager.INSTANCE;
            String[] strArr2 = new String[5];
            strArr2[0] = "cmd";
            strArr2[1] = "netpolicy";
            strArr2[2] = restrict ? "add" : "remove";
            strArr2[3] = "restrict-background-blacklist";
            strArr2[4] = pkgUid(pkg);
            ShizukuManager.ProcessResult r3 = shizukuManager2.runProcess(strArr2, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            results.put("data", r3.getExitCode() == 0);
        }
        return okEnvelope(results, args);
    }

    private final NativeOffloadResult networkStats(String pkg, OffloadArgs args) throws JSONException {
        String str = pkg;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "network stats <pkg>", args);
        }
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "netstats", "detail"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 10000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        Integer intOrNull = StringsKt.toIntOrNull(pkgUid(pkg));
        int uid = intOrNull != null ? intOrNull.intValue() : -1;
        Pair<Long, Long> netstats = parseNetstats(r.getStdout(), uid);
        long rx = ((Number) netstats.component1()).longValue();
        long tx = ((Number) netstats.component2()).longValue();
        JSONObject obj = new JSONObject().put("package", pkg).put("uid", uid).put("rx_bytes", rx).put("tx_bytes", tx);
        Intrinsics.checkNotNull(obj);
        return okEnvelope(obj, args);
    }

    private final String pkgUid(String pkg) {
        List groupValues;
        String str;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "package", pkg}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 6000L);
        MatchResult m = Regex.find$default(new Regex("userId=(\\d+)"), r.getStdout(), 0, 2, (Object) null);
        return (m == null || (groupValues = m.getGroupValues()) == null || (str = (String) groupValues.get(1)) == null) ? "0" : str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r0.equals("--help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r0.equals("help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        if (r0.equals("-h") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.INPUT_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleInput(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(INPUT_HELP);
        }
        switch (sub.hashCode()) {
            case 1499:
                break;
            case 106079:
                if (sub.equals("key")) {
                    return inputKey((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "input: unknown subcommand '" + sub + "'\ninput — input simulation.\n\nUsage:\n  android-shizuku-cli input tap <x> <y>\n  android-shizuku-cli input swipe <x1> <y1> <x2> <y2> [--duration MS]\n  android-shizuku-cli input key <KEYCODE> [--long-press]\n  android-shizuku-cli input text <text>\n");
            case 114595:
                if (sub.equals("tap")) {
                    return inputTap((String) CollectionsKt.getOrNull(args.getPositional(), 1), (String) CollectionsKt.getOrNull(args.getPositional(), 2), args);
                }
                return new NativeOffloadResult(2, "input: unknown subcommand '" + sub + "'\ninput — input simulation.\n\nUsage:\n  android-shizuku-cli input tap <x> <y>\n  android-shizuku-cli input swipe <x1> <y1> <x2> <y2> [--duration MS]\n  android-shizuku-cli input key <KEYCODE> [--long-press]\n  android-shizuku-cli input text <text>\n");
            case 3198785:
                break;
            case 3556653:
                if (sub.equals("text")) {
                    return inputText(CollectionsKt.joinToString$default(CollectionsKt.drop(args.getPositional(), 1), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), args);
                }
                return new NativeOffloadResult(2, "input: unknown subcommand '" + sub + "'\ninput — input simulation.\n\nUsage:\n  android-shizuku-cli input tap <x> <y>\n  android-shizuku-cli input swipe <x1> <y1> <x2> <y2> [--duration MS]\n  android-shizuku-cli input key <KEYCODE> [--long-press]\n  android-shizuku-cli input text <text>\n");
            case 109854522:
                if (sub.equals("swipe")) {
                    return inputSwipe(CollectionsKt.drop(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "input: unknown subcommand '" + sub + "'\ninput — input simulation.\n\nUsage:\n  android-shizuku-cli input tap <x> <y>\n  android-shizuku-cli input swipe <x1> <y1> <x2> <y2> [--duration MS]\n  android-shizuku-cli input key <KEYCODE> [--long-press]\n  android-shizuku-cli input text <text>\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "input: unknown subcommand '" + sub + "'\ninput — input simulation.\n\nUsage:\n  android-shizuku-cli input tap <x> <y>\n  android-shizuku-cli input swipe <x1> <y1> <x2> <y2> [--duration MS]\n  android-shizuku-cli input key <KEYCODE> [--long-press]\n  android-shizuku-cli input text <text>\n");
        }
    }

    private final NativeOffloadResult inputTap(String x, String y, OffloadArgs args) throws JSONException {
        String str = x;
        if (!(str == null || StringsKt.isBlank(str))) {
            String str2 = y;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"input", "tap", x, y}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
                if (r.getExitCode() != 0) {
                    return errEnvelope("OPERATION_FAILED", failMessage(r), args);
                }
                JSONObject jSONObjectPut = new JSONObject().put("tap", x + "," + y);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return okEnvelope(jSONObjectPut, args);
            }
        }
        return errEnvelope("INVALID_ARGS", "input tap <x> <y>", args);
    }

    private final NativeOffloadResult inputSwipe(List<String> coords, OffloadArgs args) throws JSONException {
        if (coords.size() < 4) {
            return errEnvelope("INVALID_ARGS", "input swipe <x1> <y1> <x2> <y2>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"input", "swipe", coords.get(0), coords.get(1), coords.get(2), coords.get(3)});
        String it = args.get("duration");
        if (it != null) {
            cmd.add(it);
        }
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() == 0) {
            JSONObject jSONObjectPut = new JSONObject().put("swipe", CollectionsKt.take(coords, 4));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return okEnvelope(jSONObjectPut, args);
        }
        return errEnvelope("OPERATION_FAILED", failMessage(r), args);
    }

    private final NativeOffloadResult inputKey(String key, OffloadArgs args) throws JSONException {
        String str = key;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "input key <keycode>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"input", "keyevent"});
        if (args.hasFlag("long-press")) {
            cmd.add("--longpress");
        }
        cmd.add(key);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("key", key);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    private final NativeOffloadResult inputText(String text, OffloadArgs args) throws JSONException {
        if (StringsKt.isBlank(text)) {
            return errEnvelope("INVALID_ARGS", "input text <text>", args);
        }
        String safe = StringsKt.replace$default(StringsKt.replace$default(text, ' ', '%', false, 4, (Object) null), "'", "", false, 4, (Object) null);
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"input", "text", safe}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("text", text);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r0.equals("--help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        if (r0.equals("help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r0.equals("-h") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.NOTIFICATION_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleNotification(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(NOTIFICATION_HELP);
        }
        switch (sub.hashCode()) {
            case 1499:
                break;
            case 3198785:
                break;
            case 3322014:
                if (sub.equals("list")) {
                    return notificationList(args);
                }
                return new NativeOffloadResult(2, "notification: unknown subcommand '" + sub + "'\nnotification — system notifications.\n\nUsage:\n  android-shizuku-cli notification list [--package pkg]\n  android-shizuku-cli notification dismiss [--all|--package pkg|--id N]\n  android-shizuku-cli notification channel list <pkg>\n  android-shizuku-cli notification channel set <pkg> <channelId>\n                                         [--block|--unblock|--importance N]\n");
            case 738950403:
                if (sub.equals("channel")) {
                    return notificationChannel(CollectionsKt.drop(rest, 1), args);
                }
                return new NativeOffloadResult(2, "notification: unknown subcommand '" + sub + "'\nnotification — system notifications.\n\nUsage:\n  android-shizuku-cli notification list [--package pkg]\n  android-shizuku-cli notification dismiss [--all|--package pkg|--id N]\n  android-shizuku-cli notification channel list <pkg>\n  android-shizuku-cli notification channel set <pkg> <channelId>\n                                         [--block|--unblock|--importance N]\n");
            case 1333069025:
                break;
            case 1671672458:
                if (sub.equals("dismiss")) {
                    return notificationDismiss(args);
                }
                return new NativeOffloadResult(2, "notification: unknown subcommand '" + sub + "'\nnotification — system notifications.\n\nUsage:\n  android-shizuku-cli notification list [--package pkg]\n  android-shizuku-cli notification dismiss [--all|--package pkg|--id N]\n  android-shizuku-cli notification channel list <pkg>\n  android-shizuku-cli notification channel set <pkg> <channelId>\n                                         [--block|--unblock|--importance N]\n");
            default:
                return new NativeOffloadResult(2, "notification: unknown subcommand '" + sub + "'\nnotification — system notifications.\n\nUsage:\n  android-shizuku-cli notification list [--package pkg]\n  android-shizuku-cli notification dismiss [--all|--package pkg|--id N]\n  android-shizuku-cli notification channel list <pkg>\n  android-shizuku-cli notification channel set <pkg> <channelId>\n                                         [--block|--unblock|--importance N]\n");
        }
    }

    private final NativeOffloadResult notificationList(OffloadArgs args) throws JSONException {
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "notification", "--noredact"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 8000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONArray arr = new JSONArray();
        String pkgFilter = args.get("package");
        Regex regex = new Regex("NotificationRecord\\(.*?pkg=([^\\s]+).*?id=(\\d+).*?tag=([^\\s]+)?");
        for (MatchResult m : Regex.findAll$default(regex, r.getStdout(), 0, 2, (Object) null)) {
            String pkg = (String) m.getGroupValues().get(1);
            if (pkgFilter == null || Intrinsics.areEqual(pkg, pkgFilter)) {
                JSONObject jSONObjectPut = new JSONObject().put("packageName", pkg);
                Integer intOrNull = StringsKt.toIntOrNull((String) m.getGroupValues().get(2));
                JSONObject jSONObjectPut2 = jSONObjectPut.put("id", intOrNull != null ? intOrNull.intValue() : -1);
                CharSequence charSequence = (CharSequence) m.getGroupValues().get(3);
                if (StringsKt.isBlank(charSequence)) {
                    charSequence = null;
                }
                arr.put(jSONObjectPut2.put("tag", charSequence));
            }
        }
        return okEnvelope(arr, args);
    }

    private final NativeOffloadResult notificationDismiss(OffloadArgs args) throws JSONException {
        if (args.hasFlag("all")) {
            ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"cmd", "notification", "cancel_all"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            if (r.getExitCode() == 0) {
                JSONObject jSONObjectPut = new JSONObject().put("cancelled", "all");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return okEnvelope(jSONObjectPut, args);
            }
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        String pkg = args.get("package");
        String id = args.get("id");
        if (pkg != null) {
            ShizukuManager.ProcessResult r2 = ShizukuManager.INSTANCE.runProcess(new String[]{"cmd", "notification", "cancel", pkg}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            if (r2.getExitCode() == 0) {
                JSONObject jSONObjectPut2 = new JSONObject().put("cancelled", pkg);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                return okEnvelope(jSONObjectPut2, args);
            }
            return errEnvelope("OPERATION_FAILED", failMessage(r2), args);
        }
        if (id != null) {
            ShizukuManager.ProcessResult r3 = ShizukuManager.INSTANCE.runProcess(new String[]{"cmd", "notification", "cancel", id}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
            if (r3.getExitCode() == 0) {
                JSONObject jSONObjectPut3 = new JSONObject().put("cancelled_id", id);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                return okEnvelope(jSONObjectPut3, args);
            }
            return errEnvelope("OPERATION_FAILED", failMessage(r3), args);
        }
        return errEnvelope("INVALID_ARGS", "notification dismiss --all | --package <pkg> | --id <id>", args);
    }

    private final NativeOffloadResult notificationChannel(List<String> rest, OffloadArgs args) throws JSONException {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return errEnvelope("INVALID_ARGS", "notification channel list <pkg> | set <pkg> <channelId> [--block|--unblock|--importance N]", args);
        }
        int i = 1;
        if (Intrinsics.areEqual(sub, "list")) {
            if (((String) CollectionsKt.getOrNull(rest, 1)) != null) {
                ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "notification"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 8000L);
                if (r.getExitCode() != 0) {
                    return errEnvelope("OPERATION_FAILED", failMessage(r), args);
                }
                JSONArray arr = new JSONArray();
                Regex regex = new Regex("NotificationChannel\\{.*?id=([^,]+).*?name=([^,]+).*?importance=(\\d+)");
                for (MatchResult m : Regex.findAll$default(regex, r.getStdout(), 0, 2, (Object) null)) {
                    JSONObject jSONObjectPut = new JSONObject().put("id", m.getGroupValues().get(i)).put("name", m.getGroupValues().get(2));
                    Integer intOrNull = StringsKt.toIntOrNull((String) m.getGroupValues().get(3));
                    arr.put(jSONObjectPut.put("importance", intOrNull != null ? intOrNull.intValue() : -1));
                    i = 1;
                }
                return okEnvelope(arr, args);
            }
            return errEnvelope("INVALID_ARGS", "notification channel list <pkg>", args);
        }
        if (!Intrinsics.areEqual(sub, "set")) {
            return errEnvelope("INVALID_ARGS", "notification channel list|set", args);
        }
        String pkg = (String) CollectionsKt.getOrNull(rest, 1);
        String ch = (String) CollectionsKt.getOrNull(rest, 2);
        if (pkg == null || ch == null) {
            return errEnvelope("INVALID_ARGS", "notification channel set <pkg> <channelId>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"cmd", "notification"});
        if (args.hasFlag("block")) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"set_bubbles", pkg, "0"}));
        } else if (args.hasFlag("unblock")) {
            cmd.addAll(CollectionsKt.listOf(new String[]{"set_bubbles", pkg, SeccompFallbackPolicy.NO_SECCOMP_VALUE}));
        } else {
            String imp = args.get("importance");
            if (imp == null) {
                return errEnvelope("INVALID_ARGS", "channel set requires --block/--unblock/--importance", args);
            }
            cmd.addAll(CollectionsKt.listOf(new String[]{"set_channel_importance", pkg, ch, imp}));
        }
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r2 = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r2.getExitCode() == 0) {
            Object objPut = new JSONObject().put("channel", ch).put("package", pkg);
            Intrinsics.checkNotNullExpressionValue(objPut, "put(...)");
            return okEnvelope(objPut, args);
        }
        return errEnvelope("OPERATION_FAILED", failMessage(r2), args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r0.equals("--help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r0.equals("help") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        if (r0.equals("-h") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.FILE_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleFile(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(FILE_HELP);
        }
        switch (sub.hashCode()) {
            case 1499:
                break;
            case 3463:
                if (sub.equals("ls")) {
                    return fileLs((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "file: unknown subcommand '" + sub + "'\nfile — privileged file access.\n\nUsage:\n  android-shizuku-cli file ls <path> [-l] [-r]\n  android-shizuku-cli file pull <remote> <local>\n  android-shizuku-cli file push <local> <remote>\n  android-shizuku-cli file rm <path> [-r]\n");
            case 3643:
                if (sub.equals("rm")) {
                    return fileRm((String) CollectionsKt.getOrNull(args.getPositional(), 1), args);
                }
                return new NativeOffloadResult(2, "file: unknown subcommand '" + sub + "'\nfile — privileged file access.\n\nUsage:\n  android-shizuku-cli file ls <path> [-l] [-r]\n  android-shizuku-cli file pull <remote> <local>\n  android-shizuku-cli file push <local> <remote>\n  android-shizuku-cli file rm <path> [-r]\n");
            case 3198785:
                break;
            case 3452485:
                if (sub.equals("pull")) {
                    return filePullPush((String) CollectionsKt.getOrNull(args.getPositional(), 1), (String) CollectionsKt.getOrNull(args.getPositional(), 2), args, true);
                }
                return new NativeOffloadResult(2, "file: unknown subcommand '" + sub + "'\nfile — privileged file access.\n\nUsage:\n  android-shizuku-cli file ls <path> [-l] [-r]\n  android-shizuku-cli file pull <remote> <local>\n  android-shizuku-cli file push <local> <remote>\n  android-shizuku-cli file rm <path> [-r]\n");
            case 3452698:
                if (sub.equals("push")) {
                    return filePullPush((String) CollectionsKt.getOrNull(args.getPositional(), 1), (String) CollectionsKt.getOrNull(args.getPositional(), 2), args, false);
                }
                return new NativeOffloadResult(2, "file: unknown subcommand '" + sub + "'\nfile — privileged file access.\n\nUsage:\n  android-shizuku-cli file ls <path> [-l] [-r]\n  android-shizuku-cli file pull <remote> <local>\n  android-shizuku-cli file push <local> <remote>\n  android-shizuku-cli file rm <path> [-r]\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "file: unknown subcommand '" + sub + "'\nfile — privileged file access.\n\nUsage:\n  android-shizuku-cli file ls <path> [-l] [-r]\n  android-shizuku-cli file pull <remote> <local>\n  android-shizuku-cli file push <local> <remote>\n  android-shizuku-cli file rm <path> [-r]\n");
        }
    }

    private final NativeOffloadResult fileLs(String path, OffloadArgs args) {
        String str = path;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "file ls <path>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"ls"});
        cmd.add(args.hasFlag("long", "l") ? "-la" : "-1");
        if (args.hasFlag("recursive", "r")) {
            cmd.add("-R");
        }
        cmd.add(path);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 8000L);
        return r.getExitCode() == 0 ? ok(r.getStdout() + "\n") : errEnvelope("OPERATION_FAILED", failMessage(r), args);
    }

    private final NativeOffloadResult filePullPush(String src, String dst, OffloadArgs args, boolean pull) throws JSONException {
        String str = src;
        if (!(str == null || StringsKt.isBlank(str))) {
            String str2 = dst;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"cp", "-r", src, dst}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 30000L);
                if (r.getExitCode() != 0) {
                    return errEnvelope("OPERATION_FAILED", failMessage(r), args);
                }
                JSONObject jSONObjectPut = new JSONObject().put("src", src).put("dst", dst);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return okEnvelope(jSONObjectPut, args);
            }
        }
        return errEnvelope("INVALID_ARGS", "file " + (pull ? "pull" : "push") + " <src> <dst>", args);
    }

    private final NativeOffloadResult fileRm(String path, OffloadArgs args) throws JSONException {
        String str = path;
        if (str == null || StringsKt.isBlank(str)) {
            return errEnvelope("INVALID_ARGS", "file rm <path>", args);
        }
        List cmd = CollectionsKt.mutableListOf(new String[]{"rm"});
        cmd.add(args.hasFlag("recursive", "r") ? "-rf" : "-f");
        cmd.add(path);
        List $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 0L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject jSONObjectPut = new JSONObject().put("removed", path);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return okEnvelope(jSONObjectPut, args);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r0.equals("--help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0.equals("help") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r0.equals("-h") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return ok(com.openminis.app.sandbox.offload.ShizukuOffloadHandler.DEVICE_HELP);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NativeOffloadResult handleDevice(List<String> rest, OffloadArgs args) {
        String sub = (String) CollectionsKt.firstOrNull(rest);
        if (sub == null) {
            return ok(DEVICE_HELP);
        }
        switch (sub.hashCode()) {
            case -331239923:
                if (sub.equals("battery")) {
                    return deviceBattery(args);
                }
                return new NativeOffloadResult(2, "device: unknown subcommand '" + sub + "'\ndevice — device state.\n\nUsage:\n  android-shizuku-cli device info\n  android-shizuku-cli device battery\n  android-shizuku-cli device usage [--package pkg] [--top N]\n");
            case 1499:
                break;
            case 3198785:
                break;
            case 3237038:
                if (sub.equals("info")) {
                    return deviceInfo(args);
                }
                return new NativeOffloadResult(2, "device: unknown subcommand '" + sub + "'\ndevice — device state.\n\nUsage:\n  android-shizuku-cli device info\n  android-shizuku-cli device battery\n  android-shizuku-cli device usage [--package pkg] [--top N]\n");
            case 111574433:
                if (sub.equals("usage")) {
                    return deviceUsage(args);
                }
                return new NativeOffloadResult(2, "device: unknown subcommand '" + sub + "'\ndevice — device state.\n\nUsage:\n  android-shizuku-cli device info\n  android-shizuku-cli device battery\n  android-shizuku-cli device usage [--package pkg] [--top N]\n");
            case 1333069025:
                break;
            default:
                return new NativeOffloadResult(2, "device: unknown subcommand '" + sub + "'\ndevice — device state.\n\nUsage:\n  android-shizuku-cli device info\n  android-shizuku-cli device battery\n  android-shizuku-cli device usage [--package pkg] [--top N]\n");
        }
    }

    private final NativeOffloadResult deviceInfo(OffloadArgs args) throws JSONException {
        JSONObject obj = new JSONObject().put("brand", Build.BRAND).put("model", Build.MODEL).put("manufacturer", Build.MANUFACTURER).put("androidVersion", Build.VERSION.RELEASE).put("sdkInt", Build.VERSION.SDK_INT).put("buildId", Build.ID);
        Intrinsics.checkNotNull(obj);
        return okEnvelope(obj, args);
    }

    private final NativeOffloadResult deviceBattery(OffloadArgs args) throws JSONException {
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"dumpsys", "battery"}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 5000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        JSONObject obj = new JSONObject();
        for (String line : StringsKt.lineSequence(r.getStdout())) {
            String t = StringsKt.trim(line).toString();
            int colon = StringsKt.indexOf$default(t, ':', 0, false, 6, (Object) null);
            if (colon > 0) {
                String strSubstring = t.substring(0, colon);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String k = StringsKt.trim(strSubstring).toString();
                String strSubstring2 = t.substring(colon + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String v = StringsKt.trim(strSubstring2).toString();
                String lowerCase = StringsKt.replace$default(k, ' ', '_', false, 4, (Object) null).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                obj.put(lowerCase, v);
            }
        }
        return okEnvelope(obj, args);
    }

    private final NativeOffloadResult deviceUsage(OffloadArgs args) {
        String filtered;
        final String pkg = args.get("package");
        Collection cmd = CollectionsKt.mutableListOf(new String[]{"dumpsys", "usagestats"});
        Collection $this$toTypedArray$iv = cmd;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess((String[]) $this$toTypedArray$iv.toArray(new String[0]), (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : 10000L);
        if (r.getExitCode() != 0) {
            return errEnvelope("OPERATION_FAILED", failMessage(r), args);
        }
        if (pkg != null) {
            filtered = SequencesKt.joinToString$default(SequencesKt.filter(StringsKt.lineSequence(r.getStdout()), new Function1() { // from class: com.openminis.app.sandbox.offload.ShizukuOffloadHandler$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ShizukuOffloadHandler.deviceUsage$lambda$30(pkg, (String) obj));
                }
            }), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        } else {
            filtered = r.getStdout();
        }
        Integer top = args.getInt("top");
        String limited = top != null ? SequencesKt.joinToString$default(SequencesKt.take(StringsKt.lineSequence(filtered), top.intValue()), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : filtered;
        return ok(limited + "\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deviceUsage$lambda$30(String $pkg, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default(it, $pkg, false, 2, (Object) null);
    }

    private final NativeOffloadResult handleExec(List<String> rest, OffloadArgs args) throws JSONException {
        if (rest.isEmpty() || CollectionsKt.contains(CollectionsKt.listOf(new String[]{"help", "--help", "-h"}), CollectionsKt.firstOrNull(rest))) {
            return ok(EXEC_HELP);
        }
        String cmd = CollectionsKt.joinToString$default(rest, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        Integer num = args.getInt("timeout-ms");
        long timeout = num != null ? num.intValue() : 30000L;
        ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"sh", "-c", cmd}, (14 & 2) != 0 ? null : null, (14 & 4) != 0 ? null : null, (14 & 8) != 0 ? 5000L : timeout);
        JSONObject data = new JSONObject().put("command", cmd).put("exitCode", r.getExitCode()).put("stdout", r.getStdout()).put("stderr", r.getStderr()).put("combined", r.getCombined());
        if (r.getExitCode() == 0) {
            Intrinsics.checkNotNull(data);
            return okEnvelope(data, args);
        }
        JSONObject obj = new JSONObject().put("ok", false).put("error", new JSONObject().put("code", "OPERATION_FAILED").put("message", failMessage(r, "exec `" + cmd + "`"))).put("data", data);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = obj.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String body = offloadOutput.formatBody(string, args);
        return new NativeOffloadResult(r.getExitCode(), body + "\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ShizukuOffloadHandler.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/sandbox/offload/ShizukuOffloadHandler$PermInfo;", "", "name", "", "granted", "", "dangerous", "<init>", "(Ljava/lang/String;ZZ)V", "getName", "()Ljava/lang/String;", "getGranted", "()Z", "getDangerous", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class PermInfo {
        private final boolean dangerous;
        private final boolean granted;
        private final String name;

        public static /* synthetic */ PermInfo copy$default(PermInfo permInfo, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = permInfo.name;
            }
            if ((i & 2) != 0) {
                z = permInfo.granted;
            }
            if ((i & 4) != 0) {
                z2 = permInfo.dangerous;
            }
            return permInfo.copy(str, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getGranted() {
            return this.granted;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getDangerous() {
            return this.dangerous;
        }

        public final PermInfo copy(String name, boolean granted, boolean dangerous) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new PermInfo(name, granted, dangerous);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermInfo)) {
                return false;
            }
            PermInfo permInfo = (PermInfo) other;
            return Intrinsics.areEqual(this.name, permInfo.name) && this.granted == permInfo.granted && this.dangerous == permInfo.dangerous;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Boolean.hashCode(this.granted)) * 31) + Boolean.hashCode(this.dangerous);
        }

        public String toString() {
            return "PermInfo(name=" + this.name + ", granted=" + this.granted + ", dangerous=" + this.dangerous + ")";
        }

        public PermInfo(String name, boolean granted, boolean dangerous) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.granted = granted;
            this.dangerous = dangerous;
        }

        public final boolean getDangerous() {
            return this.dangerous;
        }

        public final boolean getGranted() {
            return this.granted;
        }

        public final String getName() {
            return this.name;
        }
    }

    private final List<PermInfo> parseDumpsysPermissions(String s) {
        String name;
        List out = new ArrayList();
        Sequence<String> lines = StringsKt.lineSequence(s);
        boolean inSection = false;
        boolean dangerous = false;
        for (String raw : lines) {
            String line = StringsKt.trim(raw).toString();
            if (StringsKt.startsWith$default(line, "requested permissions:", false, 2, (Object) null)) {
                inSection = true;
                dangerous = false;
            } else if (StringsKt.startsWith$default(line, "install permissions:", false, 2, (Object) null)) {
                inSection = true;
                dangerous = false;
            } else if (StringsKt.startsWith$default(line, "runtime permissions:", false, 2, (Object) null)) {
                inSection = true;
                dangerous = true;
            } else if (line.length() == 0) {
                inSection = false;
            } else if (inSection) {
                int colon = StringsKt.indexOf$default(line, ':', 0, false, 6, (Object) null);
                if (colon > 0) {
                    name = line.substring(0, colon);
                    Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
                } else {
                    name = line;
                }
                boolean granted = StringsKt.contains$default(line, "granted=true", false, 2, (Object) null);
                if (StringsKt.contains$default(line, "granted=", false, 2, (Object) null) || dangerous) {
                    out.add(new PermInfo(StringsKt.trim(name).toString(), granted, dangerous));
                }
            }
        }
        List $this$distinctBy$iv = out;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            PermInfo it = (PermInfo) e$iv;
            if (set$iv.add(it.getName())) {
                list$iv.add(e$iv);
            }
        }
        return list$iv;
    }

    private final JSONObject parseDumpsysPackage(String s, String pkg) throws JSONException {
        List groupValues;
        String it;
        JSONObject obj = new JSONObject().put("packageName", pkg);
        Map regexes = MapsKt.mapOf(new Pair[]{TuplesKt.to("versionName", new Regex("versionName=([^\\s]+)")), TuplesKt.to("versionCode", new Regex("versionCode=(\\d+)")), TuplesKt.to("targetSdk", new Regex("targetSdk=(\\d+)")), TuplesKt.to("minSdk", new Regex("minSdk=(\\d+)")), TuplesKt.to("firstInstallTime", new Regex("firstInstallTime=([^\\n]+)")), TuplesKt.to("lastUpdateTime", new Regex("lastUpdateTime=([^\\n]+)")), TuplesKt.to("installerPackageName", new Regex("installerPackageName=([^\\s]+)")), TuplesKt.to("dataDir", new Regex("dataDir=([^\\s]+)")), TuplesKt.to("codePath", new Regex("codePath=([^\\s]+)"))});
        for (Map.Entry entry : regexes.entrySet()) {
            String k = (String) entry.getKey();
            Regex r = (Regex) entry.getValue();
            MatchResult matchResultFind$default = Regex.find$default(r, s, 0, 2, (Object) null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (it = (String) groupValues.get(1)) != null) {
                obj.put(k, it);
            }
        }
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    private final Pair<Long, Long> parseNetstats(String dump, int uid) {
        if (uid < 0) {
            return TuplesKt.to(0L, 0L);
        }
        long rx = 0;
        long tx = 0;
        Regex regex = new Regex("uid=" + uid + "\\D[^\\n]*rb=(\\d+)[^\\n]*tb=(\\d+)");
        for (MatchResult m : Regex.findAll$default(regex, dump, 0, 2, (Object) null)) {
            Long longOrNull = StringsKt.toLongOrNull((String) m.getGroupValues().get(1));
            rx += longOrNull != null ? longOrNull.longValue() : 0L;
            Long longOrNull2 = StringsKt.toLongOrNull((String) m.getGroupValues().get(2));
            tx += longOrNull2 != null ? longOrNull2.longValue() : 0L;
        }
        return TuplesKt.to(Long.valueOf(rx), Long.valueOf(tx));
    }

    private final List<Pair<String, String>> extras(OffloadArgs args, String prefix) {
        Pair pair;
        String raw = args.get(prefix);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = StringsKt.split$default(raw, new char[]{';'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            int eq = StringsKt.indexOf$default(it, '=', 0, false, 6, (Object) null);
            if (eq <= 0) {
                pair = null;
            } else {
                String raw2 = it.substring(0, eq);
                Intrinsics.checkNotNullExpressionValue(raw2, "substring(...)");
                String strSubstring = it.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                pair = TuplesKt.to(raw2, strSubstring);
            }
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            raw = raw;
        }
        return (List) destination$iv$iv;
    }

    private final NativeOffloadResult ok(String body) {
        return new NativeOffloadResult(0, body);
    }

    private final NativeOffloadResult okEnvelope(Object payload, OffloadArgs args) throws JSONException {
        JSONObject obj = new JSONObject().put("ok", true).put("data", payload);
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = obj.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String body = offloadOutput.formatBody(string, args);
        return new NativeOffloadResult(0, body + "\n");
    }

    private final String failMessage(ShizukuManager.ProcessResult r, String context) {
        String combined = r.getCombined();
        if (StringsKt.isBlank(combined)) {
            combined = context + " failed (exitCode=" + r.getExitCode() + ")";
        }
        return combined;
    }

    private final String failMessage(ShizukuManager.ProcessResult r) {
        String str;
        String combined = r.getCombined();
        if (StringsKt.isBlank(combined)) {
            switch (r.getExitCode()) {
                case ConfigOffloadHandler.EXIT_TIMEOUT /* 124 */:
                    str = "command timed out (exitCode=124); raise --timeout-ms or check Shizuku service health.";
                    break;
                case 143:
                    str = "command was killed (SIGTERM/exitCode=143); privileged process destroyed mid-flight.";
                    break;
                default:
                    str = "command failed (exitCode=" + r.getExitCode() + ")";
                    break;
            }
            combined = str;
        }
        return combined;
    }

    private final NativeOffloadResult errEnvelope(String code, String message, OffloadArgs args) throws JSONException {
        JSONObject obj = new JSONObject().put("ok", false).put("error", new JSONObject().put("code", code).put("message", message));
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = obj.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String body = offloadOutput.formatBody(string, args);
        AppLogger.INSTANCE.warning(TAG, code + ": " + message);
        return new NativeOffloadResult(1, body + "\n");
    }
}
