package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1", f = "OmegaVoice.kt", i = {}, l = {330, 331}, m = "invokeSuspend", n = {}, s = {})
final class OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ SnapshotStateList<Float> $levels;
    final /* synthetic */ MutableState<Boolean> $meterBad$delegate;
    final /* synthetic */ MutableState<String> $meterResult$delegate;
    final /* synthetic */ MutableFloatState $peakDb$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1(Context context, SnapshotStateList<Float> snapshotStateList, MutableFloatState mutableFloatState, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$levels = snapshotStateList;
        this.$peakDb$delegate = mutableFloatState;
        this.$meterBad$delegate = mutableState;
        this.$meterResult$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1(this.$ctx, this.$levels, this.$peakDb$delegate, this.$meterBad$delegate, this.$meterResult$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:29:0x010c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0116  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objWithContext;
        Object res;
        MutableState<Boolean> mutableState;
        MutableState<String> mutableState2;
        MutableState<Boolean> mutableState3;
        MutableState<String> mutableState4;
        Throwable it;
        String message;
        int frames;
        int voiced;
        float peak;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (OmegaVoice.INSTANCE.reclaimFocus(this.$ctx, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1(this.$levels, this.$peakDb$delegate, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                res = ((Result) $result).getValue();
                mutableState = this.$meterBad$delegate;
                mutableState2 = this.$meterResult$delegate;
                if (Result.m13182isSuccessimpl(res)) {
                    Triple triple = (Triple) res;
                    frames = ((Number) triple.component1()).intValue();
                    voiced = ((Number) triple.component2()).intValue();
                    peak = ((Number) triple.component3()).floatValue();
                    if (frames == 0) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("没有收到任何音频帧");
                    } else if (peak < -60.0f) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("5 秒内几乎没有声音（峰值 " + ((int) peak) + " dBFS）：麦克风可能被静音、被占用，或这是没有麦克风的模拟器");
                    } else if (voiced == 0) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("只录到很小的声音（峰值 " + ((int) peak) + " dBFS）：请靠近麦克风大声一点");
                    } else {
                        mutableState2.setValue("麦克风正常：峰值 " + ((int) peak) + " dBFS，有声片段 " + (voiced * 50) + " ms");
                    }
                }
                mutableState3 = this.$meterBad$delegate;
                mutableState4 = this.$meterResult$delegate;
                it = Result.m13178exceptionOrNullimpl(res);
                if (it != null) {
                    OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState3, true);
                    message = it.getMessage();
                    if (message == null) {
                        message = "录音失败";
                    }
                    mutableState4.setValue(message);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1$res$1(this.$levels, this.$peakDb$delegate, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                res = ((Result) $result).getValue();
                mutableState = this.$meterBad$delegate;
                mutableState2 = this.$meterResult$delegate;
                if (Result.m13182isSuccessimpl(res)) {
                    Triple triple2 = (Triple) res;
                    frames = ((Number) triple2.component1()).intValue();
                    voiced = ((Number) triple2.component2()).intValue();
                    peak = ((Number) triple2.component3()).floatValue();
                    if (frames == 0) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("没有收到任何音频帧");
                    } else if (peak < -60.0f) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("5 秒内几乎没有声音（峰值 " + ((int) peak) + " dBFS）：麦克风可能被静音、被占用，或这是没有麦克风的模拟器");
                    } else if (voiced == 0) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("只录到很小的声音（峰值 " + ((int) peak) + " dBFS）：请靠近麦克风大声一点");
                    } else {
                        mutableState2.setValue("麦克风正常：峰值 " + ((int) peak) + " dBFS，有声片段 " + (voiced * 50) + " ms");
                    }
                }
                mutableState3 = this.$meterBad$delegate;
                mutableState4 = this.$meterResult$delegate;
                it = Result.m13178exceptionOrNullimpl(res);
                if (it != null) {
                    OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState3, true);
                    message = it.getMessage();
                    if (message == null) {
                        message = "录音失败";
                    }
                    mutableState4.setValue(message);
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                res = ((Result) $result).getValue();
                mutableState = this.$meterBad$delegate;
                mutableState2 = this.$meterResult$delegate;
                if (Result.m13182isSuccessimpl(res)) {
                    Triple triple3 = (Triple) res;
                    frames = ((Number) triple3.component1()).intValue();
                    voiced = ((Number) triple3.component2()).intValue();
                    peak = ((Number) triple3.component3()).floatValue();
                    if (frames == 0) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("没有收到任何音频帧");
                    } else if (peak < -60.0f) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("5 秒内几乎没有声音（峰值 " + ((int) peak) + " dBFS）：麦克风可能被静音、被占用，或这是没有麦克风的模拟器");
                    } else if (voiced == 0) {
                        OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState, true);
                        mutableState2.setValue("只录到很小的声音（峰值 " + ((int) peak) + " dBFS）：请靠近麦克风大声一点");
                    } else {
                        mutableState2.setValue("麦克风正常：峰值 " + ((int) peak) + " dBFS，有声片段 " + (voiced * 50) + " ms");
                    }
                }
                mutableState3 = this.$meterBad$delegate;
                mutableState4 = this.$meterResult$delegate;
                it = Result.m13178exceptionOrNullimpl(res);
                if (it != null) {
                    OmegaVoiceKt.OmegaVoiceTestScreen$lambda$37(mutableState3, true);
                    message = it.getMessage();
                    if (message == null) {
                        message = "录音失败";
                    }
                    mutableState4.setValue(message);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
