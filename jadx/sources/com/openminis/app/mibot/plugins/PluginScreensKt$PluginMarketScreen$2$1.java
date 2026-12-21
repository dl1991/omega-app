package com.openminis.app.mibot.plugins;

import android.content.Context;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$2$1", f = "PluginScreens.kt", i = {0, OmegaControl.AUTONOMY_SEMI}, l = {195, 199, 200}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$LaunchedEffect"}, s = {"L$0", "L$0"})
final class PluginScreensKt$PluginMarketScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ int[] $desktopIndex;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ SnapshotStateList<MarketPlugin> $items;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ MutableState<MarketSort> $sort$delegate;
    final /* synthetic */ MutableState<String> $submitted$delegate;
    final /* synthetic */ MutableIntState $total$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluginScreensKt$PluginMarketScreen$2$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<MarketSort> mutableState3, MutableState<String> mutableState4, SnapshotStateList<MarketPlugin> snapshotStateList, Context context, MutableIntState mutableIntState, MutableIntState mutableIntState2, LazyListState lazyListState, int[] iArr, Continuation<? super PluginScreensKt$PluginMarketScreen$2$1> continuation) {
        super(2, continuation);
        this.$loading$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$sort$delegate = mutableState3;
        this.$submitted$delegate = mutableState4;
        this.$items = snapshotStateList;
        this.$ctx = context;
        this.$total$delegate = mutableIntState;
        this.$page$delegate = mutableIntState2;
        this.$listState = lazyListState;
        this.$desktopIndex = iArr;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> pluginScreensKt$PluginMarketScreen$2$1 = new PluginScreensKt$PluginMarketScreen$2$1(this.$loading$delegate, this.$error$delegate, this.$sort$delegate, this.$submitted$delegate, this.$items, this.$ctx, this.$total$delegate, this.$page$delegate, this.$listState, this.$desktopIndex, continuation);
        pluginScreensKt$PluginMarketScreen$2$1.L$0 = obj;
        return pluginScreensKt$PluginMarketScreen$2$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$LaunchedEffect;
        LazyListState lazyListState;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$LaunchedEffect = (CoroutineScope) this.L$0;
                    this.L$0 = $this$LaunchedEffect;
                    this.label = 1;
                    if (PluginScreensKt.PluginMarketScreen$load(this.$loading$delegate, this.$error$delegate, this.$sort$delegate, this.$submitted$delegate, this.$items, this.$ctx, this.$total$delegate, this.$page$delegate, 1, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    PluginMarketNav.INSTANCE.setPendingTab(null);
                    if (Intrinsics.areEqual(PluginMarketNav.INSTANCE.getPendingSection(), "desktop")) {
                        PluginMarketNav.INSTANCE.setPendingSection(null);
                        this.L$0 = $this$LaunchedEffect;
                        this.label = 2;
                        if (DelayKt.delay(2500L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lazyListState = this.$listState;
                        int[] iArr = this.$desktopIndex;
                        Result.Companion companion = Result.Companion;
                        i = iArr[0];
                        this.L$0 = null;
                        this.label = 3;
                        if (LazyListState.animateScrollToItem$default(lazyListState, i, 0, this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.constructor-impl(Unit.INSTANCE);
                        break;
                    }
                    return Unit.INSTANCE;
                case OmegaControl.AUTONOMY_SEMI /* 1 */:
                    $this$LaunchedEffect = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    PluginMarketNav.INSTANCE.setPendingTab(null);
                    if (Intrinsics.areEqual(PluginMarketNav.INSTANCE.getPendingSection(), "desktop")) {
                        PluginMarketNav.INSTANCE.setPendingSection(null);
                        this.L$0 = $this$LaunchedEffect;
                        this.label = 2;
                        if (DelayKt.delay(2500L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lazyListState = this.$listState;
                        int[] iArr2 = this.$desktopIndex;
                        Result.Companion companion2 = Result.Companion;
                        i = iArr2[0];
                        this.L$0 = null;
                        this.label = 3;
                        if (LazyListState.animateScrollToItem$default(lazyListState, i, 0, this, 2, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.constructor-impl(Unit.INSTANCE);
                        break;
                    }
                    return Unit.INSTANCE;
                case OmegaControl.AUTONOMY_FULL /* 2 */:
                    ResultKt.throwOnFailure($result);
                    lazyListState = this.$listState;
                    int[] iArr3 = this.$desktopIndex;
                    Result.Companion companion3 = Result.Companion;
                    i = iArr3[0];
                    this.L$0 = null;
                    this.label = 3;
                    if (LazyListState.animateScrollToItem$default(lazyListState, i, 0, this, 2, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
