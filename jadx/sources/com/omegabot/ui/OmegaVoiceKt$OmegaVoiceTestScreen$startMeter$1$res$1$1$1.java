package com.omegabot.ui;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1$1$1", f = "OmegaVoice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $db;
    final /* synthetic */ SnapshotStateList<Float> $levels;
    final /* synthetic */ float $p;
    final /* synthetic */ MutableFloatState $peakDb$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1$1$1(SnapshotStateList<Float> snapshotStateList, float f, float f2, MutableFloatState mutableFloatState, Continuation<? super OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1$1$1> continuation) {
        super(2, continuation);
        this.$levels = snapshotStateList;
        this.$db = f;
        this.$p = f2;
        this.$peakDb$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1$1$1(this.$levels, this.$db, this.$p, this.$peakDb$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$levels.add(Boxing.boxFloat(RangesKt.coerceIn((this.$db + 70.0f) / 60.0f, 0.0f, 1.0f)));
                if (this.$levels.size() > 100) {
                    this.$levels.remove(0);
                }
                this.$peakDb$delegate.setFloatValue(this.$p);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
