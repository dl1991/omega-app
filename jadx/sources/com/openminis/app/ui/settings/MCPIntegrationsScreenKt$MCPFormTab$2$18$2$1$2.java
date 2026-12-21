package com.openminis.app.ui.settings;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import com.openminis.app.mcp.oauth.MCPOAuthController;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$2$18$2$1$2", f = "MCPIntegrationsScreen.kt", i = {}, l = {755}, m = "invokeSuspend", n = {}, s = {})
final class MCPIntegrationsScreenKt$MCPFormTab$2$18$2$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MCPOAuthConfig $cfg;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $discoveryNote$delegate;
    final /* synthetic */ MutableState<String> $errorText$delegate;
    final /* synthetic */ MutableState<Boolean> $needsSignInAgain$delegate;
    final /* synthetic */ MutableState<Boolean> $oauthAuthorized$delegate;
    final /* synthetic */ MutableState<Boolean> $oauthBusy$delegate;
    final /* synthetic */ MCPOAuthController $oauthController;
    final /* synthetic */ String $sid;
    final /* synthetic */ MutableState<String> $url$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MCPIntegrationsScreenKt$MCPFormTab$2$18$2$1$2(MCPOAuthController mCPOAuthController, String str, MCPOAuthConfig mCPOAuthConfig, Context context, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, Continuation<? super MCPIntegrationsScreenKt$MCPFormTab$2$18$2$1$2> continuation) {
        super(2, continuation);
        this.$oauthController = mCPOAuthController;
        this.$sid = str;
        this.$cfg = mCPOAuthConfig;
        this.$context = context;
        this.$url$delegate = mutableState;
        this.$oauthBusy$delegate = mutableState2;
        this.$needsSignInAgain$delegate = mutableState3;
        this.$discoveryNote$delegate = mutableState4;
        this.$errorText$delegate = mutableState5;
        this.$oauthAuthorized$delegate = mutableState6;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MCPIntegrationsScreenKt$MCPFormTab$2$18$2$1$2(this.$oauthController, this.$sid, this.$cfg, this.$context, this.$url$delegate, this.$oauthBusy$delegate, this.$needsSignInAgain$delegate, this.$discoveryNote$delegate, this.$errorText$delegate, this.$oauthAuthorized$delegate, continuation);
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
                this.label = 1;
                Object objAuthorize$default = MCPOAuthController.authorize$default(this.$oauthController, this.$sid, StringsKt.trim(MCPIntegrationsScreenKt.MCPFormTab$lambda$53(this.$url$delegate)).toString(), this.$cfg, (String) null, (Function0) null, (Continuation) this, 24, (Object) null);
                if (objAuthorize$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objAuthorize$default;
                break;
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MCPOAuthController.Result result = (MCPOAuthController.Result) $result;
        MCPIntegrationsScreenKt.MCPFormTab$lambda$101(this.$oauthBusy$delegate, false);
        if (Intrinsics.areEqual(result, MCPOAuthController.Result.Success.INSTANCE)) {
            MCPIntegrationsScreenKt.MCPFormTab$lambda$111(this.$needsSignInAgain$delegate, false);
            Toast.makeText(this.$context, this.$context.getString(R.string.mcp_form_oauth_authorized), 0).show();
        } else {
            MCPIntegrationsScreenKt.MCPFormTab$showNotSignedIn(this.$context, this.$discoveryNote$delegate, this.$needsSignInAgain$delegate, this.$errorText$delegate, result, false);
        }
        MCPIntegrationsScreenKt.MCPFormTab$lambda$98(this.$oauthAuthorized$delegate, this.$oauthController.isAuthorized(this.$sid));
        return Unit.INSTANCE;
    }
}
