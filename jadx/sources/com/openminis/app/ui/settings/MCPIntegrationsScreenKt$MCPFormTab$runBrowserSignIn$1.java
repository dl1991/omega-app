package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import com.openminis.app.mcp.oauth.MCPOAuthController;
import com.openminis.app.mcp.oauth.MCPOAuthSignInLogic;
import com.openminis.app.mcp.oauth.McpDiscoveryException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1", f = "MCPIntegrationsScreen.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {})
final class MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<MCPOAuthSignInLogic.AuthKind> $authKind$delegate;
    final /* synthetic */ MutableState<MCPOAuthConfig> $browserOAuth$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $discoveryNote$delegate;
    final /* synthetic */ MCPRepository.MCPServerConfig $editServer;
    final /* synthetic */ MutableState<String> $errorText$delegate;
    final /* synthetic */ MutableState<String> $headers$delegate;
    final /* synthetic */ MutableState<String> $manualFallbackNote$delegate;
    final /* synthetic */ MCPRepository $mcpRepository;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ MutableState<Boolean> $needsSignInAgain$delegate;
    final /* synthetic */ MutableState<String> $note$delegate;
    final /* synthetic */ MutableState<Boolean> $oauthAuthorized$delegate;
    final /* synthetic */ MutableState<Boolean> $oauthBusy$delegate;
    final /* synthetic */ MCPOAuthController $oauthController;
    final /* synthetic */ CoroutineScope $oauthScope;
    final /* synthetic */ String $serverUrl;
    final /* synthetic */ String $sid;
    final /* synthetic */ MutableState<MCPOAuthController.SignInPhase> $signInPhase$delegate;
    final /* synthetic */ MutableState<String> $url$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1(MCPOAuthController mCPOAuthController, String str, String str2, Context context, MutableState<MCPOAuthConfig> mutableState, MCPRepository mCPRepository, MCPRepository.MCPServerConfig mCPServerConfig, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, CoroutineScope coroutineScope, MutableState<MCPOAuthController.SignInPhase> mutableState6, MutableState<Boolean> mutableState7, MutableState<MCPOAuthSignInLogic.AuthKind> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<Boolean> mutableState12, MutableState<Boolean> mutableState13, Continuation<? super MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1> continuation) {
        super(2, continuation);
        this.$oauthController = mCPOAuthController;
        this.$sid = str;
        this.$serverUrl = str2;
        this.$context = context;
        this.$browserOAuth$delegate = mutableState;
        this.$mcpRepository = mCPRepository;
        this.$editServer = mCPServerConfig;
        this.$name$delegate = mutableState2;
        this.$note$delegate = mutableState3;
        this.$url$delegate = mutableState4;
        this.$headers$delegate = mutableState5;
        this.$oauthScope = coroutineScope;
        this.$signInPhase$delegate = mutableState6;
        this.$needsSignInAgain$delegate = mutableState7;
        this.$authKind$delegate = mutableState8;
        this.$manualFallbackNote$delegate = mutableState9;
        this.$errorText$delegate = mutableState10;
        this.$discoveryNote$delegate = mutableState11;
        this.$oauthBusy$delegate = mutableState12;
        this.$oauthAuthorized$delegate = mutableState13;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1(this.$oauthController, this.$sid, this.$serverUrl, this.$context, this.$browserOAuth$delegate, this.$mcpRepository, this.$editServer, this.$name$delegate, this.$note$delegate, this.$url$delegate, this.$headers$delegate, this.$oauthScope, this.$signInPhase$delegate, this.$needsSignInAgain$delegate, this.$authKind$delegate, this.$manualFallbackNote$delegate, this.$errorText$delegate, this.$discoveryNote$delegate, this.$oauthBusy$delegate, this.$oauthAuthorized$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MCPOAuthController mCPOAuthController = this.$oauthController;
                String str = this.$sid;
                String str2 = this.$serverUrl;
                final MutableState<MCPOAuthConfig> mutableState = this.$browserOAuth$delegate;
                final MCPRepository mCPRepository = this.$mcpRepository;
                final MCPRepository.MCPServerConfig mCPServerConfig = this.$editServer;
                final MutableState<String> mutableState2 = this.$name$delegate;
                final MutableState<String> mutableState3 = this.$note$delegate;
                final MutableState<String> mutableState4 = this.$url$delegate;
                final MutableState<String> mutableState5 = this.$headers$delegate;
                Function1 function1 = new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1.invokeSuspend$lambda$0(mutableState, mCPRepository, mCPServerConfig, mutableState2, mutableState3, mutableState4, mutableState5, (MCPOAuthConfig) obj);
                    }
                };
                final CoroutineScope coroutineScope = this.$oauthScope;
                final MutableState<MCPOAuthController.SignInPhase> mutableState6 = this.$signInPhase$delegate;
                this.label = 1;
                Object objSignIn = mCPOAuthController.signIn(str, str2, function1, new Function1() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1.invokeSuspend$lambda$1(coroutineScope, mutableState6, (MCPOAuthController.SignInPhase) obj);
                    }
                }, (Continuation) this);
                if (objSignIn == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objSignIn;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object $result2 = (MCPOAuthController.SignInOutcome) $result;
        if ($result2 instanceof MCPOAuthController.SignInOutcome.SignedIn) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$111(this.$needsSignInAgain$delegate, false);
        } else if ($result2 instanceof MCPOAuthController.SignInOutcome.DiscoveryFailed) {
            if (((MCPOAuthController.SignInOutcome.DiscoveryFailed) $result2).getError().getKind() != McpDiscoveryException.Kind.DCR_UNSUPPORTED) {
                this.$errorText$delegate.setValue(MCPIntegrationsScreenKt.mcpDiscoveryMessage(this.$context, ((MCPOAuthController.SignInOutcome.DiscoveryFailed) $result2).getError()));
            } else {
                this.$authKind$delegate.setValue(MCPOAuthSignInLogic.AuthKind.MANUAL);
                this.$manualFallbackNote$delegate.setValue(this.$context.getString(R.string.mcp_signin_manual_fallback));
            }
        } else if ($result2 instanceof MCPOAuthController.SignInOutcome.NotSignedIn) {
            MCPIntegrationsScreenKt.MCPFormTab$showNotSignedIn(this.$context, this.$discoveryNote$delegate, this.$needsSignInAgain$delegate, this.$errorText$delegate, ((MCPOAuthController.SignInOutcome.NotSignedIn) $result2).getResult(), true);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        MCPIntegrationsScreenKt.MCPFormTab$lambda$101(this.$oauthBusy$delegate, false);
        this.$signInPhase$delegate.setValue(null);
        MCPIntegrationsScreenKt.MCPFormTab$lambda$98(this.$oauthAuthorized$delegate, this.$oauthController.isAuthorized(this.$sid));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $browserOAuth$delegate, MCPRepository $mcpRepository, MCPRepository.MCPServerConfig $editServer, MutableState $name$delegate, MutableState $note$delegate, MutableState $url$delegate, MutableState $headers$delegate, MCPOAuthConfig discovered) {
        $browserOAuth$delegate.setValue(discovered);
        MCPIntegrationsScreenKt.MCPFormTab$persistUrlEntry($mcpRepository, $editServer, $name$delegate, $note$delegate, $url$delegate, $headers$delegate, MCPOAuthSignInLogic.INSTANCE.browserBlock(discovered));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(CoroutineScope $oauthScope, MutableState $signInPhase$delegate, MCPOAuthController.SignInPhase phase) {
        BuildersKt.launch$default($oauthScope, (CoroutineContext) null, (CoroutineStart) null, new MCPIntegrationsScreenKt$MCPFormTab$runBrowserSignIn$1$outcome$2$1(phase, $signInPhase$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
