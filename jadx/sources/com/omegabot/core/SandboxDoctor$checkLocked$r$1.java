package com.omegabot.core;

import com.openminis.app.sandbox.ExecutionCoordinator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SandboxDoctor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.core.SandboxDoctor$checkLocked$r$1", f = "SandboxDoctor.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
final class SandboxDoctor$checkLocked$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExecutionCoordinator.CommandResult>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    SandboxDoctor$checkLocked$r$1(Continuation<? super SandboxDoctor$checkLocked$r$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SandboxDoctor$checkLocked$r$1 sandboxDoctor$checkLocked$r$1 = new SandboxDoctor$checkLocked$r$1(continuation);
        sandboxDoctor$checkLocked$r$1.L$0 = obj;
        return sandboxDoctor$checkLocked$r$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExecutionCoordinator.CommandResult> continuation) {
        return ((SandboxDoctor$checkLocked$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.INSTANCE;
                    ExecutionCoordinator executionCoordinator = ExecutionCoordinator.INSTANCE;
                    this.label = 1;
                    Object objExecute = executionCoordinator.execute("__omega_sandbox_doctor__", "echo __omega_sandbox_ok__", (8 & 4) != 0 ? 600000L : 20000L, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : null, (8 & 32) != 0 ? null : null, this);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objExecute;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m13175constructorimpl((ExecutionCoordinator.CommandResult) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.m13181isFailureimpl($result)) {
            return null;
        }
        return $result;
    }
}
