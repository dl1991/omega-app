package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$checkScreen$2$quiet$1", f = "AndroidScreen.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$checkScreen$2$quiet$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    AndroidScreen$checkScreen$2$quiet$1(Continuation<? super AndroidScreen$checkScreen$2$quiet$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$checkScreen$2$quiet$1 androidScreen$checkScreen$2$quiet$1 = new AndroidScreen$checkScreen$2$quiet$1(continuation);
        androidScreen$checkScreen$2$quiet$1.L$0 = obj;
        return androidScreen$checkScreen$2$quiet$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$checkScreen$2$quiet$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AndroidScreen.EventClock clock = (AndroidScreen.EventClock) this.L$0;
                this.label = 1;
                Object objAwaitQuiet = clock.awaitQuiet(500L, 1500L, this);
                return objAwaitQuiet == coroutine_suspended ? coroutine_suspended : objAwaitQuiet;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
