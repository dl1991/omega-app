package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mcp.oauth.MCPOAuthController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$outcome$2$1", f = "MCPIntegrationsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$outcome$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MCPOAuthController.SignInPhase $phase;
    final /* synthetic */ MutableState<MCPOAuthController.SignInPhase> $signInPhase$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$outcome$2$1(MCPOAuthController.SignInPhase signInPhase, MutableState<MCPOAuthController.SignInPhase> mutableState, Continuation<? super MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$outcome$2$1> continuation) {
        super(2, continuation);
        this.$phase = signInPhase;
        this.$signInPhase$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$outcome$2$1(this.$phase, this.$signInPhase$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$signInPhase$delegate.setValue(this.$phase);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
