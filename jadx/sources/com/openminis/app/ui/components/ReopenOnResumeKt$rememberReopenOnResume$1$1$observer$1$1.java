package com.openminis.app.ui.components;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.State;
import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReopenOnResume.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1", f = "ReopenOnResume.kt", i = {}, l = {45, MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
final class ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function0<Unit>> $latestOnReopen$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1(State<? extends Function0<Unit>> state, Continuation<? super ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1> continuation) {
        super(2, continuation);
        this.$latestOnReopen$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1(this.$latestOnReopen$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1.invokeSuspend$lambda$0(((Long) obj).longValue());
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1.invokeSuspend$lambda$1(((Long) obj).longValue());
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ReopenOnResumeKt.rememberReopenOnResume$lambda$4(this.$latestOnReopen$delegate).invoke();
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1.invokeSuspend$lambda$1(((Long) obj).longValue());
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ReopenOnResumeKt.rememberReopenOnResume$lambda$4(this.$latestOnReopen$delegate).invoke();
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                ReopenOnResumeKt.rememberReopenOnResume$lambda$4(this.$latestOnReopen$delegate).invoke();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(long it) {
        return Unit.INSTANCE;
    }
}
