package com.mibot.cap.phone.setup;

import com.mibot.capsule.CapsuleMode;
import com.mibot.core.shell.RecoveryCapability;
import com.mibot.core.shell.RecoveryConsent;
import com.mibot.core.shell.RestoreWish;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: RestoreWishSync.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/shell/RestoreWish;", "mode", "Lcom/mibot/capsule/CapsuleMode;", "busy", "", "c", "Lcom/mibot/core/shell/RecoveryConsent;", "on", "quit"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.RestoreWishSync$start$wishes$1", f = "RestoreWishSync.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RestoreWishSync$start$wishes$1 extends SuspendLambda implements Function6<CapsuleMode, Boolean, RecoveryConsent, Boolean, Boolean, Continuation<? super RestoreWish>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    RestoreWishSync$start$wishes$1(Continuation<? super RestoreWishSync$start$wishes$1> continuation) {
        super(6, continuation);
    }

    public final Object invoke(CapsuleMode capsuleMode, boolean z, RecoveryConsent recoveryConsent, boolean z2, boolean z3, Continuation<? super RestoreWish> continuation) {
        RestoreWishSync$start$wishes$1 restoreWishSync$start$wishes$1 = new RestoreWishSync$start$wishes$1(continuation);
        restoreWishSync$start$wishes$1.L$0 = capsuleMode;
        restoreWishSync$start$wishes$1.Z$0 = z;
        restoreWishSync$start$wishes$1.L$1 = recoveryConsent;
        restoreWishSync$start$wishes$1.Z$1 = z2;
        restoreWishSync$start$wishes$1.Z$2 = z3;
        return restoreWishSync$start$wishes$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(CapsuleMode capsuleMode, Boolean bool, RecoveryConsent recoveryConsent, Boolean bool2, Boolean bool3, Continuation<? super RestoreWish> continuation) {
        return invoke(capsuleMode, bool.booleanValue(), recoveryConsent, bool2.booleanValue(), bool3.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                CapsuleMode mode = (CapsuleMode) this.L$0;
                boolean busy = this.Z$0;
                RecoveryConsent c = (RecoveryConsent) this.L$1;
                boolean on = this.Z$1;
                boolean quit = this.Z$2;
                return RestoreWish.INSTANCE.of(mode == CapsuleMode.Always && !quit, busy && !quit, c.wants(RecoveryCapability.Accessibility), on, quit);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
