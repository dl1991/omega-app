package com.mibot.cap.sandbox;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BridgeProtocol.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mibot/cap/sandbox/ProgressGate;", "", "intervalMs", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "last", "offer", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProgressGate {
    public static final int $stable = 8;
    private final long intervalMs;
    private long last;
    private final Function0<Long> now;

    public ProgressGate() {
        this(0L, null, 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.ProgressGate$1, reason: invalid class name */
    /* JADX INFO: compiled from: BridgeProtocol.kt */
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

    public ProgressGate(long intervalMs, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(now, "now");
        this.intervalMs = intervalMs;
        this.now = now;
        this.last = Long.MIN_VALUE;
    }

    public /* synthetic */ ProgressGate(long j, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1000L : j, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized boolean offer() {
        long t = this.now.invoke().longValue();
        if (this.last != Long.MIN_VALUE && t - this.last < this.intervalMs) {
            return false;
        }
        this.last = t;
        return true;
    }
}
