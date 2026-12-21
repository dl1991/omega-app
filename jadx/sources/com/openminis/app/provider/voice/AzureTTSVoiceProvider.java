package com.openminis.app.provider.voice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: VoiceProviderVendors.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/provider/voice/AzureTTSVoiceProvider;", "Lcom/openminis/app/provider/voice/VoiceProvider;", "providerId", "", "baseURL", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "supportsVoiceInput", "", "getSupportsVoiceInput", "()Z", "defaultVoiceOutputModel", "defaultVoiceOutputVoice", "buildVoiceOutputRequest", "Lokhttp3/Request;", "request", "Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AzureTTSVoiceProvider extends VoiceProvider {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AzureTTSVoiceProvider(String providerId, String baseURL, String apiKey) {
        super(providerId, baseURL, apiKey);
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public boolean getSupportsVoiceInput() {
        return false;
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputModel() {
        return "azure-tts";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public String defaultVoiceOutputVoice() {
        return "zh-CN-XiaoxiaoNeural";
    }

    @Override // com.openminis.app.provider.voice.VoiceProvider
    public Request buildVoiceOutputRequest(VoiceOutputRequest request) {
        String lang;
        Intrinsics.checkNotNullParameter(request, "request");
        String url = composedUrlString("/cognitiveservices/v1");
        String voice = request.getVoice();
        if (voice == null) {
            voice = defaultVoiceOutputVoice();
        }
        List parts = StringsKt.split$default((CharSequence) voice, new String[]{"-"}, false, 0, 6, (Object) null);
        if (parts.size() >= 2) {
            lang = parts.get(0) + "-" + parts.get(1);
        } else {
            lang = "en-US";
        }
        String escaped = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(request.getInput(), "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
        String ssml = "<speak version=\"1.0\" xmlns=\"http://www.w3.org/2001/10/synthesis\" xml:lang=\"" + lang + "\"><voice name=\"" + voice + "\">" + escaped + "</voice></speak>";
        Request.Builder builder = new Request.Builder().url(url).post(RequestBody.INSTANCE.create(ssml, MediaType.INSTANCE.get("application/ssml+xml"))).header("X-Microsoft-OutputFormat", "audio-24khz-48kbitrate-mono-mp3");
        String it = getApiKey();
        if (it != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                builder.header("Ocp-Apim-Subscription-Key", it);
            }
        }
        return builder.build();
    }
}
