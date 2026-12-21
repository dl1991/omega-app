package com.openminis.app.provider.voice;

import android.util.Log;
import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.mibot.mail.MailOutbox;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceProviderFactory.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceProviderFactory;", "", "<init>", "()V", "TAG", "", "make", "Lcom/openminis/app/provider/voice/VoiceProvider;", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "apiKey", "makeVendor", "supports", "", "splitCompound", "", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceProviderFactory {
    public static final int $stable = 0;
    public static final VoiceProviderFactory INSTANCE = new VoiceProviderFactory();
    private static final String TAG = "VoiceFactory";

    /* JADX INFO: compiled from: VoiceProviderFactory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.anthropic.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[ProviderType.githubCopilot.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[ProviderType.antigravity.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[ProviderType.unsupported.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VoiceProviderFactory() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final VoiceProvider make(ProviderInstance instance, String apiKey) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(instance, "instance");
        VoiceProvider it = makeVendor(instance, apiKey);
        if (it == null) {
            return null;
        }
        it.setCustomUserAgent(instance.getCustomUserAgent());
        return it;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final VoiceProvider makeVendor(ProviderInstance instance, String apiKey) throws NoWhenBranchMatchedException {
        String custom = instance.getCustomBaseURL();
        String normalizedBase = (custom == null ? "" : custom).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalizedBase, "toLowerCase(...)");
        VoiceProvider miniMaxVoiceProvider = null;
        switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
            case 1:
            case 2:
            case 3:
                if (instance.getProviderType() == ProviderType.openRouter) {
                    return new OpenRouterVoiceProvider(instance.getId(), custom == null ? "https://openrouter.ai/api" : custom, apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "groq.com", false, 2, (Object) null)) {
                    return new GroqVoiceProvider(instance.getId(), custom == null ? "https://api.groq.com/openai" : custom, apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "dashscope", false, 2, (Object) null)) {
                    return new AlibabaVoiceProvider(instance.getId(), custom == null ? "https://dashscope.aliyuncs.com/compatible-mode" : custom, apiKey);
                }
                if (ZhipuVoiceProvider.INSTANCE.matches(normalizedBase)) {
                    return new ZhipuVoiceProvider(instance.getId(), custom == null ? ZhipuVoiceProvider.DEFAULT_ORIGIN : custom, apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "minimax", false, 2, (Object) null)) {
                    return new MiniMaxVoiceProvider(instance.getId(), custom != null ? custom : "https://api.minimax.io", apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "openspeech.bytedance", false, 2, (Object) null) || StringsKt.contains$default(normalizedBase, "volcano", false, 2, (Object) null)) {
                    Log.i(TAG, "Doubao voice provider: base=" + normalizedBase + " keyLen=" + (apiKey != null ? apiKey.length() : -1));
                    return new DoubaoVoiceProvider(instance.getId(), apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "xfyun", false, 2, (Object) null)) {
                    List<String> listSplitCompound = splitCompound(apiKey);
                    return listSplitCompound.size() >= 3 ? new XunfeiVoiceProvider(instance.getId(), listSplitCompound.get(0), listSplitCompound.get(1), listSplitCompound.get(2)) : null;
                }
                if (StringsKt.contains$default(normalizedBase, "xiaomimimo", false, 2, (Object) null)) {
                    return new MimoVoiceProvider(instance.getId(), custom == null ? "https://api.xiaomimimo.com" : custom, apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "elevenlabs", false, 2, (Object) null)) {
                    return new ElevenLabsVoiceProvider(instance.getId(), custom == null ? "https://api.elevenlabs.io" : custom, apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "tts.speech.microsoft.com", false, 2, (Object) null)) {
                    String azureBase = custom == null ? "https://eastasia.tts.speech.microsoft.com" : custom;
                    if (StringsKt.endsWith$default(azureBase, "/cognitiveservices", false, 2, (Object) null)) {
                        azureBase = StringsKt.removeSuffix(azureBase, "/cognitiveservices");
                    }
                    return new AzureTTSVoiceProvider(instance.getId(), azureBase, apiKey);
                }
                if (StringsKt.contains$default(normalizedBase, "deepgram", false, 2, (Object) null)) {
                    return new DeepgramVoiceProvider(instance.getId(), custom == null ? "https://api.deepgram.com" : custom, apiKey);
                }
                return new VoiceProvider(instance.getId(), custom == null ? "https://api.openai.com" : custom, apiKey);
            case ShellService.START_OK_COLD_IGNORED /* 4 */:
                return new XAIVoiceProvider(instance.getId(), custom == null ? "https://api.x.ai" : custom, apiKey);
            case ShellService.START_UNRESOLVED /* 5 */:
                if (StringsKt.contains$default(normalizedBase, "minimax", false, 2, (Object) null)) {
                    miniMaxVoiceProvider = new MiniMaxVoiceProvider(instance.getId(), custom != null ? custom : "https://api.minimax.io", apiKey);
                }
                return miniMaxVoiceProvider;
            case ShellService.START_INVALID_LINK /* 6 */:
                return new GeminiVoiceProvider(instance.getId(), custom == null ? "https://generativelanguage.googleapis.com/v1beta" : custom, apiKey);
            case ShellService.START_IN_USE_BY_OTHER /* 7 */:
            case ShellService.START_USER_NOT_ALLOWED /* 8 */:
            case 9:
            case MailOutbox.UNDO_SECONDS /* 10 */:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean supports(ProviderInstance instance, String apiKey) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return make(instance, apiKey) != null;
    }

    public final List<String> splitCompound(String value) {
        String str = value;
        if (str == null || str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = StringsKt.split$default(value, new char[]{';'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim(it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }
}
