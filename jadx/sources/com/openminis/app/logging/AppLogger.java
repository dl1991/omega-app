package com.openminis.app.logging;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.openminis.app.BuildConfig;
import com.openminis.app.diagnostics.EnvironmentBanner;
import com.openminis.app.diagnostics.JankDiag;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AppLogger.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003defB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020 J\n\u0010$\u001a\u0004\u0018\u00010\u001eH\u0002J\u000e\u0010/\u001a\u00020\"2\u0006\u0010#\u001a\u00020 J\u000e\u00100\u001a\u00020\u00102\u0006\u0010#\u001a\u00020 J\u000e\u00101\u001a\u00020\u00102\u0006\u0010#\u001a\u00020 J\u0016\u00102\u001a\u00020\"2\u0006\u0010#\u001a\u00020 2\u0006\u00103\u001a\u00020\u0010J\b\u00104\u001a\u00020.H\u0002J\u0016\u00105\u001a\u00020\"2\u0006\u0010#\u001a\u00020 2\u0006\u00103\u001a\u00020\u0010J\b\u00106\u001a\u00020\"H\u0002J\b\u00107\u001a\u00020\"H\u0002J\u0010\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\u0005H\u0002J\u0018\u0010:\u001a\u00020\"2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0005H\u0002J\u0016\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005J\u0016\u0010@\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005J\u0016\u0010A\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005J\u0016\u0010D\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005J\"\u0010D\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u00052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050EH\u0086\bø\u0001\u0000J\u000e\u0010F\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u0005J\"\u0010J\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u00052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050EH\u0086\bø\u0001\u0000J \u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005H\u0002J\u0006\u0010R\u001a\u00020SJ\u0018\u0010T\u001a\u00020\"2\u0006\u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u0005H\u0002J\u0010\u0010W\u001a\u00020\"2\u0006\u0010U\u001a\u00020\u0005H\u0002J\u0010\u0010X\u001a\u00020'2\u0006\u0010U\u001a\u00020\u0005H\u0002J\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001e0ZJ\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0Z2\u0006\u0010]\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\bJ\u0010\u0010_\u001a\u0004\u0018\u00010\u00052\u0006\u0010`\u001a\u00020\u0005J\u0006\u0010a\u001a\u00020\"J\u0006\u0010b\u001a\u00020\u0012J\b\u0010c\u001a\u00020\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010G\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u000e\u0010M\u001a\u00020NX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020NX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020NX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006g"}, d2 = {"Lcom/openminis/app/logging/AppLogger;", "", "<init>", "()V", "TAG", "", "LOG_DIR", "MAX_AGE_DAYS", "", "dateFormat", "Ljava/text/SimpleDateFormat;", "timestampFormat", "PREF_NAME", "KEY_ENABLED", "KEY_VERBOSE", "verbose", "", "MAX_LOG_FILE_BYTES", "", "getMAX_LOG_FILE_BYTES$app_githubDebug$annotations", "getMAX_LOG_FILE_BYTES$app_githubDebug", "()J", "setMAX_LOG_FILE_BYTES$app_githubDebug", "(J)V", "SIZE_CHECK_EVERY_BYTES", "getSIZE_CHECK_EVERY_BYTES$app_githubDebug$annotations", "getSIZE_CHECK_EVERY_BYTES$app_githubDebug", "setSIZE_CHECK_EVERY_BYTES$app_githubDebug", "bytesSinceSizeCheck", "logDir", "Ljava/io/File;", "appContext", "Landroid/content/Context;", "primeContext", "", "context", "resolveLogDir", "currentDate", "writer", "Ljava/io/PrintWriter;", "enabled", "originalOut", "Ljava/io/PrintStream;", "originalErr", "captureActive", "logcatTailer", "Lcom/openminis/app/logging/LogcatTailer;", "init", "isEnabled", "isVerbose", "setVerbose", "value", "newLogcatTailer", "setEnabled", "startCapture", "stopCapture", "writeLogcatLine", "rawLine", "writeFileLine", "channel", "line", "info", "category", "message", "warning", "error", "mutedDebugCategories", "", BuildConfig.BUILD_TYPE, "Lkotlin/Function0;", "isDebugMuted", "traceEnabled", "getTraceEnabled", "()Z", "trace", "log", "level", "statLines", "Ljava/util/concurrent/atomic/AtomicLong;", "statMainCalls", "statMainNs", "statMainMaxNs", "drainStats", "Lcom/openminis/app/logging/AppLogger$Stats;", "appendLine", "date", "text", "truncateIfNeeded", "getWriter", "listLogFiles", "", "listLogFileMetas", "Lcom/openminis/app/logging/AppLogger$LogFileMeta;", "prefix", "limit", "readLog", "filename", "clearLogs", "totalSize", "pruneOldLogs", "LineCapturingStream", "Stats", "LogFileMeta", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppLogger {
    private static final String KEY_ENABLED = "logging_enabled";
    private static final String KEY_VERBOSE = "logging_verbose";
    private static final String LOG_DIR = "logs";
    private static final int MAX_AGE_DAYS = 15;
    private static final String PREF_NAME = "logging_prefs";
    private static final String TAG = "AppLogger";
    private static volatile Context appContext;
    private static long bytesSinceSizeCheck;
    private static boolean captureActive;
    private static boolean enabled;
    private static File logDir;
    private static LogcatTailer logcatTailer;
    private static PrintStream originalErr;
    private static PrintStream originalOut;
    private static volatile long statMainMaxNs;
    private static volatile boolean verbose;
    private static PrintWriter writer;
    public static final AppLogger INSTANCE = new AppLogger();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final SimpleDateFormat timestampFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);
    private static long MAX_LOG_FILE_BYTES = 524288000;
    private static long SIZE_CHECK_EVERY_BYTES = 1048576;
    private static String currentDate = "";
    private static final Set<String> mutedDebugCategories = SetsKt.setOf((Object[]) new String[]{"ChatScrollFollow", "ScrollSrc"});
    private static final AtomicLong statLines = new AtomicLong();
    private static final AtomicLong statMainCalls = new AtomicLong();
    private static final AtomicLong statMainNs = new AtomicLong();
    public static final int $stable = 8;

    public static /* synthetic */ void getMAX_LOG_FILE_BYTES$app_githubDebug$annotations() {
    }

    public static /* synthetic */ void getSIZE_CHECK_EVERY_BYTES$app_githubDebug$annotations() {
    }

    private AppLogger() {
    }

    public final long getMAX_LOG_FILE_BYTES$app_githubDebug() {
        return MAX_LOG_FILE_BYTES;
    }

    public final void setMAX_LOG_FILE_BYTES$app_githubDebug(long j) {
        MAX_LOG_FILE_BYTES = j;
    }

    public final long getSIZE_CHECK_EVERY_BYTES$app_githubDebug() {
        return SIZE_CHECK_EVERY_BYTES;
    }

    public final void setSIZE_CHECK_EVERY_BYTES$app_githubDebug(long j) {
        SIZE_CHECK_EVERY_BYTES = j;
    }

    public final void primeContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (appContext == null) {
            appContext = context.getApplicationContext();
        }
    }

    private final File resolveLogDir() {
        File file = logDir;
        if (file != null) {
            return file;
        }
        Context it = appContext;
        if (it != null) {
            return new File(it.getFilesDir(), "logs");
        }
        return null;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        primeContext(context);
        File it = new File(context.getFilesDir(), "logs");
        it.mkdirs();
        logDir = it;
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, 0);
        enabled = prefs.getBoolean(KEY_ENABLED, false);
        verbose = prefs.getBoolean(KEY_VERBOSE, false);
        pruneOldLogs();
        if (enabled) {
            startCapture();
        }
    }

    public final boolean isEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREF_NAME, 0).getBoolean(KEY_ENABLED, false);
    }

    public final boolean isVerbose(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREF_NAME, 0).getBoolean(KEY_VERBOSE, false);
    }

    public final synchronized void setVerbose(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        verbose = value;
        context.getSharedPreferences(PREF_NAME, 0).edit().putBoolean(KEY_VERBOSE, value).apply();
        if (captureActive) {
            LogcatTailer logcatTailer2 = logcatTailer;
            if (logcatTailer2 != null) {
                logcatTailer2.stop();
            }
            LogcatTailer it = newLogcatTailer();
            it.start();
            logcatTailer = it;
        }
    }

    private final LogcatTailer newLogcatTailer() {
        return new LogcatTailer(verbose ? 'V' : 'I', new Function1() { // from class: com.openminis.app.logging.AppLogger$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppLogger.newLogcatTailer$lambda$3((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit newLogcatTailer$lambda$3(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        INSTANCE.writeLogcatLine(line);
        return Unit.INSTANCE;
    }

    public final void setEnabled(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        enabled = value;
        context.getSharedPreferences(PREF_NAME, 0).edit().putBoolean(KEY_ENABLED, value).apply();
        if (value) {
            startCapture();
        } else {
            stopCapture();
        }
    }

    private final synchronized void startCapture() {
        if (captureActive) {
            return;
        }
        if (logDir == null) {
            return;
        }
        if (originalOut == null) {
            originalOut = System.out;
        }
        if (originalErr == null) {
            originalErr = System.err;
        }
        PrintStream printStream = originalOut;
        Intrinsics.checkNotNull(printStream);
        System.setOut(new PrintStream((OutputStream) new LineCapturingStream(printStream, "STDOUT"), true));
        PrintStream printStream2 = originalErr;
        Intrinsics.checkNotNull(printStream2);
        System.setErr(new PrintStream((OutputStream) new LineCapturingStream(printStream2, "STDERR"), true));
        LogcatTailer it = newLogcatTailer();
        it.start();
        logcatTailer = it;
        captureActive = true;
        info(TAG, "Logging session started — capturing stdout/stderr + logcat tail");
        Context it2 = appContext;
        if (it2 != null) {
            EnvironmentBanner.INSTANCE.log(it2);
        }
        JankDiag.INSTANCE.onLoggingStarted();
    }

    private final synchronized void stopCapture() {
        if (captureActive) {
            PrintStream it = originalOut;
            if (it != null) {
                System.setOut(it);
            }
            PrintStream it2 = originalErr;
            if (it2 != null) {
                System.setErr(it2);
            }
            LogcatTailer logcatTailer2 = logcatTailer;
            if (logcatTailer2 != null) {
                logcatTailer2.stop();
            }
            logcatTailer = null;
            captureActive = false;
            try {
                PrintWriter printWriter = writer;
                if (printWriter != null) {
                    printWriter.close();
                }
            } catch (Exception e) {
            }
            writer = null;
            currentDate = "";
        }
    }

    private final void writeLogcatLine(String rawLine) {
        if (enabled) {
            int slashIdx = StringsKt.indexOf$default((CharSequence) rawLine, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
            int parenIdx = slashIdx >= 0 ? StringsKt.indexOf$default((CharSequence) rawLine, '(', slashIdx, false, 4, (Object) null) : -1;
            if (slashIdx >= 0 && parenIdx > slashIdx) {
                String strSubstring = rawLine.substring(slashIdx + 1, parenIdx);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String tag = StringsKt.trim((CharSequence) strSubstring).toString();
                if (StringsKt.startsWith$default(tag, "Minis.", false, 2, (Object) null) || Intrinsics.areEqual(tag, TAG) || Intrinsics.areEqual(tag, "System.out") || Intrinsics.areEqual(tag, "System.err")) {
                    return;
                }
            }
            try {
                String str = dateFormat.format(new Date());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                appendLine(str, "[LOGCAT] " + rawLine);
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: compiled from: AppLogger.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/logging/AppLogger$LineCapturingStream;", "Ljava/io/OutputStream;", "delegate", "Ljava/io/PrintStream;", "tag", "", "<init>", "(Ljava/io/PrintStream;Ljava/lang/String;)V", "buffer", "Ljava/io/ByteArrayOutputStream;", "write", "", "b", "", "", "off", "len", "flush", "emitLine", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class LineCapturingStream extends OutputStream {
        private final ByteArrayOutputStream buffer;
        private final PrintStream delegate;
        private final String tag;

        public LineCapturingStream(PrintStream delegate, String tag) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.delegate = delegate;
            this.tag = tag;
            this.buffer = new ByteArrayOutputStream(256);
        }

        @Override // java.io.OutputStream
        public void write(int b) {
            this.delegate.write(b);
            if (b == 10) {
                emitLine();
            } else {
                this.buffer.write(b);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] b, int off, int len) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.delegate.write(b, off, len);
            int lineStart = off;
            int end = off + len;
            for (int i = off; i < end; i++) {
                if (b[i] == 10) {
                    if (i > lineStart) {
                        this.buffer.write(b, lineStart, i - lineStart);
                    }
                    emitLine();
                    lineStart = i + 1;
                }
            }
            if (lineStart < end) {
                this.buffer.write(b, lineStart, end - lineStart);
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.delegate.flush();
        }

        private final void emitLine() {
            String line;
            try {
                line = this.buffer.toString(ACRAConstants.UTF8);
            } catch (Exception e) {
                line = this.buffer.toString();
            }
            this.buffer.reset();
            Intrinsics.checkNotNull(line);
            if (line.length() == 0) {
                return;
            }
            AppLogger.INSTANCE.writeFileLine(this.tag, line);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void writeFileLine(String channel, String line) {
        if (enabled) {
            try {
                Date now = new Date();
                String str = dateFormat.format(now);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                appendLine(str, "[" + timestampFormat.format(now) + "] [" + channel + "] " + line);
            } catch (Exception e) {
                Log.w(TAG, "Failed to write captured line: " + e.getMessage());
            }
        }
    }

    public final void info(String category, String message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        log("INFO", category, message);
    }

    public final void warning(String category, String message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        log("WARN", category, message);
    }

    public final void error(String category, String message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        log("ERROR", category, message);
    }

    public final void debug(String category, String message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        if (mutedDebugCategories.contains(category)) {
            return;
        }
        log("DEBUG", category, message);
    }

    public final void debug(String category, Function0<String> message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        if (isDebugMuted(category)) {
            return;
        }
        debug(category, message.invoke());
    }

    public final boolean isDebugMuted(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return mutedDebugCategories.contains(category);
    }

    public final boolean getTraceEnabled() {
        return BuildConfig.DEBUG || (enabled && verbose);
    }

    public final void trace(String category, Function0<String> message) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!getTraceEnabled() || isDebugMuted(category)) {
            return;
        }
        debug(category, message.invoke());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    private final void log(String level, String category, String message) {
        String logcatTag = "Minis." + category;
        switch (level) {
            case "WARN":
                Log.w(logcatTag, message);
                break;
            case "DEBUG":
                Log.d(logcatTag, message);
                break;
            case "ERROR":
                Log.e(logcatTag, message);
                break;
            default:
                Log.i(logcatTag, message);
                break;
        }
        if (enabled) {
            if (!Intrinsics.areEqual(level, "DEBUG") || verbose) {
                boolean onMain = Looper.myLooper() == Looper.getMainLooper();
                long t0 = onMain ? System.nanoTime() : 0L;
                Date now = new Date();
                try {
                    String str = dateFormat.format(now);
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    appendLine(str, "[" + timestampFormat.format(now) + "] [" + level + "] [" + category + "] " + message);
                } catch (Exception e) {
                    Log.w(TAG, "Failed to write log: " + e.getMessage());
                }
                if (onMain) {
                    long d = System.nanoTime() - t0;
                    statMainCalls.incrementAndGet();
                    statMainNs.addAndGet(d);
                    if (d > statMainMaxNs) {
                        statMainMaxNs = d;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: AppLogger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/logging/AppLogger$Stats;", "", "lines", "", "mainCalls", "mainNs", "mainMaxNs", "<init>", "(JJJJ)V", "getLines", "()J", "getMainCalls", "getMainNs", "getMainMaxNs", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Stats {
        public static final int $stable = 0;
        private final long lines;
        private final long mainCalls;
        private final long mainMaxNs;
        private final long mainNs;

        public Stats(long lines, long mainCalls, long mainNs, long mainMaxNs) {
            this.lines = lines;
            this.mainCalls = mainCalls;
            this.mainNs = mainNs;
            this.mainMaxNs = mainMaxNs;
        }

        public final long getLines() {
            return this.lines;
        }

        public final long getMainCalls() {
            return this.mainCalls;
        }

        public final long getMainMaxNs() {
            return this.mainMaxNs;
        }

        public final long getMainNs() {
            return this.mainNs;
        }
    }

    public final Stats drainStats() {
        Stats out = new Stats(statLines.getAndSet(0L), statMainCalls.getAndSet(0L), statMainNs.getAndSet(0L), statMainMaxNs);
        statMainMaxNs = 0L;
        return out;
    }

    private final synchronized void appendLine(String date, String text) {
        statLines.incrementAndGet();
        PrintWriter w = getWriter(date);
        w.println(text);
        w.flush();
        bytesSinceSizeCheck += (long) (text.length() + 1);
        if (bytesSinceSizeCheck >= SIZE_CHECK_EVERY_BYTES) {
            bytesSinceSizeCheck = 0L;
            truncateIfNeeded(date);
        }
    }

    private final synchronized void truncateIfNeeded(String date) {
        try {
            File dir = logDir;
            if (dir == null) {
                return;
            }
            File file = new File(dir, "minis-" + date + ".log");
            long size = file.length();
            if (size <= MAX_LOG_FILE_BYTES) {
                return;
            }
            PrintWriter printWriter = writer;
            if (printWriter != null) {
                printWriter.close();
            }
            writer = null;
            currentDate = "";
            File tmp = new File(dir, "minis-" + date + ".log.truncating");
            try {
                FileChannel channel = new FileInputStream(file).getChannel();
                try {
                    FileChannel src = channel;
                    FileOutputStream fileOutputStream = new FileOutputStream(tmp, false);
                    try {
                        FileOutputStream out = fileOutputStream;
                        long j = 2;
                        byte[] bytes = ("[log truncated: kept the newest " + ((MAX_LOG_FILE_BYTES / j) / ((long) 1048576)) + " MB]\n").getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        out.write(bytes);
                        long start = size - (MAX_LOG_FILE_BYTES / j);
                        long pos = start;
                        while (pos < size) {
                            FileOutputStream out2 = out;
                            long n = src.transferTo(pos, size - pos, out.getChannel());
                            if (n <= 0) {
                                break;
                            }
                            pos += n;
                            out = out2;
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(channel, null);
                        if (!tmp.renameTo(file)) {
                            tmp.delete();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(channel, th3);
                        throw th4;
                    }
                }
            } catch (Exception e) {
                tmp.delete();
                Log.w(TAG, "log truncate failed: " + e.getMessage());
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    private final synchronized PrintWriter getWriter(String date) {
        PrintWriter printWriter;
        if (!Intrinsics.areEqual(date, currentDate) || writer == null) {
            PrintWriter printWriter2 = writer;
            if (printWriter2 != null) {
                printWriter2.close();
            }
            File dir = logDir;
            if (dir == null) {
                throw new IllegalStateException("AppLogger not initialized");
            }
            File file = new File(dir, "minis-" + date + ".log");
            writer = new PrintWriter(new FileWriter(file, true));
            currentDate = date;
        }
        printWriter = writer;
        Intrinsics.checkNotNull(printWriter);
        return printWriter;
    }

    public final List<File> listLogFiles() {
        List<File> listSortedWith;
        File dir = resolveLogDir();
        if (dir == null) {
            return CollectionsKt.emptyList();
        }
        Object[] $this$sortedByDescending$iv = dir.listFiles(new FileFilter() { // from class: com.openminis.app.logging.AppLogger$$ExternalSyntheticLambda1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return AppLogger.listLogFiles$lambda$10(file);
            }
        });
        return ($this$sortedByDescending$iv == null || (listSortedWith = ArraysKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.logging.AppLogger$listLogFiles$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t2;
                File it2 = (File) t;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        })) == null) ? CollectionsKt.emptyList() : listSortedWith;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listLogFiles$lambda$10(File f) {
        Intrinsics.checkNotNull(f);
        return Intrinsics.areEqual(FilesKt.getExtension(f), "log");
    }

    /* JADX INFO: compiled from: AppLogger.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/logging/AppLogger$LogFileMeta;", "", HintConstants.AUTOFILL_HINT_NAME, "", "sizeBytes", "", "lastModified", "<init>", "(Ljava/lang/String;JJ)V", "getName", "()Ljava/lang/String;", "getSizeBytes", "()J", "getLastModified", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LogFileMeta {
        public static final int $stable = 0;
        private final long lastModified;
        private final String name;
        private final long sizeBytes;

        public static /* synthetic */ LogFileMeta copy$default(LogFileMeta logFileMeta, String str, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = logFileMeta.name;
            }
            if ((i & 2) != 0) {
                j = logFileMeta.sizeBytes;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                j2 = logFileMeta.lastModified;
            }
            return logFileMeta.copy(str, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getLastModified() {
            return this.lastModified;
        }

        public final LogFileMeta copy(String name, long sizeBytes, long lastModified) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new LogFileMeta(name, sizeBytes, lastModified);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogFileMeta)) {
                return false;
            }
            LogFileMeta logFileMeta = (LogFileMeta) other;
            return Intrinsics.areEqual(this.name, logFileMeta.name) && this.sizeBytes == logFileMeta.sizeBytes && this.lastModified == logFileMeta.lastModified;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Long.hashCode(this.sizeBytes)) * 31) + Long.hashCode(this.lastModified);
        }

        public String toString() {
            return "LogFileMeta(name=" + this.name + ", sizeBytes=" + this.sizeBytes + ", lastModified=" + this.lastModified + ")";
        }

        public LogFileMeta(String name, long sizeBytes, long lastModified) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.sizeBytes = sizeBytes;
            this.lastModified = lastModified;
        }

        public final String getName() {
            return this.name;
        }

        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        public final long getLastModified() {
            return this.lastModified;
        }
    }

    public final List<LogFileMeta> listLogFileMetas(final String prefix, int limit) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        File dir = resolveLogDir();
        if (dir == null) {
            return CollectionsKt.emptyList();
        }
        File[] files = dir.listFiles(new FileFilter() { // from class: com.openminis.app.logging.AppLogger$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return AppLogger.listLogFileMetas$lambda$12(prefix, file);
            }
        });
        if (files == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = CollectionsKt.take(ArraysKt.sortedWith(files, new Comparator() { // from class: com.openminis.app.logging.AppLogger$listLogFileMetas$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t2;
                File it2 = (File) t;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        }), limit);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            File it = (File) item$iv$iv;
            String name = it.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            destination$iv$iv.add(new LogFileMeta(name, it.length(), it.lastModified()));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listLogFileMetas$lambda$12(String $prefix, File f) {
        Intrinsics.checkNotNull(f);
        if (!Intrinsics.areEqual(FilesKt.getExtension(f), "log")) {
            return false;
        }
        if (!($prefix.length() == 0)) {
            String name = f.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt.startsWith$default(name, $prefix, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final String readLog(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        File dir = resolveLogDir();
        if (dir == null) {
            return null;
        }
        File file = new File(dir, filename);
        if (file.exists()) {
            return FilesKt.readText$default(file, null, 1, null);
        }
        return null;
    }

    public final synchronized void clearLogs() {
        File[] fileArrListFiles;
        File file = logDir;
        if (file != null && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
        PrintWriter printWriter = writer;
        if (printWriter != null) {
            printWriter.close();
        }
        writer = null;
        currentDate = "";
    }

    public final long totalSize() {
        File[] fileArrListFiles;
        File fileResolveLogDir = resolveLogDir();
        long length = 0;
        if (fileResolveLogDir != null && (fileArrListFiles = fileResolveLogDir.listFiles()) != null) {
            for (File it : fileArrListFiles) {
                length += it.length();
            }
        }
        return length;
    }

    private final void pruneOldLogs() {
        File[] fileArrListFiles;
        long cutoff = System.currentTimeMillis() - 1296000000;
        File file = logDir;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < cutoff) {
                file2.delete();
            }
        }
    }
}
