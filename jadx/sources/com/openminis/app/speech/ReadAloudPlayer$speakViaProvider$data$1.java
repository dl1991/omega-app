package com.openminis.app.speech;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.provider.voice.VoiceOutputRequest;
import com.openminis.app.provider.voice.VoiceProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReadAloudPlayer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer$speakViaProvider$data$1", f = "ReadAloudPlayer.kt", i = {}, l = {483}, m = "invokeSuspend", n = {}, s = {})
final class ReadAloudPlayer$speakViaProvider$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
    final /* synthetic */ ModelEntry $modelEntry;
    final /* synthetic */ String $text;
    final /* synthetic */ VoiceProvider $voice;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadAloudPlayer$speakViaProvider$data$1(VoiceProvider voiceProvider, String str, ModelEntry modelEntry, Continuation<? super ReadAloudPlayer$speakViaProvider$data$1> continuation) {
        super(2, continuation);
        this.$voice = voiceProvider;
        this.$text = str;
        this.$modelEntry = modelEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReadAloudPlayer$speakViaProvider$data$1(this.$voice, this.$text, this.$modelEntry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
        return ((ReadAloudPlayer$speakViaProvider$data$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objSynthesize = this.$voice.synthesize(new VoiceOutputRequest(this.$text, this.$modelEntry.getModel().getId(), this.$modelEntry.getModel().getId(), null, null, this.$modelEntry.getModel(), 24, null), this);
                if (objSynthesize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSynthesize;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
