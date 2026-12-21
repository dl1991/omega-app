package com.openminis.app.backup;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupLogRules.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012<\u0010\u0006\u001a8\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0006\u0010\u0018\u001a\u00020\u000bJ\b\u0010\u0019\u001a\u00020\u000bH\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000RD\u0010\u0006\u001a8\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/backup/ThrottledWriter;", "", "intervalMs", "", "clock", "Lkotlin/Function0;", "schedule", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "delayMs", "", "block", "write", "<init>", "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "lock", "lastWriteAt", "written", "", "dirty", "trailingScheduled", AppsAfterTask.KEY_CLOSED, "request", AppAfterTask.CLOSE, "trailing", "doWrite", MainScreenWatch.KEY_NOW, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThrottledWriter {
    public static final int $stable = 8;
    private final Function0<Long> clock;
    private boolean closed;
    private boolean dirty;
    private final long intervalMs;
    private long lastWriteAt;
    private final Object lock;
    private final Function2<Long, Function0<Unit>, Unit> schedule;
    private boolean trailingScheduled;
    private final Function0<Unit> write;
    private boolean written;

    /* JADX WARN: Multi-variable type inference failed */
    public ThrottledWriter(long intervalMs, Function0<Long> clock, Function2<? super Long, ? super Function0<Unit>, Unit> schedule, Function0<Unit> write) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        Intrinsics.checkNotNullParameter(write, "write");
        this.intervalMs = intervalMs;
        this.clock = clock;
        this.schedule = schedule;
        this.write = write;
        this.lock = new Object();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ThrottledWriter(long j, Function0 function0, Function2 function2, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        Function0 function3;
        if ((i & 1) == 0) {
            j2 = j;
        } else {
            j2 = 1000;
        }
        if ((i & 2) == 0) {
            function3 = function0;
        } else {
            function3 = AnonymousClass1.INSTANCE;
        }
        this(j2, function3, function2, function1);
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.ThrottledWriter$1, reason: invalid class name */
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

    public final void request() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            long now = this.clock.invoke().longValue();
            if (this.written && now - this.lastWriteAt < this.intervalMs) {
                this.dirty = true;
                if (!this.trailingScheduled) {
                    this.trailingScheduled = true;
                    this.schedule.invoke(Long.valueOf(this.intervalMs - (now - this.lastWriteAt)), new Function0() { // from class: com.openminis.app.backup.ThrottledWriter$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ThrottledWriter.request$lambda$1$lambda$0(this.f$0);
                        }
                    });
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            doWrite(now);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$1$lambda$0(ThrottledWriter this$0) {
        this$0.trailing();
        return Unit.INSTANCE;
    }

    public final void close() {
        synchronized (this.lock) {
            doWrite(this.clock.invoke().longValue());
            this.closed = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void trailing() {
        synchronized (this.lock) {
            this.trailingScheduled = false;
            if (!this.closed && this.dirty) {
                doWrite(this.clock.invoke().longValue());
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void doWrite(long now) {
        this.dirty = false;
        this.written = true;
        this.lastWriteAt = now;
        this.write.invoke();
    }
}
