package com.mibot.core.shell;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%Be\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0010H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mibot/core/shell/WirelessDebuggingAutoOn;", "", "wants", "Lkotlin/Function0;", "", "canWrite", "read", "write", MainScreenWatch.KEY_NOW, "", "settleMs", "pollMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JJ)V", "_blocked", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/shell/AutoOnBlock;", "blocked", "Lkotlinx/coroutines/flow/StateFlow;", "getBlocked", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "writing", "getWriting", "()Z", "writes", "", "lastWriteAt", "gate", "Lcom/mibot/core/shell/AutoOnGate;", "wifi", "turnOn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "", "block", HelperHandoff.KEY_REASON, "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WirelessDebuggingAutoOn {
    public static final long BASE_GAP_MS = 10000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long MAX_GAP_MS = 300000;
    public static final int MAX_WRITES = 3;
    public static final long POLL_MS = 250;
    public static final long SETTLE_MS = 3000;
    private final MutableStateFlow<AutoOnBlock> _blocked;
    private final StateFlow<AutoOnBlock> blocked;
    private final Function0<Boolean> canWrite;
    private long lastWriteAt;
    private final Function0<Long> now;
    private final long pollMs;
    private final Function0<Boolean> read;
    private final long settleMs;
    private final Function0<Boolean> wants;
    private final Function0<Boolean> write;
    private int writes;
    private volatile boolean writing;

    /* JADX INFO: renamed from: com.mibot.core.shell.WirelessDebuggingAutoOn$turnOn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.WirelessDebuggingAutoOn", f = "WirelessDebuggingAutoOn.kt", i = {0, 0}, l = {96}, m = "turnOn", n = {"this", "waited"}, s = {"L$0", "J$0"})
    static final class C12711 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12711(Continuation<? super C12711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WirelessDebuggingAutoOn.this.turnOn(this);
        }
    }

    public WirelessDebuggingAutoOn(Function0<Boolean> wants, Function0<Boolean> canWrite, Function0<Boolean> read, Function0<Boolean> write, Function0<Long> now, long settleMs, long pollMs) {
        Intrinsics.checkNotNullParameter(wants, "wants");
        Intrinsics.checkNotNullParameter(canWrite, "canWrite");
        Intrinsics.checkNotNullParameter(read, "read");
        Intrinsics.checkNotNullParameter(write, "write");
        Intrinsics.checkNotNullParameter(now, "now");
        this.wants = wants;
        this.canWrite = canWrite;
        this.read = read;
        this.write = write;
        this.now = now;
        this.settleMs = settleMs;
        this.pollMs = pollMs;
        this._blocked = StateFlowKt.MutableStateFlow(null);
        this.blocked = FlowKt.asStateFlow(this._blocked);
    }

    public /* synthetic */ WirelessDebuggingAutoOn(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, function2, function3, (i & 16) != 0 ? AnonymousClass1.INSTANCE : function4, (i & 32) != 0 ? 3000L : j, (i & 64) != 0 ? 250L : j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mibot.core.shell.WirelessDebuggingAutoOn$1, reason: invalid class name */
    /* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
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

    public final StateFlow<AutoOnBlock> getBlocked() {
        return this.blocked;
    }

    public final boolean getWriting() {
        return this.writing;
    }

    public final synchronized AutoOnGate gate(boolean wifi) {
        if (this._blocked.getValue() == null && this.writes >= 3) {
            this._blocked.setValue(AutoOnBlock.GaveUp);
        }
        return INSTANCE.decide(this.wants.invoke().booleanValue(), this.canWrite.invoke().booleanValue(), wifi, this._blocked.getValue(), this.writes, this.now.invoke().longValue() - this.lastWriteAt);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a0 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0034, B:41:0x00af, B:36:0x009a, B:38:0x00a0, B:46:0x00d2, B:43:0x00c2, B:22:0x005c, B:27:0x0074, B:30:0x007f, B:32:0x0087, B:49:0x00d9, B:51:0x00e3, B:53:0x00e8, B:52:0x00e6, B:26:0x006a, B:23:0x005e), top: B:65:0x0023, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0034, B:41:0x00af, B:36:0x009a, B:38:0x00a0, B:46:0x00d2, B:43:0x00c2, B:22:0x005c, B:27:0x0074, B:30:0x007f, B:32:0x0087, B:49:0x00d9, B:51:0x00e3, B:53:0x00e8, B:52:0x00e6, B:26:0x006a, B:23:0x005e), top: B:65:0x0023, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.mibot.core.shell.WirelessDebuggingAutoOn] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ac -> B:41:0x00af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object turnOn(kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.shell.WirelessDebuggingAutoOn.turnOn(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final synchronized void reset() {
        this.writes = 0;
        this.lastWriteAt = 0L;
        this._blocked.setValue(null);
    }

    private final void block(AutoOnBlock reason) {
        this._blocked.setValue(reason);
    }

    /* JADX INFO: compiled from: WirelessDebuggingAutoOn.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bJ8\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/shell/WirelessDebuggingAutoOn$Companion;", "", "<init>", "()V", "SETTLE_MS", "", "POLL_MS", "MAX_WRITES", "", "BASE_GAP_MS", "MAX_GAP_MS", "gapAfter", "writes", "decide", "Lcom/mibot/core/shell/AutoOnGate;", "wants", "", "canWrite", "wifi", "blocked", "Lcom/mibot/core/shell/AutoOnBlock;", "sinceLastMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long gapAfter(int writes) {
            if (writes <= 0) {
                return 0L;
            }
            return RangesKt.coerceAtMost(10000 << RangesKt.coerceAtMost(writes - 1, 20), 300000L);
        }

        public final AutoOnGate decide(boolean wants, boolean canWrite, boolean wifi, AutoOnBlock blocked, int writes, long sinceLastMs) {
            if (!wants) {
                return new AutoOnGate.Skip(AutoOnSkip.Declined);
            }
            if (!canWrite) {
                return new AutoOnGate.Skip(AutoOnSkip.NoPermission);
            }
            if (blocked != null || writes >= 3) {
                return new AutoOnGate.Skip(AutoOnSkip.Blocked);
            }
            if (!wifi) {
                return new AutoOnGate.Skip(AutoOnSkip.NoWifi);
            }
            long gap = gapAfter(writes);
            return sinceLastMs < gap ? new AutoOnGate.Wait(gap - sinceLastMs) : AutoOnGate.Act.INSTANCE;
        }
    }
}
