package com.mibot.core.run;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: SteerSignal.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0086@¢\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"SKIPPED_FOR_NEW_MESSAGE", "", "waitOrSteer", ExifInterface.GPS_DIRECTION_TRUE, "", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SteerSignalKt {
    public static final String SKIPPED_FOR_NEW_MESSAGE = "skipped_for_new_message";

    public static final <T> Object waitOrSteer(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        StateFlow<Boolean> pending$core;
        SteerSignal steerSignal = (SteerSignal) continuation.get$context().get(SteerSignal.INSTANCE);
        if (steerSignal == null || (pending$core = steerSignal.getPending$core()) == null) {
            return function1.invoke(continuation);
        }
        if (pending$core.getValue().booleanValue()) {
            return null;
        }
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(function1, pending$core, null), continuation);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.core.run.SteerSignalKt$waitOrSteer$2, reason: invalid class name */
    /* JADX INFO: compiled from: SteerSignal.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.run.SteerSignalKt$waitOrSteer$2", f = "SteerSignal.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        final /* synthetic */ StateFlow<Boolean> $pending;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super T>, ? extends Object> function1, StateFlow<Boolean> stateFlow, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$pending = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, this.$pending, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    Deferred work = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new SteerSignalKt$waitOrSteer$2$work$1(this.$block, null), 3, null);
                    Deferred steer = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new SteerSignalKt$waitOrSteer$2$steer$1(this.$pending, null), 3, null);
                    SelectImplementation $this$select_u24lambda_u240$iv = new SelectImplementation(get$context());
                    SelectImplementation $this$invokeSuspend_u24lambda_u240 = $this$select_u24lambda_u240$iv;
                    $this$invokeSuspend_u24lambda_u240.invoke(work.getOnAwait(), new SteerSignalKt$waitOrSteer$2$1$1(steer, null));
                    $this$invokeSuspend_u24lambda_u240.invoke(steer.getOnAwait(), new SteerSignalKt$waitOrSteer$2$1$2(work, null));
                    this.label = 1;
                    Object objDoSelect = $this$select_u24lambda_u240$iv.doSelect(this);
                    if (objDoSelect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objDoSelect;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
