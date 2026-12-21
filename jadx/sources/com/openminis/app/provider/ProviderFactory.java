package com.openminis.app.provider;

import android.content.Context;
import com.openminis.app.auth.CopilotDeviceFlow;
import com.openminis.app.auth.CopilotOAuthManager;
import com.openminis.app.auth.KimiOAuthManager;
import com.openminis.app.auth.OAuthManager;
import com.openminis.app.auth.OpenAIOAuthManager;
import com.openminis.app.auth.XAIOAuthManager;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.network.NetworkTagged;
import com.openminis.app.provider.anthropic.AnthropicProvider;
import com.openminis.app.provider.gemini.GeminiProvider;
import com.openminis.app.provider.openai.OpenAIProvider;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderFactory.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J@\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/provider/ProviderFactory;", UsageReportBuilder.UNKNOWN_MODEL, "<init>", "()V", "oneOffSessionId", UsageReportBuilder.UNKNOWN_MODEL, "create", "Lcom/openminis/app/provider/LLMProvider;", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "apiKey", "model", "Lcom/openminis/app/data/model/LLMModel;", "context", "Landroid/content/Context;", "sessionId", "overrides", "Lcom/openminis/app/data/model/ModelOverrides;", "app_githubDebug"}, k = TextAttributes.BOLD, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
public final class ProviderFactory {
    public static final int $stable = 0;
    public static final ProviderFactory INSTANCE = new ProviderFactory();

