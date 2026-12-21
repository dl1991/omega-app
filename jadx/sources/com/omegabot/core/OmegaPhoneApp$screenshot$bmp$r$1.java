package com.omegabot.core;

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

/* JADX INFO: compiled from: OmegaPhoneApp.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/accessibility/MinisAccessibilityService$ShotResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp$screenshot$bmp$r$1", f = "OmegaPhoneApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaPhoneApp$screenshot$bmp$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MinisAccessibilityService.ShotResult>, Object> {
    final /* synthetic */ MinisAccessibilityService $svc;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaPhoneApp$screenshot$bmp$r$1(MinisAccessibilityService minisAccessibilityService, Continuation<? super OmegaPhoneApp$screenshot$bmp$r$1> continuation) {
        super(2, continuation);
        this.$svc = minisAccessibilityService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaPhoneApp$screenshot$bmp$r$1(this.$svc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MinisAccessibilityService.ShotResult> continuation) {
        return ((OmegaPhoneApp$screenshot$bmp$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return MinisAccessibilityService.captureScreenshot$default(this.$svc, 0, 0L, 3, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
