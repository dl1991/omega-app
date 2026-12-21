package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$install$1", f = "PluginScreens.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$PluginMarketScreen$install$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnapshotStateMap<String, String> $busy;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MarketPlugin $p;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginMarketScreen$install$1(Context context, MarketPlugin marketPlugin, SnapshotStateMap<String, String> snapshotStateMap, Continuation<? super PluginScreensKt$PluginMarketScreen$install$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$p = marketPlugin;
        this.$busy = snapshotStateMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginScreensKt$PluginMarketScreen$install$1(this.$ctx, this.$p, this.$busy, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PluginScreensKt$PluginMarketScreen$install$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PluginInstaller pluginInstaller = PluginInstaller.INSTANCE;
                Context context = this.$ctx;
                MarketPlugin marketPlugin = this.$p;
                final SnapshotStateMap<String, String> snapshotStateMap = this.$busy;
                final MarketPlugin marketPlugin2 = this.$p;
                this.label = 1;
                Object objInstall = pluginInstaller.install(context, marketPlugin, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$install$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PluginScreensKt$PluginMarketScreen$install$1.invokeSuspend$lambda$0(snapshotStateMap, marketPlugin2, (String) obj);
                    }
                }, this);
                if (objInstall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objInstall;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String err = (String) $result;
        this.$busy.remove(this.$p.getFullName());
        if (err != null) {
            Toast.makeText(this.$ctx, err, 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(SnapshotStateMap $busy, MarketPlugin $p, String st) {
        $busy.put($p.getFullName(), st);
        return Unit.INSTANCE;
    }
}
