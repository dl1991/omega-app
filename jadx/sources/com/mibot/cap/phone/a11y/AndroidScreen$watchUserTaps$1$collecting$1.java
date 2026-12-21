package com.mibot.cap.phone.a11y;

import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchUserTaps$1$collecting$1", f = "AndroidScreen.kt", i = {}, l = {1547}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$watchUserTaps$1$collecting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$watchUserTaps$1$collecting$1(AndroidScreen androidScreen, Continuation<? super AndroidScreen$watchUserTaps$1$collecting$1> continuation) {
        super(2, continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidScreen$watchUserTaps$1$collecting$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AndroidScreen$watchUserTaps$1$collecting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow<AccessibilityEvent> flowEventsFor = this.this$0.a11y.eventsFor(0);
                final AndroidScreen androidScreen = this.this$0;
                this.label = 1;
                if (flowEventsFor.collect(new FlowCollector() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$watchUserTaps$1$collecting$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((AccessibilityEvent) value, (Continuation<? super Unit>) $completion);
                    }

                    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
                    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
                    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[LOOP:0: B:23:0x0059->B:25:0x0067, LOOP_END] */
                    public final Object emit(AccessibilityEvent e, Continuation<? super Unit> continuation) {
                        long at;
                        boolean systemTouch = e.getEventType() == 1048576;
                        if (MainScreenSpill.INSTANCE.isUserTap(e.getEventType())) {
                            if (!systemTouch) {
                                CharSequence packageName = e.getPackageName();
                                if (!Intrinsics.areEqual(packageName != null ? packageName.toString() : null, androidScreen.a11y.getPackageName())) {
                                    if (systemTouch) {
                                        at = e.getEventTime();
                                    } else {
                                        at = SystemClock.uptimeMillis();
                                    }
                                    ConcurrentLinkedDeque concurrentLinkedDeque = androidScreen.userTaps;
                                    CharSequence packageName2 = e.getPackageName();
                                    concurrentLinkedDeque.addLast(new MainScreenSpill.Tap(at, packageName2 != null ? packageName2.toString() : null));
                                    while (androidScreen.userTaps.size() > 32) {
                                        androidScreen.userTaps.pollFirst();
                                    }
                                }
                            } else {
                                if (systemTouch) {
                                    at = e.getEventTime();
                                } else {
                                    at = SystemClock.uptimeMillis();
                                }
                                ConcurrentLinkedDeque concurrentLinkedDeque2 = androidScreen.userTaps;
                                CharSequence packageName3 = e.getPackageName();
                                concurrentLinkedDeque2.addLast(new MainScreenSpill.Tap(at, packageName3 != null ? packageName3.toString() : null));
                                while (androidScreen.userTaps.size() > 32) {
                                    androidScreen.userTaps.pollFirst();
                                }
                            }
                        }
                        return Unit.INSTANCE;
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
}
