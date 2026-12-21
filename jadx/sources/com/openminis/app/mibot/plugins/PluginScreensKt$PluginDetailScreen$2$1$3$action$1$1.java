package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaControl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1", f = "PluginScreens.kt", i = {}, l = {697}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $busy$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MarketPlugin $p;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1(Context context, MarketPlugin marketPlugin, MutableState<String> mutableState, Continuation<? super PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1> continuation) {
        super(1, continuation);
        this.$ctx = context;
        this.$p = marketPlugin;
        this.$busy$delegate = mutableState;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1(this.$ctx, this.$p, this.$busy$delegate, continuation);
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PluginInstaller pluginInstaller = PluginInstaller.INSTANCE;
                Context context = this.$ctx;
                MarketPlugin marketPlugin = this.$p;
                final MutableState<String> mutableState = this.$busy$delegate;
                this.label = 1;
                Object objInstall = pluginInstaller.install(context, marketPlugin, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return PluginScreensKt$PluginDetailScreen$2$1$3$action$1$1.invokeSuspend$lambda$0(mutableState, (String) obj);
                    }
                }, (Continuation) this);
                if (objInstall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objInstall;
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String err = (String) $result;
        PluginScreensKt.PluginDetailScreen$lambda$157(this.$busy$delegate, null);
        if (err != null) {
            Toast.makeText(this.$ctx, err, 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $busy$delegate, String s) {
        PluginScreensKt.PluginDetailScreen$lambda$157($busy$delegate, s);
        return Unit.INSTANCE;
    }
}
