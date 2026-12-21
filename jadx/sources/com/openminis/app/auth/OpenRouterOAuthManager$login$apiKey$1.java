package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.mibot.core.oauth.OpenRouterAuth;
import com.openminis.app.network.NetworkRuntime;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OpenRouterOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.auth.OpenRouterOAuthManager$login$apiKey$1", f = "OpenRouterOAuthManager.kt", i = {1}, l = {194, 106}, m = "invokeSuspend", n = {"code"}, s = {"L$0"})
final class OpenRouterOAuthManager$login$apiKey$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $challenge;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $instanceId;
    final /* synthetic */ String $verifier;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenRouterOAuthManager$login$apiKey$1(String str, String str2, String str3, Context context, Continuation<? super OpenRouterOAuthManager$login$apiKey$1> continuation) {
        super(2, continuation);
        this.$verifier = str;
        this.$instanceId = str2;
        this.$challenge = str3;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenRouterOAuthManager$login$apiKey$1(this.$verifier, this.$instanceId, this.$challenge, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((OpenRouterOAuthManager$login$apiKey$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0139  */
    /* JADX WARN: Code duplicated, block: B:19:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x016f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        Object $result3;
        String code;
        OAuthCallbackServer oAuthCallbackServer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = this.$challenge;
                final Context context = this.$context;
                this.L$0 = str;
                this.L$1 = context;
                this.label = 1;
                OpenRouterOAuthManager$login$apiKey$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                $result2 = $result;
                final OAuthCallbackServer server = new OAuthCallbackServer(3000, OpenRouterOAuthManager.FALLBACK_PORTS, new Function1<OAuthCallbackError, Unit>() { // from class: com.openminis.app.auth.OpenRouterOAuthManager$login$apiKey$1$code$1$server$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(OAuthCallbackError oAuthCallbackError) {
                        invoke2(oAuthCallbackError);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(OAuthCallbackError err) {
                        Intrinsics.checkNotNullParameter(err, "err");
                        if (cont.isActive()) {
                            CancellableContinuation<String> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(ResultKt.createFailure(err.toException(context))));
                        }
                    }
                }, new Function2<String, String, Unit>() { // from class: com.openminis.app.auth.OpenRouterOAuthManager$login$apiKey$1$code$1$server$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                        invoke2(str2, str3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String receivedCode, String str2) {
                        Intrinsics.checkNotNullParameter(receivedCode, "receivedCode");
                        if (cont.isActive()) {
                            CancellableContinuation<String> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(receivedCode));
                        }
                    }
                });
                OpenRouterOAuthManager openRouterOAuthManager = OpenRouterOAuthManager.INSTANCE;
                OpenRouterOAuthManager.callbackServer = server;
                server.start();
                int boundPort = server.getBoundPort();
                Log.i("OpenRouterOAuth", "Callback server started on port " + boundPort);
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.auth.OpenRouterOAuthManager$login$apiKey$1$code$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        server.stop();
                        OpenRouterOAuthManager openRouterOAuthManager2 = OpenRouterOAuthManager.INSTANCE;
                        OpenRouterOAuthManager.callbackServer = null;
                    }
                });
                String callbackUrl = "http://localhost:" + boundPort + XAIOAuthManager.CALLBACK_PATH;
                Uri authUrl = Uri.parse(OpenRouterAuth.AUTH_URL).buildUpon().appendQueryParameter("callback_url", callbackUrl).appendQueryParameter("code_challenge", str).appendQueryParameter("code_challenge_method", "S256").appendQueryParameter("_nc", String.valueOf(System.currentTimeMillis())).build();
                Log.d("OpenRouterOAuth", "Auth URL: " + OAuthLogRedaction.INSTANCE.url(authUrl.toString()));
                OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
                Intrinsics.checkNotNull(authUrl);
                oAuthTabLauncher.launch(context, authUrl, true);
                Log.i("OpenRouterOAuth", "Opened Custom Tab for OpenRouter authorization");
                $result3 = cancellable$iv.getResult();
                if ($result3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if ($result3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                code = (String) $result3;
                oAuthCallbackServer = OpenRouterOAuthManager.callbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                OpenRouterOAuthManager openRouterOAuthManager2 = OpenRouterOAuthManager.INSTANCE;
                OpenRouterOAuthManager.callbackServer = null;
                Log.i("OpenRouterOAuth", "Callback received — code length: " + code.length());
                this.L$0 = code;
                this.L$1 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("OpenRouterOAuth", this) == coroutine_suspended) {
                    return OpenRouterOAuthManager.INSTANCE.exchangeCode(code, this.$verifier, NetworkRuntime.INSTANCE.providerTag(this.$instanceId));
                }
                return coroutine_suspended;
            case 1:
                $result3 = $result;
                ResultKt.throwOnFailure($result3);
                $result2 = $result3;
                code = (String) $result3;
                oAuthCallbackServer = OpenRouterOAuthManager.callbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                OpenRouterOAuthManager openRouterOAuthManager3 = OpenRouterOAuthManager.INSTANCE;
                OpenRouterOAuthManager.callbackServer = null;
                Log.i("OpenRouterOAuth", "Callback received — code length: " + code.length());
                this.L$0 = code;
                this.L$1 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("OpenRouterOAuth", this) == coroutine_suspended) {
                    return OpenRouterOAuthManager.INSTANCE.exchangeCode(code, this.$verifier, NetworkRuntime.INSTANCE.providerTag(this.$instanceId));
                }
                return coroutine_suspended;
            case 2:
                code = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                return OpenRouterOAuthManager.INSTANCE.exchangeCode(code, this.$verifier, NetworkRuntime.INSTANCE.providerTag(this.$instanceId));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
