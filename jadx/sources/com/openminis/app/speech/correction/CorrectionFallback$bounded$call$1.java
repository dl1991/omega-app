package com.openminis.app.speech.correction;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: compiled from: CorrectionFallback.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call;", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.correction.CorrectionFallback$bounded$call$1", f = "CorrectionFallback.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
final class CorrectionFallback$bounded$call$1<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CorrectionFallback.Call<? extends R>>, Object> {
    final /* synthetic */ Deferred<R> $work;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CorrectionFallback$bounded$call$1(Deferred<? extends R> deferred, Continuation<? super CorrectionFallback$bounded$call$1> continuation) {
        super(2, continuation);
        this.$work = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorrectionFallback$bounded$call$1(this.$work, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CorrectionFallback.Call<? extends R>> continuation) {
        return ((CorrectionFallback$bounded$call$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$work.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAwait;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                return new CorrectionFallback.Call.Answered($result);
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                e = th;
                $result = $result;
                return new CorrectionFallback.Call.Failed(e);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th2) {
            e = th2;
        }
    }
}
