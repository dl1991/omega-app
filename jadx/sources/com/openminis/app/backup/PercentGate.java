package com.openminis.app.backup;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupLogRules.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/backup/PercentGate;", "", "minIntervalMs", "", "clock", "Lkotlin/Function0;", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "lastPct", "", "lastAt", "admit", "", "pct", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PercentGate {
    public static final int $stable = 8;
    private final Function0<Long> clock;
    private long lastAt;
    private int lastPct;
    private final long minIntervalMs;

    public PercentGate() {
        this(0L, null, 3, null);
    }

    public PercentGate(long minIntervalMs, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.minIntervalMs = minIntervalMs;
        this.clock = clock;
        this.lastPct = Integer.MIN_VALUE;
    }

    public /* synthetic */ PercentGate(long j, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1000L : j, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.PercentGate$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupLogRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final synchronized boolean admit(int pct) {
        if (pct == this.lastPct) {
            return false;
        }
        long now = this.clock.invoke().longValue();
        if (this.lastPct != Integer.MIN_VALUE && now - this.lastAt < this.minIntervalMs) {
            return false;
        }
        this.lastPct = pct;
        this.lastAt = now;
        return true;
    }
}
