package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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

/* JADX INFO: compiled from: ClaudeOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.auth.ClaudeOAuthManager$performLogin$accessToken$1", f = "ClaudeOAuthManager.kt", i = {1}, l = {424, 187}, m = "invokeSuspend", n = {"code"}, s = {"L$0"})
final class ClaudeOAuthManager$performLogin$accessToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $authUrl;
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ClaudeOAuthManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClaudeOAuthManager$performLogin$accessToken$1(ClaudeOAuthManager claudeOAuthManager, Context context, String str, Continuation<? super ClaudeOAuthManager$performLogin$accessToken$1> continuation) {
        super(2, continuation);
        this.this$0 = claudeOAuthManager;
        this.$context = context;
        this.$authUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClaudeOAuthManager$performLogin$accessToken$1(this.this$0, this.$context, this.$authUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((ClaudeOAuthManager$performLogin$accessToken$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:25:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0147  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Exception {
        Object $result2;
        Object result;
        String code;
        String state;
        OAuthCallbackServer oAuthCallbackServer;
        String code2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $result2 = $result;
                ClaudeOAuthManager claudeOAuthManager = this.this$0;
                final Context context = this.$context;
                String str = this.$authUrl;
                this.L$0 = claudeOAuthManager;
                this.L$1 = context;
                this.L$2 = str;
                this.label = 1;
                ClaudeOAuthManager$performLogin$accessToken$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                final OAuthCallbackServer server = new OAuthCallbackServer(claudeOAuthManager.getCallbackPort(), null, new Function1<OAuthCallbackError, Unit>() { // from class: com.openminis.app.auth.ClaudeOAuthManager$performLogin$accessToken$1$1$server$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(OAuthCallbackError oAuthCallbackError) {
                        invoke2(oAuthCallbackError);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(OAuthCallbackError err) {
                        Intrinsics.checkNotNullParameter(err, "err");
                        if (cont.isActive()) {
                            CancellableContinuation<Pair<String, String>> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(ResultKt.createFailure(err.toException(context))));
                        }
                    }
                }, new Function2<String, String, Unit>() { // from class: com.openminis.app.auth.ClaudeOAuthManager$performLogin$accessToken$1$1$server$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                        invoke2(str2, str3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String receivedCode, String receivedState) {
                        Intrinsics.checkNotNullParameter(receivedCode, "receivedCode");
                        if (cont.isActive()) {
                            CancellableContinuation<Pair<String, String>> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(TuplesKt.to(receivedCode, receivedState)));
                        }
                    }
                }, 2, null);
                ClaudeOAuthManager.Companion companion = ClaudeOAuthManager.INSTANCE;
                ClaudeOAuthManager.callbackServer = server;
                server.start();
                Log.i("ClaudeOAuth", "Callback server started on port " + claudeOAuthManager.getCallbackPort());
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.auth.ClaudeOAuthManager$performLogin$accessToken$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        server.stop();
                        ClaudeOAuthManager.Companion companion2 = ClaudeOAuthManager.INSTANCE;
                        ClaudeOAuthManager.callbackServer = null;
                    }
                });
                OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                OAuthTabLauncher.launch$default(oAuthTabLauncher, context, uri, false, 4, null);
                Log.i("ClaudeOAuth", "Opened Custom Tab for Anthropic authorization");
                result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Pair pair = (Pair) result;
                code = (String) pair.component1();
                state = (String) pair.component2();
                oAuthCallbackServer = ClaudeOAuthManager.callbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                ClaudeOAuthManager.Companion companion2 = ClaudeOAuthManager.INSTANCE;
                ClaudeOAuthManager.callbackServer = null;
                Log.i("ClaudeOAuth", "Callback received — code length: " + code.length());
                String savedState = this.this$0.loadOAuthString("state");
                if (state == null && !Intrinsics.areEqual(state, savedState)) {
                    throw new Exception("OAuth state mismatch — possible CSRF attack");
                }
                this.L$0 = code;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("ClaudeOAuth", this) == coroutine_suspended) {
                    code2 = code;
                    return this.this$0.exchangeCodeJson(code2);
                }
                return coroutine_suspended;
            case 1:
                $result2 = $result;
                ResultKt.throwOnFailure($result2);
                result = $result2;
                Pair pair2 = (Pair) result;
                code = (String) pair2.component1();
                state = (String) pair2.component2();
                oAuthCallbackServer = ClaudeOAuthManager.callbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                ClaudeOAuthManager.Companion companion3 = ClaudeOAuthManager.INSTANCE;
                ClaudeOAuthManager.callbackServer = null;
                Log.i("ClaudeOAuth", "Callback received — code length: " + code.length());
                String savedState2 = this.this$0.loadOAuthString("state");
                if (state == null) {
                    break;
                }
                this.L$0 = code;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("ClaudeOAuth", this) == coroutine_suspended) {
                    code2 = code;
                    return this.this$0.exchangeCodeJson(code2);
                }
                return coroutine_suspended;
            case 2:
                code2 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                return this.this$0.exchangeCodeJson(code2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
