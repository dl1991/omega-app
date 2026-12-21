package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$typeUnseen$changed$1", f = "AndroidScreen.kt", i = {}, l = {749}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$typeUnseen$changed$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ int[] $beforeFrame;
    final /* synthetic */ long $beforeTree;
    final /* synthetic */ Ref.ObjectRef<Integer> $pasted;
    final /* synthetic */ String $text;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$typeUnseen$changed$1(Ref.ObjectRef<Integer> objectRef, AndroidScreen androidScreen, String str, long j, int[] iArr, Continuation<? super AndroidScreen$typeUnseen$changed$1> continuation) {
        super(2, continuation);
        this.$pasted = objectRef;
        this.this$0 = androidScreen;
        this.$text = str;
        this.$beforeTree = j;
        this.$beforeFrame = iArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$typeUnseen$changed$1 androidScreen$typeUnseen$changed$1 = new AndroidScreen$typeUnseen$changed$1(this.$pasted, this.this$0, this.$text, this.$beforeTree, this.$beforeFrame, continuation);
        androidScreen$typeUnseen$changed$1.L$0 = obj;
        return androidScreen$typeUnseen$changed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$typeUnseen$changed$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Integer] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Integer num;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AndroidScreen.EventClock clock = (AndroidScreen.EventClock) this.L$0;
                clock.mark();
                this.$pasted.element = this.this$0.pasteUnseen(this.$text);
                if (this.$pasted.element == null || ((num = this.$pasted.element) != null && num.intValue() == 0)) {
                    z = false;
                } else {
                    this.label = 1;
                    Object objAwaitChange = this.this$0.awaitChange(clock, this.$beforeTree, this.$beforeFrame, this);
                    if (objAwaitChange == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAwaitChange;
                    if (!((Boolean) $result).booleanValue()) {
                        $result = $result;
                        z = false;
                    }
                }
                return Boxing.boxBoolean(z);
            case 1:
                ResultKt.throwOnFailure($result);
                if (!((Boolean) $result).booleanValue()) {
                    $result = $result;
                    z = false;
                }
                return Boxing.boxBoolean(z);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
