package com.openminis.app.crash;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.net.MailTo;
import androidx.navigation.compose.DialogNavigator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.R;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: CrashFrequencyDetector.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001`B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0007J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0010\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0018\u0010%\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010'\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\"H\u0007J\b\u0010,\u001a\u00020\u001fH\u0007J\u001d\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0000¢\u0006\u0002\b0J%\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0000¢\u0006\u0002\b3J\u000e\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u000206Jb\u00107\u001a\u00020\u001a2\u0006\u00108\u001a\u0002092\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192@\b\u0002\u0010;\u001a:\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\u001a\u0018\u00010<J$\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u00122\u0006\u0010!\u001a\u00020\"2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002JF\u0010G\u001a\u00020\u001a2\u0006\u00108\u001a\u0002092\f\u0010H\u001a\b\u0012\u0004\u0012\u00020E0\u00122\u0018\u0010I\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u001a0J2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0018\u0010L\u001a\u00020\u001a2\u0006\u00108\u001a\u0002092\u0006\u0010M\u001a\u00020NH\u0002Jp\u0010O\u001a\u00020\u001a2\u0006\u00108\u001a\u0002092\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192@\b\u0002\u0010;\u001a:\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\u001a\u0018\u00010<H\u0002J$\u0010Q\u001a\u00020\u001a2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\"H\u0002J6\u0010S\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010T\u001a\u00020\u001f2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002J(\u0010U\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010V\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020YH\u0002J \u0010Z\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010X\u001a\u00020Y2\u0006\u0010W\u001a\u00020\u0005H\u0002Jl\u0010[\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122<\u0010;\u001a8\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\u001a0<2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002J.\u0010\\\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002J \u0010]\u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\"2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010^\u001a\u00020\u00052\u0006\u0010_\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R.\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/openminis/app/crash/CrashFrequencyDetector;", "", "<init>", "()V", "TAG", "", "WINDOW_MS", "", "THRESHOLD", "", "SUPPRESSED_THRESHOLD", "PREFS", "KEY_DISMISSED_AT", "KEY_FORCE_HOME_UNTIL", "FORCE_HOME_GRACE_MS", "KEY_SUPPRESS_UNTIL", "SUPPRESS_AFTER_DISMISS_MS", "value", "", "Ljava/io/File;", "pendingShareFiles", "getPendingShareFiles", "()Ljava/util/List;", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function0;", "", "registerSafeModeClearedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "fireSafeModeCleared", "setSafeMode", "", "getDismissedAt", "ctx", "Landroid/content/Context;", "setDismissedAt", "ts", "setSuppressUntil", "getSuppressUntil", "setForceHomeUntil", "shouldForceHomeOnLaunch", "context", "_safeMode", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSafeMode", "thresholdFor", MainScreenWatch.KEY_NOW, "suppressUntil", "thresholdFor$app_githubDebug", "tripsSafeMode", "recent", "tripsSafeMode$app_githubDebug", "checkAtLaunch", KnowledgeIndex.APP, "Landroid/app/Application;", "maybeShowOnActivity", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "onClosed", "saveLauncher", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, ArchiveStreamFactory.ZIP, "onSaveDone", "PICK_CRASH_WINDOW_MS", "PICK_CRASH_LIMIT", "PICK_RUN_LOG_WINDOW_MS", "buildPickableEntries", "Lcom/openminis/app/crash/CrashFrequencyDetector$PickableEntry;", "triggerFiles", "showFilePickerDialog", "entries", "onContinue", "Lkotlin/Function1;", "onCancel", "applyRoundedBackground", DialogNavigator.NAME, "Landroid/app/AlertDialog;", "showMethodPicker", "files", "finishClose", "dismissContext", "dispatchZippedShare", "emailOnly", "tryLaunchMailto", "recipient", "subject", "attachment", "Landroid/net/Uri;", "tryLaunchShare", "dispatchZippedSaveViaPicker", "dispatchZippedSave", "packageZip", "formatBytes", "bytes", "PickableEntry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CrashFrequencyDetector {
    private static final long FORCE_HOME_GRACE_MS = 3600000;
    private static final String KEY_DISMISSED_AT = "dismissed_at";
    private static final String KEY_FORCE_HOME_UNTIL = "force_home_until";
    private static final String KEY_SUPPRESS_UNTIL = "suppress_until";
    private static final int PICK_CRASH_LIMIT = 10;
    private static final long PICK_CRASH_WINDOW_MS = 86400000;
    private static final long PICK_RUN_LOG_WINDOW_MS = 259200000;
    private static final String PREFS = "crash_freq_prefs";
    private static final int SUPPRESSED_THRESHOLD = 5;
    private static final long SUPPRESS_AFTER_DISMISS_MS = 86400000;
    private static final String TAG = "CrashFreqDetector";
    private static final int THRESHOLD = 2;
    private static final long WINDOW_MS = 3600000;
    private static volatile List<? extends File> pendingShareFiles;
    public static final CrashFrequencyDetector INSTANCE = new CrashFrequencyDetector();
    private static final CopyOnWriteArrayList<Function0<Unit>> listeners = new CopyOnWriteArrayList<>();
    private static final AtomicBoolean _safeMode = new AtomicBoolean(false);
    public static final int $stable = 8;

    private CrashFrequencyDetector() {
    }

    public final List<File> getPendingShareFiles() {
        return pendingShareFiles;
    }

    @JvmStatic
    public static final Function0<Unit> registerSafeModeClearedListener(final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.add(listener);
        return new Function0() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrashFrequencyDetector.registerSafeModeClearedListener$lambda$0(listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerSafeModeClearedListener$lambda$0(Function0 $listener) {
        listeners.remove($listener);
        return Unit.INSTANCE;
    }

    private final void fireSafeModeCleared() {
        Iterable $this$forEach$iv = CollectionsKt.toList(listeners);
        for (Object element$iv : $this$forEach$iv) {
            Function0 it = (Function0) element$iv;
            CrashFrequencyDetector crashFrequencyDetector = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                it.invoke();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final void setSafeMode(boolean value) {
        boolean was = _safeMode.getAndSet(value);
        if (was && !value) {
            Log.i(TAG, "safe-mode cleared, firing " + listeners.size() + " listener(s)");
            fireSafeModeCleared();
        }
    }

    private final long getDismissedAt(Context ctx) {
        try {
            return ctx.getSharedPreferences(PREFS, 0).getLong(KEY_DISMISSED_AT, 0L);
        } catch (Throwable t) {
            Log.w(TAG, "getDismissedAt failed: " + t.getMessage());
            return 0L;
        }
    }

    private final void setDismissedAt(Context ctx, long ts) {
        try {
            ctx.getSharedPreferences(PREFS, 0).edit().putLong(KEY_DISMISSED_AT, ts).apply();
        } catch (Throwable t) {
            Log.w(TAG, "setDismissedAt failed: " + t.getMessage());
        }
    }

    private final void setSuppressUntil(Context ctx, long ts) {
        try {
            ctx.getSharedPreferences(PREFS, 0).edit().putLong(KEY_SUPPRESS_UNTIL, ts).apply();
        } catch (Throwable t) {
            Log.w(TAG, "setSuppressUntil failed: " + t.getMessage());
        }
    }

    private final long getSuppressUntil(Context ctx) {
        try {
            return ctx.getSharedPreferences(PREFS, 0).getLong(KEY_SUPPRESS_UNTIL, 0L);
        } catch (Throwable th) {
            return 0L;
        }
    }

    private final void setForceHomeUntil(Context ctx, long ts) {
        try {
            ctx.getSharedPreferences(PREFS, 0).edit().putLong(KEY_FORCE_HOME_UNTIL, ts).apply();
        } catch (Throwable t) {
            Log.w(TAG, "setForceHomeUntil failed: " + t.getMessage());
        }
    }

    @JvmStatic
    public static final boolean shouldForceHomeOnLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            long until = context.getSharedPreferences(PREFS, 0).getLong(KEY_FORCE_HOME_UNTIL, 0L);
            return until > 0 && System.currentTimeMillis() < until;
        } catch (Throwable th) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean isSafeMode() {
        return _safeMode.get();
    }

    public final int thresholdFor$app_githubDebug(long now, long suppressUntil) {
        return (suppressUntil <= 0 || now >= suppressUntil) ? 2 : 5;
    }

    public final boolean tripsSafeMode$app_githubDebug(int recent, long now, long suppressUntil) {
        return recent >= thresholdFor$app_githubDebug(now, suppressUntil);
    }

    public final void checkAtLaunch(Application app) {
        String str;
        Collection destination$iv$iv;
        Intrinsics.checkNotNullParameter(app, "app");
        try {
            long now0 = System.currentTimeMillis();
            long suppressUntil = getSuppressUntil(app);
            int threshold = thresholdFor$app_githubDebug(now0, suppressUntil);
            File logsDir = new File(app.getFilesDir(), Routes.LOGS);
            if (!logsDir.isDirectory()) {
                pendingShareFiles = null;
                return;
            }
            File[] all = logsDir.listFiles(new FileFilter() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda17
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return CrashFrequencyDetector.checkAtLaunch$lambda$3(file);
                }
            });
            if (all == null) {
                return;
            }
            long now = System.currentTimeMillis();
            long rawDismissedAt = getDismissedAt(app);
            long j = 0;
            if (rawDismissedAt > 0 && now - rawDismissedAt <= 3600000) {
                j = rawDismissedAt;
            }
            long dismissedAt = j;
            File[] fileArr = all;
            Collection destination$iv$iv2 = new ArrayList();
            File[] fileArr2 = fileArr;
            int length = fileArr2.length;
            int i = 0;
            while (i < length) {
                File it = fileArr2[i];
                long mt = it.lastModified();
                File[] fileArr3 = fileArr;
                long dismissedAt2 = dismissedAt;
                if (mt > dismissedAt2 && now - mt <= 3600000) {
                    destination$iv$iv = destination$iv$iv2;
                    destination$iv$iv.add(it);
                } else {
                    destination$iv$iv = destination$iv$iv2;
                }
                i++;
                destination$iv$iv2 = destination$iv$iv;
                length = length;
                fileArr2 = fileArr2;
                dismissedAt = dismissedAt2;
                fileArr = fileArr3;
            }
            long dismissedAt3 = dismissedAt;
            List recent = (List) destination$iv$iv2;
            int length2 = all.length;
            int size = recent.size();
            if (threshold == 5) {
                str = " (user dismissed; raised threshold, " + ((suppressUntil - now0) / 60000) + " min of suppress left)";
            } else {
                str = "";
            }
            Log.i(TAG, "checkAtLaunch: total=" + length2 + " recent=" + size + " threshold=" + threshold + " dismissedAt=" + dismissedAt3 + str);
            if (recent.size() < threshold) {
                pendingShareFiles = null;
                return;
            }
            List $this$sortedByDescending$iv = recent;
            pendingShareFiles = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.crash.CrashFrequencyDetector$checkAtLaunch$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    File it2 = (File) t2;
                    File it3 = (File) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it2.lastModified()), Long.valueOf(it3.lastModified()));
                }
            });
            setSafeMode(true);
            setForceHomeUntil(app, now + 3600000);
            Log.w(TAG, "Recent crashes: " + recent.size() + " in last hour — safe-mode ON, force-home grace set, will prompt on next Activity resume");
        } catch (Throwable t) {
            Log.w(TAG, "checkAtLaunch failed: " + t.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkAtLaunch$lambda$3(File f) {
        String n = f.getName();
        Intrinsics.checkNotNull(n);
        return (StringsKt.startsWith$default(n, "crash-", false, 2, (Object) null) || StringsKt.startsWith$default(n, "native-crash-", false, 2, (Object) null)) && StringsKt.endsWith$default(n, ".log", false, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void maybeShowOnActivity$default(CrashFrequencyDetector crashFrequencyDetector, Activity activity, Function0 function0, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        crashFrequencyDetector.maybeShowOnActivity(activity, function0, function2);
    }

    public final void maybeShowOnActivity(final Activity activity, final Function0<Unit> onClosed, final Function2<? super File, ? super Function0<Unit>, Unit> saveLauncher) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<? extends File> list = pendingShareFiles;
        if (list == null) {
            if (onClosed != null) {
                onClosed.invoke();
                return;
            }
            return;
        }
        pendingShareFiles = null;
        try {
            long dismissAtCheckpoint = System.currentTimeMillis();
            setDismissedAt(activity, dismissAtCheckpoint);
            showFilePickerDialog(activity, buildPickableEntries(activity, list), new Function1() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CrashFrequencyDetector.maybeShowOnActivity$lambda$7(onClosed, activity, saveLauncher, (List) obj);
                }
            }, new Function0() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CrashFrequencyDetector.maybeShowOnActivity$lambda$8(onClosed, activity);
                }
            });
        } catch (Throwable t) {
            Log.w(TAG, "dialog failed: " + t.getMessage());
            setSafeMode(false);
            if (onClosed != null) {
                onClosed.invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit maybeShowOnActivity$lambda$7(Function0 $onClosed, Activity $activity, Function2 $saveLauncher, List selected) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        if (selected.isEmpty()) {
            INSTANCE.finishClose($onClosed, $activity);
            return Unit.INSTANCE;
        }
        INSTANCE.showMethodPicker($activity, selected, $onClosed, $saveLauncher);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit maybeShowOnActivity$lambda$8(Function0 $onClosed, Activity $activity) {
        INSTANCE.finishClose($onClosed, $activity);
        Log.i(TAG, "file picker cancelled — 24h suppress applied");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CrashFrequencyDetector.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/crash/CrashFrequencyDetector$PickableEntry;", "", "file", "Ljava/io/File;", "label", "", "section", "", "defaultChecked", "", "<init>", "(Ljava/io/File;Ljava/lang/String;IZ)V", "getFile", "()Ljava/io/File;", "getLabel", "()Ljava/lang/String;", "getSection", "()I", "getDefaultChecked", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class PickableEntry {
        private final boolean defaultChecked;
        private final File file;
        private final String label;
        private final int section;

        public static /* synthetic */ PickableEntry copy$default(PickableEntry pickableEntry, File file, String str, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                file = pickableEntry.file;
            }
            if ((i2 & 2) != 0) {
                str = pickableEntry.label;
            }
            if ((i2 & 4) != 0) {
                i = pickableEntry.section;
            }
            if ((i2 & 8) != 0) {
                z = pickableEntry.defaultChecked;
            }
            return pickableEntry.copy(file, str, i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSection() {
            return this.section;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getDefaultChecked() {
            return this.defaultChecked;
        }

        public final PickableEntry copy(File file, String label, int section, boolean defaultChecked) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(label, "label");
            return new PickableEntry(file, label, section, defaultChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PickableEntry)) {
                return false;
            }
            PickableEntry pickableEntry = (PickableEntry) other;
            return Intrinsics.areEqual(this.file, pickableEntry.file) && Intrinsics.areEqual(this.label, pickableEntry.label) && this.section == pickableEntry.section && this.defaultChecked == pickableEntry.defaultChecked;
        }

        public int hashCode() {
            return (((((this.file.hashCode() * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.section)) * 31) + Boolean.hashCode(this.defaultChecked);
        }

        public String toString() {
            return "PickableEntry(file=" + this.file + ", label=" + this.label + ", section=" + this.section + ", defaultChecked=" + this.defaultChecked + ")";
        }

        public PickableEntry(File file, String label, int section, boolean defaultChecked) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(label, "label");
            this.file = file;
            this.label = label;
            this.section = section;
            this.defaultChecked = defaultChecked;
        }

        public final File getFile() {
            return this.file;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getSection() {
            return this.section;
        }

        public final boolean getDefaultChecked() {
            return this.defaultChecked;
        }
    }

    private final List<PickableEntry> buildPickableEntries(Context ctx, List<? extends File> triggerFiles) {
        File logsDir = new File(ctx.getFilesDir(), Routes.LOGS);
        long now = System.currentTimeMillis();
        List<? extends File> $this$map$iv = triggerFiles;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((File) item$iv$iv).getAbsolutePath());
        }
        HashSet triggerSet = CollectionsKt.toHashSet((List) destination$iv$iv);
        File[] fileArrListFiles = logsDir.listFiles(new FileFilter() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda15
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return CrashFrequencyDetector.buildPickableEntries$lambda$10(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Iterable $this$filter$iv = ArraysKt.toList(fileArrListFiles);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            File it = (File) element$iv$iv;
            if (triggerSet.contains(it.getAbsolutePath()) || now - it.lastModified() <= 86400000) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv2;
        List<File> crashes = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.crash.CrashFrequencyDetector$buildPickableEntries$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it2 = (File) t2;
                File it3 = (File) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.lastModified()), Long.valueOf(it3.lastModified()));
            }
        }), 10);
        File[] fileArrListFiles2 = logsDir.listFiles(new FileFilter() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda16
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return CrashFrequencyDetector.buildPickableEntries$lambda$13(file);
            }
        });
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        Iterable $this$filter$iv2 = ArraysKt.toList(fileArrListFiles2);
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (now - ((File) element$iv$iv2).lastModified() <= PICK_RUN_LOG_WINDOW_MS) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        Iterable $this$sortedByDescending$iv2 = (List) destination$iv$iv3;
        List<File> dailyLogs = CollectionsKt.sortedWith($this$sortedByDescending$iv2, new Comparator() { // from class: com.openminis.app.crash.CrashFrequencyDetector$buildPickableEntries$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it2 = (File) t2;
                File it3 = (File) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.lastModified()), Long.valueOf(it3.lastModified()));
            }
        });
        List out = new ArrayList();
        SimpleDateFormat timeFmt = new SimpleDateFormat("MM-dd HH:mm", Locale.US);
        for (File f : crashes) {
            Intrinsics.checkNotNull(f);
            out.add(new PickableEntry(f, f.getName() + "  ·  " + formatBytes(f.length()) + "  ·  " + timeFmt.format(new Date(f.lastModified())), 0, true));
            dailyLogs = dailyLogs;
            logsDir = logsDir;
            now = now;
        }
        for (File f2 : dailyLogs) {
            Intrinsics.checkNotNull(f2);
            out.add(new PickableEntry(f2, f2.getName() + "  ·  " + formatBytes(f2.length()), 1, false));
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildPickableEntries$lambda$10(File f) {
        String n = f.getName();
        Intrinsics.checkNotNull(n);
        return (StringsKt.startsWith$default(n, "crash-", false, 2, (Object) null) || StringsKt.startsWith$default(n, "native-crash-", false, 2, (Object) null)) && StringsKt.endsWith$default(n, ".log", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildPickableEntries$lambda$13(File f) {
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!StringsKt.startsWith$default(name, "minis-", false, 2, (Object) null)) {
            return false;
        }
        String name2 = f.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return StringsKt.endsWith$default(name2, ".log", false, 2, (Object) null);
    }

    private final void showFilePickerDialog(Activity activity, final List<PickableEntry> entries, final Function1<? super List<? extends File>, Unit> onContinue, final Function0<Unit> onCancel) {
        final ArrayList checkBoxes = new ArrayList(entries.size());
        float density = activity.getResources().getDisplayMetrics().density;
        LinearLayout column = new LinearLayout(activity);
        column.setOrientation(1);
        column.setPadding(showFilePickerDialog$dp(density, 20), showFilePickerDialog$dp(density, 8), showFilePickerDialog$dp(density, 20), showFilePickerDialog$dp(density, 8));
        int lastSection = -1;
        List<PickableEntry> $this$forEachIndexed$iv = entries;
        int $i$f$forEachIndexed = 0;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PickableEntry e = (PickableEntry) item$iv;
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            if (e.getSection() != lastSection) {
                int lastSection2 = e.getSection();
                TextView $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2417 = new TextView(activity);
                int lastSection3 = e.getSection() == 0 ? R.string.crash_freq_pick_section_crashes : R.string.crash_freq_pick_section_logs;
                $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2417.setText(activity.getString(lastSection3));
                $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2417.setTextSize(2, 12.0f);
                $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2417.setPadding(0, index$iv == 0 ? 0 : showFilePickerDialog$dp(density, 12), 0, showFilePickerDialog$dp(density, 4));
                $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2417.setAlpha(0.6f);
                column.addView($this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2417);
                lastSection = lastSection2;
            }
            CheckBox $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2418 = new CheckBox(activity);
            $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2418.setText(e.getLabel());
            $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2418.setChecked(e.getDefaultChecked());
            $this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2418.setTextSize(2, 13.0f);
            checkBoxes.add($this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2418);
            column.addView($this$showFilePickerDialog_u24lambda_u2419_u24lambda_u2418);
            index$iv = index$iv2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            density = density;
            $i$f$forEachIndexed = $i$f$forEachIndexed;
        }
        ScrollView $this$showFilePickerDialog_u24lambda_u2420 = new ScrollView(activity);
        $this$showFilePickerDialog_u24lambda_u2420.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        $this$showFilePickerDialog_u24lambda_u2420.addView(column);
        AlertDialog dialog = new AlertDialog.Builder(activity).setTitle(R.string.crash_freq_pick_files_title).setView($this$showFilePickerDialog_u24lambda_u2420).setPositiveButton(R.string.crash_freq_pick_continue, new DialogInterface.OnClickListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CrashFrequencyDetector.showFilePickerDialog$lambda$22(entries, onContinue, checkBoxes, dialogInterface, i);
            }
        }).setNegativeButton(R.string.crash_freq_dialog_dismiss, new DialogInterface.OnClickListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                onCancel.invoke();
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                onCancel.invoke();
            }
        }).create();
        Intrinsics.checkNotNull(dialog);
        applyRoundedBackground(activity, dialog);
        dialog.show();
    }

    private static final int showFilePickerDialog$dp(float density, int v) {
        return (int) (v * density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFilePickerDialog$lambda$22(List $entries, Function1 $onContinue, ArrayList $checkBoxes, DialogInterface dialogInterface, int i) {
        List $this$mapIndexedNotNull$iv = $entries;
        Collection destination$iv$iv = new ArrayList();
        int index$iv$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$mapIndexedNotNull$iv) {
            int index$iv$iv$iv2 = index$iv$iv$iv + 1;
            if (index$iv$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PickableEntry e = (PickableEntry) item$iv$iv$iv;
            int i2 = index$iv$iv$iv;
            Iterable $this$mapIndexedNotNull$iv2 = $this$mapIndexedNotNull$iv;
            File file = ((CheckBox) $checkBoxes.get(i2)).isChecked() ? e.getFile() : null;
            if (file != null) {
                destination$iv$iv.add(file);
            }
            $this$mapIndexedNotNull$iv = $this$mapIndexedNotNull$iv2;
            index$iv$iv$iv = index$iv$iv$iv2;
        }
        $onContinue.invoke((List) destination$iv$iv);
    }

    private final void applyRoundedBackground(Activity activity, final AlertDialog dialog) {
        int i;
        try {
            float density = activity.getResources().getDisplayMetrics().density;
            CrashFrequencyDetector crashFrequencyDetector = this;
            TypedValue tv = new TypedValue();
            if (activity.getTheme().resolveAttribute(android.R.attr.colorBackground, tv, true)) {
                i = tv.data;
            } else {
                i = -1;
            }
            int bgColor = i;
            final GradientDrawable $this$applyRoundedBackground_u24lambda_u2426 = new GradientDrawable();
            $this$applyRoundedBackground_u24lambda_u2426.setShape(0);
            $this$applyRoundedBackground_u24lambda_u2426.setCornerRadius(24.0f * density);
            $this$applyRoundedBackground_u24lambda_u2426.setColor(bgColor);
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    CrashFrequencyDetector.applyRoundedBackground$lambda$27(dialog, $this$applyRoundedBackground_u24lambda_u2426, dialogInterface);
                }
            });
        } catch (Throwable t) {
            Log.w(TAG, "applyRoundedBackground failed: " + t.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyRoundedBackground$lambda$27(AlertDialog $dialog, GradientDrawable $bg, DialogInterface it) {
        Window window = $dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable($bg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showMethodPicker$default(CrashFrequencyDetector crashFrequencyDetector, Activity activity, List list, Function0 function0, Function2 function2, int i, Object obj) {
        if ((i & 8) != 0) {
            function2 = null;
        }
        crashFrequencyDetector.showMethodPicker(activity, list, function0, function2);
    }

    private final void showMethodPicker(final Activity activity, final List<? extends File> files, final Function0<Unit> onClosed, final Function2<? super File, ? super Function0<Unit>, Unit> saveLauncher) {
        float density = activity.getResources().getDisplayMetrics().density;
        LinearLayout $this$showMethodPicker_u24lambda_u2429 = new LinearLayout(activity);
        $this$showMethodPicker_u24lambda_u2429.setOrientation(1);
        $this$showMethodPicker_u24lambda_u2429.setPadding(showMethodPicker$dp$28(density, 8), showMethodPicker$dp$28(density, 8), showMethodPicker$dp$28(density, 8), showMethodPicker$dp$28(density, 8));
        AlertDialog[] dialogRef = {dlg};
        showMethodPicker$addRow(activity, $this$showMethodPicker_u24lambda_u2429, density, dialogRef, R.string.crash_freq_method_email, new Function0() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrashFrequencyDetector.showMethodPicker$lambda$32(activity, files, onClosed);
            }
        });
        showMethodPicker$addRow(activity, $this$showMethodPicker_u24lambda_u2429, density, dialogRef, R.string.crash_freq_method_share, new Function0() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrashFrequencyDetector.showMethodPicker$lambda$33(activity, files, onClosed);
            }
        });
        showMethodPicker$addRow(activity, $this$showMethodPicker_u24lambda_u2429, density, dialogRef, R.string.crash_freq_method_save, new Function0() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrashFrequencyDetector.showMethodPicker$lambda$34(saveLauncher, activity, files, onClosed);
            }
        });
        AlertDialog dlg = new AlertDialog.Builder(activity).setTitle(activity.getString(R.string.crash_freq_method_title, new Object[]{Integer.valueOf(files.size())})).setView($this$showMethodPicker_u24lambda_u2429).setNegativeButton(R.string.crash_freq_dialog_dismiss, new DialogInterface.OnClickListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CrashFrequencyDetector.showMethodPicker$lambda$35(onClosed, activity, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                CrashFrequencyDetector.showMethodPicker$lambda$36(onClosed, activity, dialogInterface);
            }
        }).create();
        Intrinsics.checkNotNull(dlg);
        applyRoundedBackground(activity, dlg);
        dlg.show();
    }

    private static final int showMethodPicker$dp$28(float density, int v) {
        return (int) (v * density);
    }

    private static final void showMethodPicker$addRow(Activity $activity, LinearLayout column, float density, final AlertDialog[] dialogRef, int textRes, final Function0<Unit> function0) {
        TextView $this$showMethodPicker_u24addRow_u24lambda_u2431 = new TextView($activity);
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setText($activity.getString(textRes));
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setTextSize(2, 16.0f);
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setGravity(16);
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setPadding(showMethodPicker$dp$28(density, 20), showMethodPicker$dp$28(density, 16), showMethodPicker$dp$28(density, 20), showMethodPicker$dp$28(density, 16));
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setClickable(true);
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setFocusable(true);
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setBackground(ContextCompat.getDrawable($activity, android.R.drawable.list_selector_background));
        $this$showMethodPicker_u24addRow_u24lambda_u2431.setOnClickListener(new View.OnClickListener() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CrashFrequencyDetector.showMethodPicker$addRow$lambda$31$lambda$30(dialogRef, function0, view);
            }
        });
        column.addView($this$showMethodPicker_u24addRow_u24lambda_u2431);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMethodPicker$addRow$lambda$31$lambda$30(AlertDialog[] $dialogRef, Function0 $action, View it) {
        AlertDialog alertDialog = $dialogRef[0];
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        $action.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMethodPicker$lambda$32(Activity $activity, List $files, Function0 $onClosed) {
        INSTANCE.dispatchZippedShare($activity, $files, true, $onClosed);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMethodPicker$lambda$33(Activity $activity, List $files, Function0 $onClosed) {
        INSTANCE.dispatchZippedShare($activity, $files, false, $onClosed);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMethodPicker$lambda$34(Function2 $saveLauncher, Activity $activity, List $files, Function0 $onClosed) {
        if ($saveLauncher != null) {
            INSTANCE.dispatchZippedSaveViaPicker($activity, $files, $saveLauncher, $onClosed);
        } else {
            INSTANCE.dispatchZippedSave($activity, $files, $onClosed);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMethodPicker$lambda$35(Function0 $onClosed, Activity $activity, DialogInterface dialogInterface, int i) {
        INSTANCE.finishClose($onClosed, $activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMethodPicker$lambda$36(Function0 $onClosed, Activity $activity, DialogInterface it) {
        INSTANCE.finishClose($onClosed, $activity);
    }

    static /* synthetic */ void finishClose$default(CrashFrequencyDetector crashFrequencyDetector, Function0 function0, Context context, int i, Object obj) {
        if ((i & 2) != 0) {
            context = null;
        }
        crashFrequencyDetector.finishClose(function0, context);
    }

    private final void finishClose(Function0<Unit> onClosed, Context dismissContext) {
        if (dismissContext != null) {
            long until = System.currentTimeMillis() + 86400000;
            setSuppressUntil(dismissContext, until);
            Log.i(TAG, "user dismissed — suppress next 24h (until ts=" + until + ")");
        }
        setSafeMode(false);
        Log.i(TAG, "safe-mode OFF (flow finished)");
        if (onClosed != null) {
            onClosed.invoke();
        }
    }

    private final void dispatchZippedShare(Context ctx, List<? extends File> files, boolean emailOnly, final Function0<Unit> onClosed) {
        boolean launched;
        try {
            File zip = packageZip(ctx, files);
            if (zip == null) {
                CrashFrequencyDetector $this$dispatchZippedShare_u24lambda_u2437 = this;
                Toast.makeText(ctx, ctx.getString(R.string.crash_freq_zip_failed, "no files"), 1).show();
                finishClose$default($this$dispatchZippedShare_u24lambda_u2437, onClosed, null, 2, null);
                return;
            }
            String authority = ctx.getPackageName() + ".fileprovider";
            Uri uri = FileProvider.getUriForFile(ctx, authority, zip);
            String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date());
            String subject = ctx.getString(R.string.crash_freq_email_subject, date);
            Intrinsics.checkNotNullExpressionValue(subject, "getString(...)");
            if (emailOnly) {
                Intrinsics.checkNotNull(uri);
                launched = tryLaunchMailto(ctx, "dev@openminis.app", subject, uri);
            } else {
                Intrinsics.checkNotNull(uri);
                launched = tryLaunchShare(ctx, uri, subject);
            }
            if (!launched) {
                tryLaunchShare(ctx, uri, subject);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CrashFrequencyDetector.dispatchZippedShare$lambda$38(onClosed);
                }
            }, 500L);
        } catch (Throwable t) {
            Log.w(TAG, "share dispatch failed: " + t.getMessage());
            int i = R.string.crash_freq_zip_failed;
            String message = t.getMessage();
            if (message == null) {
                message = "";
            }
            Toast.makeText(ctx, ctx.getString(i, message), 1).show();
            finishClose$default(this, onClosed, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchZippedShare$lambda$38(Function0 $onClosed) {
        finishClose$default(INSTANCE, $onClosed, null, 2, null);
    }

    private final boolean tryLaunchMailto(Context ctx, String recipient, String subject, Uri attachment) {
        try {
            String body = ctx.getString(R.string.crash_freq_email_body);
            Intrinsics.checkNotNullExpressionValue(body, "getString(...)");
            Intent selector = new Intent("android.intent.action.SENDTO");
            selector.setData(Uri.parse(MailTo.MAILTO_SCHEME));
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/zip");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{recipient});
            intent.putExtra("android.intent.extra.SUBJECT", subject);
            intent.putExtra("android.intent.extra.TEXT", body);
            intent.putExtra("android.intent.extra.STREAM", attachment);
            intent.addFlags(1);
            intent.addFlags(268435456);
            intent.setSelector(selector);
            if (selector.resolveActivity(ctx.getPackageManager()) == null) {
                Log.w(TAG, "mailto selector: no email app resolved");
                return false;
            }
            ctx.startActivity(intent);
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "mailto launch failed: " + t.getMessage());
            return false;
        }
    }

    private final boolean tryLaunchShare(Context ctx, Uri attachment, String subject) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/zip");
            intent.putExtra("android.intent.extra.STREAM", attachment);
            intent.putExtra("android.intent.extra.SUBJECT", subject);
            intent.addFlags(1);
            Intent chooser = Intent.createChooser(intent, ctx.getString(R.string.crash_freq_share_chooser));
            chooser.addFlags(1);
            chooser.addFlags(268435456);
            ctx.startActivity(chooser);
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "share launch failed: " + t.getMessage());
            return false;
        }
    }

    private final void dispatchZippedSaveViaPicker(Context ctx, List<? extends File> files, Function2<? super File, ? super Function0<Unit>, Unit> saveLauncher, final Function0<Unit> onClosed) {
        try {
            File zip = packageZip(ctx, files);
            if (zip == null) {
                CrashFrequencyDetector $this$dispatchZippedSaveViaPicker_u24lambda_u2443 = this;
                Toast.makeText(ctx, ctx.getString(R.string.crash_freq_zip_failed, "no files"), 1).show();
                finishClose$default($this$dispatchZippedSaveViaPicker_u24lambda_u2443, onClosed, null, 2, null);
                return;
            }
            saveLauncher.invoke(zip, new Function0() { // from class: com.openminis.app.crash.CrashFrequencyDetector$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CrashFrequencyDetector.dispatchZippedSaveViaPicker$lambda$44(onClosed);
                }
            });
        } catch (Throwable t) {
            Log.w(TAG, "save (picker) failed: " + t.getMessage());
            int i = R.string.crash_freq_save_failed;
            String message = t.getMessage();
            if (message == null) {
                message = "";
            }
            Toast.makeText(ctx, ctx.getString(i, message), 1).show();
            finishClose$default(this, onClosed, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchZippedSaveViaPicker$lambda$44(Function0 $onClosed) {
        finishClose$default(INSTANCE, $onClosed, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0170  */
    private final void dispatchZippedSave(Context ctx, List<? extends File> files, Function0<Unit> onClosed) {
        String message;
        Throwable th;
        Throwable th2;
        String savedPath;
        try {
            File zip = packageZip(ctx, files);
            if (zip == null) {
                CrashFrequencyDetector $this$dispatchZippedSave_u24lambda_u2445 = this;
                Toast.makeText(ctx, ctx.getString(R.string.crash_freq_zip_failed, "no files"), 1).show();
                finishClose$default($this$dispatchZippedSave_u24lambda_u2445, onClosed, null, 2, null);
                finishClose$default(this, onClosed, null, 2, null);
                return;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ContentResolver resolver = ctx.getContentResolver();
                ContentValues $this$dispatchZippedSave_u24lambda_u2446 = new ContentValues();
                $this$dispatchZippedSave_u24lambda_u2446.put("_display_name", zip.getName());
                $this$dispatchZippedSave_u24lambda_u2446.put("mime_type", "application/zip");
                $this$dispatchZippedSave_u24lambda_u2446.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
                Uri target = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, $this$dispatchZippedSave_u24lambda_u2446);
                if (target == null) {
                    throw new IllegalStateException("MediaStore insert returned null");
                }
                OutputStream outputStreamOpenOutputStream = resolver.openOutputStream(target);
                try {
                    try {
                        OutputStream out = outputStreamOpenOutputStream;
                        if (out == null) {
                            throw new IllegalArgumentException("MediaStore openOutputStream returned null".toString());
                        }
                        FileInputStream fileInputStream = new FileInputStream(zip);
                        try {
                            FileInputStream input = fileInputStream;
                            ByteStreamsKt.copyTo$default(input, out, 0, 2, null);
                            CloseableKt.closeFinally(fileInputStream, null);
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                            savedPath = "Downloads/" + zip.getName();
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(fileInputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, th5);
                            throw th6;
                        }
                    }
                    Log.w(TAG, "save failed: " + t.getMessage());
                    int i = R.string.crash_freq_save_failed;
                    message = t.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    Toast.makeText(ctx, ctx.getString(i, message), 1).show();
                } finally {
                    finishClose$default(this, onClosed, null, 2, null);
                }
            } else {
                File downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                downloads.mkdirs();
                File dest = new File(downloads, zip.getName());
                FileInputStream fileInputStream2 = new FileInputStream(zip);
                try {
                    try {
                        FileInputStream input2 = fileInputStream2;
                        FileOutputStream out2 = new FileOutputStream(dest);
                        try {
                            try {
                                ByteStreamsKt.copyTo$default(input2, out2, 0, 2, null);
                                CloseableKt.closeFinally(out2, null);
                                CloseableKt.closeFinally(fileInputStream2, null);
                                savedPath = dest.getAbsolutePath();
                                Intrinsics.checkNotNull(savedPath);
                            } catch (Throwable th7) {
                                th2 = th7;
                                try {
                                    throw th2;
                                } catch (Throwable th8) {
                                    CloseableKt.closeFinally(out2, th2);
                                    throw th8;
                                }
                            }
                        } catch (Throwable th9) {
                            th2 = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        try {
                            throw th;
                        } catch (Throwable th11) {
                            CloseableKt.closeFinally(fileInputStream2, th);
                            throw th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    throw th;
                }
            }
            Toast.makeText(ctx, ctx.getString(R.string.crash_freq_save_success, savedPath), 1).show();
        } catch (Throwable t) {
            Log.w(TAG, "save failed: " + t.getMessage());
            int i2 = R.string.crash_freq_save_failed;
            message = t.getMessage();
            if (message == null) {
                message = "";
            }
            Toast.makeText(ctx, ctx.getString(i2, message), 1).show();
        }
    }

    private final File packageZip(Context ctx, List<? extends File> files) {
        int i;
        List<? extends File> $this$filter$iv = files;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            File it2 = (File) element$iv$iv;
            if (it2.exists() && it2.length() > 0) {
                i = 1;
            }
            if (i != 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<File> readable = (List) destination$iv$iv;
        boolean zIsEmpty = readable.isEmpty();
        Throwable th = null;
        if (zIsEmpty) {
            return null;
        }
        File $this$packageZip_u24lambda_u2453 = new File(ctx.getCacheDir(), "share");
        $this$packageZip_u24lambda_u2453.mkdirs();
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        File zipFile = new File($this$packageZip_u24lambda_u2453, "minis-logs-" + stamp + ".zip");
        OutputStream fileOutputStream = new FileOutputStream(zipFile);
        ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192));
        try {
            ZipOutputStream zout = zipOutputStream;
            byte[] buf = new byte[65536];
            for (File f : readable) {
                try {
                    zout.putNextEntry(new ZipEntry(f.getName()));
                    FileInputStream fileInputStream = new FileInputStream(f);
                    try {
                        FileInputStream fin = fileInputStream;
                        while (true) {
                            int n = fin.read(buf);
                            if (n <= 0) {
                                break;
                            }
                            zout.write(buf, i, n);
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, th);
                        zout.closeEntry();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable t) {
                    Log.w(TAG, "zip skip " + f.getName() + ": " + t.getMessage());
                    th = null;
                    i = 0;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
            return zipFile;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(zipOutputStream, th4);
                throw th5;
            }
        }
    }

    private final String formatBytes(long bytes) {
        if (bytes < 1024) {
            return bytes + "B";
        }
        if (bytes < 1048576) {
            return (bytes / ((long) 1024)) + "KB";
        }
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str + "MB";
    }
}
