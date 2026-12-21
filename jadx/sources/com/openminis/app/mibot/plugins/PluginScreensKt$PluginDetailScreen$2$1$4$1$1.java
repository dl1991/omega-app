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
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$4$1$1", f = "PluginScreens.kt", i = {}, l = {721, 724}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$PluginDetailScreen$2$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $busy$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MarketPlugin $p;
    final /* synthetic */ MutableState<Boolean> $showLog$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginDetailScreen$2$1$4$1$1(Context context, MarketPlugin marketPlugin, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super PluginScreensKt$PluginDetailScreen$2$1$4$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$p = marketPlugin;
        this.$busy$delegate = mutableState;
        this.$showLog$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginScreensKt$PluginDetailScreen$2$1$4$1$1(this.$ctx, this.$p, this.$busy$delegate, this.$showLog$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081 A[RETURN] */
    public final Object invokeSuspend(Object $result) {
        PluginConverter pluginConverter;
        Context context;
        String fullName;
        final MutableState<String> mutableState;
        String err;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (PluginStore.INSTANCE.get(this.$ctx, this.$p.getFullName()) == null) {
                    PluginInstaller pluginInstaller = PluginInstaller.INSTANCE;
                    Context context2 = this.$ctx;
                    MarketPlugin marketPlugin = this.$p;
                    final MutableState<String> mutableState2 = this.$busy$delegate;
                    this.label = 1;
                    Object objInstall = pluginInstaller.install(context2, marketPlugin, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$4$1$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return PluginScreensKt$PluginDetailScreen$2$1$4$1$1.invokeSuspend$lambda$0(mutableState2, (String) obj);
                        }
                    }, (Continuation) this);
                    if (objInstall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInstall;
                    err = (String) $result;
                    if (err != null) {
                        PluginScreensKt.PluginDetailScreen$lambda$157(this.$busy$delegate, null);
                        Toast.makeText(this.$ctx, err, 1).show();
                        return Unit.INSTANCE;
                    }
                }
                pluginConverter = PluginConverter.INSTANCE;
                context = this.$ctx;
                fullName = this.$p.getFullName();
                mutableState = this.$busy$delegate;
                this.label = 2;
                if (pluginConverter.convert(context, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$4$1$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return PluginScreensKt$PluginDetailScreen$2$1$4$1$1.invokeSuspend$lambda$1(mutableState, (String) obj);
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                PluginScreensKt.PluginDetailScreen$lambda$157(this.$busy$delegate, null);
                PluginScreensKt.PluginDetailScreen$lambda$172(this.$showLog$delegate, true);
                return Unit.INSTANCE;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                err = (String) $result;
                if (err != null) {
                    PluginScreensKt.PluginDetailScreen$lambda$157(this.$busy$delegate, null);
                    Toast.makeText(this.$ctx, err, 1).show();
                    return Unit.INSTANCE;
                }
                pluginConverter = PluginConverter.INSTANCE;
                context = this.$ctx;
                fullName = this.$p.getFullName();
                mutableState = this.$busy$delegate;
                this.label = 2;
                if (pluginConverter.convert(context, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$1$4$1$1$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return PluginScreensKt$PluginDetailScreen$2$1$4$1$1.invokeSuspend$lambda$1(mutableState, (String) obj);
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                PluginScreensKt.PluginDetailScreen$lambda$157(this.$busy$delegate, null);
                PluginScreensKt.PluginDetailScreen$lambda$172(this.$showLog$delegate, true);
                return Unit.INSTANCE;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                ResultKt.throwOnFailure($result);
                PluginScreensKt.PluginDetailScreen$lambda$157(this.$busy$delegate, null);
                PluginScreensKt.PluginDetailScreen$lambda$172(this.$showLog$delegate, true);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $busy$delegate, String s) {
        PluginScreensKt.PluginDetailScreen$lambda$157($busy$delegate, s);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(MutableState $busy$delegate, String line) {
        PluginScreensKt.PluginDetailScreen$lambda$157($busy$delegate, StringsKt.take(StringsKt.trim(line).toString(), 22));
        return Unit.INSTANCE;
    }
}
