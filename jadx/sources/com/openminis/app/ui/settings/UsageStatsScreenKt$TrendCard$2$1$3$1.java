package com.openminis.app.ui.settings;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.usage.UsageBucket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageStatsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class UsageStatsScreenKt$TrendCard$2$1$3$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Integer> $selected$delegate;
    final /* synthetic */ List<UsageBucket> $series;

    UsageStatsScreenKt$TrendCard$2$1$3$1(List<UsageBucket> list, MutableState<Integer> mutableState) {
        this.$series = list;
        this.$selected$delegate = mutableState;
    }

    public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final List<UsageBucket> list = this.$series;
        final MutableState<Integer> mutableState = this.$selected$delegate;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$pointerInput, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2$1$3$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return UsageStatsScreenKt$TrendCard$2$1$3$1.invoke$lambda$0($this$pointerInput, list, mutableState, (Offset) obj);
            }
        }, continuation, 7, (Object) null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, List $series, MutableState $selected$delegate, Offset pos) {
        long arg0$iv = pos.unbox-impl();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this_pointerInput.getSize-YbymL2g();
        int i = RangesKt.coerceIn((int) (fIntBitsToFloat / (((int) (arg0$iv2 >> 32)) / $series.size())), 0, CollectionsKt.getLastIndex($series));
        Integer numTrendCard$lambda$57 = UsageStatsScreenKt.TrendCard$lambda$57($selected$delegate);
        $selected$delegate.setValue((numTrendCard$lambda$57 != null && numTrendCard$lambda$57.intValue() == i) ? null : Integer.valueOf(i));
        return Unit.INSTANCE;
    }
}
