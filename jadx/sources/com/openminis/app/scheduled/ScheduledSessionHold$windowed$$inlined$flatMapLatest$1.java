package com.openminis.app.scheduled;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Add missing generic type declarations: [T, I] */
/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0015\u0010\u0005\u001a\u0011H\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH\n¨\u0006\t"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "value", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.scheduled.ScheduledSessionHold$windowed$$inlined$flatMapLatest$1", f = "ScheduledSessionHold.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class ScheduledSessionHold$windowed$$inlined$flatMapLatest$1<I, T> extends SuspendLambda implements Function3<FlowCollector<? super T>, I, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $derive$inlined;
    final /* synthetic */ Function1 $leadOf$inlined;
    final /* synthetic */ Function1 $tasksOf$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduledSessionHold$windowed$$inlined$flatMapLatest$1(Continuation continuation, Function2 function2, Function1 function1, Function1 function3) {
        super(3, continuation);
        this.$derive$inlined = function2;
        this.$tasksOf$inlined = function1;
        this.$leadOf$inlined = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super T> flowCollector, I i, Continuation<? super Unit> continuation) {
        ScheduledSessionHold$windowed$$inlined$flatMapLatest$1 scheduledSessionHold$windowed$$inlined$flatMapLatest$1 = new ScheduledSessionHold$windowed$$inlined$flatMapLatest$1(continuation, this.$derive$inlined, this.$tasksOf$inlined, this.$leadOf$inlined);
        scheduledSessionHold$windowed$$inlined$flatMapLatest$1.L$0 = flowCollector;
        scheduledSessionHold$windowed$$inlined$flatMapLatest$1.L$1 = i;
        return scheduledSessionHold$windowed$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $completion) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($completion);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object i = this.L$1;
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.flow(new ScheduledSessionHold$windowed$1$1(this.$derive$inlined, i, this.$tasksOf$inlined, this.$leadOf$inlined, null)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($completion);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
