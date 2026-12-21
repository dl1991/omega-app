package com.openminis.app.sandbox;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SeccompFallbackPolicy.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0002\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0016J%\u0010\u0017\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/sandbox/SeccompFallbackPolicy;", "", "<init>", "()V", "NO_SECCOMP_ENV", "", "NO_SECCOMP_VALUE", "EARLY_DEATH_MS", "", "RETRYABLE_EXIT_CODES", "", "", "getRETRYABLE_EXIT_CODES", "()Ljava/util/Set;", "shouldRetryWithoutSeccomp", "", "exitCode", "durationMs", "producedOutput", "alreadyRetried", "(Ljava/lang/Integer;JZZ)Z", "signalName", "(Ljava/lang/Integer;)Ljava/lang/String;", "retryLogLine", "what", "(Ljava/lang/Integer;JLjava/lang/String;)Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SeccompFallbackPolicy {
    public static final long EARLY_DEATH_MS = 1500;
    public static final String NO_SECCOMP_ENV = "PROOT_NO_SECCOMP";
    public static final String NO_SECCOMP_VALUE = "1";
    public static final SeccompFallbackPolicy INSTANCE = new SeccompFallbackPolicy();
    private static final Set<Integer> RETRYABLE_EXIT_CODES = SetsKt.setOf((Object[]) new Integer[]{132, 135, 139, 159});
    public static final int $stable = 8;

    private SeccompFallbackPolicy() {
    }

    public final Set<Integer> getRETRYABLE_EXIT_CODES() {
        return RETRYABLE_EXIT_CODES;
    }

    public final boolean shouldRetryWithoutSeccomp(Integer exitCode, long durationMs, boolean producedOutput, boolean alreadyRetried) {
        return (alreadyRetried || producedOutput || exitCode == null || !RETRYABLE_EXIT_CODES.contains(exitCode) || durationMs >= 1500) ? false : true;
    }

    public final String signalName(Integer exitCode) {
        if (exitCode != null && exitCode.intValue() == 132) {
            return "SIGILL";
        }
        if (exitCode != null && exitCode.intValue() == 135) {
            return "SIGBUS";
        }
        if (exitCode != null && exitCode.intValue() == 139) {
            return "SIGSEGV";
        }
        if (exitCode != null && exitCode.intValue() == 159) {
            return "SIGSYS";
        }
        return null;
    }

    public final String retryLogLine(Integer exitCode, long durationMs, String what) {
        Intrinsics.checkNotNullParameter(what, "what");
        String sig = signalName(exitCode);
        if (sig == null) {
            sig = "signal";
        }
        return "[proot-retry] detected early " + sig + " (exit=" + exitCode + ") after " + durationMs + "ms in " + what + " — retrying once with PROOT_NO_SECCOMP=1 (GH#186)";
    }
}
