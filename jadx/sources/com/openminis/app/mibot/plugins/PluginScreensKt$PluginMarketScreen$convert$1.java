package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.omegabot.core.OmegaControl;
import java.util.Map;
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
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$convert$1", f = "PluginScreens.kt", i = {}, l = {232, 236}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$PluginMarketScreen$convert$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnapshotStateMap<String, String> $busy;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ State<Map<String, InstalledPlugin>> $installed$delegate;
    final /* synthetic */ MarketPlugin $p;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PluginScreensKt$PluginMarketScreen$convert$1(MarketPlugin marketPlugin, Context context, SnapshotStateMap<String, String> snapshotStateMap, State<? extends Map<String, InstalledPlugin>> state, Continuation<? super PluginScreensKt$PluginMarketScreen$convert$1> continuation) {
        super(2, continuation);
        this.$p = marketPlugin;
        this.$ctx = context;
        this.$busy = snapshotStateMap;
        this.$installed$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginScreensKt$PluginMarketScreen$convert$1(this.$p, this.$ctx, this.$busy, this.$installed$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:27:0x00db  */
    public final Object invokeSuspend(Object $result) {
        Object objConvert;
        String err;
        String it;
        String it2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (PluginScreensKt.PluginMarketScreen$lambda$43(this.$installed$delegate).get(this.$p.getFullName()) == null) {
                    PluginInstaller pluginInstaller = PluginInstaller.INSTANCE;
                    Context context = this.$ctx;
                    MarketPlugin marketPlugin = this.$p;
                    final SnapshotStateMap<String, String> snapshotStateMap = this.$busy;
                    final MarketPlugin marketPlugin2 = this.$p;
                    this.label = 1;
                    Object objInstall = pluginInstaller.install(context, marketPlugin, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$convert$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return PluginScreensKt$PluginMarketScreen$convert$1.invokeSuspend$lambda$0(snapshotStateMap, marketPlugin2, (String) obj);
                        }
                    }, (Continuation) this);
                    if (objInstall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInstall;
                    err = (String) $result;
                    if (err != null) {
                        this.$busy.remove(this.$p.getFullName());
                        Toast.makeText(this.$ctx, err, 1).show();
                        return Unit.INSTANCE;
                    }
                    $result = $result;
                }
                ((Map) this.$busy).put(this.$p.getFullName(), "转换中");
                this.label = 2;
                objConvert = PluginConverter.INSTANCE.convert(this.$ctx, this.$p.getFullName(), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$convert$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return PluginScreensKt$PluginMarketScreen$convert$1.invokeSuspend$lambda$1((String) obj);
                    }
                }, (Continuation) this);
                if (objConvert == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objConvert;
                Conversion c = (Conversion) $result;
                this.$busy.remove(this.$p.getFullName());
                Context context2 = this.$ctx;
                String name = this.$p.getName();
                String zh = c.getState().getZh();
                it = c.getReason();
                if (it != null || (it2 = "（" + it + "）") == null) {
                    it2 = "";
                }
                Toast.makeText(context2, name + "：" + zh + it2, 1).show();
                return Unit.INSTANCE;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                err = (String) $result;
                if (err != null) {
                    this.$busy.remove(this.$p.getFullName());
                    Toast.makeText(this.$ctx, err, 1).show();
                    return Unit.INSTANCE;
                }
                $result = $result;
                ((Map) this.$busy).put(this.$p.getFullName(), "转换中");
                this.label = 2;
                objConvert = PluginConverter.INSTANCE.convert(this.$ctx, this.$p.getFullName(), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$convert$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return PluginScreensKt$PluginMarketScreen$convert$1.invokeSuspend$lambda$1((String) obj);
                    }
                }, (Continuation) this);
                if (objConvert == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objConvert;
                Conversion c2 = (Conversion) $result;
                this.$busy.remove(this.$p.getFullName());
                Context context3 = this.$ctx;
                String name2 = this.$p.getName();
                String zh2 = c2.getState().getZh();
                it = c2.getReason();
                if (it != null) {
                    it2 = "";
                } else {
                    it2 = "";
                }
                Toast.makeText(context3, name2 + "：" + zh2 + it2, 1).show();
                return Unit.INSTANCE;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                ResultKt.throwOnFailure($result);
                Conversion c3 = (Conversion) $result;
                this.$busy.remove(this.$p.getFullName());
                Context context4 = this.$ctx;
                String name3 = this.$p.getName();
                String zh3 = c3.getState().getZh();
                it = c3.getReason();
                if (it != null) {
                    it2 = "";
                } else {
                    it2 = "";
                }
                Toast.makeText(context4, name3 + "：" + zh3 + it2, 1).show();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(SnapshotStateMap $busy, MarketPlugin $p, String st) {
        ((Map) $busy).put($p.getFullName(), st);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(String str) {
        return Unit.INSTANCE;
    }
}
