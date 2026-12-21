package com.openminis.app.crash;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExitInfoCollector.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0016J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001d\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001bJ\u001d\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0000¢\u0006\u0002\b J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/openminis/app/crash/ExitInfoCollector;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY_HIGH_WATER", "MAX_RECORDS", "", "MAX_TRACE_BYTES", "STAMP_FMT", "Ljava/text/SimpleDateFormat;", "collect", "", "context", "Landroid/content/Context;", "isInteresting", "", HelperHandoff.KEY_REASON, "isInteresting$app_githubDebug", "reasonName", "reasonName$app_githubDebug", "writeReport", "info", "Landroid/app/ApplicationExitInfo;", "lastResourceSample", "lastResourceSample$app_githubDebug", "formatResourceSample", "text", "secondsBeforeExit", "", "formatResourceSample$app_githubDebug", "readTrace", "Lcom/openminis/app/crash/TombstoneSummary$Result;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExitInfoCollector {
    public static final String KEY_HIGH_WATER = "last_handled_timestamp_ms";
    public static final int MAX_RECORDS = 16;
    public static final int MAX_TRACE_BYTES = 262144;
    private static final String PREFS = "exit_info_collector";
    private static final String TAG = "ExitInfoCollector";
    public static final ExitInfoCollector INSTANCE = new ExitInfoCollector();
    private static final SimpleDateFormat STAMP_FMT = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US);
    public static final int $stable = 8;

    private ExitInfoCollector() {
    }

    public final void collect(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            Object systemService = context.getSystemService(MainScreenWatch.KEY_ACTIVITY);
            ActivityManager am = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (am == null) {
                return;
            }
            List<ApplicationExitInfo> historicalProcessExitReasons = am.getHistoricalProcessExitReasons(context.getPackageName(), 0, 16);
            Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            if (historicalProcessExitReasons.isEmpty()) {
                return;
            }
            SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
            long highWater = prefs.getLong(KEY_HIGH_WATER, 0L);
            long newest = highWater;
            int written = 0;
            for (ApplicationExitInfo info : historicalProcessExitReasons) {
                if (info.getTimestamp() > highWater) {
                    if (info.getTimestamp() > newest) {
                        newest = info.getTimestamp();
                    }
                    if (isInteresting$app_githubDebug(info.getReason())) {
                        Intrinsics.checkNotNull(info);
                        if (writeReport(context, info)) {
                            written++;
                        }
                    }
                }
            }
            if (newest > highWater) {
                prefs.edit().putLong(KEY_HIGH_WATER, newest).apply();
            }
            if (written > 0) {
                Log.i(TAG, "wrote " + written + " exit report(s) to filesDir/logs");
            }
        } catch (Throwable t) {
            Log.w(TAG, "collect failed: " + t.getMessage());
        }
    }

    public final boolean isInteresting$app_githubDebug(int reason) {
        return reason == 5 || reason == 4 || reason == 6;
    }

    public final String reasonName$app_githubDebug(int reason) {
        switch (reason) {
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
            case 8:
            case 11:
            default:
                return "reason=" + reason;
            case 9:
                return "EXCESSIVE_RESOURCE_USAGE";
            case 10:
                return "USER_REQUESTED";
            case 12:
                return "DEPENDENCY_DIED";
            case 13:
                return "OTHER";
        }
    }

    private final boolean writeReport(Context context, ApplicationExitInfo info) {
        String summary;
        byte[] it;
        File it2 = new File(context.getFilesDir(), Routes.LOGS);
        it2.mkdirs();
        File out = new File(it2, "exitinfo-" + STAMP_FMT.format(new Date(info.getTimestamp())) + ".log");
        if (out.exists()) {
            return false;
        }
        StringBuilder $this$writeReport_u24lambda_u243 = new StringBuilder();
        $this$writeReport_u24lambda_u243.append("=== Omega Process Exit Report ===").append('\n');
        $this$writeReport_u24lambda_u243.append("Collected: " + STAMP_FMT.format(new Date())).append('\n');
        $this$writeReport_u24lambda_u243.append("Exit time: " + STAMP_FMT.format(new Date(info.getTimestamp()))).append('\n');
        $this$writeReport_u24lambda_u243.append("Reason: " + INSTANCE.reasonName$app_githubDebug(info.getReason())).append('\n');
        $this$writeReport_u24lambda_u243.append("Status: " + info.getStatus()).append('\n');
        $this$writeReport_u24lambda_u243.append("Importance: " + info.getImportance()).append('\n');
        $this$writeReport_u24lambda_u243.append("PID: " + info.getPid() + "  Process: " + info.getProcessName()).append('\n');
        $this$writeReport_u24lambda_u243.append("PSS: " + info.getPss() + " kB  RSS: " + info.getRss() + " kB").append('\n');
        $this$writeReport_u24lambda_u243.append('\n');
        $this$writeReport_u24lambda_u243.append("Abort message / description:").append('\n');
        String description = info.getDescription();
        if (description == null) {
            description = "(none provided by the platform)";
        }
        $this$writeReport_u24lambda_u243.append(description).append('\n');
        $this$writeReport_u24lambda_u243.append('\n');
        $this$writeReport_u24lambda_u243.append(INSTANCE.lastResourceSample$app_githubDebug(context, info)).append('\n');
        if (info.getReason() == 5) {
            TombstoneSummary.Result trace = INSTANCE.readTrace(info);
            $this$writeReport_u24lambda_u243.append('\n');
            $this$writeReport_u24lambda_u243.append("--- Tombstone summary (whole trace) ---").append('\n');
            String str = "(no trace available)";
            if (trace == null || (summary = trace.getSummary()) == null) {
                summary = "(no trace available)";
            }
            $this$writeReport_u24lambda_u243.append(summary).append('\n');
            $this$writeReport_u24lambda_u243.append('\n');
            $this$writeReport_u24lambda_u243.append("--- Tombstone (truncated to 256 kB) ---").append('\n');
            if (trace != null && (it = trace.getHead()) != null) {
                if (it.length == 0) {
                    it = null;
                }
                if (it != null) {
                    str = new String(it, Charsets.UTF_8);
                }
            }
            $this$writeReport_u24lambda_u243.append(str).append('\n');
        }
        String body = $this$writeReport_u24lambda_u243.toString();
        try {
            FilesKt.writeText$default(out, body, null, 2, null);
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "write failed for " + out.getName() + ": " + t.getMessage());
            return false;
        }
    }

    public final String lastResourceSample$app_githubDebug(Context context, ApplicationExitInfo info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        ResourceWatermark resourceWatermark = ResourceWatermark.INSTANCE;
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        Pair<String, Long> watermark = resourceWatermark.readWatermark(filesDir, info.getPid());
        if (watermark != null) {
            String text = watermark.component1();
            long modifiedMs = watermark.component2().longValue();
            return formatResourceSample$app_githubDebug(text, (info.getTimestamp() - modifiedMs) / ((long) 1000));
        }
        return "Last resource sample: (none for pid " + info.getPid() + ")";
    }

    public final String formatResourceSample$app_githubDebug(String text, long secondsBeforeExit) {
        Intrinsics.checkNotNullParameter(text, "text");
        return "Last resource sample (" + secondsBeforeExit + "s before exit):\n" + StringsKt.trimEnd((CharSequence) text).toString();
    }

    private final TombstoneSummary.Result readTrace(ApplicationExitInfo info) {
        try {
            InputStream traceInputStream = info.getTraceInputStream();
            if (traceInputStream != null) {
                InputStream inputStream = traceInputStream;
                try {
                    InputStream stream = inputStream;
                    TombstoneSummary.Result result = TombstoneSummary.INSTANCE.read(stream instanceof BufferedInputStream ? (BufferedInputStream) stream : new BufferedInputStream(stream, 8192), 262144);
                    CloseableKt.closeFinally(inputStream, null);
                    return result;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            return null;
        } catch (Throwable t) {
            Log.w(TAG, "traceInputStream failed: " + t.getMessage());
            return null;
        }
    }
}
