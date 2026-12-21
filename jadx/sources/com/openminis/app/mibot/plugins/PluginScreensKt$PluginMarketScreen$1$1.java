package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.omegabot.core.OmegaControl;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$1$1", f = "PluginScreens.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
final class PluginScreensKt$PluginMarketScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ SnapshotStateList<MarketPlugin> $items;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ MutableState<MarketSort> $sort$delegate;
    final /* synthetic */ MutableState<String> $submitted$delegate;
    final /* synthetic */ MutableIntState $total$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginMarketScreen$1$1(LazyListState lazyListState, SnapshotStateList<MarketPlugin> snapshotStateList, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState<MarketSort> mutableState3, MutableState<String> mutableState4, Context context, Continuation<? super PluginScreensKt$PluginMarketScreen$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$items = snapshotStateList;
        this.$loading$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$total$delegate = mutableIntState;
        this.$page$delegate = mutableIntState2;
        this.$sort$delegate = mutableState3;
        this.$submitted$delegate = mutableState4;
        this.$ctx = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginScreensKt$PluginMarketScreen$1$1(this.$listState, this.$items, this.$loading$delegate, this.$error$delegate, this.$total$delegate, this.$page$delegate, this.$sort$delegate, this.$submitted$delegate, this.$ctx, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final LazyListState lazyListState = this.$listState;
                final SnapshotStateList<MarketPlugin> snapshotStateList = this.$items;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$1$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return PluginScreensKt$PluginMarketScreen$1$1.invokeSuspend$lambda$0(lazyListState, snapshotStateList);
                    }
                });
                final SnapshotStateList<MarketPlugin> snapshotStateList2 = this.$items;
                final MutableState<Boolean> mutableState = this.$loading$delegate;
                final MutableState<String> mutableState2 = this.$error$delegate;
                final MutableIntState mutableIntState = this.$total$delegate;
                final MutableIntState mutableIntState2 = this.$page$delegate;
                final MutableState<MarketSort> mutableState3 = this.$sort$delegate;
                final MutableState<String> mutableState4 = this.$submitted$delegate;
                final Context context = this.$ctx;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$1$1.2
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((Pair<Boolean, Integer>) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(Pair<Boolean, Integer> pair, Continuation<? super Unit> continuation) {
                        boolean nearEnd = ((Boolean) pair.component1()).booleanValue();
                        if (!nearEnd || PluginScreensKt.PluginMarketScreen$lambda$34(mutableState) || PluginScreensKt.PluginMarketScreen$lambda$37(mutableState2) != null || snapshotStateList2.isEmpty() || snapshotStateList2.size() >= PluginScreensKt.PluginMarketScreen$lambda$31(mutableIntState)) {
                            return Unit.INSTANCE;
                        }
                        Object objPluginMarketScreen$load = PluginScreensKt.PluginMarketScreen$load(mutableState, mutableState2, mutableState3, mutableState4, snapshotStateList2, context, mutableIntState, mutableIntState2, PluginScreensKt.PluginMarketScreen$lambda$28(mutableIntState2) + 1, continuation);
                        return objPluginMarketScreen$load == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPluginMarketScreen$load : Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invokeSuspend$lambda$0(LazyListState $listState, SnapshotStateList $items) {
        LazyListLayoutInfo li = $listState.getLayoutInfo();
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull(li.getVisibleItemsInfo());
        return TuplesKt.to(Boolean.valueOf((lazyListItemInfo != null ? lazyListItemInfo.getIndex() : 0) >= li.getTotalItemsCount() + (-2)), Integer.valueOf($items.size()));
    }
}
