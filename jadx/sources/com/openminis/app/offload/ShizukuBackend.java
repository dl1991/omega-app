package com.openminis.app.offload;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.diagnostics.ThreadNames;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import rikka.shizuku.Shizuku;
import rikka.sui.Sui;

/* JADX INFO: compiled from: ShizukuBackend.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\nJ\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\u001a\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0003J\u0016\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010\u001f\u001a\u00020\bJ\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J;\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140&2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u00142\u0006\u0010)\u001a\u00020*¢\u0006\u0002\u0010+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/openminis/app/offload/ShizukuBackend;", "", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onStateChanged", "Lkotlin/Function0;", "", "listenersRegistered", "", "binderReceivedListener", "Lrikka/shizuku/Shizuku$OnBinderReceivedListener;", "binderDeadListener", "Lrikka/shizuku/Shizuku$OnBinderDeadListener;", "permissionResultListener", "Lrikka/shizuku/Shizuku$OnRequestPermissionResultListener;", "isInstalled", "isSui", "installedManagerPackage", "", "isBinderAlive", "isPermissionGranted", "snapshot", "Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "registerListeners", "refresh", "openManagerApp", "context", "openInstallPage", ImagesContract.URL, "requestPermission", "versionOrUnknown", "", "uidOrUnknown", "runProcess", "Lcom/openminis/app/offload/ShizukuManager$ProcessResult;", "argv", "", "env", "cwd", "timeoutMs", "", "([Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;J)Lcom/openminis/app/offload/ShizukuManager$ProcessResult;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShizukuBackend {
    public static final String AXMANAGER_GITHUB_URL = "https://github.com/fahrez182/AxManager/releases";
    public static final int PERMISSION_REQUEST_CODE = 793165;
    public static final String SHIZUKU_GITHUB_URL = "https://github.com/RikkaApps/Shizuku/releases";
    public static final String SHIZUKU_PACKAGE = "moe.shizuku.privileged.api";
    public static final String SUI_GITHUB_URL = "https://github.com/RikkaApps/Sui";
    private static final String TAG = "ShizukuBackend";
    private final Context appContext;
    private final Shizuku.OnBinderDeadListener binderDeadListener;
    private final Shizuku.OnBinderReceivedListener binderReceivedListener;
    private boolean listenersRegistered;
    private volatile Function0<Unit> onStateChanged;
    private final Shizuku.OnRequestPermissionResultListener permissionResultListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final String AXMANAGER_PACKAGE = "frb.axeron.manager";
    private static final List<String> SHIZUKU_COMPATIBLE_PACKAGES = CollectionsKt.listOf((Object[]) new String[]{"moe.shizuku.privileged.api", AXMANAGER_PACKAGE});
    private static final AtomicBoolean polledFallbackLogged = new AtomicBoolean(false);

    public ShizukuBackend(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.binderReceivedListener = new Shizuku.OnBinderReceivedListener() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda2
            @Override // rikka.shizuku.Shizuku.OnBinderReceivedListener
            public final void onBinderReceived() {
                ShizukuBackend.binderReceivedListener$lambda$0(this.f$0);
            }
        };
        this.binderDeadListener = new Shizuku.OnBinderDeadListener() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda3
            @Override // rikka.shizuku.Shizuku.OnBinderDeadListener
            public final void onBinderDead() {
                ShizukuBackend.binderDeadListener$lambda$1(this.f$0);
            }
        };
        this.permissionResultListener = new Shizuku.OnRequestPermissionResultListener() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda4
            @Override // rikka.shizuku.Shizuku.OnRequestPermissionResultListener
            public final void onRequestPermissionResult(int i, int i2) {
                ShizukuBackend.permissionResultListener$lambda$2(this.f$0, i, i2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void binderReceivedListener$lambda$0(ShizukuBackend this$0) {
        AppLogger.INSTANCE.info(TAG, "binder received");
        Function0<Unit> function0 = this$0.onStateChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void binderDeadListener$lambda$1(ShizukuBackend this$0) {
        AppLogger.INSTANCE.warning(TAG, "binder died");
        Function0<Unit> function0 = this$0.onStateChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void permissionResultListener$lambda$2(ShizukuBackend this$0, int requestCode, int grantResult) {
        AppLogger.INSTANCE.info(TAG, "permission result code=" + requestCode + " grant=" + (grantResult == 0));
        Function0<Unit> function0 = this$0.onStateChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean isInstalled() {
        return installedManagerPackage() != null;
    }

    public final boolean isSui() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Sui.isSui()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final String installedManagerPackage() {
        Object element$iv;
        Object objM13175constructorimpl;
        Iterable $this$firstOrNull$iv = SHIZUKU_COMPATIBLE_PACKAGES;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String pkg = (String) element$iv;
            try {
                Result.Companion companion = Result.INSTANCE;
                ShizukuBackend $this$installedManagerPackage_u24lambda_u245_u24lambda_u244 = this;
                $this$installedManagerPackage_u24lambda_u245_u24lambda_u244.appContext.getPackageManager().getPackageInfo(pkg, 0);
                objM13175constructorimpl = Result.m13175constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            if (((Boolean) objM13175constructorimpl).booleanValue()) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    public final boolean isBinderAlive() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Shizuku.pingBinder()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean isPermissionGranted() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Shizuku.pingBinder() && Shizuku.checkSelfPermission() == 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final ShizukuManager.Snapshot snapshot() {
        boolean binderAlive = isBinderAlive();
        ShizukuManager.State state = INSTANCE.decideState(binderAlive, binderAlive && isPermissionGranted(), isInstalled());
        if (state == ShizukuManager.State.READY) {
            return new ShizukuManager.Snapshot(state, versionOrUnknown(), uidOrUnknown(), isSui());
        }
        return new ShizukuManager.Snapshot(state, 0, 0, binderAlive && isSui(), 6, null);
    }

    public final void registerListeners(Function0<Unit> onStateChanged) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(onStateChanged, "onStateChanged");
        this.onStateChanged = onStateChanged;
        if (this.listenersRegistered) {
            return;
        }
        this.listenersRegistered = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend $this$registerListeners_u24lambda_u248 = this;
            Shizuku.addBinderReceivedListenerSticky($this$registerListeners_u24lambda_u248.binderReceivedListener);
            Shizuku.addBinderDeadListener($this$registerListeners_u24lambda_u248.binderDeadListener);
            Shizuku.addRequestPermissionResultListener($this$registerListeners_u24lambda_u248.permissionResultListener);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "init listeners failed: " + it.getMessage());
        }
    }

    public final void refresh() {
        Function0<Unit> function0 = this.onStateChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void openManagerApp(Context context) {
        Intent intent;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        String pkg = installedManagerPackage();
        if (pkg != null && (intent = context.getPackageManager().getLaunchIntentForPackage(pkg)) != null) {
            intent.addFlags(268435456);
            try {
                Result.Companion companion = Result.INSTANCE;
                ShizukuBackend shizukuBackend = this;
                context.startActivity(intent);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                AppLogger.INSTANCE.warning(TAG, "open " + pkg + " failed: " + it.getMessage());
                return;
            }
            return;
        }
        openInstallPage(context, isSui() ? SUI_GITHUB_URL : SHIZUKU_GITHUB_URL);
    }

    public final void openInstallPage(Context context, String url) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            context.startActivity(intent);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "openInstallPage(" + url + ") failed: " + it.getMessage());
        }
    }

    public final void requestPermission() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Shizuku.pingBinder()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        if (((Boolean) objM13175constructorimpl).booleanValue()) {
            if (Shizuku.shouldShowRequestPermissionRationale()) {
                AppLogger.INSTANCE.warning(TAG, "permission permanently denied — user must enable in the manager app");
                return;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ShizukuBackend shizukuBackend2 = this;
                Shizuku.requestPermission(PERMISSION_REQUEST_CODE);
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
            if (it != null) {
                AppLogger.INSTANCE.warning(TAG, "requestPermission failed: " + it.getMessage());
            }
        }
    }

    private final int versionOrUnknown() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Shizuku.pingBinder() ? Shizuku.getVersion() : -1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    private final int uidOrUnknown() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Shizuku.pingBinder() ? Shizuku.getUid() : -1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    public final ShizukuManager.ProcessResult runProcess(String[] argv, String[] env, String cwd, long timeoutMs) throws InterruptedException {
        Object objM13175constructorimpl;
        boolean done;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(argv, "argv");
        if (!isPermissionGranted()) {
            return new ShizukuManager.ProcessResult(126, "", "shizuku not ready (state=" + snapshot().getState() + ")");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuBackend shizukuBackend = this;
            Method m = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            m.setAccessible(true);
            objM13175constructorimpl = Result.m13175constructorimpl(m.invoke(null, argv, env, cwd));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (thM13178exceptionOrNullimpl != null) {
            AppLogger.INSTANCE.warning(TAG, "newProcess reflection failed: " + thM13178exceptionOrNullimpl.getMessage());
            return new ShizukuManager.ProcessResult(1, "", "shizuku.newProcess unavailable: " + thM13178exceptionOrNullimpl.getMessage());
        }
        if (objM13175constructorimpl == null) {
            return new ShizukuManager.ProcessResult(1, "", "shizuku.newProcess returned null");
        }
        Object procAny = objM13175constructorimpl;
        Process process = procAny instanceof Process ? (Process) procAny : null;
        if (process == null) {
            return new ShizukuManager.ProcessResult(1, "", "shizuku.newProcess returned " + procAny.getClass().getName() + ", not java.lang.Process");
        }
        final Process proc = process;
        final StringBuilder out = new StringBuilder();
        final StringBuilder err = new StringBuilder();
        Thread outThread = new Thread(new Runnable() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuBackend.runProcess$lambda$25(this.f$0, proc, out);
            }
        });
        Thread errThread = new Thread(new Runnable() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuBackend.runProcess$lambda$30(this.f$0, proc, err);
            }
        });
        outThread.setDaemon(true);
        errThread.setDaemon(true);
        outThread.setName(ThreadNames.INSTANCE.of("shizuku-out"));
        errThread.setName(ThreadNames.INSTANCE.of("shizuku-err"));
        outThread.start();
        errThread.start();
        try {
            done = proc.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (IllegalArgumentException e) {
            if (polledFallbackLogged.compareAndSet(false, true)) {
                AppLogger.INSTANCE.info(TAG, "Using polling fallback for Shizuku RemoteProcess.waitFor(timeout) (SDK bug — throws IllegalArgumentException)");
            }
            long deadline = System.currentTimeMillis() + timeoutMs;
            while (true) {
                if (System.currentTimeMillis() >= deadline) {
                    done = false;
                    break;
                }
                try {
                    proc.exitValue();
                    done = true;
                    break;
                } catch (RuntimeException e2) {
                    if (!(e2 instanceof IllegalThreadStateException) && !(e2 instanceof IllegalArgumentException)) {
                        throw e2;
                    }
                    Thread.sleep(50L);
                }
            }
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "Shizuku waitFor failed: type=" + t.getClass().getName() + " msg=" + t.getMessage());
            try {
                Result.Companion companion3 = Result.INSTANCE;
                proc.destroy();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                outThread.join(2000L);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            try {
                Result.Companion companion7 = Result.INSTANCE;
                errThread.join(2000L);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
            String string = out.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strTrimEnd = StringsKt.trimEnd(string, '\n');
            String string2 = err.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new ShizukuManager.ProcessResult(1, strTrimEnd, StringsKt.trim((CharSequence) (StringsKt.trimEnd(string2, '\n') + "\nwaitFor failed: " + t.getMessage())).toString());
        }
        boolean exited = done;
        if (!exited) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                ShizukuBackend shizukuBackend2 = this;
                proc.destroy();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th5));
            }
            try {
                Result.Companion companion11 = Result.INSTANCE;
                ShizukuBackend shizukuBackend3 = this;
                outThread.join(2000L);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th6));
            }
            try {
                Result.Companion companion13 = Result.INSTANCE;
                ShizukuBackend shizukuBackend4 = this;
                errThread.join(2000L);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th7) {
                Result.Companion companion14 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th7));
            }
            String string3 = out.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            String strTrimEnd2 = StringsKt.trimEnd(string3, '\n');
            String string4 = err.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            return new ShizukuManager.ProcessResult(ConfigOffloadHandler.EXIT_TIMEOUT, strTrimEnd2, StringsKt.trimEnd(string4, '\n'));
        }
        try {
            Result.Companion companion15 = Result.INSTANCE;
            ShizukuBackend shizukuBackend5 = this;
            outThread.join(2000L);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th8));
        }
        try {
            Result.Companion companion17 = Result.INSTANCE;
            ShizukuBackend shizukuBackend6 = this;
            errThread.join(2000L);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th9));
        }
        try {
            Result.Companion companion19 = Result.INSTANCE;
            ShizukuBackend shizukuBackend7 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf(proc.exitValue()));
        } catch (Throwable th10) {
            Result.Companion companion20 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th10));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = -1;
        }
        int rc = ((Number) objM13175constructorimpl2).intValue();
        String string5 = out.toString();
        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
        String strTrimEnd3 = StringsKt.trimEnd(string5, '\n');
        String string6 = err.toString();
        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
        return new ShizukuManager.ProcessResult(rc, strTrimEnd3, StringsKt.trimEnd(string6, '\n'));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runProcess$lambda$25(ShizukuBackend this$0, Process $proc, final StringBuilder $out) {
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStream = $proc.getInputStream();
            Unit unit = null;
            if (inputStream != null) {
                InputStream inputStream2 = inputStream;
                try {
                    InputStream s = inputStream2;
                    Reader inputStreamReader = new InputStreamReader(s, Charsets.UTF_8);
                    TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new Function1() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ShizukuBackend.runProcess$lambda$25$lambda$24$lambda$23$lambda$22($out, (String) obj);
                        }
                    });
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream2, null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream2, th);
                        throw th2;
                    }
                }
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runProcess$lambda$25$lambda$24$lambda$23$lambda$22(StringBuilder $out, String l) {
        Intrinsics.checkNotNullParameter(l, "l");
        synchronized ($out) {
            $out.append(l).append('\n');
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runProcess$lambda$30(ShizukuBackend this$0, Process $proc, final StringBuilder $err) {
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream errorStream = $proc.getErrorStream();
            Unit unit = null;
            if (errorStream != null) {
                InputStream inputStream = errorStream;
                try {
                    InputStream s = inputStream;
                    Reader inputStreamReader = new InputStreamReader(s, Charsets.UTF_8);
                    TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new Function1() { // from class: com.openminis.app.offload.ShizukuBackend$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ShizukuBackend.runProcess$lambda$30$lambda$29$lambda$28$lambda$27($err, (String) obj);
                        }
                    });
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runProcess$lambda$30$lambda$29$lambda$28$lambda$27(StringBuilder $err, String l) {
        Intrinsics.checkNotNullParameter(l, "l");
        synchronized ($err) {
            $err.append(l).append('\n');
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ShizukuBackend.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/offload/ShizukuBackend$Companion;", "", "<init>", "()V", "TAG", "", "SHIZUKU_PACKAGE", "AXMANAGER_PACKAGE", "SHIZUKU_COMPATIBLE_PACKAGES", "", "getSHIZUKU_COMPATIBLE_PACKAGES", "()Ljava/util/List;", "SHIZUKU_GITHUB_URL", "AXMANAGER_GITHUB_URL", "SUI_GITHUB_URL", "PERMISSION_REQUEST_CODE", "", "polledFallbackLogged", "Ljava/util/concurrent/atomic/AtomicBoolean;", "decideState", "Lcom/openminis/app/offload/ShizukuManager$State;", "binderAlive", "", "permissionGranted", "managerApkInstalled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getSHIZUKU_COMPATIBLE_PACKAGES() {
            return ShizukuBackend.SHIZUKU_COMPATIBLE_PACKAGES;
        }

        public final ShizukuManager.State decideState(boolean binderAlive, boolean permissionGranted, boolean managerApkInstalled) {
            if (binderAlive && permissionGranted) {
                return ShizukuManager.State.READY;
            }
            if (binderAlive) {
                return ShizukuManager.State.NEED_PERMISSION;
            }
            return managerApkInstalled ? ShizukuManager.State.NOT_RUNNING : ShizukuManager.State.NOT_INSTALLED;
        }
    }
}
