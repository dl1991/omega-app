package com.openminis.app.mikova.oauth;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OAuthContainerScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1", f = "OAuthContainerScreen.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
final class OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OAuthBroker $broker;
    final /* synthetic */ String $connectedMsg;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ OAuthProvider $provider;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1(OAuthBroker oAuthBroker, OAuthProvider oAuthProvider, Context context, String str, Function0<Unit> function0, MutableState<String> mutableState, Continuation<? super OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1> continuation) {
        super(2, continuation);
        this.$broker = oAuthBroker;
        this.$provider = oAuthProvider;
        this.$ctx = context;
        this.$connectedMsg = str;
        this.$onBack = function0;
        this.$status$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1(this.$broker, this.$provider, this.$ctx, this.$connectedMsg, this.$onBack, this.$status$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.$status$delegate.setValue("已改用浏览器，请在浏览器里完成授权…");
                    OAuthBroker oAuthBroker = this.$broker;
                    OAuthProvider oAuthProvider = this.$provider;
                    final MutableState<String> mutableState = this.$status$delegate;
                    this.label = 1;
                    if (OAuthBroker.runLoopbackFlow$default(oAuthBroker, oAuthProvider, new Function1() { // from class: com.openminis.app.mikova.oauth.OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OAuthContainerScreenKt$OAuthContainerScreen$3$1$1$1$1.invokeSuspend$lambda$0(mutableState, (String) obj);
                        }
                    }, 0L, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Toast.makeText(this.$ctx, this.$connectedMsg, 0).show();
            this.$onBack.invoke();
        } catch (Exception e) {
            MutableState<String> mutableState2 = this.$status$delegate;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            mutableState2.setValue("浏览器流程失败：" + message);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $status$delegate, String s) {
        $status$delegate.setValue(s);
        return Unit.INSTANCE;
    }
}
