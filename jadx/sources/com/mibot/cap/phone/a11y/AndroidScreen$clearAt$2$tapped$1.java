package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$clearAt$2$tapped$1", f = "AndroidScreen.kt", i = {}, l = {725}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$clearAt$2$tapped$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$clearAt$2$tapped$1(AndroidScreen androidScreen, int i, int i2, Continuation<? super AndroidScreen$clearAt$2$tapped$1> continuation) {
        super(1, continuation);
        this.this$0 = androidScreen;
        this.$x = i;
        this.$y = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidScreen$clearAt$2$tapped$1(this.this$0, this.$x, this.$y, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$clearAt$2$tapped$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objTapAt = this.this$0.tapAt(this.$x, this.$y, this);
                return objTapAt == coroutine_suspended ? coroutine_suspended : objTapAt;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
