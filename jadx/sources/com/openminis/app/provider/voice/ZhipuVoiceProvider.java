package com.openminis.app.provider.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/provider/voice/ZhipuVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "effectiveBaseURL", "voiceOutputEndpointPath", "voiceInputEndpointPath", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "defaultVoiceInputModel", "buildVoiceOutputRequest", "Lokhttp3/Request;", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZhipuVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DEFAULT_ORIGIN = "https://open.bigmodel.cn";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZhipuVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String effectiveBaseURL() {
        String port;
        HttpUrl url = HttpUrl.INSTANCE.parse(super.effectiveBaseURL());
        if (url == null) {
            return DEFAULT_ORIGIN;
        }
        if (url.port() == HttpUrl.INSTANCE.defaultPort(url.scheme())) {
            port = "";
        } else {
            port = ":" + url.port();
        }
        return url.scheme() + "://" + url.host() + port;
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String voiceOutputEndpointPath() {
        return "/api/paas/v4/audio/speech";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String voiceInputEndpointPath() {
        return "/api/paas/v4/audio/transcriptions";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "cogtts";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "tongtong";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceInputModel() {
        return "glm-asr";
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceOutputRequest(VoiceOutputRequest request) {
        String voice;
        Intrinsics.checkNotNullParameter(request, "request");
        String it = request.getVoice();
        if (it == null) {
            voice = defaultVoiceOutputVoice();
        } else {
            if (!((StringsKt.isBlank(it) || Intrinsics.areEqual(it, request.getModel())) ? false : true)) {
                it = null;
            }
            if (it != null) {
                voice = it;
            } else {
                voice = defaultVoiceOutputVoice();
            }
        }
        return super.buildVoiceOutputRequest(VoiceOutputRequest.copy$default(request, null, null, voice, null, VoiceOutputFormat.WAV, null, 43, null));
    }

    /* JADX INFO: compiled from: VoiceProviderVendors.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/provider/voice/ZhipuVoiceProvider$Companion;", "", "<init>", "()V", "DEFAULT_ORIGIN", "", "matches", "", "normalizedBase", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean matches(String normalizedBase) {
            Intrinsics.checkNotNullParameter(normalizedBase, "normalizedBase");
            return StringsKt.contains$default((CharSequence) normalizedBase, (CharSequence) "open.bigmodel.cn", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) normalizedBase, (CharSequence) "api.z.ai", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) normalizedBase, (CharSequence) "zhipu", false, 2, (Object) null);
        }
    }
}
