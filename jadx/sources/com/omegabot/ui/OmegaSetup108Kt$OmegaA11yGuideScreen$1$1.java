package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import com.openminis.app.accessibility.MinisAccessibilityService;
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

/* JADX INFO: compiled from: OmegaSetup108.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaSetup108Kt$OmegaA11yGuideScreen$1$1", f = "OmegaSetup108.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
final class OmegaSetup108Kt$OmegaA11yGuideScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $running$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSetup108Kt$OmegaA11yGuideScreen$1$1(MutableState<Boolean> mutableState, Continuation<? super OmegaSetup108Kt$OmegaA11yGuideScreen$1$1> continuation) {
        super(2, continuation);
        this.$running$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaSetup108Kt$OmegaA11yGuideScreen$1$1(this.$running$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaSetup108Kt$OmegaA11yGuideScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            OmegaSetup108Kt.OmegaA11yGuideScreen$lambda$19(this.$running$delegate, MinisAccessibilityService.INSTANCE.getInstance() != null);
            this.label = 1;
        } while (DelayKt.delay(1500L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
