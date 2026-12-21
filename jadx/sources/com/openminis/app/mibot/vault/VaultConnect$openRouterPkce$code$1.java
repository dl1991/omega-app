package com.openminis.app.mibot.vault;

import android.content.Context;
import android.net.Uri;
import com.mibot.core.oauth.OpenRouterAuth;
import com.openminis.app.auth.OAuthCallbackError;
import com.openminis.app.auth.OAuthCallbackServer;
import com.openminis.app.auth.OAuthTabLauncher;
import com.openminis.app.auth.XAIOAuthManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VaultConnect.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$code$1", f = "VaultConnect.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
final class VaultConnect$openRouterPkce$code$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ String $challenge;
    final /* synthetic */ Ref.ObjectRef<OAuthCallbackServer> $server;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultConnect$openRouterPkce$code$1(Ref.ObjectRef<OAuthCallbackServer> objectRef, String str, Context context, Continuation<? super VaultConnect$openRouterPkce$code$1> continuation) {
        super(2, continuation);
        this.$server = objectRef;
        this.$challenge = str;
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultConnect$openRouterPkce$code$1(this.$server, this.$challenge, this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((VaultConnect$openRouterPkce$code$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [T, com.openminis.app.auth.OAuthCallbackServer] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Ref.ObjectRef<OAuthCallbackServer> objectRef = this.$server;
                String str = this.$challenge;
                final Context context = this.$app;
                this.L$0 = objectRef;
                this.L$1 = str;
                this.L$2 = context;
                this.label = 1;
                VaultConnect$openRouterPkce$code$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                final CancellableContinuationImpl cont = cancellable$iv;
                final ?? oAuthCallbackServer = new OAuthCallbackServer(3000, CollectionsKt.listOf((Object[]) new Integer[]{Boxing.boxInt(3001), Boxing.boxInt(3002)}), new Function1<OAuthCallbackError, Unit>() { // from class: com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$code$1$1$srv$1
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
                }, new Function2<String, String, Unit>() { // from class: com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$code$1$1$srv$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                        invoke2(str2, str3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String c, String str2) {
                        Intrinsics.checkNotNullParameter(c, "c");
                        if (cont.isActive()) {
                            CancellableContinuation<String> cancellableContinuation = cont;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m13175constructorimpl(c));
                        }
                    }
                });
                objectRef.element = oAuthCallbackServer;
                oAuthCallbackServer.start();
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$code$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        oAuthCallbackServer.stop();
                    }
                });
                Uri uri = Uri.parse(OpenRouterAuth.AUTH_URL).buildUpon().appendQueryParameter("callback_url", "http://localhost:" + oAuthCallbackServer.getBoundPort() + XAIOAuthManager.CALLBACK_PATH).appendQueryParameter("code_challenge", str).appendQueryParameter("code_challenge_method", "S256").build();
                OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
                Intrinsics.checkNotNull(uri);
                oAuthTabLauncher.launch(context, uri, true);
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
