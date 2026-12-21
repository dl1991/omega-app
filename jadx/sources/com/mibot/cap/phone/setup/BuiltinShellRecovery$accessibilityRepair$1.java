package com.mibot.cap.phone.setup;

import com.mibot.core.shell.PermissionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/shell/PermissionResult;", "gap", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$accessibilityRepair$1", f = "BuiltinShellRecovery.kt", i = {}, l = {75, 75}, m = "invokeSuspend", n = {}, s = {})
final class BuiltinShellRecovery$accessibilityRepair$1 extends SuspendLambda implements Function2<Long, Continuation<? super PermissionResult>, Object> {
    /* synthetic */ long J$0;
    int label;
    final /* synthetic */ BuiltinShellRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellRecovery$accessibilityRepair$1(BuiltinShellRecovery builtinShellRecovery, Continuation<? super BuiltinShellRecovery$accessibilityRepair$1> continuation) {
        super(2, continuation);
        this.this$0 = builtinShellRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BuiltinShellRecovery$accessibilityRepair$1 builtinShellRecovery$accessibilityRepair$1 = new BuiltinShellRecovery$accessibilityRepair$1(this.this$0, continuation);
        builtinShellRecovery$accessibilityRepair$1.J$0 = ((Number) obj).longValue();
        return builtinShellRecovery$accessibilityRepair$1;
    }

    public final Object invoke(long j, Continuation<? super PermissionResult> continuation) {
        return ((BuiltinShellRecovery$accessibilityRepair$1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super PermissionResult> continuation) {
        return invoke(l.longValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objRestartAccessibility;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long gap = this.J$0;
                if (this.this$0.canWriteSecure()) {
                    this.label = 1;
                    objRestartAccessibility = this.this$0.restartDirectly(gap, this);
                    if (objRestartAccessibility == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.label = 2;
                    objRestartAccessibility = this.this$0.getPermissions().restartAccessibility(gap, this);
                    if (objRestartAccessibility == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                $result = objRestartAccessibility;
            case 1:
            case 2:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (PermissionResult) $result;
    }
}
