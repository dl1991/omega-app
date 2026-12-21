package com.openminis.app.sandbox;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.eval.RunFacts;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StderrDrain.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000f\u001a\u00020\u0000J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00060\u000bj\u0002`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/sandbox/StderrDrain;", "", "stream", "Ljava/io/InputStream;", "log", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/io/InputStream;Lkotlin/jvm/functions/Function1;)V", AppsAfterTask.KEY_KEPT, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "thread", "Ljava/lang/Thread;", RootControl.KEY_START, "drain", RunFacts.LEGACY_FINISH, "waitMs", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StderrDrain {
    private final StringBuilder kept;
    private final Function1<String, Unit> log;
    private final InputStream stream;
    private final Thread thread;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> PROOT_DEBUG_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"[native_offload] ", "[fake_netlink] ", "[xnet] "});

    /* JADX WARN: Multi-variable type inference failed */
    public StderrDrain(InputStream stream, Function1<? super String, Unit> log) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(log, "log");
        this.stream = stream;
        this.log = log;
        this.kept = new StringBuilder();
        Thread $this$thread_u24lambda_u241 = new Thread(new Runnable() { // from class: com.openminis.app.sandbox.StderrDrain$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.drain();
            }
        }, "FreshProcessShell-stderr");
        $this$thread_u24lambda_u241.setDaemon(true);
        this.thread = $this$thread_u24lambda_u241;
    }

    public final StderrDrain start() {
        StderrDrain $this$start_u24lambda_u242 = this;
        $this$start_u24lambda_u242.thread.start();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drain() {
        try {
            InputStream inputStream = this.stream;
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            Reader inputStreamReader = new InputStreamReader(inputStream, UTF_8);
            TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new Function1() { // from class: com.openminis.app.sandbox.StderrDrain$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StderrDrain.drain$lambda$4(this.f$0, (String) obj);
                }
            });
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drain$lambda$4(StderrDrain this$0, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (INSTANCE.isProotDebugLine(line)) {
            this$0.log.invoke(line);
        } else {
            synchronized (this$0.kept) {
                this$0.kept.append(line).append('\n');
                Unit unit = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public final String finish(long waitMs) {
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            StderrDrain $this$finish_u24lambda_u245 = this;
            $this$finish_u24lambda_u245.thread.join(waitMs);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            StderrDrain $this$finish_u24lambda_u246 = this;
            $this$finish_u24lambda_u246.stream.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        synchronized (this.kept) {
            string = this.kept.toString();
        }
        Intrinsics.checkNotNullExpressionValue(string, "synchronized(...)");
        return string;
    }

    /* JADX INFO: compiled from: StderrDrain.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/StderrDrain$Companion;", "", "<init>", "()V", "PROOT_DEBUG_PREFIXES", "", "", "isProotDebugLine", "", "line", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isProotDebugLine(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            Iterable $this$any$iv = StderrDrain.PROOT_DEBUG_PREFIXES;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.startsWith$default(line, it, false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        }
    }
}
