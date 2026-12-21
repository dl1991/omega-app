package com.mibot.cap.phone.setup;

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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RestoreWishSync.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "on"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.RestoreWishSync$start$accessibilityOn$2", f = "RestoreWishSync.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"on"}, s = {"Z$0"})
final class RestoreWishSync$start$accessibilityOn$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.ObjectRef<Boolean> $lastOn;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RestoreWishSync$start$accessibilityOn$2(Ref.ObjectRef<Boolean> objectRef, Continuation<? super RestoreWishSync$start$accessibilityOn$2> continuation) {
        super(2, continuation);
        this.$lastOn = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RestoreWishSync$start$accessibilityOn$2 restoreWishSync$start$accessibilityOn$2 = new RestoreWishSync$start$accessibilityOn$2(this.$lastOn, continuation);
        restoreWishSync$start$accessibilityOn$2.Z$0 = ((Boolean) obj).booleanValue();
        return restoreWishSync$start$accessibilityOn$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((RestoreWishSync$start$accessibilityOn$2) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Boolean] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        boolean on;
        boolean on2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                on = this.Z$0;
                if (!on && Intrinsics.areEqual(this.$lastOn.element, Boxing.boxBoolean(true))) {
                    this.Z$0 = on;
                    this.label = 1;
                    if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    on2 = on;
                    on = on2;
                }
                this.$lastOn.element = Boxing.boxBoolean(on);
                return Boxing.boxBoolean(on);
            case 1:
                on2 = this.Z$0;
                ResultKt.throwOnFailure($result);
                on = on2;
                this.$lastOn.element = Boxing.boxBoolean(on);
                return Boxing.boxBoolean(on);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
