package com.mibot.cap.phone.setup;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.shell.SuAnswer;
import com.mibot.core.shell.SuProbe;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: RootShell.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0012J \u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\t¨\u0006\u001c"}, d2 = {"Lcom/mibot/cap/phone/setup/RootShell;", "", "<init>", "()V", "su", "", "ask", "Lcom/mibot/core/shell/SuAnswer;", HelperHandoff.KEY_UID, "", "timeoutMs", "", RootControl.KEY_START, "Ljava/lang/Process;", "args", "", "readUid", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Ljava/lang/Process;J)Ljava/lang/Integer;", "onThread", "Ljava/util/concurrent/CompletableFuture;", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "collect", "stream", "Ljava/io/InputStream;", "max", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootShell {
    public static final int $stable = 0;
    public static final RootShell INSTANCE = new RootShell();

    private RootShell() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean su$lambda$1(String it) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(it, "it");
        RootShell rootShell = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(new File(it).exists()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final String su() {
        return SuProbe.INSTANCE.find(System.getenv("PATH"), new Function1() { // from class: com.mibot.cap.phone.setup.RootShell$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RootShell.su$lambda$1((String) obj));
            }
        });
    }

    public final SuAnswer ask(int uid, long timeoutMs) throws InterruptedException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String su = su();
        if (su == null) {
            return null;
        }
        SuProbe suProbe = SuProbe.INSTANCE;
        List<String> listRootArgs = uid == 0 ? suProbe.rootArgs(su, "id") : suProbe.shellArgs(su, "id");
        try {
            Result.Companion companion = Result.INSTANCE;
            RootShell $this$ask_u24lambda_u242 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$ask_u24lambda_u242.start(listRootArgs));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            return SuAnswer.Denied;
        }
        Process p = (Process) objM13175constructorimpl;
        InputStream inputStream = p.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        CompletableFuture out = collect$default(this, inputStream, 0, 2, null);
        boolean exited = p.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
        if (!exited) {
            p.destroyForcibly();
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            RootShell rootShell = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl((String) out.get(1L, TimeUnit.SECONDS));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = "";
        }
        String text = (String) objM13175constructorimpl2;
        SuProbe suProbe2 = SuProbe.INSTANCE;
        Intrinsics.checkNotNull(text);
        return suProbe2.answer(text, !exited, uid);
    }

    public final Process start(List<String> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Process processStart = new ProcessBuilder(args).redirectErrorStream(true).start();
        Intrinsics.checkNotNullExpressionValue(processStart, "start(...)");
        return processStart;
    }

    public final Integer readUid(final Process p, long timeoutMs) {
        Intrinsics.checkNotNullParameter(p, "p");
        CompletableFuture f = onThread(new Function0() { // from class: com.mibot.cap.phone.setup.RootShell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootShell.readUid$lambda$7(p);
            }
        });
        return (Integer) f.get(timeoutMs, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer readUid$lambda$7(Process $p) {
        InputStream inputStream = $p.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
        final BufferedReader r = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        Sequence<String> sequenceGenerateSequence = SequencesKt.generateSequence(new Function0() { // from class: com.mibot.cap.phone.setup.RootShell$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootShell.readUid$lambda$7$lambda$6(r);
            }
        });
        SuProbe suProbe = SuProbe.INSTANCE;
        for (String p0 : sequenceGenerateSequence) {
            Integer numUid = suProbe.uid(p0);
            if (numUid != null) {
                return numUid;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readUid$lambda$7$lambda$6(BufferedReader $r) {
        Object objM13175constructorimpl;
        RootShell rootShell = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl($r.readLine());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (String) objM13175constructorimpl;
    }

    public final <T> CompletableFuture<T> onThread(final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        Thread $this$onThread_u24lambda_u2412_u24lambda_u2411 = new Thread(new Runnable() { // from class: com.mibot.cap.phone.setup.RootShell$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                RootShell.onThread$lambda$12$lambda$10(block, completableFuture);
            }
        }, "mika-su");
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

    public static /* synthetic */ CompletableFuture collect$default(RootShell rootShell, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16384;
        }
        return rootShell.collect(inputStream, i);
    }

    public final CompletableFuture<String> collect(final InputStream stream, final int max) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        return onThread(new Function0() { // from class: com.mibot.cap.phone.setup.RootShell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootShell.collect$lambda$14(stream, max);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String collect$lambda$14(InputStream $stream, int $max) throws UnsupportedEncodingException {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        byte[] chunk = new byte[4096];
        RootShell rootShell = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            while (true) {
                int n = $stream.read(chunk);
                if (n < 0) {
                    break;
                }
                if (buf.size() < $max) {
                    buf.write(chunk, 0, Math.min(n, $max - buf.size()));
                }
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String string = buf.toString(Charsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
