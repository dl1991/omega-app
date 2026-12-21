package com.openminis.app.provider.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"Lcom/openminis/app/provider/voice/XAIVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "voiceInputEndpointPath", "defaultVoiceInputModel", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XAIVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XAIVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String voiceInputEndpointPath() {
        return "/v1/stt";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceInputModel() {
        return "grok-stt";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "grok-tts-1";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "eve";
    }
}
