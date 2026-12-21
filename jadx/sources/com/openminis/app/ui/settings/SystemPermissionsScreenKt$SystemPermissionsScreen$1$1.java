package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.accessibility.AccessibilityRecoveryManager;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.accessibility.RestrictedSettingsManager;
import com.openminis.app.offload.ShizukuManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SystemPermissionsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$1$1", f = "SystemPermissionsScreen.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
final class SystemPermissionsScreenKt$SystemPermissionsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $a11yDegraded$delegate;
    final /* synthetic */ MutableState<Boolean> $a11yEnabled$delegate;
    final /* synthetic */ MutableState<Boolean> $a11yRestricted$delegate;
    final /* synthetic */ MutableState<Boolean> $a11yRevoked$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $shizukuReady$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SystemPermissionsScreenKt$SystemPermissionsScreen$1$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super SystemPermissionsScreenKt$SystemPermissionsScreen$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$a11yEnabled$delegate = mutableState;
        this.$a11yDegraded$delegate = mutableState2;
        this.$a11yRevoked$delegate = mutableState3;
        this.$shizukuReady$delegate = mutableState4;
        this.$a11yRestricted$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SystemPermissionsScreenKt$SystemPermissionsScreen$1$1(this.$context, this.$a11yEnabled$delegate, this.$a11yDegraded$delegate, this.$a11yRevoked$delegate, this.$shizukuReady$delegate, this.$a11yRestricted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SystemPermissionsScreenKt$SystemPermissionsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            boolean inSettings = SystemPermissionsScreenKt.isAccessibilityEnabled(this.$context);
            boolean z = false;
            boolean connected = MinisAccessibilityService.INSTANCE.getInstance() != null;
            SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$2(this.$a11yEnabled$delegate, inSettings || connected);
            SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$5(this.$a11yDegraded$delegate, inSettings && !connected);
            SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$8(this.$a11yRevoked$delegate, (inSettings || connected || !AccessibilityRecoveryManager.INSTANCE.hasEverBeenGranted(this.$context)) ? false : true);
            SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$11(this.$shizukuReady$delegate, ShizukuManager.INSTANCE.isReady());
            MutableState<Boolean> mutableState = this.$a11yRestricted$delegate;
            if (!SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$1(this.$a11yEnabled$delegate) && RestrictedSettingsManager.INSTANCE.isRestricted(this.$context)) {
                z = true;
            }
            SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$20(mutableState, z);
            this.label = 1;
        } while (DelayKt.delay(1000L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
