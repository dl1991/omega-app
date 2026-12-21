package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import com.openminis.app.logging.AppLogger;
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
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: OpenAIOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.auth.OpenAIOAuthManager$performLogin$accessToken$1", f = "OpenAIOAuthManager.kt", i = {1}, l = {388, TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {"code"}, s = {"L$0"})
final class OpenAIOAuthManager$performLogin$accessToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $authUrl;
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OpenAIOAuthManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenAIOAuthManager$performLogin$accessToken$1(OpenAIOAuthManager openAIOAuthManager, Context context, String str, Continuation<? super OpenAIOAuthManager$performLogin$accessToken$1> continuation) {
        super(2, continuation);
        this.this$0 = openAIOAuthManager;
        this.$context = context;
        this.$authUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenAIOAuthManager$performLogin$accessToken$1(this.this$0, this.$context, this.$authUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((OpenAIOAuthManager$performLogin$accessToken$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x010e  */
    /* JADX WARN: Code duplicated, block: B:22:0x012e  */
    /* JADX WARN: Code duplicated, block: B:25:0x014a  */
    /* JADX WARN: Code duplicated, block: B:26:0x014c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0183  */
    /* JADX WARN: Code duplicated, block: B:32:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x019f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object $result2;
        String code;
        OAuthCallbackServer oAuthCallbackServer;
        boolean stateMatches;
        boolean z;
        String code2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final OpenAIOAuthManager openAIOAuthManager = this.this$0;
                final Context context = this.$context;
                String str = this.$authUrl;
                this.L$0 = openAIOAuthManager;
                this.L$1 = context;
                this.L$2 = str;
                this.label = 1;
                OpenAIOAuthManager$performLogin$accessToken$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                final OAuthCallbackServer server = new OAuthCallbackServer(openAIOAuthManager.getCallbackPort(), null, new Function1<OAuthCallbackError, Unit>() { // from class: com.openminis.app.auth.OpenAIOAuthManager$performLogin$accessToken$1$1$server$1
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
                }, new Function2<String, String, Unit>() { // from class: com.openminis.app.auth.OpenAIOAuthManager$performLogin$accessToken$1$1$server$2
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
                openAIOAuthManager.loginCallbackServer = server;
                server.start();
                AppLogger.INSTANCE.info("CodexOAuth", "callback server listening on port " + openAIOAuthManager.getCallbackPort() + " path=" + openAIOAuthManager.getRedirectPath());
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.auth.OpenAIOAuthManager$performLogin$accessToken$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        server.stop();
                        openAIOAuthManager.loginCallbackServer = null;
                    }
                });
                OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                OAuthTabLauncher.launch$default(oAuthTabLauncher, context, uri, false, 4, null);
                AppLogger.INSTANCE.info("CodexOAuth", "Custom Tab launched");
                Object result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = result;
                $result2 = $result;
                Pair pair = (Pair) obj;
                code = (String) pair.component1();
                String state = (String) pair.component2();
                oAuthCallbackServer = this.this$0.loginCallbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                this.this$0.loginCallbackServer = null;
                if (this.this$0.expectedState == null && Intrinsics.areEqual(state, this.this$0.expectedState)) {
                    stateMatches = true;
                } else {
                    stateMatches = false;
                }
                AppLogger appLogger = AppLogger.INSTANCE;
                int length = code.length();
                String strSecret = OAuthLogRedaction.INSTANCE.secret(state);
                String strSecret2 = OAuthLogRedaction.INSTANCE.secret(this.this$0.expectedState);
                if (stateMatches) {
                    z = true;
                } else {
                    z = false;
                }
                appLogger.info("CodexOAuth", "callback received: codeLen=" + length + " state=" + strSecret + " expected=" + strSecret2 + " match=" + z);
                if (!stateMatches) {
                    AppLogger.INSTANCE.warning("CodexOAuth", "state mismatch — proceeding anyway to mirror prior behaviour");
                }
                this.L$0 = code;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("CodexOAuth", this) == coroutine_suspended) {
                    code2 = code;
                    return this.this$0.exchangeCodeJson(code2);
                }
                return coroutine_suspended;
            case 1:
                $result2 = $result;
                ResultKt.throwOnFailure($result2);
                obj = $result2;
                Pair pair2 = (Pair) obj;
                code = (String) pair2.component1();
                String state2 = (String) pair2.component2();
                oAuthCallbackServer = this.this$0.loginCallbackServer;
                if (oAuthCallbackServer != null) {
                    oAuthCallbackServer.stop();
                }
                this.this$0.loginCallbackServer = null;
                if (this.this$0.expectedState == null) {
                    stateMatches = false;
                } else {
                    stateMatches = false;
                }
                AppLogger appLogger2 = AppLogger.INSTANCE;
                int length2 = code.length();
                String strSecret3 = OAuthLogRedaction.INSTANCE.secret(state2);
                String strSecret4 = OAuthLogRedaction.INSTANCE.secret(this.this$0.expectedState);
                if (stateMatches) {
                    z = true;
                } else {
                    z = false;
                }
                appLogger2.info("CodexOAuth", "callback received: codeLen=" + length2 + " state=" + strSecret3 + " expected=" + strSecret4 + " match=" + z);
                if (!stateMatches) {
                    AppLogger.INSTANCE.warning("CodexOAuth", "state mismatch — proceeding anyway to mirror prior behaviour");
                }
                this.L$0 = code;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                if (OAuthForegroundGate.INSTANCE.awaitForeground("CodexOAuth", this) == coroutine_suspended) {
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
