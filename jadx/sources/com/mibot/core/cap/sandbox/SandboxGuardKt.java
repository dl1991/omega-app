package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: SandboxGuard.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"SANDBOX_BUDGET_MS", "", "SANDBOX_COMMANDS", "", "", "SANDBOX_LOOP_WARN", "", "SANDBOX_LOOP_STOP", "SANDBOX_LOOP_HINT", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxGuardKt {
    public static final long SANDBOX_BUDGET_MS = 1800000;
    private static final Set<String> SANDBOX_COMMANDS = SetsKt.setOf((Object[]) new String[]{RunCommand.INSTANCE.getName(), RunBundledScript.INSTANCE.getName()});
    private static final String SANDBOX_LOOP_HINT = "This exact command has failed several times in a row. Do not repeat it unchanged: read the error, then try a different approach.";
    private static final int SANDBOX_LOOP_STOP = 5;
    private static final int SANDBOX_LOOP_WARN = 3;
}
