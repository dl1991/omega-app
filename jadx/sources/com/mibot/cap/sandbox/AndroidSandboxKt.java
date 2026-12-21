package com.mibot.cap.sandbox;

import com.mibot.core.cap.phone.PhoneGroupKt;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"EXIT_TIMEOUT", "", "EXIT_LAUNCHER_ERROR", "EXIT_SIGKILL", "FALLBACK_GRACE_MS", "", "DESTROY_GRACE_MS", "READER_GRACE_MS", "TIMEOUT_SLACK_MS", "SIZE_CACHE_MS", "FALLBACK_DNS", "", "", "getFALLBACK_DNS", "()Ljava/util/List;", "TAG", "SHARE_MAX_FILES", "SHARE_MAX_BYTES", "launcherThread", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "stopNow", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Ljava/lang/Process;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidSandboxKt {
    private static final long DESTROY_GRACE_MS = 3000;
    private static final int EXIT_LAUNCHER_ERROR = 125;
    private static final int EXIT_SIGKILL = 137;
    private static final int EXIT_TIMEOUT = 124;
    private static final List<String> FALLBACK_DNS = CollectionsKt.listOf((Object[]) new String[]{"1.1.1.1", "8.8.8.8"});
    private static final long FALLBACK_GRACE_MS = 10000;
    private static final long READER_GRACE_MS = 2000;
    public static final long SHARE_MAX_BYTES = 524288000;
    public static final int SHARE_MAX_FILES = 20;
    private static final long SIZE_CACHE_MS = 60000;
    private static final String TAG = "AndroidSandbox";
    private static final long TIMEOUT_SLACK_MS = 500;
    private static final ExecutorCoroutineDispatcher launcherThread;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mibot.cap.sandbox.AndroidSandboxKt$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AndroidSandboxKt.launcherThread$lambda$1(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        launcherThread = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
    }

    public static final List<String> getFALLBACK_DNS() {
        return FALLBACK_DNS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread launcherThread$lambda$1(Runnable r) {
        Thread $this$launcherThread_u24lambda_u241_u24lambda_u240 = new Thread(r, "mika-sandbox-launcher");
        $this$launcherThread_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$launcherThread_u24lambda_u241_u24lambda_u240;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopNow(Process p) throws InterruptedException {
        try {
            Result.Companion companion = Result.INSTANCE;
            p.getOutputStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        p.destroy();
        if (!p.waitFor(3000L, TimeUnit.MILLISECONDS)) {
            p.destroyForcibly();
            p.waitFor(3000L, TimeUnit.MILLISECONDS);
        }
    }
}
