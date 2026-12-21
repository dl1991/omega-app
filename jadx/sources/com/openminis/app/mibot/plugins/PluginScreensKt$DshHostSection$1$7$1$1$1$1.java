package com.openminis.app.mibot.plugins;

import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaControl;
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
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$DshHostSection$1$7$1$1$1$1", f = "PluginScreens.kt", i = {}, l = {939}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$DshHostSection$1$7$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $c;
    final /* synthetic */ MutableState<String> $cmdOut$delegate;
    final /* synthetic */ MarketPlugin $p;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$DshHostSection$1$7$1$1$1$1(MarketPlugin marketPlugin, String str, MutableState<String> mutableState, Continuation<? super PluginScreensKt$DshHostSection$1$7$1$1$1$1> continuation) {
        super(2, continuation);
        this.$p = marketPlugin;
        this.$c = str;
        this.$cmdOut$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> pluginScreensKt$DshHostSection$1$7$1$1$1$1 = new PluginScreensKt$DshHostSection$1$7$1$1$1$1(this.$p, this.$c, this.$cmdOut$delegate, continuation);
        pluginScreensKt$DshHostSection$1$7$1$1$1$1.L$0 = obj;
        return pluginScreensKt$DshHostSection$1$7$1$1$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    public final Object invokeSuspend(Object $result) {
        MutableState<String> mutableState;
        MutableState<String> mutableState2;
        Object $result2;
        Throwable it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$cmdOut$delegate;
                MarketPlugin marketPlugin = this.$p;
                String str = this.$c;
                try {
                    Result.Companion companion = Result.Companion;
                    DshHostManager dshHostManager = DshHostManager.INSTANCE;
                    String fullName = marketPlugin.getFullName();
                    this.L$0 = mutableState;
                    this.label = 1;
                    Object objRunCommand$default = DshHostManager.runCommand$default(dshHostManager, fullName, str, null, this, 4, null);
                    if (objRunCommand$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRunCommand$default;
                    try {
                        $result2 = Result.constructor-impl((String) $result);
                        break;
                    } catch (Throwable th) {
                        mutableState2 = mutableState;
                        th = th;
                        $result = $result;
                        Result.Companion companion2 = Result.Companion;
                        mutableState = mutableState2;
                        $result2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    it = Result.exceptionOrNull-impl($result2);
                    if (it != null) {
                        $result2 = "失败：" + it.getMessage();
                    }
                    mutableState.setValue((String) $result2);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutableState2 = mutableState;
                    Result.Companion companion3 = Result.Companion;
                    mutableState = mutableState2;
                    $result2 = Result.constructor-impl(ResultKt.createFailure(th));
                    it = Result.exceptionOrNull-impl($result2);
                    if (it != null) {
                        $result2 = "失败：" + it.getMessage();
                    }
                    mutableState.setValue((String) $result2);
                    return Unit.INSTANCE;
                }
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                mutableState2 = (MutableState) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    mutableState = mutableState2;
                    $result2 = Result.constructor-impl((String) $result);
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.Companion;
                    mutableState = mutableState2;
                    $result2 = Result.constructor-impl(ResultKt.createFailure(th));
                    it = Result.exceptionOrNull-impl($result2);
                    if (it != null) {
                        $result2 = "失败：" + it.getMessage();
                    }
                    mutableState.setValue((String) $result2);
                    return Unit.INSTANCE;
                }
                it = Result.exceptionOrNull-impl($result2);
                if (it != null) {
                    $result2 = "失败：" + it.getMessage();
                }
                mutableState.setValue((String) $result2);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
