package com.mibot.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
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
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$findField$clicked$1", f = "AndroidScreen.kt", i = {0}, l = {1973, 1973}, m = "invokeSuspend", n = {"clock"}, s = {"L$0"})
final class AndroidScreen$findField$clicked$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ AccessibilityNodeInfo $node;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$findField$clicked$1(AndroidScreen androidScreen, AccessibilityNodeInfo accessibilityNodeInfo, Continuation<? super AndroidScreen$findField$clicked$1> continuation) {
        super(2, continuation);
        this.this$0 = androidScreen;
        this.$node = accessibilityNodeInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$findField$clicked$1 androidScreen$findField$clicked$1 = new AndroidScreen$findField$clicked$1(this.this$0, this.$node, continuation);
        androidScreen$findField$clicked$1.L$0 = obj;
        return androidScreen$findField$clicked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$findField$clicked$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        AndroidScreen.EventClock clock;
        Object obj;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AndroidScreen.EventClock clock2 = (AndroidScreen.EventClock) this.L$0;
                clock2.mark();
                this.L$0 = clock2;
                this.label = 1;
                Object objClick = this.this$0.click(this.$node, this);
                if (objClick == coroutine_suspended) {
                    return coroutine_suspended;
                }
                clock = clock2;
                obj = objClick;
                break;
            case 1:
                AndroidScreen.EventClock clock3 = (AndroidScreen.EventClock) this.L$0;
                ResultKt.throwOnFailure($result);
                clock = clock3;
                obj = $result;
                break;
            case 2:
                Object obj2 = this.L$0;
                ResultKt.throwOnFailure($result);
                return obj2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean it = ((Boolean) obj).booleanValue();
        if (!it) {
            return obj;
        }
        this.L$0 = obj;
        this.label = 2;
        return clock.awaitQuiet(500L, 2000L, this) == coroutine_suspended ? coroutine_suspended : obj;
    }
}
