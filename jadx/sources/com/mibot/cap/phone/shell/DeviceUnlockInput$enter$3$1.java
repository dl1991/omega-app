package com.mibot.cap.phone.shell;

import android.view.InputEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DeviceUnlockInput.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DeviceUnlockInput$enter$3$1 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
    final /* synthetic */ Ref.BooleanRef $sent;
    final /* synthetic */ Integer $target;
    final /* synthetic */ DeviceUnlockInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceUnlockInput$enter$3$1(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
        super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/mibot/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
        this.$sent = booleanRef;
        this.this$0 = deviceUnlockInput;
        this.$target = num;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(InputEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
    }
}
