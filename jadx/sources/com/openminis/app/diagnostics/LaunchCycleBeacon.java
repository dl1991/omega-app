package com.openminis.app.diagnostics;

import android.content.Context;
import android.os.Process;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LaunchCycleBeacon.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J \u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0017\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020 H\u0002J\u0018\u0010&\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/diagnostics/LaunchCycleBeacon;", "", "<init>", "()V", "FILE_NAME", "", "TAG", "value", "", "lastCycleWasCrash", "getLastCycleWasCrash", "()Z", "", "lastRestartCount", "getLastRestartCount", "()I", "RESTART_COUNT_FORCE_HOME_THRESHOLD", "shouldForceHomeOnLaunch", "recordLaunch", "", "context", "Landroid/content/Context;", "countRecentCrashLaunches", "tail", "readLastSessionId", "recordCleanExit", "beaconFile", "Ljava/io/File;", "readTail", "file", "classifyPrevious", MainScreenWatch.KEY_NOW, "", "parseTs", "line", "(Ljava/lang/String;)Ljava/lang/Long;", "isoLocal", "ms", "appendLine", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LaunchCycleBeacon {
    private static final String FILE_NAME = "launch-beacon.log";
    public static final int RESTART_COUNT_FORCE_HOME_THRESHOLD = 3;
    private static final String TAG = "LaunchBeacon";
    private static volatile boolean lastCycleWasCrash;
    private static volatile int lastRestartCount;
    public static final LaunchCycleBeacon INSTANCE = new LaunchCycleBeacon();
    public static final int $stable = 8;

    private LaunchCycleBeacon() {
    }

    public final boolean getLastCycleWasCrash() {
        return lastCycleWasCrash;
    }

    public final int getLastRestartCount() {
        return lastRestartCount;
    }

    public final boolean shouldForceHomeOnLaunch() {
        return lastCycleWasCrash && lastRestartCount > 3;
    }

    public final void recordLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = beaconFile(context);
        String previousTail = readTail(file);
        long now = System.currentTimeMillis();
        String nowIso = isoLocal(now);
        String previousVerdict = classifyPrevious(previousTail, context, now);
        lastCycleWasCrash = StringsKt.startsWith$default(previousVerdict, "crash_or_stall", false, 2, (Object) null);
        AppLogger.INSTANCE.info(TAG, "launch verdict for previous cycle: " + previousVerdict);
        if (StringsKt.startsWith$default(previousVerdict, "crash_or_stall", false, 2, (Object) null)) {
            int restartCount = countRecentCrashLaunches(previousTail, context);
            lastRestartCount = restartCount;
            String lastSessionId = readLastSessionId(context);
            AppLogger.INSTANCE.warning(TAG, "[Perf][LongCtx] step=launchBeacon.crashOrStall reason=" + StringsKt.substringBefore$default(previousVerdict, ' ', (String) null, 2, (Object) null) + " detail=" + StringsKt.substringBefore$default(StringsKt.substringAfter(previousVerdict, '(', ""), ')', (String) null, 2, (Object) null) + " restartCount=" + restartCount + " lastSessionId=" + lastSessionId);
        } else {
            lastRestartCount = 0;
        }
        appendLine(file, "[" + nowIso + "] launch pid=" + Process.myPid());
    }

    private final int countRecentCrashLaunches(String tail, Context context) {
        int count$iv;
        int count$iv2;
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) tail, new char[]{'\n'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable lines = (List) destination$iv$iv;
        Iterable $this$count$iv = lines;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                String it2 = (String) element$iv;
                if (StringsKt.contains$default((CharSequence) it2, (CharSequence) " launch ", false, 2, (Object) null) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int launches = count$iv;
        Iterable $this$count$iv2 = lines;
        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
            count$iv2 = 0;
        } else {
            count$iv2 = 0;
            for (Object element$iv2 : $this$count$iv2) {
                String it3 = (String) element$iv2;
                if (StringsKt.contains$default((CharSequence) it3, (CharSequence) " clean_exit ", false, 2, (Object) null) && (count$iv2 = count$iv2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int cleanExits = count$iv2;
        return RangesKt.coerceAtLeast(launches - cleanExits, 0);
    }

    private final String readLastSessionId(Context context) {
        Object maxElem$iv;
        List<String> groupValues;
        String str;
        try {
            File logsDir = new File(context.getFilesDir(), Routes.LOGS);
            File[] fileArrListFiles = logsDir.listFiles();
            if (fileArrListFiles != null) {
                Collection destination$iv$iv = new ArrayList();
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file = fileArrListFiles[i];
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    File[] fileArr = fileArrListFiles;
                    if (StringsKt.startsWith$default(name, "stall-", false, 2, (Object) null)) {
                        destination$iv$iv.add(file);
                    }
                    i++;
                    fileArrListFiles = fileArr;
                }
                Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
                Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    maxElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        File it = (File) maxElem$iv;
                        long maxValue$iv = it.lastModified();
                        do {
                            Object e$iv = iterator$iv.next();
                            File it2 = (File) e$iv;
                            long v$iv = it2.lastModified();
                            if (maxValue$iv < v$iv) {
                                maxElem$iv = e$iv;
                                maxValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                } else {
                    maxElem$iv = null;
                }
                File stall = (File) maxElem$iv;
                if (stall != null) {
                    Reader inputStreamReader = new InputStreamReader(new FileInputStream(stall), Charsets.UTF_8);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    try {
                        BufferedReader it3 = bufferedReader;
                        String head = StringsKt.take(TextStreamsKt.readText(it3), 2000);
                        CloseableKt.closeFinally(bufferedReader, null);
                        MatchResult matchResultFind$default = Regex.find$default(new Regex("session[=:]\\s*([0-9a-fA-F-]{8,})"), head, 0, 2, null);
                        return (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? "unknown" : str;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
            }
            return "unknown";
        } catch (Throwable th3) {
            return "unknown";
        }
    }

    public final void recordCleanExit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long now = System.currentTimeMillis();
        appendLine(beaconFile(context), "[" + isoLocal(now) + "] clean_exit pid=" + Process.myPid());
    }

    private final File beaconFile(Context context) {
        File it = new File(context.getFilesDir(), Routes.LOGS);
        it.mkdirs();
        return new File(it, FILE_NAME);
    }

    private final String readTail(File file) {
        if (!file.exists() || file.length() == 0) {
            return "";
        }
        try {
            long len = file.length();
            long start = RangesKt.coerceAtLeast(len - ((long) 16384), 0L);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                RandomAccessFile raf = randomAccessFile;
                raf.seek(start);
                byte[] bytes = new byte[(int) (len - start)];
                raf.readFully(bytes);
                String str = new String(bytes, Charsets.UTF_8);
                CloseableKt.closeFinally(randomAccessFile, null);
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(randomAccessFile, th);
                    throw th2;
                }
            }
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "tail read failed: " + t.getMessage());
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0130  */
    private final String classifyPrevious(String tail, Context context, long now) {
        List listEmptyList;
        Object element$iv;
        Object element$iv2;
        boolean z;
        String it;
        String it2;
        if (StringsKt.isBlank(tail)) {
            return "first_launch";
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) tail, new char[]{'\n'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (!StringsKt.isBlank(it3)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List lines = (List) destination$iv$iv;
        ListIterator iterator$iv = lines.listIterator(lines.size());
        do {
            listEmptyList = null;
            if (iterator$iv.hasPrevious()) {
                element$iv = iterator$iv.previous();
                it2 = (String) element$iv;
            } else {
                element$iv = null;
                break;
            }
        } while (!StringsKt.contains$default((CharSequence) it2, (CharSequence) " launch ", false, 2, (Object) null));
        String str = (String) element$iv;
        if (str == null) {
            return "no_prior_launch";
        }
        String lastLaunch = str;
        ListIterator iterator$iv2 = lines.listIterator(lines.size());
        do {
            if (iterator$iv2.hasPrevious()) {
                element$iv2 = iterator$iv2.previous();
                it = (String) element$iv2;
            } else {
                element$iv2 = null;
                break;
            }
        } while (!StringsKt.contains$default((CharSequence) it, (CharSequence) " clean_exit ", false, 2, (Object) null));
        String lastCleanExit = (String) element$iv2;
        boolean cleanExitAfterLaunch = lastCleanExit != null && lines.indexOf(lastCleanExit) > lines.indexOf(lastLaunch);
        if (cleanExitAfterLaunch) {
            return "clean_exit";
        }
        File logsDir = new File(context.getFilesDir(), Routes.LOGS);
        Long ts = parseTs(lastLaunch);
        if (ts == null) {
            return "ambiguous_no_timestamp";
        }
        long previousLaunchMs = ts.longValue();
        File[] fileArrListFiles = logsDir.listFiles();
        if (fileArrListFiles != null) {
            Collection destination$iv$iv2 = new ArrayList();
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file = fileArrListFiles[i];
                String name = file.getName();
                Intrinsics.checkNotNull(name);
                int i2 = length;
                List lines2 = lines;
                String lastLaunch2 = lastLaunch;
                String lastCleanExit2 = lastCleanExit;
                if (StringsKt.startsWith$default(name, "crash-", false, 2, (Object) null) || StringsKt.startsWith$default(name, "native-crash-", false, 2, (Object) null) || StringsKt.startsWith$default(name, "stall-", false, 2, (Object) null)) {
                    long jLastModified = file.lastModified();
                    if (previousLaunchMs <= jLastModified && jLastModified <= now) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    destination$iv$iv2.add(file);
                }
                i++;
                lastLaunch = lastLaunch2;
                lastCleanExit = lastCleanExit2;
                length = i2;
                lines = lines2;
            }
            listEmptyList = (List) destination$iv$iv2;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List crashLogs = listEmptyList;
        if (!crashLogs.isEmpty()) {
            return "crash_or_stall (" + CollectionsKt.joinToString$default(crashLogs, null, null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.LaunchCycleBeacon$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LaunchCycleBeacon.classifyPrevious$lambda$12((File) obj);
                }
            }, 31, null) + ")";
        }
        long ageMs = now - previousLaunchMs;
        return "silent_kill (uptime_was=" + ageMs + "ms)";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence classifyPrevious$lambda$12(File it) {
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    private final Long parseTs(String line) {
        int open = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.BEGIN_LIST, 0, false, 6, (Object) null);
        int close = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.END_LIST, 0, false, 6, (Object) null);
        if (open != 0 || close <= 0) {
            return null;
        }
        String iso = line.substring(1, close);
        Intrinsics.checkNotNullExpressionValue(iso, "substring(...)");
        try {
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
            fmt.setTimeZone(TimeZone.getDefault());
            Date date = fmt.parse(iso);
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    private final String isoLocal(long ms) {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        fmt.setTimeZone(TimeZone.getDefault());
        String str = fmt.format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void appendLine(File file, String line) {
        try {
            FilesKt.appendText$default(file, line + StringUtils.LF, null, 2, null);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "append failed: " + t.getMessage());
        }
    }
}
