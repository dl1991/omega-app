package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$5$1$1", f = "PluginScreens.kt", i = {0}, l = {929}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class PluginScreensKt$DshHostSection$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MarketPlugin $p;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$DshHostSection$1$5$1$1(MarketPlugin marketPlugin, Context context, Continuation<? super PluginScreensKt$DshHostSection$1$5$1$1> continuation) {
        super(2, continuation);
        this.$p = marketPlugin;
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PluginScreensKt$DshHostSection$1$5$1$1 pluginScreensKt$DshHostSection$1$5$1$1 = new PluginScreensKt$DshHostSection$1$5$1$1(this.$p, this.$ctx, continuation);
        pluginScreensKt$DshHostSection$1$5$1$1.L$0 = obj;
        return pluginScreensKt$DshHostSection$1$5$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PluginScreensKt$DshHostSection$1$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objM13175constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                this.L$0 = $this$launch;
                this.label = 1;
                Object objWebUrl = DshHostManager.INSTANCE.webUrl(this.$p.getFullName(), this);
                if (objWebUrl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWebUrl;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String u = (String) $result;
        if (u == null) {
            Toast.makeText(this.$ctx, "这个插件没有网页面板", 0).show();
        } else {
            Context context = this.$ctx;
            try {
                Result.Companion companion = Result.INSTANCE;
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(u)).addFlags(268435456));
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        return Unit.INSTANCE;
    }
}
