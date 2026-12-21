package com.openminis.app.mcp.oauth;

import com.openminis.app.auth.OAuthCallbackError;
import com.openminis.app.auth.OAuthCallbackServer;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MCPOAuthController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mcp/oauth/MCPOAuthController$Callback;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$callback$1", f = "MCPOAuthController.kt", i = {}, l = {678}, m = "invokeSuspend", n = {}, s = {})
final class MCPOAuthController$authorizeUnchecked$2$callback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MCPOAuthController.Callback>, Object> {
    final /* synthetic */ String $authUrl;
    final /* synthetic */ int $port;
    final /* synthetic */ String $server;
    final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $stopWatching;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MCPOAuthController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MCPOAuthController$authorizeUnchecked$2$callback$1(int i, MCPOAuthController mCPOAuthController, String str, String str2, Ref.ObjectRef<Function0<Unit>> objectRef, Continuation<? super MCPOAuthController$authorizeUnchecked$2$callback$1> continuation) {
        super(2, continuation);
        this.$port = i;
        this.this$0 = mCPOAuthController;
        this.$server = str;
        this.$authUrl = str2;
        this.$stopWatching = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MCPOAuthController$authorizeUnchecked$2$callback$1(this.$port, this.this$0, this.$server, this.$authUrl, this.$stopWatching, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MCPOAuthController.Callback> continuation) {
        return ((MCPOAuthController$authorizeUnchecked$2$callback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v10, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int i = this.$port;
                final MCPOAuthController mCPOAuthController = this.this$0;
                final String str = this.$server;
                String str2 = this.$authUrl;
                Ref.ObjectRef<Function0<Unit>> objectRef = this.$stopWatching;
                this.L$0 = mCPOAuthController;
                this.L$1 = str;
                this.L$2 = str2;
                this.L$3 = objectRef;
                this.I$0 = i;
                this.label = 1;
                MCPOAuthController$authorizeUnchecked$2$callback$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                final OAuthCallbackServer srv = new OAuthCallbackServer(i, null, new Function1<OAuthCallbackError, Unit>() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$callback$1$1$srv$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(OAuthCallbackError oAuthCallbackError) {
                        invoke2(oAuthCallbackError);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(OAuthCallbackError err) {
                        Intrinsics.checkNotNullParameter(err, "err");
                        if (cont.isActive()) {
                            CancellableContinuation<MCPOAuthController.Callback> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(ResultKt.createFailure(err.toException(mCPOAuthController.context))));
                        }
                    }
                }, new Function2<String, String, Unit>() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$callback$1$1$srv$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4) {
                        invoke2(str3, str4);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String code, String state) {
                        Intrinsics.checkNotNullParameter(code, "code");
                        if (cont.isActive()) {
                            CancellableContinuation<MCPOAuthController.Callback> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(new MCPOAuthController.Callback.Code(code, state)));
                        }
                    }
                }, 2, null);
                mCPOAuthController.callbackServer = srv;
                srv.setOnExternalCancel(new Function0<Unit>() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$callback$1$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (cont.isActive()) {
                            CancellableContinuation<MCPOAuthController.Callback> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(MCPOAuthController.Callback.Cancelled.INSTANCE));
                        }
                    }
                });
                srv.start();
                AppLogger.INSTANCE.info("MCPOAuthController", "[Authorize] '" + str + "' callback server on :" + i);
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$callback$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        srv.stop();
                        mCPOAuthController.callbackServer = null;
                    }
                });
                mCPOAuthController.openBrowser.invoke(str2);
                AppLogger.INSTANCE.info("MCPOAuthController", "[Authorize] '" + str + "' opened the authorization page");
                objectRef.element = mCPOAuthController.watchDismissal.invoke(new Function0<Unit>() { // from class: com.openminis.app.mcp.oauth.MCPOAuthController$authorizeUnchecked$2$callback$1$1$3
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (mCPOAuthController.callbackServer == srv) {
                            AppLogger.INSTANCE.info("MCPOAuthController", "[Authorize] '" + str + "' Omega is back without an answer - the page was closed");
                            srv.stop();
                        }
                    }
                });
                Object result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return result;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
