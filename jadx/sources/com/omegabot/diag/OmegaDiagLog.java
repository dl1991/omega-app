package com.omegabot.diag;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.core.content.FileProvider;
import androidx.core.content.pm.PackageInfoCompat;
import com.omegabot.core.SandboxDoctor;
import com.omegabot.ui.OmegaToast;
import com.omegabot.ui.OmegaToastData;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsManager;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OmegaDiagLog.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/omegabot/diag/OmegaDiagLog;", "", "<init>", "()V", "TAG", "", "MAX", "", "dir", "Ljava/io/File;", "fmt", "Ljava/text/SimpleDateFormat;", "init", "", "ctx", "Landroid/content/Context;", "file", "crashHook", "", "installCrashHandler", "log", "area", "msg", "export", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaDiagLog {
    private static final long MAX = 524288;
    private static final String TAG = "OmegaDiag";
    private static volatile boolean crashHook;
    private static volatile File dir;
    public static final OmegaDiagLog INSTANCE = new OmegaDiagLog();
    private static final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    public static final int $stable = 8;

    private OmegaDiagLog() {
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (dir != null) {
            return;
        }
        File $this$init_u24lambda_u240 = new File(ctx.getApplicationContext().getFilesDir(), "logs");
        $this$init_u24lambda_u240.mkdirs();
        dir = $this$init_u24lambda_u240;
    }

    public final File file(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        init(ctx);
        return new File(dir, "omega-diag.log");
    }

    public final void installCrashHandler(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (crashHook) {
            return;
        }
        crashHook = true;
        init(ctx);
        final Thread.UncaughtExceptionHandler prev = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.omegabot.diag.OmegaDiagLog$$ExternalSyntheticLambda1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                OmegaDiagLog.installCrashHandler$lambda$2(prev, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installCrashHandler$lambda$2(Thread.UncaughtExceptionHandler $prev, Thread t, Throwable e) {
        OmegaDiagLog omegaDiagLog = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            File d = dir;
            if (d != null) {
                StringWriter sw = new StringWriter();
                e.printStackTrace(new PrintWriter(sw));
                FilesKt.writeText$default(new File(d, "crash-omega-" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date()) + ".log"), "thread=" + t.getName() + "\n" + Build.MANUFACTURER + " " + Build.MODEL + " SDK " + Build.VERSION.SDK_INT + "\n\n" + sw, (Charset) null, 2, (Object) null);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if ($prev != null) {
            $prev.uncaughtException(t, e);
        }
    }

    public final synchronized void log(String area, String msg) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.i(TAG, "[" + area + "] " + msg);
        File d = dir;
        if (d == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            OmegaDiagLog omegaDiagLog = this;
            File f = new File(d, "omega-diag.log");
            if (f.length() > MAX) {
                new File(d, "omega-diag.1.log").delete();
                f.renameTo(new File(d, "omega-diag.1.log"));
            }
            FilesKt.appendText$default(f, fmt.format(new Date()) + " [" + area + "] " + StringsKt.replace$default(msg, "\n", "\n    ", false, 4, (Object) null) + "\n", (Charset) null, 2, (Object) null);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final boolean export(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        init(ctx);
        final File d = dir;
        if (d == null) {
            return false;
        }
        final Context app = ctx.getApplicationContext();
        Thread $this$export_u24lambda_u2424 = new Thread(new Runnable() { // from class: com.omegabot.diag.OmegaDiagLog$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                OmegaDiagLog.export$lambda$23(d, app);
            }
        });
        $this$export_u24lambda_u2424.setName("omega-diag-export");
        $this$export_u24lambda_u2424.start();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:80:0x0353 A[Catch: all -> 0x03ee, TryCatch #9 {all -> 0x03ee, blocks: (B:71:0x032c, B:73:0x0332, B:80:0x0353, B:82:0x035b, B:83:0x0368, B:85:0x0385, B:86:0x038d, B:88:0x0393, B:102:0x03d9, B:104:0x03e7), top: B:141:0x032c }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0359  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r0v92 */
    public static final void export$lambda$23(File $d, final Context $app) {
        final Object result;
        Object obj;
        Object obj2;
        Throwable th;
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        File[] fileArr;
        int $i$f$filter;
        String readme;
        int i;
        String readme2;
        ?? r0;
        OmegaDiagLog omegaDiagLog = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            File out = new File($d, "omega-diagnostics.zip");
            out.delete();
            try {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl($app.getPackageManager().getPackageInfo($app.getPackageName(), 0));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            PackageInfo pi = (PackageInfo) obj;
            StringBuilder $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248 = new StringBuilder();
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("Omega 诊断包\n");
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("生成时间 ").append(fmt.format(new Date())).append("\n");
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("app ").append(pi != null ? pi.versionName : null).append(" (").append(pi != null ? Long.valueOf(PackageInfoCompat.getLongVersionCode(pi)) : null).append(")\n");
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("device ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL);
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append(" · Android ").append(Build.VERSION.RELEASE).append(" (SDK ").append(Build.VERSION.SDK_INT).append(")\n");
            StringBuilder sbAppend = $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("abi ");
            String[] strArr = Build.SUPPORTED_ABIS;
            Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
            sbAppend.append(ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).append("\n");
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("rom ").append(Build.DISPLAY).append("\n\n");
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("── 沙箱 ──\n");
            try {
                Result.Companion companion4 = Result.Companion;
                RootfsManager.Companion companion5 = RootfsManager.Companion;
                Intrinsics.checkNotNull($app);
                RootfsManager mgr = companion5.getInstance($app);
                $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("rootfs installed=").append(mgr.isInstalled()).append(" state=").append(mgr.getInstallState().getValue()).append("\n");
                try {
                    $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("proot=").append(new File($app.getApplicationInfo().nativeLibraryDir, "libproot.so").exists());
                    $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append(" loader=").append(new File($app.getApplicationInfo().nativeLibraryDir, "libproot-loader.so").exists());
                    Result.constructor-impl($this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append(" booted=").append(PRootKernel.INSTANCE.isBooted()).append("\n"));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion6 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            SandboxDoctor.Report rep = (SandboxDoctor.Report) SandboxDoctor.INSTANCE.getReport().getValue();
            if (rep == null) {
                $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("体检：本次运行还没做过（设置 › 沙箱 › 重新连接 可触发）\n");
            } else {
                Iterable $this$forEach$iv2 = rep.getSteps();
                for (Object element$iv : $this$forEach$iv2) {
                    SandboxDoctor.Step it = (SandboxDoctor.Step) element$iv;
                    $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append(it.getOk() ? "  ✓ " : "  ✗ ").append(it.getLabel()).append(' ').append(it.getDetail()).append("\n");
                    $this$forEach$iv2 = $this$forEach$iv2;
                    rep = rep;
                }
            }
            $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.append("\n文件：logs/ 下全部日志与崩溃报告（crash-*.log）、logcat.txt（本应用最近日志）。不含密码、密钥或聊天内容。\n");
            String readme3 = $this$export_u24lambda_u2423_u24lambda_u2416_u24lambda_u248.toString();
            try {
                Result.Companion companion7 = Result.Companion;
                Process p = Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-v", "time", "-t", "3000", "--pid", String.valueOf(Process.myPid())});
                InputStream inputStream = p.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                String text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                p.waitFor();
                obj2 = Result.constructor-impl(text);
            } catch (Throwable th5) {
                Result.Companion companion8 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th5));
            }
            Throwable it2 = Result.exceptionOrNull-impl(obj2);
            if (it2 != null) {
                obj2 = "logcat 读取失败：" + it2.getMessage();
            }
            String logcat = (String) obj2;
            OutputStream fileOutputStream = new FileOutputStream(out);
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192));
            try {
                ZipOutputStream zip = zipOutputStream;
                byte[] bytes = readme3.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                export$lambda$23$lambda$16$lambda$15$put(zip, "README.txt", bytes);
                byte[] bytes2 = logcat.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                export$lambda$23$lambda$16$lambda$15$put(zip, "logcat.txt", bytes2);
                File[] fileArrListFiles = $d.listFiles();
                if (fileArrListFiles != null) {
                    int $i$f$filter2 = 0;
                    Collection destination$iv$iv = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i2 = 0;
                    while (i2 < length) {
                        File it3 = fileArrListFiles[i2];
                        if (it3.isFile()) {
                            fileArr = fileArrListFiles;
                            $i$f$filter = $i$f$filter2;
                            if (Intrinsics.areEqual(it3.getName(), out.getName())) {
                                readme = readme3;
                                i = length;
                                readme2 = null;
                            } else {
                                String name = it3.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                readme = readme3;
                                i = length;
                                readme2 = null;
                                try {
                                    if (!StringsKt.endsWith$default(name, ".zip", false, 2, (Object) null) && it3.length() < 8388608) {
                                        r0 = 1;
                                    }
                                    if (r0 != 0) {
                                        destination$iv$iv.add(it3);
                                    }
                                    i2++;
                                    length = i;
                                    fileArrListFiles = fileArr;
                                    $i$f$filter2 = $i$f$filter;
                                    readme3 = readme;
                                } catch (Throwable th6) {
                                    th = th6;
                                    try {
                                        throw th;
                                    } catch (Throwable th7) {
                                        CloseableKt.closeFinally(zipOutputStream, th);
                                        throw th7;
                                    }
                                }
                            }
                        } else {
                            fileArr = fileArrListFiles;
                            $i$f$filter = $i$f$filter2;
                            readme = readme3;
                            i = length;
                            readme2 = null;
                        }
                        r0 = readme2;
                        if (r0 != 0) {
                            destination$iv$iv.add(it3);
                        }
                        i2++;
                        length = i;
                        fileArrListFiles = fileArr;
                        $i$f$filter2 = $i$f$filter;
                        readme3 = readme;
                    }
                    Iterable $this$sortedBy$iv = (List) destination$iv$iv;
                    Iterable iterableSortedWith = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.omegabot.diag.OmegaDiagLog$export$lambda$23$lambda$16$lambda$15$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            File it4 = (File) t;
                            File it5 = (File) t2;
                            return ComparisonsKt.compareValues(it4.getName(), it5.getName());
                        }
                    });
                    if (iterableSortedWith != null) {
                        Iterable $this$forEach$iv3 = iterableSortedWith;
                        int $i$f$forEach2 = 0;
                        for (Object element$iv2 : $this$forEach$iv3) {
                            File f = (File) element$iv2;
                            try {
                                Result.Companion companion9 = Result.Companion;
                                $this$forEach$iv = $this$forEach$iv3;
                                try {
                                    $i$f$forEach = $i$f$forEach2;
                                    try {
                                        String str = "logs/" + f.getName();
                                        Intrinsics.checkNotNull(f);
                                        export$lambda$23$lambda$16$lambda$15$put(zip, str, FilesKt.readBytes(f));
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } catch (Throwable th8) {
                                        th = th8;
                                        Result.Companion companion10 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    $i$f$forEach = $i$f$forEach2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                $this$forEach$iv = $this$forEach$iv3;
                                $i$f$forEach = $i$f$forEach2;
                            }
                            $this$forEach$iv3 = $this$forEach$iv;
                            $i$f$forEach2 = $i$f$forEach;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
                result = Result.constructor-impl(out);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.omegabot.diag.OmegaDiagLog$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OmegaDiagLog.export$lambda$23$lambda$22(result, $app);
                    }
                });
            } catch (Throwable th11) {
                th = th11;
            }
        } catch (Throwable th12) {
            Result.Companion companion11 = Result.Companion;
            result = Result.constructor-impl(ResultKt.createFailure(th12));
        }
    }

    private static final void export$lambda$23$lambda$16$lambda$15$put(ZipOutputStream $zip, String name, byte[] bytes) throws IOException {
        $zip.putNextEntry(new ZipEntry(name));
        $zip.write(bytes);
        $zip.closeEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void export$lambda$23$lambda$22(Object $result, Context $app) {
        Object obj;
        if (Result.isSuccess-impl($result)) {
            File out = (File) $result;
            OmegaDiagLog omegaDiagLog = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                Uri uri = FileProvider.getUriForFile($app, $app.getPackageName() + ".fileprovider", out);
                Intent send = new Intent("android.intent.action.SEND");
                send.setType("application/zip");
                send.putExtra("android.intent.extra.STREAM", uri);
                send.putExtra("android.intent.extra.SUBJECT", "Omega 诊断包");
                send.addFlags(1);
                $app.startActivity(Intent.createChooser(send, "导出诊断包").addFlags(268435456));
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable it = Result.exceptionOrNull-impl(obj);
            if (it != null) {
                Log.w(TAG, "share failed", it);
                OmegaToast.show$default(OmegaToast.INSTANCE, "分享失败：" + it.getMessage(), (OmegaToastData.Tone) null, 2, (Object) null);
            }
        }
        Throwable it2 = Result.exceptionOrNull-impl($result);
        if (it2 != null) {
            Log.w(TAG, "export failed", it2);
            OmegaToast.show$default(OmegaToast.INSTANCE, "导出失败：" + it2.getMessage(), (OmegaToastData.Tone) null, 2, (Object) null);
        }
    }
}
