package com.openminis.app.tools;

import androidx.collection.SieveCacheKt;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.diagnostics.ThreadNames;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: FileToolIO.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u000e\bÁ\u0002\u0018\u00002\u00020\u0001:\u0005FGHIJB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0016J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\bJ\u0016\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\bJ\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0011J;\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H 0\"¢\u0006\u0002\u0010#JK\u0010$\u001a\u0002H \"\u0004\b\u0000\u0010 2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H 0\"H\u0000¢\u0006\u0004\b%\u0010&JJ\u0010'\u001a\b\u0012\u0004\u0012\u0002H 0(\"\u0004\b\u0000\u0010 2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010)\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H 0,H\u0002J5\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\b¢\u0006\u0002\u00105J5\u0010-\u001a\u00020.2\u0006\u00106\u001a\u0002072\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\b¢\u0006\u0002\u00108J%\u00109\u001a\u00020:2\u0006\u00106\u001a\u0002072\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020:0<H\u0082\bJ/\u0010@\u001a\u00020.2\u0006\u00106\u001a\u0002072\u0006\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\b2\u0006\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010BJ'\u0010C\u001a\u00020.2\u0006\u00106\u001a\u0002072\b\u00103\u001a\u0004\u0018\u00010\b2\u0006\u0010A\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010DJ\f\u0010E\u001a\u00020\b*\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020=X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020=X\u0082T¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/openminis/app/tools/FileToolIO;", "", "<init>", "()V", "IO_TIMEOUT_MS", "", "MAX_EDIT_BYTES", "MAX_THREADS", "", "SLOT_WAIT_MS", "abandonedByPool", "Ljava/util/WeakHashMap;", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/atomic/AtomicInteger;", "abandoned", "executor", "poolHeldByHungWork", "", "max", "poolHeldByHungWork$app_githubDebug", "threadIds", "newPool", "newPool$app_githubDebug", "pool", "busyMessage", "", "operation", "saturatedMessage", "timedOutMessage", "timeoutMs", "writes", "run", ExifInterface.GPS_DIRECTION_TRUE, "work", "Lkotlin/Function0;", "(Ljava/lang/String;ZJLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runOn", "runOn$app_githubDebug", "(Ljava/util/concurrent/ExecutorService;ILjava/lang/String;ZJLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "submitWaiting", "Ljava/util/concurrent/Future;", "stuck", "waitMs", MainScreenWatch.KEY_TASK, "Ljava/util/concurrent/Callable;", "scanLines", "Lcom/openminis/app/tools/FileToolIO$LineWindow;", "file", "Ljava/io/File;", "tail", "offset", "lines", "maxLength", "(Ljava/io/File;ZILjava/lang/Integer;I)Lcom/openminis/app/tools/FileToolIO$LineWindow;", "input", "Ljava/io/InputStream;", "(Ljava/io/InputStream;ZILjava/lang/Integer;I)Lcom/openminis/app/tools/FileToolIO$LineWindow;", "forEachByte", "", "onByte", "Lkotlin/Function1;", "", "LF", "CR", "scanHead", "cap", "(Ljava/io/InputStream;ILjava/lang/Integer;J)Lcom/openminis/app/tools/FileToolIO$LineWindow;", "scanTail", "(Ljava/io/InputStream;Ljava/lang/Integer;J)Lcom/openminis/app/tools/FileToolIO$LineWindow;", "toIntClamped", "TimedOut", "OutOfMemory", "LineWindow", "ByteSink", "TailLine", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileToolIO {
    private static final byte CR = 13;
    public static final long IO_TIMEOUT_MS = 45000;
    private static final byte LF = 10;
    public static final long MAX_EDIT_BYTES = 8388608;
    public static final int MAX_THREADS = 32;
    public static final long SLOT_WAIT_MS = 10000;
    public static final FileToolIO INSTANCE = new FileToolIO();
    private static final WeakHashMap<ExecutorService, AtomicInteger> abandonedByPool = new WeakHashMap<>();
    private static final AtomicInteger threadIds = new AtomicInteger();
    private static final ExecutorService pool = INSTANCE.newPool$app_githubDebug(32);
    public static final int $stable = 8;

    private FileToolIO() {
    }

    private final AtomicInteger abandoned(ExecutorService executor) {
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        synchronized (abandonedByPool) {
            Map $this$getOrPut$iv = abandonedByPool;
            AtomicInteger atomicInteger3 = $this$getOrPut$iv.get(executor);
            if (atomicInteger3 == null) {
                atomicInteger = new AtomicInteger();
                $this$getOrPut$iv.put(executor, atomicInteger);
            } else {
                atomicInteger = atomicInteger3;
            }
            atomicInteger2 = atomicInteger;
        }
        return atomicInteger2;
    }

    public final boolean poolHeldByHungWork$app_githubDebug(int abandoned, int max) {
        return abandoned >= Math.max(1, max / 2);
    }

    public final ExecutorService newPool$app_githubDebug(int max) {
        return new ThreadPoolExecutor(0, max, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.openminis.app.tools.FileToolIO$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return FileToolIO.newPool$lambda$3(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread newPool$lambda$3(Runnable r) {
        Thread $this$newPool_u24lambda_u243_u24lambda_u242 = new Thread(r, ThreadNames.INSTANCE.of("fileio-" + threadIds.incrementAndGet()));
        $this$newPool_u24lambda_u243_u24lambda_u242.setDaemon(true);
        return $this$newPool_u24lambda_u243_u24lambda_u242;
    }

    public final String busyMessage(String operation, int max) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation + " could not start: " + max + " earlier file operations are still blocked (a mounted folder or storage provider is not responding). Try again later, or use the shell for this file.";
    }

    public final String saturatedMessage(String operation, int max) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation + " could not start: " + max + " file operations are already running. Try again in a moment.";
    }

    /* JADX INFO: compiled from: FileToolIO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/tools/FileToolIO$TimedOut;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TimedOut extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimedOut(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: FileToolIO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/tools/FileToolIO$OutOfMemory;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OutOfMemory extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OutOfMemory(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final String timedOutMessage(String operation, long timeoutMs, boolean writes) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation + " did not finish within " + (timeoutMs / ((long) 1000)) + "s (the file may be on a mounted folder or storage provider that is not responding)." + (writes ? " The write may still complete; re-read the file before retrying." : "");
    }

    public static /* synthetic */ Object run$default(FileToolIO fileToolIO, String str, boolean z, long j, Function0 function0, int i, Object obj) {
        boolean z2;
        long j2;
        if ((i & 2) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = 45000;
        }
        return fileToolIO.run(str, z2, j2, function0);
    }

    public final <T> T run(String operation, boolean writes, long timeoutMs, Function0<? extends T> work) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(work, "work");
        return (T) runOn$app_githubDebug(pool, 32, operation, writes, timeoutMs, work);
    }

    public final <T> T runOn$app_githubDebug(ExecutorService executor, int max, String operation, boolean writes, long timeoutMs, final Function0<? extends T> work) throws Throwable {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(work, "work");
        final AtomicInteger stuck = abandoned(executor);
        final AtomicInteger state = new AtomicInteger(0);
        Future<T> futureSubmitWaiting = submitWaiting(executor, max, stuck, operation, Math.min(timeoutMs, 10000L), new Callable() { // from class: com.openminis.app.tools.FileToolIO$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FileToolIO.runOn$lambda$4(work, state, stuck);
            }
        });
        try {
            return futureSubmitWaiting.get(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            futureSubmitWaiting.cancel(true);
            runOn$abandon(state, stuck);
            Thread.currentThread().interrupt();
            throw e;
        } catch (ExecutionException e2) {
            ExecutionException cause = e2.getCause();
            if (cause == null) {
                cause = e2;
            }
            if (cause instanceof OutOfMemoryError) {
                AppLogger.INSTANCE.warning("FileToolIO", operation + " ran out of memory");
                throw new OutOfMemory(operation + " ran out of memory.");
            }
            throw cause;
        } catch (TimeoutException e3) {
            futureSubmitWaiting.cancel(true);
            runOn$abandon(state, stuck);
            AppLogger.INSTANCE.warning("FileToolIO", operation + " timed out after " + timeoutMs + "ms");
            throw new TimedOut(timedOutMessage(operation, timeoutMs, writes));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object runOn$lambda$4(Function0 $work, AtomicInteger $state, AtomicInteger $stuck) {
        try {
            return $work.invoke();
        } finally {
            if (!$state.compareAndSet(0, 1)) {
                $stuck.decrementAndGet();
            }
        }
    }

    private static final void runOn$abandon(AtomicInteger state, AtomicInteger stuck) {
        if (state.compareAndSet(0, 2)) {
            stuck.incrementAndGet();
        }
    }

    private final <T> Future<T> submitWaiting(ExecutorService executor, int max, AtomicInteger stuck, String operation, long waitMs, Callable<T> task) throws TimedOut, InterruptedException {
        long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(waitMs);
        while (true) {
            try {
                Future<T> futureSubmit = executor.submit(task);
                Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
                return futureSubmit;
            } catch (RejectedExecutionException e) {
                int hung = stuck.get();
                if (poolHeldByHungWork$app_githubDebug(hung, max)) {
                    AppLogger.INSTANCE.warning("FileToolIO", "[GH453] " + operation + " refused: " + max + " pool threads busy, " + hung + " held by hung calls");
                    throw new TimedOut(busyMessage(operation, max));
                }
                if (System.nanoTime() >= deadline) {
                    AppLogger.INSTANCE.warning("FileToolIO", "[GH453] " + operation + " refused: " + max + " pool threads busy with live work for " + waitMs + "ms");
                    throw new TimedOut(saturatedMessage(operation, max));
                }
                Thread.sleep(50L);
            }
        }
    }

    /* JADX INFO: compiled from: FileToolIO.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/tools/FileToolIO$LineWindow;", "", "totalLines", "", "selectedCount", "content", "", "<init>", "(IILjava/lang/String;)V", "getTotalLines", "()I", "getSelectedCount", "getContent", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LineWindow {
        public static final int $stable = 0;
        private final String content;
        private final int selectedCount;
        private final int totalLines;

        public LineWindow(int totalLines, int selectedCount, String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.totalLines = totalLines;
            this.selectedCount = selectedCount;
            this.content = content;
        }

        public final int getTotalLines() {
            return this.totalLines;
        }

        public final int getSelectedCount() {
            return this.selectedCount;
        }

        public final String getContent() {
            return this.content;
        }
    }

    public final LineWindow scanLines(File file, boolean tail, int offset, Integer lines, int maxLength) {
        Intrinsics.checkNotNullParameter(file, "file");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream it = fileInputStream;
            LineWindow lineWindowScanLines = INSTANCE.scanLines(it, tail, offset, lines, maxLength);
            CloseableKt.closeFinally(fileInputStream, null);
            return lineWindowScanLines;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final LineWindow scanLines(InputStream input, boolean tail, int offset, Integer lines, int maxLength) {
        Intrinsics.checkNotNullParameter(input, "input");
        long cap = (RangesKt.coerceAtLeast(maxLength, 0L) + 1) * 4;
        return tail ? scanTail(input, lines, cap) : scanHead(input, offset, lines, cap);
    }

    private final void forEachByte(InputStream input, Function1<? super Byte, Unit> onByte) throws IOException {
        byte[] buf = new byte[65536];
        while (true) {
            int n = input.read(buf);
            if (n >= 0) {
                for (int i = 0; i < n; i++) {
                    onByte.invoke(Byte.valueOf(buf[i]));
                }
            } else {
                return;
            }
        }
    }

    private final LineWindow scanHead(InputStream input, int offset, Integer lines, long cap) throws IOException {
        byte b;
        int i$iv;
        long start = RangesKt.coerceAtLeast(((long) offset) - 1, 0L);
        long end = lines != null ? ((long) lines.intValue()) + start : Long.MAX_VALUE;
        ByteSink window = new ByteSink();
        Ref.LongRef lineIndex = new Ref.LongRef();
        Ref.BooleanRef lineOpen = new Ref.BooleanRef();
        Ref.BooleanRef lineStarted = new Ref.BooleanRef();
        Ref.LongRef selected = new Ref.LongRef();
        byte[] buf$iv = new byte[65536];
        boolean prevCR = false;
        while (true) {
            int n$iv = input.read(buf$iv);
            if (n$iv < 0) {
                break;
            }
            int i$iv2 = 0;
            while (i$iv2 < n$iv) {
                byte b2 = buf$iv[i$iv2];
                if (prevCR && b2 == 10) {
                    prevCR = false;
                    i$iv2 = i$iv2;
                } else {
                    prevCR = false;
                    boolean z = false;
                    if (b2 != 10) {
                        b = 13;
                        if (b2 == 13) {
                            i$iv = 1;
                        } else {
                            lineOpen.element = true;
                            i$iv2 = i$iv2;
                            if (start <= lineIndex.element && lineIndex.element < end) {
                                z = true;
                            }
                            if (z && window.getSize() < cap) {
                                scanHead$beginSelectedLine(lineStarted, selected, window, cap);
                                window.addCapped(b2, cap);
                            }
                        }
                    } else {
                        b = 13;
                        i$iv = 1;
                    }
                    byte b3 = b;
                    scanHead$endLine(start, lineIndex, end, selected, lineOpen, lineStarted, window, cap);
                    boolean prevCR2 = b2 == b3;
                    prevCR = prevCR2;
                }
                i$iv2++;
                cap = cap;
                n$iv = n$iv;
                buf$iv = buf$iv;
                selected = selected;
                lineStarted = lineStarted;
                lineOpen = lineOpen;
                window = window;
                lineIndex = lineIndex;
            }
        }
        Ref.LongRef selected2 = selected;
        Ref.BooleanRef lineStarted2 = lineStarted;
        Ref.BooleanRef lineOpen2 = lineOpen;
        ByteSink window2 = window;
        Ref.LongRef lineIndex2 = lineIndex;
        if (lineOpen2.element) {
            scanHead$endLine(start, lineIndex2, end, selected2, lineOpen2, lineStarted2, window2, cap);
        }
        return new LineWindow(toIntClamped(lineIndex2.element), toIntClamped(selected2.element), window2.decode());
    }

    private static final void scanHead$beginSelectedLine(Ref.BooleanRef lineStarted, Ref.LongRef selected, ByteSink window, long $cap) {
        if (!lineStarted.element) {
            lineStarted.element = true;
            if (selected.element > 0) {
                window.addCapped((byte) 10, $cap);
            }
        }
    }

    private static final void scanHead$endLine(long start, Ref.LongRef lineIndex, long end, Ref.LongRef selected, Ref.BooleanRef lineOpen, Ref.BooleanRef lineStarted, ByteSink window, long $cap) {
        if (start <= lineIndex.element && lineIndex.element < end) {
            scanHead$beginSelectedLine(lineStarted, selected, window, $cap);
            selected.element++;
        }
        lineIndex.element++;
        lineOpen.element = false;
        lineStarted.element = false;
    }

    private final LineWindow scanTail(InputStream input, Integer lines, long cap) throws IOException {
        byte b;
        long keepLines = lines != null ? lines.intValue() : Long.MAX_VALUE;
        ArrayDeque kept = new ArrayDeque();
        Ref.LongRef keptBytes = new Ref.LongRef();
        TailLine current = new TailLine(cap);
        Ref.LongRef totalLines = new Ref.LongRef();
        Ref.BooleanRef lineOpen = new Ref.BooleanRef();
        boolean prevCR = false;
        byte[] buf$iv = new byte[65536];
        while (true) {
            int n$iv = input.read(buf$iv);
            byte b2 = 10;
            if (n$iv < 0) {
                break;
            }
            int i$iv = 0;
            while (i$iv < n$iv) {
                byte b3 = buf$iv[i$iv];
                if (prevCR && b3 == b2) {
                    prevCR = false;
                } else {
                    if (b3 != b2) {
                        b = 13;
                        if (b3 != 13) {
                            lineOpen.element = true;
                            if (keepLines > 0) {
                                current.add(b3);
                            }
                            prevCR = false;
                        }
                    } else {
                        b = 13;
                    }
                    byte b4 = b;
                    scanTail$endLine$7(totalLines, lineOpen, keepLines, current, kept, keptBytes, cap);
                    prevCR = b3 == b4;
                }
                i$iv++;
                n$iv = n$iv;
                buf$iv = buf$iv;
                lineOpen = lineOpen;
                b2 = 10;
            }
        }
        Ref.BooleanRef lineOpen2 = lineOpen;
        if (lineOpen2.element) {
            scanTail$endLine$7(totalLines, lineOpen2, keepLines, current, kept, keptBytes, cap);
        }
        long selected = Math.min(keepLines, r13.element);
        ByteSink out = new ByteSink();
        ArrayDeque $this$forEachIndexed$iv = kept;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Ref.BooleanRef lineOpen3 = lineOpen2;
            byte[] bytes = (byte[]) item$iv;
            if (i > 0) {
                out.add((byte) 10);
            }
            out.addAll(bytes);
            i = index$iv;
            keepLines = keepLines;
            lineOpen2 = lineOpen3;
        }
        return new LineWindow(toIntClamped(totalLines.element), toIntClamped(selected), out.decode());
    }

    private static final void scanTail$endLine$7(Ref.LongRef totalLines, Ref.BooleanRef lineOpen, long keepLines, TailLine current, ArrayDeque<byte[]> arrayDeque, Ref.LongRef keptBytes, long $cap) {
        totalLines.element++;
        lineOpen.element = false;
        if (keepLines <= 0) {
            current.reset();
            return;
        }
        byte[] bytes = current.take();
        arrayDeque.addLast(bytes);
        keptBytes.element += (long) bytes.length;
        while (arrayDeque.size() > keepLines) {
            keptBytes.element -= (long) arrayDeque.removeFirst().length;
        }
        while (arrayDeque.size() > 1) {
            long joinedWithoutFirst = (keptBytes.element - ((long) arrayDeque.first().length)) + ((long) (arrayDeque.size() - 2));
            if (joinedWithoutFirst >= $cap) {
                keptBytes.element -= (long) arrayDeque.removeFirst().length;
            } else {
                return;
            }
        }
    }

    private final int toIntClamped(long $this$toIntClamped) {
        return (int) RangesKt.coerceAtMost($this$toIntClamped, SieveCacheKt.NodeLinkMask);
    }

    /* JADX INFO: compiled from: FileToolIO.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/tools/FileToolIO$ByteSink;", "", "<init>", "()V", "buf", "", "value", "", "size", "getSize", "()J", "add", "", "b", "", "addCapped", "cap", "addAll", "bytes", "decode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ByteSink {
        private byte[] buf = new byte[256];
        private long size;

        public final long getSize() {
            return this.size;
        }

        public final void add(byte b) {
            if (((int) this.size) == this.buf.length) {
                byte[] bArrCopyOf = Arrays.copyOf(this.buf, this.buf.length * 2);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                this.buf = bArrCopyOf;
            }
            this.buf[(int) this.size] = b;
            this.size++;
        }

        public final void addCapped(byte b, long cap) {
            if (this.size < cap) {
                add(b);
            }
        }

        public final void addAll(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            for (byte b : bytes) {
                add(b);
            }
        }

        public final String decode() {
            return new String(this.buf, 0, (int) this.size, Charsets.UTF_8);
        }
    }

    /* JADX INFO: compiled from: FileToolIO.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u000f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/tools/FileToolIO$TailLine;", "", "cap", "", "<init>", "(J)V", "buf", "", "len", "", "add", "", "b", "", "take", "reset", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class TailLine {
        private byte[] buf = new byte[256];
        private final long cap;
        private int len;

        public TailLine(long cap) {
            this.cap = cap;
        }

        public final void add(byte b) {
            if (this.len == this.buf.length) {
                long j = 2;
                if (this.len >= this.cap * j) {
                    int keep = (int) this.cap;
                    System.arraycopy(this.buf, this.len - keep, this.buf, 0, keep);
                    this.len = keep;
                } else {
                    byte[] bArrCopyOf = Arrays.copyOf(this.buf, RangesKt.coerceAtLeast((int) Math.min(((long) this.buf.length) * j, j * this.cap), this.buf.length + 1));
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    this.buf = bArrCopyOf;
                }
            }
            byte[] bArr = this.buf;
            int i = this.len;
            this.len = i + 1;
            bArr[i] = b;
        }

        public final byte[] take() {
            int from = (int) RangesKt.coerceAtLeast(((long) this.len) - this.cap, 0L);
            byte[] out = ArraysKt.copyOfRange(this.buf, from, this.len);
            reset();
            return out;
        }

        public final void reset() {
            this.len = 0;
            if (this.buf.length > 4096) {
                this.buf = new byte[256];
            }
        }
    }
}
