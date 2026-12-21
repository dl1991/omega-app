package com.openminis.app.sandbox;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RootfsDownloader.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J8\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001bJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0002J:\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0$H\u0002J\n\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lcom/openminis/app/sandbox/RootfsDownloader;", "", "<init>", "()V", "TAG", "", "ALPINE_BRANCH", "ALPINE_RELEASE", "FILE", "ATTEMPTS", "", "CANCELLED", "MIRRORS", "", "getMIRRORS", "()Ljava/util/List;", "url", "mirror", "cacheFile", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "download", "isCancelled", "Lkotlin/Function0;", "", "progress", "Lkotlin/Function2;", "", "", "open", "Ljava/net/HttpURLConnection;", "from", "", "fetch", "part", "Lkotlin/Function1;", "fetchSha256", "sha256", "f", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootfsDownloader {
    public static final String ALPINE_BRANCH = "v3.21";
    public static final String ALPINE_RELEASE = "3.21.3";
    private static final int ATTEMPTS = 3;
    public static final String CANCELLED = "已取消安装";
    private static final String FILE = "alpine-minirootfs-3.21.3-aarch64.tar.gz";
    private static final String TAG = "RootfsDownloader";
    public static final RootfsDownloader INSTANCE = new RootfsDownloader();
    private static final List<String> MIRRORS = CollectionsKt.listOf(new String[]{"https://mirrors.tuna.tsinghua.edu.cn/alpine", "https://mirrors.aliyun.com/alpine", "https://mirrors.ustc.edu.cn/alpine", "https://dl-cdn.alpinelinux.org/alpine"});
    public static final int $stable = 8;

    private RootfsDownloader() {
    }

    public final List<String> getMIRRORS() {
        return MIRRORS;
    }

    private final String url(String mirror) {
        return mirror + "/v3.21/releases/aarch64/alpine-minirootfs-3.21.3-aarch64.tar.gz";
    }

    public final File cacheFile(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new File(ctx.getFilesDir(), "rootfs-cache/alpine-minirootfs-3.21.3-aarch64.tar.gz");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ File download$default(RootfsDownloader rootfsDownloader, Context context, Function0 function0, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.openminis.app.sandbox.RootfsDownloader$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return Boolean.valueOf(RootfsDownloader.download$lambda$0());
                }
            };
        }
        return rootfsDownloader.download(context, function0, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean download$lambda$0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0116  */
    /* JADX WARN: Code duplicated, block: B:47:0x0134  */
    /* JADX WARN: Code duplicated, block: B:50:0x0142  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    public final File download(Context ctx, Function0<Boolean> isCancelled, Function2<? super Float, ? super String, Unit> progress) throws Exception {
        Object obj;
        final String host;
        int attempt;
        Object obj2;
        int attempt2;
        String mirror;
        List errors;
        String mirror2;
        boolean z;
        String host2;
        String str;
        this = this;
        isCancelled = isCancelled;
        final Function2<? super Float, ? super String, Unit> function2 = progress;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        Intrinsics.checkNotNullParameter(function2, "progress");
        File target = cacheFile(ctx);
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String expected = fetchSha256();
        boolean z2 = true;
        if (target.isFile() && target.length() > 0) {
            if (expected == null || StringsKt.equals(this.sha256(target), expected, true)) {
                Log.i(TAG, "using cached rootfs " + target.length() + " bytes");
                return target;
            }
            target.delete();
        }
        File part = new File(target.getPath() + ".part");
        List errors2 = new ArrayList();
        Iterator<String> it = MIRRORS.iterator();
        while (true) {
            int i = 4;
            if (it.hasNext()) {
                String host3 = it.next();
                try {
                    Result.Companion companion = Result.Companion;
                    RootfsDownloader rootfsDownloader = this;
                    obj = Result.constructor-impl(new URL(host3).getHost());
                    while (true) {
                        if (attempt >= i) {
                            function2 = progress;
                            z2 = z2;
                            break;
                        }
                        if (((Boolean) isCancelled.invoke()).booleanValue()) {
                            throw new IOException(CANCELLED);
                        }
                        try {
                            this.fetch(this.url(host3), part, isCancelled, new Function1() { // from class: com.openminis.app.sandbox.RootfsDownloader$$ExternalSyntheticLambda2
                                public final Object invoke(Object obj3) {
                                    return RootfsDownloader.download$lambda$2(function2, host, ((Float) obj3).floatValue());
                                }
                            });
                            if (expected != null) {
                                try {
                                    String got = this.sha256(part);
                                    if (!StringsKt.equals(got, expected, z2)) {
                                        part.delete();
                                        throw new IOException("校验失败（sha256 不一致）");
                                    }
                                    if (part.renameTo(target)) {
                                        obj2 = CANCELLED;
                                        attempt2 = attempt;
                                        host2 = host;
                                        mirror = host3;
                                        errors = errors2;
                                    } else {
                                        obj2 = CANCELLED;
                                        attempt2 = attempt;
                                        host2 = host;
                                        mirror = host3;
                                        errors = errors2;
                                        try {
                                            FilesKt.copyTo$default(part, target, true, 0, 4, (Object) null);
                                            part.delete();
                                        } catch (Exception e) {
                                            e = e;
                                            mirror2 = host2;
                                        }
                                    }
                                    try {
                                        long length = target.length();
                                        if (expected != null) {
                                            str = "ok";
                                        } else {
                                            str = "unchecked";
                                        }
                                        mirror2 = host2;
                                        try {
                                            Log.i(TAG, "downloaded rootfs from " + mirror2 + " (" + length + " bytes, sha256 " + str + ")");
                                            return target;
                                        } catch (Exception e2) {
                                            e = e2;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        mirror2 = host2;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    obj2 = CANCELLED;
                                    attempt2 = attempt;
                                    mirror = host3;
                                    errors = errors2;
                                    mirror2 = host;
                                }
                                int attempt3 = attempt2;
                                Log.w(TAG, mirror2 + " attempt " + attempt3 + " failed: " + e.getMessage());
                                List list = errors;
                                String simpleName = e.getClass().getSimpleName();
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                list.add(StringsKt.take(mirror2 + "#" + attempt3 + ": " + simpleName + " " + message, 160));
                                if (Intrinsics.areEqual(e.getMessage(), obj2)) {
                                    throw e;
                                }
                                if (e instanceof IOException) {
                                    String message2 = e.getMessage();
                                    boolean z3 = false;
                                    if (message2 != null) {
                                        z = true;
                                        if (StringsKt.contains$default(message2, "校验失败", false, 2, (Object) null)) {
                                            z3 = true;
                                        }
                                    } else {
                                        z = true;
                                    }
                                    if (z3) {
                                        errors2 = errors;
                                        z2 = z;
                                        break;
                                    }
                                } else {
                                    z = true;
                                }
                                Thread.sleep(((long) attempt3) * 800);
                                int i2 = attempt3 + 1;
                                isCancelled = isCancelled;
                                function2 = progress;
                                errors2 = errors;
                                host = mirror2;
                                host3 = mirror;
                                i = 4;
                                this = this;
                                z2 = z;
                                attempt = i2;
                            } else {
                                if (part.renameTo(target)) {
                                    obj2 = CANCELLED;
                                    attempt2 = attempt;
                                    host2 = host;
                                    mirror = host3;
                                    errors = errors2;
                                    FilesKt.copyTo$default(part, target, true, 0, 4, (Object) null);
                                    part.delete();
                                } else {
                                    obj2 = CANCELLED;
                                    attempt2 = attempt;
                                    host2 = host;
                                    mirror = host3;
                                    errors = errors2;
                                }
                                long length2 = target.length();
                                if (expected != null) {
                                    str = "ok";
                                } else {
                                    str = "unchecked";
                                }
                                mirror2 = host2;
                                Log.i(TAG, "downloaded rootfs from " + mirror2 + " (" + length2 + " bytes, sha256 " + str + ")");
                                return target;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            obj2 = CANCELLED;
                            attempt2 = attempt;
                            mirror = host3;
                            errors = errors2;
                            mirror2 = host;
                        }
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = host3;
                }
                host = (String) obj;
                attempt = 1;
            } else {
                throw new IOException("沙箱系统镜像下载失败，所有镜像都连不上。请检查网络后点“修复沙箱”。\n" + CollectionsKt.joinToString$default(CollectionsKt.takeLast(errors2, 4), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$2(Function2 $progress, String $host, float f) {
        Float fValueOf = Float.valueOf(f);
        Intrinsics.checkNotNull($host);
        $progress.invoke(fValueOf, $host);
        return Unit.INSTANCE;
    }

    private final HttpURLConnection open(String url, long from) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
        c.setConnectTimeout(15000);
        c.setReadTimeout(30000);
        c.setInstanceFollowRedirects(true);
        c.setRequestProperty("User-Agent", "OmegaBot-Android");
        if (from > 0) {
            c.setRequestProperty("Range", "bytes=" + from + "-");
        }
        return c;
    }

    private final void fetch(String url, File part, Function0<Boolean> isCancelled, Function1<? super Float, Unit> progress) throws Throwable {
        Throwable th;
        long from;
        Throwable th2;
        long from2 = part.isFile() ? part.length() : 0L;
        HttpURLConnection c = open(url, from2);
        try {
            int code = c.getResponseCode();
            if (code != 416) {
                if (code == 200 && from2 > 0) {
                    from2 = 0;
                    part.delete();
                } else if (code != 200 && code != 206) {
                    throw new IOException("HTTP " + code);
                }
                try {
                    long len = c.getContentLengthLong();
                    long total = len > 0 ? from2 + len : -1L;
                    try {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(part, "rw");
                            try {
                                try {
                                    RandomAccessFile raf = randomAccessFile;
                                    raf.seek(from2);
                                    InputStream inputStream = c.getInputStream();
                                    try {
                                        InputStream input = inputStream;
                                        byte[] buf = new byte[SessionMounts.ARGV_WARN_BYTES];
                                        long done = from2;
                                        from = from2;
                                        long done2 = done;
                                        int lastPct = -1;
                                        while (!((Boolean) isCancelled.invoke()).booleanValue()) {
                                            try {
                                                int n = input.read(buf);
                                                input = input;
                                                if (n < 0) {
                                                    if (total > 0 && done2 < total) {
                                                        throw new IOException("连接中断（" + done2 + "/" + total + "）");
                                                    }
                                                    Unit unit = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(inputStream, (Throwable) null);
                                                    Unit unit2 = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(randomAccessFile, (Throwable) null);
                                                    c.disconnect();
                                                    return;
                                                }
                                                code = code;
                                                try {
                                                    raf.write(buf, 0, n);
                                                    len = len;
                                                    done2 += (long) n;
                                                    if (total > 0) {
                                                        try {
                                                            int pct = (int) ((((long) 100) * done2) / total);
                                                            if (pct != lastPct) {
                                                                lastPct = pct;
                                                                progress.invoke(Float.valueOf(pct / 100.0f));
                                                            }
                                                        } catch (Throwable th3) {
                                                            th2 = th3;
                                                            try {
                                                                throw th2;
                                                            } catch (Throwable th4) {
                                                                CloseableKt.closeFinally(inputStream, th2);
                                                                throw th4;
                                                            }
                                                        }
                                                    } else {
                                                        progress.invoke(Float.valueOf(-1.0f));
                                                    }
                                                } catch (Throwable th5) {
                                                    th2 = th5;
                                                }
                                            } catch (Throwable th6) {
                                                th2 = th6;
                                            }
                                        }
                                        throw new IOException(CANCELLED);
                                    } catch (Throwable th7) {
                                        from = from2;
                                        th2 = th7;
                                    }
                                } catch (Throwable th8) {
                                    from = from2;
                                    th = th8;
                                    try {
                                        throw th;
                                    } catch (Throwable th9) {
                                        CloseableKt.closeFinally(randomAccessFile, th);
                                        throw th9;
                                    }
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                throw th;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        c.disconnect();
                        throw th;
                    }
                } catch (Throwable th13) {
                    th = th13;
                }
            } else {
                try {
                    part.delete();
                    throw new IOException("HTTP 416，重新下载");
                } catch (Throwable th14) {
                    th = th14;
                }
            }
        } catch (Throwable th15) {
            th = th15;
        }
        c.disconnect();
        throw th;
    }

    private final String fetchSha256() {
        Object obj;
        String text;
        Iterator<String> it = MIRRORS.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            String mirror = it.next();
            try {
                Result.Companion companion = Result.Companion;
                RootfsDownloader $this$fetchSha256_u24lambda_u245 = this;
                HttpURLConnection c = $this$fetchSha256_u24lambda_u245.open($this$fetchSha256_u24lambda_u245.url(mirror) + ".sha256", 0L);
                try {
                    if (c.getResponseCode() == 200) {
                        InputStream inputStream = c.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                        text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                    } else {
                        text = null;
                    }
                    c.disconnect();
                    obj = Result.constructor-impl(text);
                } catch (Throwable th) {
                    c.disconnect();
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String text2 = (String) obj;
            if (text2 != null) {
                MatchResult matchResultFind$default = Regex.find$default(new Regex("[0-9a-fA-F]{64}"), text2, 0, 2, (Object) null);
                String hex = matchResultFind$default != null ? matchResultFind$default.getValue() : null;
                if (hex != null) {
                    return hex;
                }
            }
        }
    }

    public final String sha256(File f) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(f, "f");
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(f);
        try {
            FileInputStream input = fileInputStream;
            byte[] buf = new byte[SessionMounts.ARGV_WARN_BYTES];
            while (true) {
                int n = input.read(buf);
                if (n < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    byte[] bArrDigest = md.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.sandbox.RootfsDownloader$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return RootfsDownloader.sha256$lambda$7(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
                md.update(buf, 0, n);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256$lambda$7(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
