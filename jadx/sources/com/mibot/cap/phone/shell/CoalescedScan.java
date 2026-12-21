package com.mibot.cap.phone.shell;

import com.mibot.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoalescedScan.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B=\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/shell/CoalescedScan;", "", "schedule", "Lkotlin/Function1;", "Ljava/lang/Runnable;", "", "cancel", "scan", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "lock", "queued", "", AppsAfterTask.KEY_CLOSED, "work", "request", AppAfterTask.CLOSE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoalescedScan {
    public static final int $stable = 8;
    private final Function1<Runnable, Unit> cancel;
    private boolean closed;
    private final Object lock;
    private boolean queued;
    private final Function0<Unit> scan;
    private final Function1<Runnable, Unit> schedule;
    private final Runnable work;

    /* JADX WARN: Multi-variable type inference failed */
    public CoalescedScan(Function1<? super Runnable, Unit> schedule, Function1<? super Runnable, Unit> cancel, Function0<Unit> scan) {
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(scan, "scan");
        this.schedule = schedule;
        this.cancel = cancel;
        this.scan = scan;
        this.lock = new Object();
        this.work = new Runnable() { // from class: com.mibot.cap.phone.shell.CoalescedScan$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CoalescedScan.work$lambda$1(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void work$lambda$1(CoalescedScan this$0) {
        synchronized (this$0.lock) {
            if (this$0.closed) {
                return;
            }
            this$0.queued = false;
            Unit unit = Unit.INSTANCE;
            this$0.scan.invoke();
        }
    }

    public final void request() {
        synchronized (this.lock) {
            if (!this.closed && !this.queued) {
                this.queued = true;
                this.schedule.invoke(this.work);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void close() {
        synchronized (this.lock) {
            this.closed = true;
            this.cancel.invoke(this.work);
            Unit unit = Unit.INSTANCE;
        }
    }
}
