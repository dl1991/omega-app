package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.accessibility.AccessibilityRecoveryManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SystemPermissionsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3$1$1$1", f = "SystemPermissionsScreen.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
final class SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $repairFailed$delegate;
    final /* synthetic */ MutableState<Boolean> $repairing$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3$1$1$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$repairing$delegate = mutableState;
        this.$repairFailed$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3$1$1$1(this.$context, this.$repairing$delegate, this.$repairFailed$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRepairWithShizuku = AccessibilityRecoveryManager.INSTANCE.repairWithShizuku(this.$context, this);
                if (objRepairWithShizuku == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRepairWithShizuku;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = ((Boolean) $result).booleanValue();
        SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$14(this.$repairing$delegate, false);
        SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$17(this.$repairFailed$delegate, ok ? false : true);
        return Unit.INSTANCE;
    }
}
