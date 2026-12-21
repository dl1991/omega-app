package com.openminis.app.sandbox;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellExecutionStrategy.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/ShellExecutionStrategy;", "", "<init>", "(Ljava/lang/String;I)V", "WARM_SHELL", "FRESH_PROCESS", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ShellExecutionStrategy {
    WARM_SHELL,
    FRESH_PROCESS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ShellExecutionStrategy DEFAULT = FRESH_PROCESS;

    /* JADX INFO: compiled from: ShellExecutionStrategy.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/ShellExecutionStrategy$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/openminis/app/sandbox/ShellExecutionStrategy;", "getDEFAULT", "()Lcom/openminis/app/sandbox/ShellExecutionStrategy;", "needsInBandMarker", "", "strategy", "recyclesShellOnTimeout", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShellExecutionStrategy getDEFAULT() {
            return ShellExecutionStrategy.DEFAULT;
        }

        public final boolean needsInBandMarker(ShellExecutionStrategy strategy) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            return strategy == ShellExecutionStrategy.WARM_SHELL;
        }

        public final boolean recyclesShellOnTimeout(ShellExecutionStrategy strategy) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            return strategy == ShellExecutionStrategy.WARM_SHELL;
        }
    }

    public static EnumEntries<ShellExecutionStrategy> getEntries() {
        return $ENTRIES;
    }
}
