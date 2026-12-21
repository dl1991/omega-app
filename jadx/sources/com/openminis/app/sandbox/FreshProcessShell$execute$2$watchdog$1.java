package com.openminis.app.sandbox;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: FreshProcessShell.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.FreshProcessShell$execute$2$watchdog$1", f = "FreshProcessShell.kt", i = {0}, l = {111}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class FreshProcessShell$execute$2$watchdog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Process $process;
    final /* synthetic */ AtomicBoolean $readEof;
    final /* synthetic */ AtomicBoolean $timedOut;
    final /* synthetic */ long $timeout;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FreshProcessShell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreshProcessShell$execute$2$watchdog$1(long j, AtomicBoolean atomicBoolean, FreshProcessShell freshProcessShell, Process process, AtomicBoolean atomicBoolean2, Continuation<? super FreshProcessShell$execute$2$watchdog$1> continuation) {
        super(2, continuation);
        this.$timeout = j;
        this.$timedOut = atomicBoolean;
        this.this$0 = freshProcessShell;
        this.$process = process;
        this.$readEof = atomicBoolean2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FreshProcessShell$execute$2$watchdog$1 freshProcessShell$execute$2$watchdog$1 = new FreshProcessShell$execute$2$watchdog$1(this.$timeout, this.$timedOut, this.this$0, this.$process, this.$readEof, continuation);
        freshProcessShell$execute$2$watchdog$1.L$0 = obj;
        return freshProcessShell$execute$2$watchdog$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FreshProcessShell$execute$2$watchdog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                this.L$0 = $this$launch;
                this.label = 1;
                if (DelayKt.delay(this.$timeout, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AtomicBoolean atomicBoolean = this.$timedOut;
        FreshProcessShell freshProcessShell = this.this$0;
        Process process = this.$process;
        AtomicBoolean atomicBoolean2 = this.$readEof;
        long j = this.$timeout;
        atomicBoolean.set(true);
        freshProcessShell.killCommand(process, atomicBoolean2);
        Log.i("FreshProcessShell", "[" + freshProcessShell.sessionId + "] timeout after " + (j / ((long) 1000)) + "s, command killed");
        return Unit.INSTANCE;
    }
}
