package com.openminis.app.ui.chat;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ThinkingFullDialog.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$2$1", f = "ThinkingFullDialog.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
final class ThinkingFullDialogKt$ThinkingFullDialog$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Long> $batchStartedAt$delegate;
    final /* synthetic */ MutableState<ThinkingChunking.Pacing> $pacing$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ThinkingFullDialogKt$ThinkingFullDialog$2$1(MutableState<Long> mutableState, MutableState<ThinkingChunking.Pacing> mutableState2, Continuation<? super ThinkingFullDialogKt$ThinkingFullDialog$2$1> continuation) {
        super(2, continuation);
        this.$batchStartedAt$delegate = mutableState;
        this.$pacing$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThinkingFullDialogKt$ThinkingFullDialog$2$1(this.$batchStartedAt$delegate, this.$pacing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThinkingFullDialogKt$ThinkingFullDialog$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (ThinkingFullDialogKt.ThinkingFullDialog$lambda$9(this.$batchStartedAt$delegate) == 0) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.chat.ThinkingFullDialogKt$ThinkingFullDialog$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ThinkingFullDialogKt$ThinkingFullDialog$2$1.invokeSuspend$lambda$0(((Long) obj).longValue());
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$pacing$delegate.setValue(ThinkingChunking.INSTANCE.paceAfter(ThinkingFullDialogKt.ThinkingFullDialog$lambda$6(this.$pacing$delegate), System.currentTimeMillis() - ThinkingFullDialogKt.ThinkingFullDialog$lambda$9(this.$batchStartedAt$delegate)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long it) {
        return Unit.INSTANCE;
    }
}
