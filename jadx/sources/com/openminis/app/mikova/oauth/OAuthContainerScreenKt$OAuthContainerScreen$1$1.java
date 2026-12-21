package com.openminis.app.mikova.oauth;

import androidx.compose.runtime.MutableState;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OAuthContainerScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthContainerScreenKt$OAuthContainerScreen$1$1", f = "OAuthContainerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OAuthContainerScreenKt$OAuthContainerScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $address$delegate;
    final /* synthetic */ OAuthBroker $broker;
    final /* synthetic */ MutableState<String> $initialUrl$delegate;
    final /* synthetic */ OAuthMode $mode;
    final /* synthetic */ OAuthProvider $provider;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ MutableState<String> $verifier$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OAuthContainerScreenKt$OAuthContainerScreen$1$1(OAuthMode oAuthMode, OAuthProvider oAuthProvider, OAuthBroker oAuthBroker, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, Continuation<? super OAuthContainerScreenKt$OAuthContainerScreen$1$1> continuation) {
        super(2, continuation);
        this.$mode = oAuthMode;
        this.$provider = oAuthProvider;
        this.$broker = oAuthBroker;
        this.$status$delegate = mutableState;
        this.$initialUrl$delegate = mutableState2;
        this.$address$delegate = mutableState3;
        this.$verifier$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OAuthContainerScreenKt$OAuthContainerScreen$1$1(this.$mode, this.$provider, this.$broker, this.$status$delegate, this.$initialUrl$delegate, this.$address$delegate, this.$verifier$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OAuthContainerScreenKt$OAuthContainerScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (this.$mode == OAuthMode.OAUTH) {
                    OAuthProvider p = this.$provider;
                    if (p != null) {
                        if (StringsKt.startsWith$default(p.getClientId(), "<PH:", false, 2, (Object) null)) {
                            MutableState<String> mutableState = this.$status$delegate;
                            String upperCase = p.getId().toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            mutableState.setValue("缺少 clientId（<PH:" + upperCase + "_CLIENT_ID>），见 INTEGRATION.md");
                        }
                        Pair<String, String> pairBeginAuthorize = this.$broker.beginAuthorize(p);
                        String url = pairBeginAuthorize.component1();
                        String ver = pairBeginAuthorize.component2();
                        this.$initialUrl$delegate.setValue(url);
                        this.$address$delegate.setValue(url);
                        this.$verifier$delegate.setValue(ver);
                        this.$status$delegate.setValue("已加载授权页，请在页面里登录并点「授权」");
                    } else {
                        this.$status$delegate.setValue("未配置该服务的 OAuth 接入");
                        return Unit.INSTANCE;
                    }
                } else {
                    this.$status$delegate.setValue("在地址栏打开登录页，登录后点下方「我已登录，捕获凭据」");
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
