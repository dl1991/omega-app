package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.accessibility.RestrictedSettingsManager;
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

/* JADX INFO: compiled from: OffloadPermissionScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.OffloadPermissionScreenKt$OffloadPermissionScreen$2$1", f = "OffloadPermissionScreen.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
final class OffloadPermissionScreenKt$OffloadPermissionScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $a11yEnabled$delegate;
    final /* synthetic */ MutableState<Boolean> $a11yRestricted$delegate;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OffloadPermissionScreenKt$OffloadPermissionScreen$2$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super OffloadPermissionScreenKt$OffloadPermissionScreen$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$a11yEnabled$delegate = mutableState;
        this.$a11yRestricted$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OffloadPermissionScreenKt$OffloadPermissionScreen$2$1(this.$context, this.$a11yEnabled$delegate, this.$a11yRestricted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OffloadPermissionScreenKt$OffloadPermissionScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            boolean z = false;
            OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$11(this.$a11yEnabled$delegate, OffloadPermissionScreenKt.isA11yServiceEnabled(this.$context) || MinisAccessibilityService.INSTANCE.getInstance() != null);
            MutableState<Boolean> mutableState = this.$a11yRestricted$delegate;
            if (!OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$10(this.$a11yEnabled$delegate) && RestrictedSettingsManager.INSTANCE.isRestricted(this.$context)) {
                z = true;
            }
            OffloadPermissionScreenKt.OffloadPermissionScreen$lambda$14(mutableState, z);
            this.label = 1;
        } while (DelayKt.delay(1000L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
