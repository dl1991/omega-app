package com.openminis.app.speech;

import android.util.Log;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1", f = "ProviderSpeechRecognitionEngine.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
final class ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SpeechRecognitionEngine.Listener $listener;
    int label;
    final /* synthetic */ ProviderSpeechRecognitionEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1(ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine, SpeechRecognitionEngine.Listener listener, Continuation<? super ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1> continuation) {
        super(2, continuation);
        this.this$0 = providerSpeechRecognitionEngine;
        this.$listener = listener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1(this.this$0, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (this.this$0.cancelled.get()) {
            return Unit.INSTANCE;
        }
        float held = WavSegmentMerger.totalSeconds$default(WavSegmentMerger.INSTANCE, this.this$0.pendingSegments, 0, 2, null);
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxFloat(held)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.i("ProviderASR", "[vad] hold expired at " + str + "s — settling");
        this.this$0.stopVad();
        this.this$0.vadSession = null;
        this.$listener.onError(RecognitionError.NO_MATCH, held > 0.3f ? "Too short — hold the mic and speak." : null);
        this.this$0.pendingSegments.clear();
        return Unit.INSTANCE;
    }
}
