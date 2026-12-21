package com.openminis.app.ui.chat;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReadingAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ReadingAnchor$RowHold$hold$1", f = "ReadingAnchor.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
final class ReadingAnchor$RowHold$hold$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReadingAnchor.RowHold this$0;
    final /* synthetic */ ReadingAnchor this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingAnchor$RowHold$hold$1(ReadingAnchor.RowHold rowHold, ReadingAnchor readingAnchor, Continuation<? super ReadingAnchor$RowHold$hold$1> continuation) {
        super(2, continuation);
        this.this$0 = rowHold;
        this.this$1 = readingAnchor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReadingAnchor$RowHold$hold$1(this.this$0, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReadingAnchor$RowHold$hold$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final ReadingAnchor.RowHold rowHold = this.this$0;
                final ReadingAnchor readingAnchor = this.this$1;
                this.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.chat.ReadingAnchor$RowHold$hold$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReadingAnchor$RowHold$hold$1.invokeSuspend$lambda$0(rowHold, readingAnchor, ((Long) obj).longValue());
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(ReadingAnchor.RowHold this$0, ReadingAnchor this$1, long it) {
        int from = this$0.reported;
        int to = this$0.natural;
        if (Intrinsics.areEqual(this$1.anchorKey(), this$0.key) && this$1.away()) {
            float d = ToggleAnchorMath.INSTANCE.keepTopScroll(from, to);
            if (!(d == 0.0f)) {
                this$1.listState.dispatchRawDelta(d);
            }
        }
        this$0.reported = to;
        this$0.pending = false;
        MutableIntState mutableIntState = this$0.release;
        mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
        return Unit.INSTANCE;
    }
}
