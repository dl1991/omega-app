package com.openminis.app.sandbox.offload;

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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpeechProviderBridge.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/provider/voice/VoiceInputResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.SpeechProviderBridge$transcribe$response$1", f = "SpeechProviderBridge.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
final class SpeechProviderBridge$transcribe$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VoiceInputResponse>, Object> {
    final /* synthetic */ ModelEntry $entry;
    final /* synthetic */ String $language;
    final /* synthetic */ VoiceProvider $provider;
    final /* synthetic */ byte[] $wav;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechProviderBridge$transcribe$response$1(VoiceProvider voiceProvider, byte[] bArr, ModelEntry modelEntry, String str, Continuation<? super SpeechProviderBridge$transcribe$response$1> continuation) {
        super(2, continuation);
        this.$provider = voiceProvider;
        this.$wav = bArr;
        this.$entry = modelEntry;
        this.$language = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechProviderBridge$transcribe$response$1(this.$provider, this.$wav, this.$entry, this.$language, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VoiceInputResponse> continuation) {
        return ((SpeechProviderBridge$transcribe$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                VoiceProvider voiceProvider = this.$provider;
                byte[] bArr = this.$wav;
                String id = this.$entry.getBaseModel().getId();
                String it = this.$language;
                String languageTag = it != null ? Locale.forLanguageTag(it).toLanguageTag() : null;
                this.label = 1;
                Object objTranscribe = voiceProvider.transcribe(new VoiceInputRequest(bArr, id, languageTag, null, null, this.$entry.getModel(), 24, null), this);
                if (objTranscribe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objTranscribe;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
