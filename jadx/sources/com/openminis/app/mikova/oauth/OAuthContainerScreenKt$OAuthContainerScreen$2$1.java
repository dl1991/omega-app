package com.openminis.app.mikova.oauth;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.mibot.vault.Pkce;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OAuthContainerScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthContainerScreenKt$OAuthContainerScreen$2$1", f = "OAuthContainerScreen.kt", i = {0}, l = {136}, m = "invokeSuspend", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0"})
final class OAuthContainerScreenKt$OAuthContainerScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OAuthBroker $broker;
    final /* synthetic */ MutableState<Pkce.Callback> $captured$delegate;
    final /* synthetic */ String $connectedMsg;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ OAuthProvider $provider;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ MutableState<String> $verifier$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OAuthContainerScreenKt$OAuthContainerScreen$2$1(OAuthProvider oAuthProvider, OAuthBroker oAuthBroker, Context context, String str, Function0<Unit> function0, MutableState<Pkce.Callback> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, Continuation<? super OAuthContainerScreenKt$OAuthContainerScreen$2$1> continuation) {
        super(2, continuation);
        this.$provider = oAuthProvider;
        this.$broker = oAuthBroker;
        this.$ctx = context;
        this.$connectedMsg = str;
        this.$onBack = function0;
        this.$captured$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$verifier$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OAuthContainerScreenKt$OAuthContainerScreen$2$1(this.$provider, this.$broker, this.$ctx, this.$connectedMsg, this.$onBack, this.$captured$delegate, this.$status$delegate, this.$verifier$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OAuthContainerScreenKt$OAuthContainerScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [com.openminis.app.mikova.oauth.TokenResult] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.openminis.app.mikova.oauth.OAuthBroker] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OAuthProvider oAuthProvider;
        ?? r10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Pkce.Callback callbackOAuthContainerScreen$lambda$21 = OAuthContainerScreenKt.OAuthContainerScreen$lambda$21(this.$captured$delegate);
                    if (callbackOAuthContainerScreen$lambda$21 != null && (oAuthProvider = this.$provider) != null) {
                        if (callbackOAuthContainerScreen$lambda$21.getError() != null && callbackOAuthContainerScreen$lambda$21.getCode() == null) {
                            this.$status$delegate.setValue("授权失败：" + callbackOAuthContainerScreen$lambda$21.getError());
                            this.$captured$delegate.setValue(null);
                            return Unit.INSTANCE;
                        }
                        String code = callbackOAuthContainerScreen$lambda$21.getCode();
                        if (code == null) {
                            this.$status$delegate.setValue("回调里没有 code");
                            this.$captured$delegate.setValue(null);
                            return Unit.INSTANCE;
                        }
                        this.$status$delegate.setValue("已拦截到授权回调，正在换取 token…");
                        this.L$0 = oAuthProvider;
                        this.label = 1;
                        Object objExchange = this.$broker.exchange(oAuthProvider, code, OAuthContainerScreenKt.OAuthContainerScreen$lambda$6(this.$verifier$delegate), this);
                        if (objExchange == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r10 = objExchange;
                        break;
                    }
                    return Unit.INSTANCE;
                case 1:
                    OAuthProvider oAuthProvider2 = (OAuthProvider) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    oAuthProvider = oAuthProvider2;
                    r10 = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                obj = (TokenResult) r10;
                this.$broker.saveToken(oAuthProvider, obj, null);
                this.$status$delegate.setValue("已连接 " + oAuthProvider.getName());
                Toast.makeText(this.$ctx, this.$connectedMsg, 0).show();
                this.$onBack.invoke();
            } catch (Exception e) {
                e = e;
                obj = obj;
                MutableState<String> mutableState = this.$status$delegate;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                mutableState.setValue("换取 token 失败：" + message);
                this.$captured$delegate.setValue(null);
            }
        } catch (Exception e2) {
            e = e2;
        }
        return Unit.INSTANCE;
    }
}
