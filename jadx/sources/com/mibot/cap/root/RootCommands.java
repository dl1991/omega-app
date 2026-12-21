package com.mibot.cap.root;

import android.os.SystemClock;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.cap.root.RootCommandClass;
import com.mibot.core.cap.root.RootPort;
import com.mibot.core.cap.root.RootRun;
import com.mibot.core.shell.RootCommandSession;
import com.mibot.core.shell.SuAnswer;
import com.mibot.core.shell.SuProbe;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootCommands.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B;\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00182\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00180\u001aH\u0002J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001a\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u0003H\u0002J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/cap/root/RootCommands;", "Lcom/mibot/core/cap/root/RootPort;", "su", "Lkotlin/Function0;", "", "allowed", "", "refused", "Lkotlin/Function1;", "Lcom/mibot/core/shell/SuAnswer;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "run", "Lcom/mibot/core/cap/root/RootRun;", DshToolRegistry.COMMAND_TOOL, "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Ljava/lang/Process;", "script", "awaitOutput", "Lkotlin/Pair;", "output", "Ljava/util/concurrent/CompletableFuture;", "onThread", ExifInterface.GPS_DIRECTION_TRUE, "block", "drain", "stream", "Ljava/io/InputStream;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCommands implements RootPort {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String MARK = "__mika_root_ok__";

    @Deprecated
    public static final int MAX_BYTES = 1048576;

    @Deprecated
    public static final long STOP_GRACE_MS = 2000;
    private final Function0<Boolean> allowed;
    private final Function1<SuAnswer, Unit> refused;
    private final Function0<String> su;

    /* JADX WARN: Multi-variable type inference failed */
    public RootCommands(Function0<String> su, Function0<Boolean> allowed, Function1<? super SuAnswer, Unit> refused) {
        Intrinsics.checkNotNullParameter(su, "su");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(refused, "refused");
        this.su = su;
        this.allowed = allowed;
        this.refused = refused;
    }

    @Override // com.mibot.core.cap.root.RootPort
    public Object run(final String command, final long timeoutMs, Continuation<? super RootRun> continuation) {
        return InterruptibleKt.runInterruptible(Dispatchers.getIO(), new Function0() { // from class: com.mibot.cap.root.RootCommands$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootCommands.run$lambda$6(this.f$0, timeoutMs, command);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RootRun run$lambda$6(final RootCommands this$0, long $timeoutMs, String $command) throws Throwable {
        Object objM13175constructorimpl;
        if (!this$0.allowed.invoke().booleanValue()) {
            return RootRun.Denied.INSTANCE;
        }
        String su = this$0.su.invoke();
        if (su == null) {
            RootRun.Unavailable unavailable = RootRun.Unavailable.INSTANCE;
            this$0.refused.invoke(null);
            return unavailable;
        }
        long started = SystemClock.elapsedRealtime();
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                objM13175constructorimpl = Result.m13175constructorimpl(new ProcessBuilder(SuProbe.INSTANCE.rootArgs(su, this$0.script($command))).start());
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            RootRun.Denied denied = RootRun.Denied.INSTANCE;
            this$0.refused.invoke(SuAnswer.Denied);
            return denied;
        }
        final Process p = (Process) objM13175constructorimpl;
        CompletableFuture<Pair<String, Long>> completableFutureOnThread = this$0.onThread(new Function0() { // from class: com.mibot.cap.root.RootCommands$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootCommands.run$lambda$6$lambda$4(this.f$0, p);
            }
        });
        CompletableFuture<Pair<String, Long>> completableFutureOnThread2 = this$0.onThread(new Function0() { // from class: com.mibot.cap.root.RootCommands$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootCommands.run$lambda$6$lambda$5(this.f$0, p);
            }
        });
        try {
            try {
                boolean exited = p.waitFor($timeoutMs, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNull(p);
                this$0.stop(p);
                long duration = SystemClock.elapsedRealtime() - started;
                Pair<String, Long> pairAwaitOutput = this$0.awaitOutput(completableFutureOnThread);
                String stdout = pairAwaitOutput.component1();
                long outDropped = pairAwaitOutput.component2().longValue();
                Pair<String, Long> pairAwaitOutput2 = this$0.awaitOutput(completableFutureOnThread2);
                String stderr = pairAwaitOutput2.component1();
                long errDropped = pairAwaitOutput2.component2().longValue();
                if (StringsKt.startsWith$default(stdout, MARK, false, 2, (Object) null)) {
                    int exit = exited ? p.exitValue() : -1;
                    return new RootRun.Done(exit, exited ? false : true, StringsKt.removePrefix(StringsKt.removePrefix(stdout, (CharSequence) MARK), (CharSequence) StringUtils.LF), stderr, outDropped + errDropped, duration);
                }
                SuAnswer a = !exited ? SuAnswer.NoAnswer : SuAnswer.Denied;
                this$0.refused.invoke(a);
                return a == SuAnswer.NoAnswer ? RootRun.NoAnswer.INSTANCE : RootRun.Denied.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                Intrinsics.checkNotNull(p);
                this$0.stop(p);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair run$lambda$6$lambda$4(RootCommands this$0, Process $p) {
        InputStream inputStream = $p.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return this$0.drain(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair run$lambda$6$lambda$5(RootCommands this$0, Process $p) {
        InputStream errorStream = $p.getErrorStream();
        Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
        return this$0.drain(errorStream);
    }

    private final void stop(Process p) {
        try {
            Result.Companion companion = Result.INSTANCE;
            RootCommands rootCommands = this;
            p.getOutputStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(2000L);
        boolean interrupted = false;
        while (p.isAlive()) {
            try {
                long remaining = deadline - System.nanoTime();
                if (remaining <= 0) {
                    p.destroyForcibly();
                    if (interrupted) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
                try {
                    if (p.waitFor(remaining, TimeUnit.NANOSECONDS)) {
                        if (interrupted) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                        return;
                    }
                } catch (InterruptedException e) {
                    interrupted = true;
                }
            } catch (Throwable th2) {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (interrupted) {
            Thread.currentThread().interrupt();
        }
    }

    private final String script(String command) {
        String path;
        byte[] bytes = command.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String b64 = Base64.encodeToString(bytes, 2);
        if (RootCommandClass.INSTANCE.classify(command) == RootCommandClass.Kind.ReadOnly) {
            path = "export PATH=/system/bin; ";
        } else {
            path = "";
        }
        return path + "echo __mika_root_ok__; c=\"$(echo " + b64 + " | base64 -d)\"; " + RootCommandSession.INSTANCE.getAndroidScript();
    }

    private final Pair<String, Long> awaitOutput(CompletableFuture<Pair<String, Long>> output) throws InterruptedException {
        try {
            Pair<String, Long> pair = output.get(2L, TimeUnit.SECONDS);
            Intrinsics.checkNotNull(pair);
            return pair;
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e2) {
            return TuplesKt.to("", 0L);
        }
    }

    private final <T> CompletableFuture<T> onThread(final Function0<? extends T> block) {
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        Thread $this$onThread_u24lambda_u2412_u24lambda_u2411 = new Thread(new Runnable() { // from class: com.mibot.cap.root.RootCommands$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RootCommands.onThread$lambda$12$lambda$10(block, completableFuture);
            }
        }, "mika-root");
        $this$onThread_u24lambda_u2412_u24lambda_u2411.setDaemon(true);
        $this$onThread_u24lambda_u2412_u24lambda_u2411.start();
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onThread$lambda$12$lambda$10(Function0 $block, CompletableFuture $f) {
        Object it;
        try {
            Result.Companion companion = Result.INSTANCE;
            it = Result.m13175constructorimpl($block.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            it = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(it);
        if (it2 == null) {
            $f.complete(it);
        } else {
            $f.completeExceptionally(it2);
        }
    }

    private final Pair<String, Long> drain(InputStream stream) {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        long dropped = 0;
        byte[] chunk = new byte[8192];
        try {
            Result.Companion companion = Result.INSTANCE;
            RootCommands rootCommands = this;
            while (true) {
                int n = stream.read(chunk);
                if (n < 0) {
                    break;
                }
                int keep = Math.min(n, 1048576 - buf.size());
                if (keep > 0) {
                    buf.write(chunk, 0, keep);
                }
                dropped += (long) (n - keep);
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return TuplesKt.to(buf.toString(Charsets.UTF_8.name()), Long.valueOf(dropped));
    }

    /* JADX INFO: compiled from: RootCommands.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/cap/root/RootCommands$Companion;", "", "<init>", "()V", "MARK", "", "MAX_BYTES", "", "STOP_GRACE_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
