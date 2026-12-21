package com.mibot.core.shell;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/shell/HelperRestorePolicy;", "", "maxAttempts", "", "windowMs", "", "<init>", "(IJ)V", "attempts", "Lkotlin/collections/ArrayDeque;", "lastRestoredAt", "gaveUpAt", "decide", "Lcom/mibot/core/shell/HelperRestorePolicy$Decision;", "wish", "Lcom/mibot/core/shell/RestoreWish;", "appBack", "", MainScreenWatch.KEY_NOW, "forceStopped", "report", "Lcom/mibot/core/shell/HelperRestoreReport;", "prune", "", "Decision", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperRestorePolicy {
    public static final long GRACE_MS = 8000;
    public static final int MAX_ATTEMPTS = 3;
    public static final long WINDOW_MS = 600000;
    private final ArrayDeque<Long> attempts;
    private long gaveUpAt;
    private long lastRestoredAt;
    private final int maxAttempts;
    private final long windowMs;

    public HelperRestorePolicy() {
        this(0, 0L, 3, null);
    }

    public HelperRestorePolicy(int maxAttempts, long windowMs) {
        this.maxAttempts = maxAttempts;
        this.windowMs = windowMs;
        this.attempts = new ArrayDeque<>();
    }

    public /* synthetic */ HelperRestorePolicy(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 600000L : j);
    }

    /* JADX INFO: compiled from: HelperRestore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/shell/HelperRestorePolicy$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "Restore", "NotWanted", "ForceStopped", "AppBack", "BackedOff", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Decision {
        Restore,
        NotWanted,
        ForceStopped,
        AppBack,
        BackedOff;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ Decision decide$default(HelperRestorePolicy helperRestorePolicy, RestoreWish restoreWish, boolean z, long j, boolean z2, int i, Object obj) {
        boolean z3;
        if ((i & 8) == 0) {
            z3 = z2;
        } else {
            z3 = false;
        }
        return helperRestorePolicy.decide(restoreWish, z, j, z3);
    }

    public final synchronized Decision decide(RestoreWish wish, boolean appBack, long now, boolean forceStopped) {
        Intrinsics.checkNotNullParameter(wish, "wish");
        if (appBack) {
            return Decision.AppBack;
        }
        if (forceStopped) {
            return Decision.ForceStopped;
        }
        if (!wish.getRevive()) {
            return Decision.NotWanted;
        }
        prune(now);
        if (this.attempts.size() >= this.maxAttempts) {
            this.gaveUpAt = now;
            return Decision.BackedOff;
        }
        this.attempts.addLast(Long.valueOf(now));
        this.lastRestoredAt = now;
        return Decision.Restore;
    }

    public final synchronized HelperRestoreReport report(long now) {
        prune(now);
        return new HelperRestoreReport(this.lastRestoredAt, this.attempts.size(), this.gaveUpAt);
    }

    private final void prune(long now) {
        while (!this.attempts.isEmpty()) {
            if (now - this.attempts.first().longValue() < this.windowMs && now >= this.attempts.first().longValue()) {
                return;
            } else {
                this.attempts.removeFirst();
            }
        }
    }
}
