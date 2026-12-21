package com.openminis.app.mibot.plugins;

import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaControl;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$DshToolsPolicyBlock$1$1", f = "PluginScreens.kt", i = {}, l = {981}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$DshToolsPolicyBlock$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<DshCommandSpec>> $commands$delegate;
    final /* synthetic */ InstalledPlugin $inst;
    final /* synthetic */ MutableState<List<DshToolSpec>> $tools$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$DshToolsPolicyBlock$1$1(InstalledPlugin installedPlugin, MutableState<List<DshToolSpec>> mutableState, MutableState<List<DshCommandSpec>> mutableState2, Continuation<? super PluginScreensKt$DshToolsPolicyBlock$1$1> continuation) {
        super(2, continuation);
        this.$inst = installedPlugin;
        this.$tools$delegate = mutableState;
        this.$commands$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginScreensKt$DshToolsPolicyBlock$1$1(this.$inst, this.$tools$delegate, this.$commands$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            this.$tools$delegate.setValue(DshToolRegistry.INSTANCE.toolsOf(this.$inst.getFullName()));
            this.$commands$delegate.setValue(DshToolRegistry.INSTANCE.commandsOf(this.$inst.getFullName()));
            this.label = 1;
        } while (DelayKt.delay(1500L, (Continuation) this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
