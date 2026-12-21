package com.omegabot.ui;

import android.content.Context;
import com.mibot.cap.phone.PhoneServices;
import com.mibot.cap.phone.setup.BuiltinShellManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/phone/setup/BuiltinShellManager$HelperLaunchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaHelperLauncher$start$2$r$1", f = "OmegaSetupScreens.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
final class OmegaHelperLauncher$start$2$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BuiltinShellManager.HelperLaunchResult>, Object> {
    final /* synthetic */ Context $app;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaHelperLauncher$start$2$r$1(Context context, Continuation<? super OmegaHelperLauncher$start$2$r$1> continuation) {
        super(2, continuation);
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaHelperLauncher$start$2$r$1(this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BuiltinShellManager.HelperLaunchResult> continuation) {
        return ((OmegaHelperLauncher$start$2$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PhoneServices.Companion companion = PhoneServices.INSTANCE;
                Context context = this.$app;
                Intrinsics.checkNotNull(context);
                this.label = 1;
                Object objLaunchHelperViaShizukuDetailed$default = BuiltinShellManager.launchHelperViaShizukuDetailed$default(companion.of(context).getShellManager(), 0L, this, 1, null);
                if (objLaunchHelperViaShizukuDetailed$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objLaunchHelperViaShizukuDetailed$default;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
