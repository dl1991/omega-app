package com.mibot.cap.phone.a11y;

import android.view.accessibility.AccessibilityEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "e", "Landroid/view/accessibility/AccessibilityEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$2$event$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$nextEvent$2$2$event$1 extends SuspendLambda implements Function2<AccessibilityEvent, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $kind;
    final /* synthetic */ String $packageName;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$nextEvent$2$2$event$1(String str, String str2, Continuation<? super AndroidScreen$nextEvent$2$2$event$1> continuation) {
        super(2, continuation);
        this.$packageName = str;
        this.$kind = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$nextEvent$2$2$event$1 androidScreen$nextEvent$2$2$event$1 = new AndroidScreen$nextEvent$2$2$event$1(this.$packageName, this.$kind, continuation);
        androidScreen$nextEvent$2$2$event$1.L$0 = obj;
        return androidScreen$nextEvent$2$2$event$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AccessibilityEvent accessibilityEvent, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$nextEvent$2$2$event$1) create(accessibilityEvent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                AccessibilityEvent e = (AccessibilityEvent) this.L$0;
                boolean z2 = false;
                if (this.$packageName == null) {
                    str = this.$kind;
                    if (!Intrinsics.areEqual(str, "window")) {
                        z = !Intrinsics.areEqual(str, "content") || e.getEventType() == 2048 || e.getEventType() == 16;
                    } else if (e.getEventType() != 32 || e.getEventType() == 4194304) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    }
                } else {
                    CharSequence packageName = e.getPackageName();
                    if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$packageName)) {
                        str = this.$kind;
                        if (!Intrinsics.areEqual(str, "window")) {
                            if (e.getEventType() != 32) {
                                z = true;
                            } else {
                                z = true;
                            }
                        } else if (Intrinsics.areEqual(str, "content")) {
                            z = true;
                        }
                        if (z) {
                            z2 = true;
                        }
                    }
                }
                return Boxing.boxBoolean(z2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
