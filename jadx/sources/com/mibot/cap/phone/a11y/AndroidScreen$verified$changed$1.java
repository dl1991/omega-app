package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$verified$changed$1", f = "AndroidScreen.kt", i = {0}, l = {1471, 1471}, m = "invokeSuspend", n = {"clock"}, s = {"L$0"})
final class AndroidScreen$verified$changed$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $action;
    final /* synthetic */ int[] $beforeFrame;
    final /* synthetic */ long $beforeTree;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidScreen$verified$changed$1(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, AndroidScreen androidScreen, long j, int[] iArr, Continuation<? super AndroidScreen$verified$changed$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.this$0 = androidScreen;
        this.$beforeTree = j;
        this.$beforeFrame = iArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$verified$changed$1 androidScreen$verified$changed$1 = new AndroidScreen$verified$changed$1(this.$action, this.this$0, this.$beforeTree, this.$beforeFrame, continuation);
        androidScreen$verified$changed$1.L$0 = obj;
        return androidScreen$verified$changed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$verified$changed$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        AndroidScreen.EventClock clock;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AndroidScreen.EventClock clock2 = (AndroidScreen.EventClock) this.L$0;
                clock2.mark();
                Function1<Continuation<? super Boolean>, Object> function1 = this.$action;
                this.L$0 = clock2;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                clock = clock2;
                $result = objInvoke;
                if (((Boolean) $result).booleanValue()) {
                    return null;
                }
                this.L$0 = null;
                this.label = 2;
                $result = this.this$0.awaitChange(clock, this.$beforeTree, this.$beforeFrame, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (Boolean) $result;
            case 1:
                AndroidScreen.EventClock clock3 = (AndroidScreen.EventClock) this.L$0;
                ResultKt.throwOnFailure($result);
                clock = clock3;
                if (((Boolean) $result).booleanValue()) {
                    return null;
                }
                this.L$0 = null;
                this.label = 2;
                $result = this.this$0.awaitChange(clock, this.$beforeTree, this.$beforeFrame, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (Boolean) $result;
            case 2:
                ResultKt.throwOnFailure($result);
                return (Boolean) $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
