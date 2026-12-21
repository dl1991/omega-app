package com.omegabot.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.MinisApp;
import com.openminis.app.data.repository.ProviderRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1", f = "OmegaSetupScreens.kt", i = {0}, l = {278}, m = "invokeSuspend", n = {"$this$produceState"}, s = {"L$0"})
final class OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Boolean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MinisApp $app;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1(MinisApp minisApp, Continuation<? super OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1> continuation) {
        super(2, continuation);
        this.$app = minisApp;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> omegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1 = new OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1(this.$app, continuation);
        omegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1.L$0 = obj;
        return omegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1;
    }

    public final Object invoke(ProduceStateScope<Boolean> produceStateScope, Continuation<? super Unit> continuation) {
        return create(produceStateScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        ProduceStateScope $this$produceState;
        Object obj;
        ProviderRepository providerRepositoryOrNull;
        List instances;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$produceState = (ProduceStateScope) this.L$0;
                break;
            case 1:
                $this$produceState = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            MinisApp minisApp = this.$app;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Boxing.boxBoolean((minisApp == null || (providerRepositoryOrNull = minisApp.getProviderRepositoryOrNull()) == null || (instances = providerRepositoryOrNull.getInstances()) == null || !(instances.isEmpty() ^ true)) ? false : true));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            if (Result.isFailure-impl(obj)) {
                obj = boolBoxBoolean;
            }
            $this$produceState.setValue(obj);
            this.L$0 = $this$produceState;
            this.label = 1;
        } while (DelayKt.delay(1000L, (Continuation) this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
