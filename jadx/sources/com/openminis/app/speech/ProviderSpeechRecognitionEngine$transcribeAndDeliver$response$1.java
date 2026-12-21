package com.openminis.app.speech;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.provider.voice.VoiceInputRequest;
import com.openminis.app.provider.voice.VoiceInputResponse;
import com.openminis.app.provider.voice.VoiceProvider;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine$transcribeAndDeliver$response$1", f = "ProviderSpeechRecognitionEngine.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
final class ProviderSpeechRecognitionEngine$transcribeAndDeliver$response$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ ModelEntry $entry;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ VoiceProvider $provider;
    final /* synthetic */ byte[] $wav;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderSpeechRecognitionEngine$transcribeAndDeliver$response$1(VoiceProvider voiceProvider, byte[] bArr, ModelEntry modelEntry, Locale locale, Continuation<? super ProviderSpeechRecognitionEngine$transcribeAndDeliver$response$1> continuation) {
        super(1, continuation);
        this.$provider = voiceProvider;
        this.$wav = bArr;
        this.$entry = modelEntry;
        this.$locale = locale;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ProviderSpeechRecognitionEngine$transcribeAndDeliver$response$1(this.$provider, this.$wav, this.$entry, this.$locale, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((ProviderSpeechRecognitionEngine$transcribeAndDeliver$response$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objTranscribe = this.$provider.transcribe(new VoiceInputRequest(this.$wav, this.$entry.getBaseModel().getId(), this.$locale.toLanguageTag(), null, null, this.$entry.getModel(), 24, null), this);
                if (objTranscribe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objTranscribe;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((VoiceInputResponse) $result).getText();
    }
}