    /* JADX INFO: compiled from: ProviderFactory.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.anthropic.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 6;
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

    private ProviderFactory() {
    }

    public final String oneOffSessionId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ LLMProvider create$default(ProviderFactory providerFactory, ProviderInstance providerInstance, String str, LLMModel lLMModel, Context context, String str2, ModelOverrides modelOverrides, int i, Object obj) {
        Context context2;
        ModelOverrides modelOverrides2;
        if ((i & 8) == 0) {
            context2 = context;
        } else {
            context2 = null;
        }
        if ((i & 32) == 0) {
            modelOverrides2 = modelOverrides;
        } else {
            modelOverrides2 = null;
        }
        return providerFactory.create(providerInstance, str, lLMModel, context2, str2, modelOverrides2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.data.model.LLMError$InvalidApiKey */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:110:0x0270  */
    /* JADX WARN: Code duplicated, block: B:112:0x0275  */
    /* JADX WARN: Code duplicated, block: B:113:0x0279  */
    /* JADX WARN: Code duplicated, block: B:120:0x0288  */
    /* JADX WARN: Code duplicated, block: B:122:0x028b  */
    /* JADX WARN: Code duplicated, block: B:123:0x028d  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x018f  */
    public final LLMProvider create(ProviderInstance instance, String apiKey, LLMModel model, Context context, String sessionId, ModelOverrides overrides) throws NoWhenBranchMatchedException, LLMError.InvalidApiKey {
        Context context2;
        ModelOverrides modelOverrides;
        AnthropicProvider anthropicProvider;
        LLMProvider lLMProvider;
        GeminiProvider geminiProvider;
        String basePath;
        ModelOverrides modelOverrides2;
        String base;
        String str;
        boolean z;
        String effectiveKey;
        boolean z2;
        OpenAIProvider it;
        OAuthManager oAuthManagerForInstance;
        String str2;
        String effectiveKey2;
        OpenAIProvider it2;
        ModelOverrides modelOverrides3;
        OAuthManager oAuthManagerForInstance2;
        String str3;
        String effectiveKey3;
        OpenAIProvider openAIProvider;
        OAuthManager oAuthManagerForInstance3;
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        String basePath2 = instance.getEffectiveBaseURL();
        switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
            case TextAttributes.BOLD /* 1 */:
                context2 = context;
                modelOverrides = null;
                boolean isOAuth = instance.getCredentialType() == ProviderCredential.oauth;
                if (basePath2 != null) {
                    anthropicProvider = new AnthropicProvider(apiKey, model, basePath2, isOAuth, instance.getCustomUserAgent());
                } else {
                    anthropicProvider = new AnthropicProvider(apiKey, model, (String) null, isOAuth, (String) null, 20, (DefaultConstructorMarker) null);
                }
                AnthropicProvider anthropic = anthropicProvider;
                if (isOAuth) {
                    anthropic.setQuotaInstanceId(instance.getId());
                }
                lLMProvider = (LLMProvider) anthropic;
                break;
            case 2:
                context2 = context;
                modelOverrides = null;
                if (basePath2 != null) {
                    geminiProvider = new GeminiProvider(apiKey, model, basePath2);
                } else {
                    geminiProvider = new GeminiProvider(apiKey, model, (String) null, 4, (DefaultConstructorMarker) null);
                }
                lLMProvider = (LLMProvider) geminiProvider;
                break;
            case 3:
            case TextAttributes.ITALIC /* 4 */:
                context2 = context;
                String manualBearer = (context2 == null || instance.getCredentialType() != ProviderCredential.oauth || (oAuthManagerForInstance = OAuthManager.Companion.forInstance(context2, instance)) == null) ? null : oAuthManagerForInstance.loadManualBearerToken();
                if (instance.getCredentialType() != ProviderCredential.oauth) {
                    basePath = basePath2;
                    modelOverrides2 = null;
                    if (basePath == null) {
                        base = "https://api.openai.com/v1";
                    } else {
                        base = basePath;
                    }
                    str = manualBearer;
                    if (str != null || str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        effectiveKey = apiKey;
                    } else {
                        effectiveKey = manualBearer;
                    }
                    if (!instance.getUseResponsesAPI() || instance.getProviderType() == ProviderType.openAIResponses) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    modelOverrides = modelOverrides2;
                    it = new OpenAIProvider(effectiveKey, model, base, (Map) null, z2, instance.getCustomUserAgent(), instance.getAzureMode(), instance.getCustomBaseURL(), 8, (DefaultConstructorMarker) null);
                } else {
                    String str4 = manualBearer;
                    if (!(str4 == null || str4.length() == 0)) {
                        basePath = basePath2;
                        modelOverrides2 = null;
                    } else {
                        basePath = basePath2;
                        if (basePath != null || context2 == null) {
                            modelOverrides2 = null;
                        } else {
                            OpenAIOAuthManager oauthManager = new OpenAIOAuthManager(context2, instance.getId());
                            it = new OpenAIProvider(new ProviderFactory$create$provider$1(oauthManager, null), model, oauthManager.getAccountId());
                            it.setQuotaInstanceId(instance.getId());
                            modelOverrides = null;
                        }
                    }
                    if (basePath == null) {
                        base = "https://api.openai.com/v1";
                    } else {
                        base = basePath;
                    }
                    str = manualBearer;
                    if (str != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (z) {
                        effectiveKey = manualBearer;
                    } else {
                        effectiveKey = apiKey;
                    }
                    if (instance.getUseResponsesAPI()) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    modelOverrides = modelOverrides2;
                    it = new OpenAIProvider(effectiveKey, model, base, (Map) null, z2, instance.getCustomUserAgent(), instance.getAzureMode(), instance.getCustomBaseURL(), 8, (DefaultConstructorMarker) null);
                }
                lLMProvider = (LLMProvider) it;
                break;
            case 5:
                lLMProvider = (LLMProvider) new OpenAIProvider(apiKey, model, "https://openrouter.ai/api/v1", MapsKt.mapOf(new Pair[]{TuplesKt.to("HTTP-Referer", "https://github.com/OpenMinis/OpenMinis"), TuplesKt.to("X-Title", "OmegaBot")}), false, (String) null, false, (String) null, 240, (DefaultConstructorMarker) null);
                context2 = context;
                modelOverrides = null;
                break;
            case 6:
                String base2 = basePath2 == null ? "https://api.x.ai/v1" : basePath2;
                String strLoadManualBearerToken = (context == null || instance.getCredentialType() != ProviderCredential.oauth || (oAuthManagerForInstance2 = OAuthManager.Companion.forInstance(context, instance)) == null) ? null : oAuthManagerForInstance2.loadManualBearerToken();
                String manualBearer2 = strLoadManualBearerToken;
                if (instance.getCredentialType() == ProviderCredential.oauth) {
                    String str5 = manualBearer2;
                    if ((str5 == null || str5.length() == 0) && context != null) {
                        it2 = OpenAIProvider.Companion.oauthOpenAICompat$default(OpenAIProvider.Companion, new ProviderFactory$create$provider$3(new XAIOAuthManager(context, instance.getId()), null), model, base2, (Map) null, 8, (Object) null);
                        it2.setSupportsPriorityProcessing(true);
                        modelOverrides3 = null;
                    } else {
                        str2 = manualBearer2;
                        if (str2 != null || str2.length() == 0) {
                            effectiveKey2 = apiKey;
                        } else {
                            effectiveKey2 = manualBearer2;
                        }
                        modelOverrides3 = null;
                        it2 = new OpenAIProvider(effectiveKey2, model, base2, (Map) null, false, (String) null, false, (String) null, 248, (DefaultConstructorMarker) null);
                        it2.setSupportsPriorityProcessing(true);
                    }
                } else {
                    str2 = manualBearer2;
                    if (str2 != null || str2.length() == 0) {
                        effectiveKey2 = manualBearer2;
                    } else {
                        effectiveKey2 = apiKey;
                    }
                    modelOverrides3 = null;
                    it2 = new OpenAIProvider(effectiveKey2, model, base2, (Map) null, false, (String) null, false, (String) null, 248, (DefaultConstructorMarker) null);
                    it2.setSupportsPriorityProcessing(true);
                }
                lLMProvider = (LLMProvider) it2;
                modelOverrides = modelOverrides3;
                context2 = context;
                break;
            case 7:
                String base3 = basePath2 == null ? "https://api.kimi.com/coding/v1" : basePath2;
                String strLoadManualBearerToken2 = (context == null || instance.getCredentialType() != ProviderCredential.oauth || (oAuthManagerForInstance3 = OAuthManager.Companion.forInstance(context, instance)) == null) ? null : oAuthManagerForInstance3.loadManualBearerToken();
                String manualBearer3 = strLoadManualBearerToken2;
                if (instance.getCredentialType() == ProviderCredential.oauth) {
                    String str6 = manualBearer3;
                    if ((str6 == null || str6.length() == 0) && context != null) {
                        openAIProvider = OpenAIProvider.Companion.oauthOpenAICompat$default(OpenAIProvider.Companion, new ProviderFactory$create$provider$6(new KimiOAuthManager(context, instance.getId()), null), model, base3, (Map) null, 8, (Object) null);
                    } else {
                        str3 = manualBearer3;
                        if (str3 != null || str3.length() == 0) {
                            effectiveKey3 = apiKey;
                        } else {
                            effectiveKey3 = manualBearer3;
                        }
                        openAIProvider = new OpenAIProvider(effectiveKey3, model, base3, (Map) null, false, (String) null, false, (String) null, 248, (DefaultConstructorMarker) null);
                    }
                } else {
                    str3 = manualBearer3;
                    if (str3 != null || str3.length() == 0) {
                        effectiveKey3 = manualBearer3;
                    } else {
                        effectiveKey3 = apiKey;
                    }
                    openAIProvider = new OpenAIProvider(effectiveKey3, model, base3, (Map) null, false, (String) null, false, (String) null, 248, (DefaultConstructorMarker) null);
                }
                lLMProvider = (LLMProvider) openAIProvider;
                modelOverrides = null;
                context2 = context;
                break;
            case 8:
                if (context == null) {
                    throw new LLMError.InvalidApiKey((String) null, 1, (DefaultConstructorMarker) null);
                }
                OpenAIProvider p = OpenAIProvider.Companion.oauthOpenAICompat(new ProviderFactory$create$provider$7(new CopilotOAuthManager(context, instance.getId()), null), model, basePath2 == null ? "https://api.githubcopilot.com" : basePath2, CopilotDeviceFlow.INSTANCE.staticChatHeaders());
                p.setPerRequestHeaders(new Function1() { // from class: com.openminis.app.provider.ProviderFactory$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProviderFactory.create$lambda$4$lambda$3((JSONObject) obj);
                    }
                });
                lLMProvider = (LLMProvider) p;
                context2 = context;
                modelOverrides = null;
                break;
                break;
            case 9:
            case 10:
                throw new LLMError.InvalidApiKey((String) null, 1, (DefaultConstructorMarker) null);
            default:
                throw new NoWhenBranchMatchedException();
        }
        LLMProvider provider = lLMProvider;
        ModelOverrides modelOverrides4 = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : modelOverrides;
        if (modelOverrides4 != null) {
            modelOverrides4.setThinkingRuleInstanceId(instance.getId());
        }
        ModelOverrides modelOverrides5 = provider instanceof NetworkTagged ? (NetworkTagged) provider : modelOverrides;
        if (modelOverrides5 != null) {
            modelOverrides5.setNetTag(NetworkRuntime.INSTANCE.providerTag(instance.getId()));
        }
        if (context2 != null) {
            ModelOverrides modelOverrides6 = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : modelOverrides;
            if (modelOverrides6 != null) {
                modelOverrides6.setResponseIdleTimeoutSec(ResponseIdleTimeoutSetting.INSTANCE.seconds(context2, instance.getId()));
            }
        }
        ModelOverrides modelOverrides7 = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : modelOverrides;
        if (modelOverrides7 != null) {
            modelOverrides7.setSessionId(sessionId);
        }
        ModelOverrides modelOverrides8 = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : modelOverrides;
        if (modelOverrides8 != null) {
            modelOverrides8.setModelOverrides((overrides == null || overrides.isEmpty()) ? modelOverrides : overrides);
        }
        return provider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map create$lambda$4$lambda$3(JSONObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return CopilotDeviceFlow.INSTANCE.perRequestHeaders(body);
    }
}
