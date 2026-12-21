package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.omegabot.core.OmegaControl;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$10$1$1$1$1", f = "PluginScreens.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$PluginMarketScreen$5$1$1$10$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ SnapshotStateList<MarketPlugin> $items;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ MutableState<MarketSort> $sort$delegate;
    final /* synthetic */ MutableState<String> $submitted$delegate;
    final /* synthetic */ MutableIntState $total$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginMarketScreen$5$1$1$10$1$1$1$1(MutableIntState mutableIntState, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<MarketSort> mutableState3, MutableState<String> mutableState4, SnapshotStateList<MarketPlugin> snapshotStateList, Context context, MutableIntState mutableIntState2, Continuation<? super PluginScreensKt$PluginMarketScreen$5$1$1$10$1$1$1$1> continuation) {
        super(2, continuation);
        this.$page$delegate = mutableIntState;
        this.$loading$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$sort$delegate = mutableState3;
        this.$submitted$delegate = mutableState4;
        this.$items = snapshotStateList;
        this.$ctx = context;
        this.$total$delegate = mutableIntState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginScreensKt$PluginMarketScreen$5$1$1$10$1$1$1$1(this.$page$delegate, this.$loading$delegate, this.$error$delegate, this.$sort$delegate, this.$submitted$delegate, this.$items, this.$ctx, this.$total$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (PluginScreensKt.PluginMarketScreen$load(this.$loading$delegate, this.$error$delegate, this.$sort$delegate, this.$submitted$delegate, this.$items, this.$ctx, this.$total$delegate, this.$page$delegate, PluginScreensKt.PluginMarketScreen$lambda$28(this.$page$delegate) + 1, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
