package com.openminis.app.mikova.oauth;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mikova.accounts.AccountStore;
import com.openminis.app.mikova.accounts.ConnectedAccount;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: OAuthContainerScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.oauth.OAuthContainerScreenKt$captureCurrent$1$1", f = "OAuthContainerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OAuthContainerScreenKt$captureCurrent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cookie;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ String $ls;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ String $serviceId;
    final /* synthetic */ Function1<String, Unit> $setStatus;
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OAuthContainerScreenKt$captureCurrent$1$1(Context context, String str, String str2, String str3, String str4, Function1<? super String, Unit> function1, Function0<Unit> function0, Continuation<? super OAuthContainerScreenKt$captureCurrent$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$url = str;
        this.$cookie = str2;
        this.$ls = str3;
        this.$serviceId = str4;
        this.$setStatus = function1;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OAuthContainerScreenKt$captureCurrent$1$1 oAuthContainerScreenKt$captureCurrent$1$1 = new OAuthContainerScreenKt$captureCurrent$1$1(this.$ctx, this.$url, this.$cookie, this.$ls, this.$serviceId, this.$setStatus, this.$onDone, continuation);
        oAuthContainerScreenKt$captureCurrent$1$1.L$0 = obj;
        return oAuthContainerScreenKt$captureCurrent$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OAuthContainerScreenKt$captureCurrent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM13175constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    AccountStore store = AccountStore.INSTANCE.shared(this.$ctx);
                    JSONObject payload = new JSONObject().put(ImagesContract.URL, this.$url).put("cookie", this.$cookie).put("localStorage", this.$ls);
                    String strNewId = store.newId();
                    String str = this.$serviceId;
                    String str2 = this.$url;
                    String str3 = this.$serviceId;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String host = Uri.parse(str2).getHost();
                        if (host != null) {
                            str3 = host;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(str3);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    String str4 = this.$serviceId;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = str4;
                    }
                    String str5 = (String) objM13175constructorimpl;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String string = payload.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    store.add(new ConnectedAccount(strNewId, str, str5, jCurrentTimeMillis, null, store.seal(string), "cookie", 0L, 144, null));
                    this.$setStatus.invoke("已捕获并保存（仅本机）");
                    Toast.makeText(this.$ctx, LangKt.tc(this.$ctx, "已捕获登录凭据", "Credentials captured"), 0).show();
                    this.$onDone.invoke();
                    break;
                } catch (Exception e) {
                    Function1<String, Unit> function1 = this.$setStatus;
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    function1.invoke("保存失败：" + message);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
