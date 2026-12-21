package com.openminis.app.config.confirm;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: ConfigConfirmationGate.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.config.confirm.ConfigConfirmationGate$requestConfirmation$2$1", f = "ConfigConfirmationGate.kt", i = {0}, l = {193}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
final class ConfigConfirmationGate$requestConfirmation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PendingConfigChange $change;
    final /* synthetic */ Continuation<ConfirmOutcome> $cont;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ConfigConfirmationGate$requestConfirmation$2$1(PendingConfigChange pendingConfigChange, Continuation<? super ConfirmOutcome> continuation, Continuation<? super ConfigConfirmationGate$requestConfirmation$2$1> continuation2) {
        super(2, continuation2);
        this.$change = pendingConfigChange;
        this.$cont = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigConfirmationGate$requestConfirmation$2$1(this.$change, this.$cont, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConfigConfirmationGate$requestConfirmation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Mutex $this$withLock_u24default$iv;
        PendingConfigChange pendingConfigChange;
        Continuation<ConfirmOutcome> continuation;
        Object owner$iv;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$withLock_u24default$iv = ConfigConfirmationGate.mutex;
                pendingConfigChange = this.$change;
                continuation = this.$cont;
                owner$iv = null;
                this.L$0 = $this$withLock_u24default$iv;
                this.L$1 = pendingConfigChange;
                this.L$2 = continuation;
                this.label = 1;
                if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                continuation = (Continuation) this.L$2;
                pendingConfigChange = (PendingConfigChange) this.L$1;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            ConfigConfirmationGate.awaiters.put(pendingConfigChange.getId(), continuation);
            ConfigConfirmationGate.timeouts.put(pendingConfigChange.getId(), BuildersKt__Builders_commonKt.launch$default(ConfigConfirmationGate.scope, null, null, new ConfigConfirmationGate$requestConfirmation$2$1$1$1(pendingConfigChange, null), 3, null));
            if (ConfigConfirmationGate._pending.getValue() == null) {
                ConfigConfirmationGate._pending.setValue(pendingConfigChange);
                ConfigConfirmationGate.INSTANCE.notifyIfBackgrounded(pendingConfigChange);
            } else {
                ConfigConfirmationGate.queue.addLast(new ConfigConfirmationGate.QueuedRequest(pendingConfigChange, continuation));
            }
            Unit unit = Unit.INSTANCE;
            $this$withLock_u24default$iv.unlock(owner$iv);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }
}
