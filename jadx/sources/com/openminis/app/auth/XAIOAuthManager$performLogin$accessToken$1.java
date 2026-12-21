package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: XAIOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.auth.XAIOAuthManager$performLogin$accessToken$1", f = "XAIOAuthManager.kt", i = {1}, l = {584, 506, 507}, m = "invokeSuspend", n = {"code"}, s = {"L$0"})
final class XAIOAuthManager$performLogin$accessToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $authUrl;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $expectedState;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ XAIOAuthManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XAIOAuthManager$performLogin$accessToken$1(XAIOAuthManager xAIOAuthManager, String str, Context context, String str2, Continuation<? super XAIOAuthManager$performLogin$accessToken$1> continuation) {
        super(2, continuation);
        this.this$0 = xAIOAuthManager;
        this.$expectedState = str;
        this.$context = context;
        this.$authUrl = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XAIOAuthManager$performLogin$accessToken$1(this.this$0, this.$expectedState, this.$context, this.$authUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((XAIOAuthManager$performLogin$accessToken$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0116  */
    /* JADX WARN: Code duplicated, block: B:20:0x0142  */
    /* JADX WARN: Code duplicated, block: B:21:0x0145  */
    /* JADX WARN: Code duplicated, block: B:31:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0172  */
    /* JADX WARN: Code duplicated, block: B:35:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0185  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Exception {
        Object $result2;
        Object $result3;
        String code;
        OAuthCallbackServer oAuthCallbackServer;
        boolean z;
        Object $result4;
        String code2;
        Object objExchangeCodeForToken;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final XAIOAuthManager xAIOAuthManager = this.this$0;
                final Context context = this.$context;
                String str = this.$authUrl;
                this.L$0 = xAIOAuthManager;
                this.L$1 = context;
                this.L$2 = str;
                this.label = 1;
                XAIOAuthManager$performLogin$accessToken$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                final OAuthCallbackServer server = new OAuthCallbackServer(xAIOAuthManager.getCallbackPort(), null, new Function1<OAuthCallbackError, Unit>() { // from class: com.openminis.app.auth.XAIOAuthManager$performLogin$accessToken$1$1$server$1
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
                }, new Function2<String, String, Unit>() { // from class: com.openminis.app.auth.XAIOAuthManager$performLogin$accessToken$1$1$server$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                        invoke2(str2, str3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String receivedCode, String receivedState) {
                        Intrinsics.checkNotNullParameter(receivedCode, "receivedCode");
                        if (cont.isActive()) {
                            OAuthCallbackServer oAuthCallbackServer2 = xAIOAuthManager.loginCallbackServer;
                            if (oAuthCallbackServer2 != null) {
                                oAuthCallbackServer2.setOnExternalCancel(null);
                            }
                            CancellableContinuation<Pair<String, String>> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(TuplesKt.to(receivedCode, receivedState)));
                        }
                    }
                }, 2, null);
                server.setOnExternalCancel(new Function0<Unit>() { // from class: com.openminis.app.auth.XAIOAuthManager$performLogin$accessToken$1$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (cont.isActive()) {
                            cont.cancel(new CancellationException("xAI OAuth callback cancelled"));
                        }
                    }
                });
                xAIOAuthManager.loginCallbackServer = server;
                server.start();
                Log.i("XAIOAuth", "Callback server started on port " + xAIOAuthManager.getCallbackPort());
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.auth.XAIOAuthManager$performLogin$accessToken$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        server.stop();
                        xAIOAuthManager.loginCallbackServer = null;
                    }
                });
                OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                OAuthTabLauncher.launch$default(oAuthTabLauncher, context, uri, false, 4, null);
                Log.i("XAIOAuth", "Opened Custom Tab for xAI authorization");
                xAIOAuthManager.armDismissalDetector();
                Object result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = $result;
                $result3 = result;
                Pair pair = (Pair) $result3;
                code = (String) pair.component1();
                String state = (String) pair.component2();
                oAuthCallbackServer = this.this$0.loginCallbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                this.this$0.loginCallbackServer = null;
                Log.i("XAIOAuth", "xAI callback received — code length: " + code.length());
                if (this.$expectedState.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && state != null && !Intrinsics.areEqual(state, this.$expectedState)) {
                    throw new Exception("xAI OAuth state mismatch — possible CSRF, refusing to exchange");
                }
                this.L$0 = code;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("XAIOAuth", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result4 = $result2;
                code2 = code;
                this.L$0 = null;
                this.label = 3;
                objExchangeCodeForToken = this.this$0.exchangeCodeForToken(code2, this);
                if (objExchangeCodeForToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objExchangeCodeForToken;
            case 1:
                $result3 = $result;
                ResultKt.throwOnFailure($result3);
                $result2 = $result3;
                Pair pair2 = (Pair) $result3;
                code = (String) pair2.component1();
                String state2 = (String) pair2.component2();
                oAuthCallbackServer = this.this$0.loginCallbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                this.this$0.loginCallbackServer = null;
                Log.i("XAIOAuth", "xAI callback received — code length: " + code.length());
                if (this.$expectedState.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                }
                this.L$0 = code;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("XAIOAuth", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result4 = $result2;
                code2 = code;
                this.L$0 = null;
                this.label = 3;
                objExchangeCodeForToken = this.this$0.exchangeCodeForToken(code2, this);
                if (objExchangeCodeForToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objExchangeCodeForToken;
            case 2:
                $result4 = $result;
                code2 = (String) this.L$0;
                ResultKt.throwOnFailure($result4);
                this.L$0 = null;
                this.label = 3;
                objExchangeCodeForToken = this.this$0.exchangeCodeForToken(code2, this);
                if (objExchangeCodeForToken == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objExchangeCodeForToken;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
