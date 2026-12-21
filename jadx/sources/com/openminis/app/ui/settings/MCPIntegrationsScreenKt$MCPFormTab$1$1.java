package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import com.openminis.app.mcp.oauth.MCPOAuthController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$1$1", f = "MCPIntegrationsScreen.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {})
final class MCPIntegrationsScreenKt$MCPFormTab$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MCPRepository.MCPServerConfig $editServer;
    final /* synthetic */ MutableState<Boolean> $needsSignInAgain$delegate;
    final /* synthetic */ MutableState<Boolean> $oauthAuthorized$delegate;
    final /* synthetic */ MCPOAuthController $oauthController;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MCPIntegrationsScreenKt$MCPFormTab$1$1(MCPRepository.MCPServerConfig mCPServerConfig, MCPOAuthController mCPOAuthController, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super MCPIntegrationsScreenKt$MCPFormTab$1$1> continuation) {
        super(2, continuation);
        this.$editServer = mCPServerConfig;
        this.$oauthController = mCPOAuthController;
        this.$oauthAuthorized$delegate = mutableState;
        this.$needsSignInAgain$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MCPIntegrationsScreenKt$MCPFormTab$1$1(this.$editServer, this.$oauthController, this.$oauthAuthorized$delegate, this.$needsSignInAgain$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MCPOAuthConfig oauth;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MCPRepository.MCPServerConfig server = this.$editServer;
                if (server != null && (oauth = server.getOauth()) != null) {
                    if (StringsKt.isBlank(oauth.getTokenEndpoint()) || !this.$oauthController.isAuthorized(server.getId())) {
                        return Unit.INSTANCE;
                    }
                    this.label = 1;
                    Object objFreshness = this.$oauthController.freshness(server.getId(), oauth, server.getUrl(), (Continuation) this);
                    if (objFreshness == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objFreshness;
                    break;
                }
                return Unit.INSTANCE;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if ($result == MCPOAuthController.Freshness.NEEDS_SIGN_IN) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$98(this.$oauthAuthorized$delegate, false);
            MCPIntegrationsScreenKt.MCPFormTab$lambda$111(this.$needsSignInAgain$delegate, true);
        }
        return Unit.INSTANCE;
    }
}
