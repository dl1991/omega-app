package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import coil.util.Utils;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.Verifier;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.LLMMediaAttachment;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.LLMUsage;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.ModelUseManager;
import com.openminis.app.provider.JsonExtKt;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.ProviderFactory;
import com.openminis.app.provider.openai.OpenAIProvider;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0081\u00012\u00020\u0001:\t{|}~\u007f\u0080\u0001\u0081\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J*\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0012J$\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00122\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0002J\u0012\u0010 \u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J(\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J,\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"0+2\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0002J*\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120+2\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0002J\u0012\u0010-\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002JT\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u00122\f\u00105\u001a\b\u0012\u0004\u0012\u0002060%2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0018\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020'H\u0002J\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0012H\u0002Jr\u0010B\u001a\u0004\u0018\u00010\t2\u0006\u00100\u001a\u0002012\u0006\u0010C\u001a\u00020D2\u0006\u0010\u0014\u001a\u00020E2\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0%2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I0%2\b\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u0010J\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fH\u0002J4\u0010L\u001a\u00020M2\u0006\u00102\u001a\u0002032\u0006\u0010N\u001a\u00020\u00122\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I0%2\u0006\u0010O\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010PJ<\u0010Q\u001a\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u0010R\u001a\u00020M2\b\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u0010J\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010U\u001a\u00020VH\u0002J*\u0010W\u001a\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u0010X\u001a\u00020\u00122\b\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u0010Y\u001a\u00020\u0012H\u0002J\u001c\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010\\\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\"\u0010]\u001a\u00020;2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010_\u001a\u00020[2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010`\u001a\u00020\u00122\u0006\u00100\u001a\u000201H\u0002J\u0010\u0010a\u001a\u00020@2\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0010\u0010c\u001a\u00020@2\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0010\u0010d\u001a\u00020@2\u0006\u0010b\u001a\u00020\u0012H\u0002J\u0010\u0010e\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u0012H\u0002J\u001e\u0010g\u001a\u0004\u0018\u0001012\u0006\u0010h\u001a\u00020\u00122\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010j\u001a\u00020\u00122\u0006\u00100\u001a\u000201H\u0002J\u0010\u0010k\u001a\u00020'2\u0006\u00100\u001a\u000201H\u0002J\u0018\u0010l\u001a\u00020@2\u0006\u00100\u001a\u0002012\u0006\u0010m\u001a\u00020\u0012H\u0002J\u0012\u0010n\u001a\u0004\u0018\u00010\u00122\u0006\u0010\\\u001a\u00020\u0012H\u0002J\u0016\u0010o\u001a\b\u0012\u0004\u0012\u00020G0%2\u0006\u0010X\u001a\u00020\u0012H\u0002J\u0016\u0010p\u001a\b\u0012\u0004\u0012\u00020G0%2\u0006\u0010q\u001a\u00020VH\u0002J\u0010\u0010r\u001a\u00020I2\u0006\u0010s\u001a\u00020\u0012H\u0002J\u0010\u0010t\u001a\u00020\u00122\u0006\u0010u\u001a\u00020\u0012H\u0002J(\u0010v\u001a\u0002062\u0006\u0010w\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u00122\u000e\b\u0002\u0010y\u001a\b\u0012\u0004\u0012\u00020z0%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "cmdList", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "cmdSearch", "runForTool", "sessionId", "", "model", "provider", "inputJson", "cmdRun", "inputOverride", "parseImageGenConfig", "Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ImageGenConfig;", "imageReservedKeys", "", "parseImagePassthrough", "Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ImagePassthrough;", "warnings", "", "jsonTypeName", "v", "", "attachCallFeedback", "result", "", "extras", "Lorg/json/JSONObject;", "parsePassthroughEnvelope", "Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$PassthroughSpec;", "parseChatExtraBody", "", "parseExtraHeaders", "parseCustomEndpointPath", "performRawPassthrough", "spec", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "openAI", "Lcom/openminis/app/provider/openai/OpenAIProvider;", "systemPrompt", "messages", "Lcom/openminis/app/data/model/LLMMessage;", "maxTokens", "", "outputPath", "inlineTextIfPossible", "", "data", "", "out", "looksLikeEndpointMissing", "", "message", "tryImageGenerationRoute", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "Lcom/openminis/app/provider/LLMProvider;", "fallbackPromptMessages", "Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ParsedMessage;", "inputImages", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "outputExt", "callWarnings", "genOrEdit", "Lcom/openminis/app/data/model/LLMResponse;", PageDialog.PROMPT, "cfg", "(Lcom/openminis/app/provider/openai/OpenAIProvider;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ImageGenConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeImageResult", "response", "endpointUsed", "markdownFor", "files", "Lorg/json/JSONArray;", "noMediaResult", "text", "endpoint", "sessionScopedHostFile", "Ljava/io/File;", "linuxPath", "logModelUseWrite", "responsePath", "hostFile", "imageParamHint", "isImageExt", "ext", "isAudioExt", "isVideoExt", "mimeToExt", "mime", "resolveEntry", "idOrName", "providerFilter", "providerInstanceLabel", "entryDict", "matchesModality", "filter", "readLinuxPath", "parseMessages", "parseMessageArray", "arr", "resolveImageUrl", ImagesContract.URL, "imageMimeForExtension", "path", "textMessage", InterfacesKt.DESCRIBED_ROLE, "content", "audios", "Lcom/openminis/app/data/model/LLMMessage$AudioPart;", "ImageGenConfig", "ImagePassthrough", "PassthroughSpec", "ParsedMessage", "ImageInputError", "AudioInputError", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelUseOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "omega-model-use — list, search, and invoke LLM models\n\nUsage:\n  omega-model-use list [--provider <name>] [--modality <mod>]\n  omega-model-use search <query> [--provider <name>] [--modality <mod>]\n  omega-model-use run --model <id_or_name> [--provider <label_or_id>]\n                      [--input <path>] [--output <path>]\n                      [--system <text>] [--system-file <path>]\n                      [--max-tokens N] [--temperature F]\n\nRun model selection:\n  --model accepts: model_id, display name, entry_id (UUID), OR the qualified\n  form `<instance_label>/<model_id>` (e.g. `deepseek/deepseek-v4-flash`) to\n  disambiguate when the same model_id is configured under multiple providers.\n  Equivalently, pass `--model <model_id> --provider <instance_label>`.\n\nInput format (OpenAI Chat Completions JSON — the ONLY input format):\n  Standard fields (messages, system, temperature, max_tokens,\n  generation_config) are AUTOMATICALLY CONVERTED to whatever the selected\n  model's provider expects on the wire. Do NOT hand-write provider-native\n  bodies as the primary input.\n\n  AUDIO INPUT (audio_input models, e.g. gpt-4o-audio / Qwen-Audio):\n    Add an input_audio content block to a user message (official OpenAI\n    shape; forwarded verbatim on both the Chat Completions and Responses\n    API paths). The model MUST declare the audio_input modality (see\n    `list --modality audio`), otherwise the call fails with an explicit\n    modality error.\n    {\"messages\":[{\"role\":\"user\",\"content\":[\n       {\"type\":\"text\",\"text\":\"Transcribe this audio\"},\n       {\"type\":\"input_audio\",\"input_audio\":{\"data\":\"<base64>\",\n        \"format\":\"wav\"}}]}]}\n    NOTE: dedicated STT transcription endpoints (POST\n    /v1/audio/transcriptions on speaches / faster-whisper / whisper.cpp\n    servers) require multipart/form-data uploads, which this tool does\n    NOT support yet — passthrough mode sends JSON bodies only (known\n    limitation). For speech-to-text today, use a chat-protocol audio\n    model as above.\n\n  Standard-mode extras (OpenAI-compatible providers, all endpoints):\n    extra_body     object — merged VERBATIM into the final request body\n                   (your keys win; `model` stays locked). Use for provider\n                   fields our schema doesn't model, e.g. OpenRouter web\n                   search: {\"extra_body\":{\"plugins\":[{\"id\":\"web\"}]}} — these\n                   are NOT converted.\n    extra_headers  string map — added to request headers; same-name REPLACES\n                   the default (incl. auth headers).\n    endpoint       \"/abs/path\" starting with \"/\" replaces the ENTIRE path on\n                   the provider's own base URL host (credentials never leave\n                   the host); body is still auto-converted, response parsed.\n\nPassthrough mode (raw escape hatch; response is NOT parsed):\n  For endpoints/formats our schema doesn't model (video gen, TTS,\n  provider-native APIs), add a top-level \"passthrough\" object:\n    {\"passthrough\": {\n       \"endpoint\": \"/v1/audio/speech\",  // \"/abs/path\" replaces the whole\n                                         // path on the provider base host;\n                                         // omit = chat path\n       \"method\":  \"POST\",               // default POST\n       \"headers\": {\"X-Custom\": \"1\"},    // same-name REPLACES defaults\n       \"body\":    {\"input\": \"hi\", \"voice\": \"alloy\"},\n       \"body_mode\": \"replace\"           // replace = body IS the whole request\n                                        // body; merge (default) = layered\n                                        // over the converted OpenAI baseline,\n                                        // model locked\n    }}\n  Passthrough values are sent VERBATIM (no conversion). The response is\n  returned RAW: full bytes to --output (required for binary), or inline text\n  up to 64KB; the result reports http_status, content_type, bytes and the\n  fully-assembled endpoint_url. OpenAI-compatible providers only for now.\n\nImage generation fields (only for image_output models):\n  Pass image params either at the top level OR under \"generation_config\".\n  Top level matches OpenAI /v1/images/generations and takes precedence.\n\n  OpenAI-style (DALL-E / gpt-image-1 etc.):\n    n         integer, number of images (default 1)\n    size      \"1024x1024\" | \"1792x1024\" | \"1024x1792\" | etc.\n    quality   \"standard\" | \"hd\"\n    prompt    string (overrides last user message)\n\n  Gemini-style (Imagen / gemini-2.5-flash-image etc.) — under generation_config:\n    aspect_ratio       \"1:1\" | \"16:9\" | \"9:16\" | \"4:3\" | \"3:4\"\n    image_size         \"512px\" | \"1K\" | \"2K\" | \"4K\"\n    number_of_images   1-4\n    person_generation  \"DONT_ALLOW\" | \"ALLOW_ADULT\"\n  Unknown providers silently ignore unsupported fields.\n\n  Example (OpenAI):\n    {\"prompt\":\"a red panda astronaut\",\"size\":\"1792x1024\",\"quality\":\"hd\",\"n\":1}\n  Example (Gemini):\n    {\"messages\":[{\"role\":\"user\",\"content\":\"a red panda astronaut\"}],\n     \"generation_config\":{\"aspect_ratio\":\"16:9\",\"image_size\":\"2K\"}}\n\nExamples:\n  omega-model-use list\n  omega-model-use list --modality image_input\n  omega-model-use search gemini\n  omega-model-use run --model claude-sonnet-4-6 --input /var/minis/workspace/prompt.json\n  omega-model-use run --model deepseek/deepseek-v4-flash --input msgs.json   # qualified form\n  omega-model-use run --model deepseek-v4-flash --provider deepseek --input msgs.json   # equivalent\n  echo 'What is 2+2?' | omega-model-use run --model gpt-4o\n  omega-model-use run --model gemini-2.5-flash --system 'You are a poet' \\\n                      --input msgs.json --output /var/minis/workspace/out.txt\n";
    private static final String NO_MODELS_HINT = "No models available. The user adds a provider and its models in OmegaBot: 我的 › 模型与服务商 — give them the link [去配置](minis://settings/providers). Do not invent model names.";
    private static final String TAG = "ModelUseOffload";
    private static final String USAGE_HINT = "To invoke a model, pass `--model <model_id>` to `omega-model-use run`. If multiple providers expose the same `model_id`, disambiguate either with `--model <instance_label>/<model_id>` (e.g. `--model deepseek/deepseek-v4-flash`) or with `--model <model_id> --provider <instance_label>` (e.g. `--model deepseek-v4-flash --provider deepseek`). The opaque `entry_id` (UUID) is also accepted. Capabilities by modality (run without --model, or inspect a model's `hint` field, for the exact JSON shape): text generation, image generation, image-to-image, image editing, audio (TTS/STT), embeddings. Topics/params you can pass per call: messages, generation_config (size/quality/n/aspect_ratio/image_size), image_endpoint, and — for OpenAI-compatible image models — PASSTHROUGH via `extra_body`, `extra_headers`, `endpoint_path`, or any unknown top-level field (forwarded verbatim; enables provider-specific params like Seedream image-to-image). Read the target model's `hint` for concrete examples.";
    private final Context context;
    private final Set<String> imageReservedKeys;
    private final ProviderRepository providerRepository;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.gemini.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.anthropic.ordinal()] = 5;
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

    public ModelUseOffloadHandler(Context context, ProviderRepository providerRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        this.context = context;
        this.providerRepository = providerRepository;
        this.imageReservedKeys = SetsKt.setOf((Object[]) new String[]{"messages", "model", "chat_model", PageDialog.PROMPT, "n", "number_of_images", "size", "image_size", "quality", "generation_config", "endpoint", "image_endpoint", "endpoint_path", "extra_body", "extra_headers", "stream", "temperature", "max_tokens"});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0046  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.openminis.app.sandbox.NativeOffloadResult] */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        int nativeOffloadResult = 1;
        OffloadArgs offloadArgs = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (offloadArgs.hasFlag("h", "help") || offloadArgs.getPositional().isEmpty()) {
            return new NativeOffloadResult(offloadArgs.getPositional().isEmpty() ? 2 : 0, HELP);
        }
        try {
            String str = offloadArgs.getPositional().get(0);
            switch (str.hashCode()) {
                case -906336856:
                    if (str.equals("search")) {
                        nativeOffloadResult = cmdSearch(offloadArgs);
                    } else {
                        nativeOffloadResult = new NativeOffloadResult(2, "omega-model-use: unknown subcommand '" + str + "'\nomega-model-use — list, search, and invoke LLM models\n\nUsage:\n  omega-model-use list [--provider <name>] [--modality <mod>]\n  omega-model-use search <query> [--provider <name>] [--modality <mod>]\n  omega-model-use run --model <id_or_name> [--provider <label_or_id>]\n                      [--input <path>] [--output <path>]\n                      [--system <text>] [--system-file <path>]\n                      [--max-tokens N] [--temperature F]\n\nRun model selection:\n  --model accepts: model_id, display name, entry_id (UUID), OR the qualified\n  form `<instance_label>/<model_id>` (e.g. `deepseek/deepseek-v4-flash`) to\n  disambiguate when the same model_id is configured under multiple providers.\n  Equivalently, pass `--model <model_id> --provider <instance_label>`.\n\nInput format (OpenAI Chat Completions JSON — the ONLY input format):\n  Standard fields (messages, system, temperature, max_tokens,\n  generation_config) are AUTOMATICALLY CONVERTED to whatever the selected\n  model's provider expects on the wire. Do NOT hand-write provider-native\n  bodies as the primary input.\n\n  AUDIO INPUT (audio_input models, e.g. gpt-4o-audio / Qwen-Audio):\n    Add an input_audio content block to a user message (official OpenAI\n    shape; forwarded verbatim on both the Chat Completions and Responses\n    API paths). The model MUST declare the audio_input modality (see\n    `list --modality audio`), otherwise the call fails with an explicit\n    modality error.\n    {\"messages\":[{\"role\":\"user\",\"content\":[\n       {\"type\":\"text\",\"text\":\"Transcribe this audio\"},\n       {\"type\":\"input_audio\",\"input_audio\":{\"data\":\"<base64>\",\n        \"format\":\"wav\"}}]}]}\n    NOTE: dedicated STT transcription endpoints (POST\n    /v1/audio/transcriptions on speaches / faster-whisper / whisper.cpp\n    servers) require multipart/form-data uploads, which this tool does\n    NOT support yet — passthrough mode sends JSON bodies only (known\n    limitation). For speech-to-text today, use a chat-protocol audio\n    model as above.\n\n  Standard-mode extras (OpenAI-compatible providers, all endpoints):\n    extra_body     object — merged VERBATIM into the final request body\n                   (your keys win; `model` stays locked). Use for provider\n                   fields our schema doesn't model, e.g. OpenRouter web\n                   search: {\"extra_body\":{\"plugins\":[{\"id\":\"web\"}]}} — these\n                   are NOT converted.\n    extra_headers  string map — added to request headers; same-name REPLACES\n                   the default (incl. auth headers).\n    endpoint       \"/abs/path\" starting with \"/\" replaces the ENTIRE path on\n                   the provider's own base URL host (credentials never leave\n                   the host); body is still auto-converted, response parsed.\n\nPassthrough mode (raw escape hatch; response is NOT parsed):\n  For endpoints/formats our schema doesn't model (video gen, TTS,\n  provider-native APIs), add a top-level \"passthrough\" object:\n    {\"passthrough\": {\n       \"endpoint\": \"/v1/audio/speech\",  // \"/abs/path\" replaces the whole\n                                         // path on the provider base host;\n                                         // omit = chat path\n       \"method\":  \"POST\",               // default POST\n       \"headers\": {\"X-Custom\": \"1\"},    // same-name REPLACES defaults\n       \"body\":    {\"input\": \"hi\", \"voice\": \"alloy\"},\n       \"body_mode\": \"replace\"           // replace = body IS the whole request\n                                        // body; merge (default) = layered\n                                        // over the converted OpenAI baseline,\n                                        // model locked\n    }}\n  Passthrough values are sent VERBATIM (no conversion). The response is\n  returned RAW: full bytes to --output (required for binary), or inline text\n  up to 64KB; the result reports http_status, content_type, bytes and the\n  fully-assembled endpoint_url. OpenAI-compatible providers only for now.\n\nImage generation fields (only for image_output models):\n  Pass image params either at the top level OR under \"generation_config\".\n  Top level matches OpenAI /v1/images/generations and takes precedence.\n\n  OpenAI-style (DALL-E / gpt-image-1 etc.):\n    n         integer, number of images (default 1)\n    size      \"1024x1024\" | \"1792x1024\" | \"1024x1792\" | etc.\n    quality   \"standard\" | \"hd\"\n    prompt    string (overrides last user message)\n\n  Gemini-style (Imagen / gemini-2.5-flash-image etc.) — under generation_config:\n    aspect_ratio       \"1:1\" | \"16:9\" | \"9:16\" | \"4:3\" | \"3:4\"\n    image_size         \"512px\" | \"1K\" | \"2K\" | \"4K\"\n    number_of_images   1-4\n    person_generation  \"DONT_ALLOW\" | \"ALLOW_ADULT\"\n  Unknown providers silently ignore unsupported fields.\n\n  Example (OpenAI):\n    {\"prompt\":\"a red panda astronaut\",\"size\":\"1792x1024\",\"quality\":\"hd\",\"n\":1}\n  Example (Gemini):\n    {\"messages\":[{\"role\":\"user\",\"content\":\"a red panda astronaut\"}],\n     \"generation_config\":{\"aspect_ratio\":\"16:9\",\"image_size\":\"2K\"}}\n\nExamples:\n  omega-model-use list\n  omega-model-use list --modality image_input\n  omega-model-use search gemini\n  omega-model-use run --model claude-sonnet-4-6 --input /var/minis/workspace/prompt.json\n  omega-model-use run --model deepseek/deepseek-v4-flash --input msgs.json   # qualified form\n  omega-model-use run --model deepseek-v4-flash --provider deepseek --input msgs.json   # equivalent\n  echo 'What is 2+2?' | omega-model-use run --model gpt-4o\n  omega-model-use run --model gemini-2.5-flash --system 'You are a poet' \\\n                      --input msgs.json --output /var/minis/workspace/out.txt\n");
                    }
                    break;
                case 113291:
                    if (str.equals("run")) {
                        nativeOffloadResult = cmdRun$default(this, offloadArgs, request, null, 4, null);
                    } else {
                        nativeOffloadResult = new NativeOffloadResult(2, "omega-model-use: unknown subcommand '" + str + "'\nomega-model-use — list, search, and invoke LLM models\n\nUsage:\n  omega-model-use list [--provider <name>] [--modality <mod>]\n  omega-model-use search <query> [--provider <name>] [--modality <mod>]\n  omega-model-use run --model <id_or_name> [--provider <label_or_id>]\n                      [--input <path>] [--output <path>]\n                      [--system <text>] [--system-file <path>]\n                      [--max-tokens N] [--temperature F]\n\nRun model selection:\n  --model accepts: model_id, display name, entry_id (UUID), OR the qualified\n  form `<instance_label>/<model_id>` (e.g. `deepseek/deepseek-v4-flash`) to\n  disambiguate when the same model_id is configured under multiple providers.\n  Equivalently, pass `--model <model_id> --provider <instance_label>`.\n\nInput format (OpenAI Chat Completions JSON — the ONLY input format):\n  Standard fields (messages, system, temperature, max_tokens,\n  generation_config) are AUTOMATICALLY CONVERTED to whatever the selected\n  model's provider expects on the wire. Do NOT hand-write provider-native\n  bodies as the primary input.\n\n  AUDIO INPUT (audio_input models, e.g. gpt-4o-audio / Qwen-Audio):\n    Add an input_audio content block to a user message (official OpenAI\n    shape; forwarded verbatim on both the Chat Completions and Responses\n    API paths). The model MUST declare the audio_input modality (see\n    `list --modality audio`), otherwise the call fails with an explicit\n    modality error.\n    {\"messages\":[{\"role\":\"user\",\"content\":[\n       {\"type\":\"text\",\"text\":\"Transcribe this audio\"},\n       {\"type\":\"input_audio\",\"input_audio\":{\"data\":\"<base64>\",\n        \"format\":\"wav\"}}]}]}\n    NOTE: dedicated STT transcription endpoints (POST\n    /v1/audio/transcriptions on speaches / faster-whisper / whisper.cpp\n    servers) require multipart/form-data uploads, which this tool does\n    NOT support yet — passthrough mode sends JSON bodies only (known\n    limitation). For speech-to-text today, use a chat-protocol audio\n    model as above.\n\n  Standard-mode extras (OpenAI-compatible providers, all endpoints):\n    extra_body     object — merged VERBATIM into the final request body\n                   (your keys win; `model` stays locked). Use for provider\n                   fields our schema doesn't model, e.g. OpenRouter web\n                   search: {\"extra_body\":{\"plugins\":[{\"id\":\"web\"}]}} — these\n                   are NOT converted.\n    extra_headers  string map — added to request headers; same-name REPLACES\n                   the default (incl. auth headers).\n    endpoint       \"/abs/path\" starting with \"/\" replaces the ENTIRE path on\n                   the provider's own base URL host (credentials never leave\n                   the host); body is still auto-converted, response parsed.\n\nPassthrough mode (raw escape hatch; response is NOT parsed):\n  For endpoints/formats our schema doesn't model (video gen, TTS,\n  provider-native APIs), add a top-level \"passthrough\" object:\n    {\"passthrough\": {\n       \"endpoint\": \"/v1/audio/speech\",  // \"/abs/path\" replaces the whole\n                                         // path on the provider base host;\n                                         // omit = chat path\n       \"method\":  \"POST\",               // default POST\n       \"headers\": {\"X-Custom\": \"1\"},    // same-name REPLACES defaults\n       \"body\":    {\"input\": \"hi\", \"voice\": \"alloy\"},\n       \"body_mode\": \"replace\"           // replace = body IS the whole request\n                                        // body; merge (default) = layered\n                                        // over the converted OpenAI baseline,\n                                        // model locked\n    }}\n  Passthrough values are sent VERBATIM (no conversion). The response is\n  returned RAW: full bytes to --output (required for binary), or inline text\n  up to 64KB; the result reports http_status, content_type, bytes and the\n  fully-assembled endpoint_url. OpenAI-compatible providers only for now.\n\nImage generation fields (only for image_output models):\n  Pass image params either at the top level OR under \"generation_config\".\n  Top level matches OpenAI /v1/images/generations and takes precedence.\n\n  OpenAI-style (DALL-E / gpt-image-1 etc.):\n    n         integer, number of images (default 1)\n    size      \"1024x1024\" | \"1792x1024\" | \"1024x1792\" | etc.\n    quality   \"standard\" | \"hd\"\n    prompt    string (overrides last user message)\n\n  Gemini-style (Imagen / gemini-2.5-flash-image etc.) — under generation_config:\n    aspect_ratio       \"1:1\" | \"16:9\" | \"9:16\" | \"4:3\" | \"3:4\"\n    image_size         \"512px\" | \"1K\" | \"2K\" | \"4K\"\n    number_of_images   1-4\n    person_generation  \"DONT_ALLOW\" | \"ALLOW_ADULT\"\n  Unknown providers silently ignore unsupported fields.\n\n  Example (OpenAI):\n    {\"prompt\":\"a red panda astronaut\",\"size\":\"1792x1024\",\"quality\":\"hd\",\"n\":1}\n  Example (Gemini):\n    {\"messages\":[{\"role\":\"user\",\"content\":\"a red panda astronaut\"}],\n     \"generation_config\":{\"aspect_ratio\":\"16:9\",\"image_size\":\"2K\"}}\n\nExamples:\n  omega-model-use list\n  omega-model-use list --modality image_input\n  omega-model-use search gemini\n  omega-model-use run --model claude-sonnet-4-6 --input /var/minis/workspace/prompt.json\n  omega-model-use run --model deepseek/deepseek-v4-flash --input msgs.json   # qualified form\n  omega-model-use run --model deepseek-v4-flash --provider deepseek --input msgs.json   # equivalent\n  echo 'What is 2+2?' | omega-model-use run --model gpt-4o\n  omega-model-use run --model gemini-2.5-flash --system 'You are a poet' \\\n                      --input msgs.json --output /var/minis/workspace/out.txt\n");
                    }
                    break;
                case 3322014:
                    if (str.equals("list")) {
                        nativeOffloadResult = cmdList(offloadArgs);
                    } else {
                        nativeOffloadResult = new NativeOffloadResult(2, "omega-model-use: unknown subcommand '" + str + "'\nomega-model-use — list, search, and invoke LLM models\n\nUsage:\n  omega-model-use list [--provider <name>] [--modality <mod>]\n  omega-model-use search <query> [--provider <name>] [--modality <mod>]\n  omega-model-use run --model <id_or_name> [--provider <label_or_id>]\n                      [--input <path>] [--output <path>]\n                      [--system <text>] [--system-file <path>]\n                      [--max-tokens N] [--temperature F]\n\nRun model selection:\n  --model accepts: model_id, display name, entry_id (UUID), OR the qualified\n  form `<instance_label>/<model_id>` (e.g. `deepseek/deepseek-v4-flash`) to\n  disambiguate when the same model_id is configured under multiple providers.\n  Equivalently, pass `--model <model_id> --provider <instance_label>`.\n\nInput format (OpenAI Chat Completions JSON — the ONLY input format):\n  Standard fields (messages, system, temperature, max_tokens,\n  generation_config) are AUTOMATICALLY CONVERTED to whatever the selected\n  model's provider expects on the wire. Do NOT hand-write provider-native\n  bodies as the primary input.\n\n  AUDIO INPUT (audio_input models, e.g. gpt-4o-audio / Qwen-Audio):\n    Add an input_audio content block to a user message (official OpenAI\n    shape; forwarded verbatim on both the Chat Completions and Responses\n    API paths). The model MUST declare the audio_input modality (see\n    `list --modality audio`), otherwise the call fails with an explicit\n    modality error.\n    {\"messages\":[{\"role\":\"user\",\"content\":[\n       {\"type\":\"text\",\"text\":\"Transcribe this audio\"},\n       {\"type\":\"input_audio\",\"input_audio\":{\"data\":\"<base64>\",\n        \"format\":\"wav\"}}]}]}\n    NOTE: dedicated STT transcription endpoints (POST\n    /v1/audio/transcriptions on speaches / faster-whisper / whisper.cpp\n    servers) require multipart/form-data uploads, which this tool does\n    NOT support yet — passthrough mode sends JSON bodies only (known\n    limitation). For speech-to-text today, use a chat-protocol audio\n    model as above.\n\n  Standard-mode extras (OpenAI-compatible providers, all endpoints):\n    extra_body     object — merged VERBATIM into the final request body\n                   (your keys win; `model` stays locked). Use for provider\n                   fields our schema doesn't model, e.g. OpenRouter web\n                   search: {\"extra_body\":{\"plugins\":[{\"id\":\"web\"}]}} — these\n                   are NOT converted.\n    extra_headers  string map — added to request headers; same-name REPLACES\n                   the default (incl. auth headers).\n    endpoint       \"/abs/path\" starting with \"/\" replaces the ENTIRE path on\n                   the provider's own base URL host (credentials never leave\n                   the host); body is still auto-converted, response parsed.\n\nPassthrough mode (raw escape hatch; response is NOT parsed):\n  For endpoints/formats our schema doesn't model (video gen, TTS,\n  provider-native APIs), add a top-level \"passthrough\" object:\n    {\"passthrough\": {\n       \"endpoint\": \"/v1/audio/speech\",  // \"/abs/path\" replaces the whole\n                                         // path on the provider base host;\n                                         // omit = chat path\n       \"method\":  \"POST\",               // default POST\n       \"headers\": {\"X-Custom\": \"1\"},    // same-name REPLACES defaults\n       \"body\":    {\"input\": \"hi\", \"voice\": \"alloy\"},\n       \"body_mode\": \"replace\"           // replace = body IS the whole request\n                                        // body; merge (default) = layered\n                                        // over the converted OpenAI baseline,\n                                        // model locked\n    }}\n  Passthrough values are sent VERBATIM (no conversion). The response is\n  returned RAW: full bytes to --output (required for binary), or inline text\n  up to 64KB; the result reports http_status, content_type, bytes and the\n  fully-assembled endpoint_url. OpenAI-compatible providers only for now.\n\nImage generation fields (only for image_output models):\n  Pass image params either at the top level OR under \"generation_config\".\n  Top level matches OpenAI /v1/images/generations and takes precedence.\n\n  OpenAI-style (DALL-E / gpt-image-1 etc.):\n    n         integer, number of images (default 1)\n    size      \"1024x1024\" | \"1792x1024\" | \"1024x1792\" | etc.\n    quality   \"standard\" | \"hd\"\n    prompt    string (overrides last user message)\n\n  Gemini-style (Imagen / gemini-2.5-flash-image etc.) — under generation_config:\n    aspect_ratio       \"1:1\" | \"16:9\" | \"9:16\" | \"4:3\" | \"3:4\"\n    image_size         \"512px\" | \"1K\" | \"2K\" | \"4K\"\n    number_of_images   1-4\n    person_generation  \"DONT_ALLOW\" | \"ALLOW_ADULT\"\n  Unknown providers silently ignore unsupported fields.\n\n  Example (OpenAI):\n    {\"prompt\":\"a red panda astronaut\",\"size\":\"1792x1024\",\"quality\":\"hd\",\"n\":1}\n  Example (Gemini):\n    {\"messages\":[{\"role\":\"user\",\"content\":\"a red panda astronaut\"}],\n     \"generation_config\":{\"aspect_ratio\":\"16:9\",\"image_size\":\"2K\"}}\n\nExamples:\n  omega-model-use list\n  omega-model-use list --modality image_input\n  omega-model-use search gemini\n  omega-model-use run --model claude-sonnet-4-6 --input /var/minis/workspace/prompt.json\n  omega-model-use run --model deepseek/deepseek-v4-flash --input msgs.json   # qualified form\n  omega-model-use run --model deepseek-v4-flash --provider deepseek --input msgs.json   # equivalent\n  echo 'What is 2+2?' | omega-model-use run --model gpt-4o\n  omega-model-use run --model gemini-2.5-flash --system 'You are a poet' \\\n                      --input msgs.json --output /var/minis/workspace/out.txt\n");
                    }
                    break;
                default:
                    nativeOffloadResult = new NativeOffloadResult(2, "omega-model-use: unknown subcommand '" + str + "'\nomega-model-use — list, search, and invoke LLM models\n\nUsage:\n  omega-model-use list [--provider <name>] [--modality <mod>]\n  omega-model-use search <query> [--provider <name>] [--modality <mod>]\n  omega-model-use run --model <id_or_name> [--provider <label_or_id>]\n                      [--input <path>] [--output <path>]\n                      [--system <text>] [--system-file <path>]\n                      [--max-tokens N] [--temperature F]\n\nRun model selection:\n  --model accepts: model_id, display name, entry_id (UUID), OR the qualified\n  form `<instance_label>/<model_id>` (e.g. `deepseek/deepseek-v4-flash`) to\n  disambiguate when the same model_id is configured under multiple providers.\n  Equivalently, pass `--model <model_id> --provider <instance_label>`.\n\nInput format (OpenAI Chat Completions JSON — the ONLY input format):\n  Standard fields (messages, system, temperature, max_tokens,\n  generation_config) are AUTOMATICALLY CONVERTED to whatever the selected\n  model's provider expects on the wire. Do NOT hand-write provider-native\n  bodies as the primary input.\n\n  AUDIO INPUT (audio_input models, e.g. gpt-4o-audio / Qwen-Audio):\n    Add an input_audio content block to a user message (official OpenAI\n    shape; forwarded verbatim on both the Chat Completions and Responses\n    API paths). The model MUST declare the audio_input modality (see\n    `list --modality audio`), otherwise the call fails with an explicit\n    modality error.\n    {\"messages\":[{\"role\":\"user\",\"content\":[\n       {\"type\":\"text\",\"text\":\"Transcribe this audio\"},\n       {\"type\":\"input_audio\",\"input_audio\":{\"data\":\"<base64>\",\n        \"format\":\"wav\"}}]}]}\n    NOTE: dedicated STT transcription endpoints (POST\n    /v1/audio/transcriptions on speaches / faster-whisper / whisper.cpp\n    servers) require multipart/form-data uploads, which this tool does\n    NOT support yet — passthrough mode sends JSON bodies only (known\n    limitation). For speech-to-text today, use a chat-protocol audio\n    model as above.\n\n  Standard-mode extras (OpenAI-compatible providers, all endpoints):\n    extra_body     object — merged VERBATIM into the final request body\n                   (your keys win; `model` stays locked). Use for provider\n                   fields our schema doesn't model, e.g. OpenRouter web\n                   search: {\"extra_body\":{\"plugins\":[{\"id\":\"web\"}]}} — these\n                   are NOT converted.\n    extra_headers  string map — added to request headers; same-name REPLACES\n                   the default (incl. auth headers).\n    endpoint       \"/abs/path\" starting with \"/\" replaces the ENTIRE path on\n                   the provider's own base URL host (credentials never leave\n                   the host); body is still auto-converted, response parsed.\n\nPassthrough mode (raw escape hatch; response is NOT parsed):\n  For endpoints/formats our schema doesn't model (video gen, TTS,\n  provider-native APIs), add a top-level \"passthrough\" object:\n    {\"passthrough\": {\n       \"endpoint\": \"/v1/audio/speech\",  // \"/abs/path\" replaces the whole\n                                         // path on the provider base host;\n                                         // omit = chat path\n       \"method\":  \"POST\",               // default POST\n       \"headers\": {\"X-Custom\": \"1\"},    // same-name REPLACES defaults\n       \"body\":    {\"input\": \"hi\", \"voice\": \"alloy\"},\n       \"body_mode\": \"replace\"           // replace = body IS the whole request\n                                        // body; merge (default) = layered\n                                        // over the converted OpenAI baseline,\n                                        // model locked\n    }}\n  Passthrough values are sent VERBATIM (no conversion). The response is\n  returned RAW: full bytes to --output (required for binary), or inline text\n  up to 64KB; the result reports http_status, content_type, bytes and the\n  fully-assembled endpoint_url. OpenAI-compatible providers only for now.\n\nImage generation fields (only for image_output models):\n  Pass image params either at the top level OR under \"generation_config\".\n  Top level matches OpenAI /v1/images/generations and takes precedence.\n\n  OpenAI-style (DALL-E / gpt-image-1 etc.):\n    n         integer, number of images (default 1)\n    size      \"1024x1024\" | \"1792x1024\" | \"1024x1792\" | etc.\n    quality   \"standard\" | \"hd\"\n    prompt    string (overrides last user message)\n\n  Gemini-style (Imagen / gemini-2.5-flash-image etc.) — under generation_config:\n    aspect_ratio       \"1:1\" | \"16:9\" | \"9:16\" | \"4:3\" | \"3:4\"\n    image_size         \"512px\" | \"1K\" | \"2K\" | \"4K\"\n    number_of_images   1-4\n    person_generation  \"DONT_ALLOW\" | \"ALLOW_ADULT\"\n  Unknown providers silently ignore unsupported fields.\n\n  Example (OpenAI):\n    {\"prompt\":\"a red panda astronaut\",\"size\":\"1792x1024\",\"quality\":\"hd\",\"n\":1}\n  Example (Gemini):\n    {\"messages\":[{\"role\":\"user\",\"content\":\"a red panda astronaut\"}],\n     \"generation_config\":{\"aspect_ratio\":\"16:9\",\"image_size\":\"2K\"}}\n\nExamples:\n  omega-model-use list\n  omega-model-use list --modality image_input\n  omega-model-use search gemini\n  omega-model-use run --model claude-sonnet-4-6 --input /var/minis/workspace/prompt.json\n  omega-model-use run --model deepseek/deepseek-v4-flash --input msgs.json   # qualified form\n  omega-model-use run --model deepseek-v4-flash --provider deepseek --input msgs.json   # equivalent\n  echo 'What is 2+2?' | omega-model-use run --model gpt-4o\n  omega-model-use run --model gemini-2.5-flash --system 'You are a poet' \\\n                      --input msgs.json --output /var/minis/workspace/out.txt\n");
                    break;
            }
            return nativeOffloadResult;
        } catch (Throwable th) {
            Log.w(TAG, "uncaught: " + th.getMessage(), th);
            JSONObject jSONObjectPut = new JSONObject().put("error", "model_use_failed");
            String message = th.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return new NativeOffloadResult(nativeOffloadResult, jSONObjectPut.put("message", message) + StringUtils.LF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009d  */
    private final NativeOffloadResult cmdList(OffloadArgs args) throws JSONException {
        String providerFilter;
        String modalityFilter;
        boolean z;
        String str = args.get("provider");
        if (str != null) {
            providerFilter = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(providerFilter, "toLowerCase(...)");
        } else {
            providerFilter = null;
        }
        String str2 = args.get("modality");
        if (str2 != null) {
            modalityFilter = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(modalityFilter, "toLowerCase(...)");
        } else {
            modalityFilter = null;
        }
        List<ModelEntry> $this$filter$iv = this.providerRepository.resolvedModelUseEntries();
        if (providerFilter != null) {
            List<ModelEntry> $this$filter$iv2 = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv2) {
                ModelEntry it = (ModelEntry) element$iv$iv;
                String lowerCase = it.getModel().getProvider().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                List<ModelEntry> list = $this$filter$iv;
                Iterable $this$filter$iv3 = $this$filter$iv2;
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) providerFilter, false, 2, (Object) null)) {
                    z = true;
                } else {
                    String lowerCase2 = providerInstanceLabel(it).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) providerFilter, false, 2, (Object) null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = list;
                $this$filter$iv2 = $this$filter$iv3;
            }
            $this$filter$iv = (List) destination$iv$iv;
        }
        if (modalityFilter != null) {
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                ModelEntry it2 = (ModelEntry) element$iv$iv2;
                if (matchesModality(it2, modalityFilter)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            $this$filter$iv = (List) destination$iv$iv2;
        }
        JSONObject body = new JSONObject();
        JSONArray $this$cmdList_u24lambda_u244_u24lambda_u243 = new JSONArray();
        Iterable $this$forEach$iv = $this$filter$iv;
        for (Object element$iv : $this$forEach$iv) {
            ModelEntry it3 = (ModelEntry) element$iv;
            $this$cmdList_u24lambda_u244_u24lambda_u243.put(entryDict(it3));
            providerFilter = providerFilter;
        }
        Unit unit = Unit.INSTANCE;
        body.put("models", $this$cmdList_u24lambda_u244_u24lambda_u243);
        body.put("count", $this$filter$iv.size());
        if ($this$filter$iv.isEmpty()) {
            body.put("hint", NO_MODELS_HINT);
        } else {
            body.put("usage", USAGE_HINT);
        }
        return new NativeOffloadResult(0, body.toString(2) + StringUtils.LF);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c2  */
    private final NativeOffloadResult cmdSearch(OffloadArgs args) throws JSONException {
        String modalityFilter;
        boolean z;
        String query = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
        if (query == null) {
            return new NativeOffloadResult(2, "omega-model-use search: no query. Usage: omega-model-use search <query>\n");
        }
        String q = query.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        String str = args.get("modality");
        if (str != null) {
            modalityFilter = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(modalityFilter, "toLowerCase(...)");
        } else {
            modalityFilter = null;
        }
        Object matches = null;
        Iterable $this$filter$iv = this.providerRepository.resolvedModelUseEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry entry = (ModelEntry) element$iv$iv;
            String lowerCase = entry.getModel().getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Object matches2 = matches;
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                z = true;
            } else {
                String lowerCase2 = entry.getModel().getDisplayName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                    z = true;
                } else {
                    String lowerCase3 = entry.getModel().getProvider().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) q, false, 2, (Object) null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            matches = matches2;
        }
        ArrayList arrayList = (List) destination$iv$iv;
        if (modalityFilter != null) {
            ArrayList $this$filter$iv2 = arrayList;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelEntry it = (ModelEntry) element$iv$iv2;
                if (matchesModality(it, modalityFilter)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            arrayList = (List) destination$iv$iv2;
        }
        JSONObject $this$cmdSearch_u24lambda_u249 = new JSONObject();
        $this$cmdSearch_u24lambda_u249.put(SearchIntents.EXTRA_QUERY, query);
        JSONArray $this$cmdSearch_u24lambda_u249_u24lambda_u248 = new JSONArray();
        Iterable $this$forEach$iv = arrayList;
        for (Object element$iv : $this$forEach$iv) {
            ModelEntry it2 = (ModelEntry) element$iv;
            $this$cmdSearch_u24lambda_u249_u24lambda_u248.put(entryDict(it2));
            query = query;
        }
        Unit unit = Unit.INSTANCE;
        $this$cmdSearch_u24lambda_u249.put("models", $this$cmdSearch_u24lambda_u249_u24lambda_u248);
        $this$cmdSearch_u24lambda_u249.put("count", arrayList.size());
        if (arrayList.isEmpty()) {
            $this$cmdSearch_u24lambda_u249.put("hint", NO_MODELS_HINT);
        } else {
            $this$cmdSearch_u24lambda_u249.put("usage", USAGE_HINT);
        }
        return new NativeOffloadResult(0, $this$cmdSearch_u24lambda_u249.toString(2) + StringUtils.LF);
    }

    public final NativeOffloadResult runForTool(String sessionId, String model, String provider, String inputJson) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(inputJson, "inputJson");
        List $this$runForTool_u24lambda_u2410 = CollectionsKt.createListBuilder();
        $this$runForTool_u24lambda_u2410.add("run");
        $this$runForTool_u24lambda_u2410.add("--model");
        $this$runForTool_u24lambda_u2410.add(model);
        String str = provider;
        if (!(str == null || StringsKt.isBlank(str))) {
            $this$runForTool_u24lambda_u2410.add("--provider");
            $this$runForTool_u24lambda_u2410.add(provider);
        }
        List argv = CollectionsKt.build($this$runForTool_u24lambda_u2410);
        NativeOffloadRequest req = new NativeOffloadRequest(0, CollectionsKt.plus((Collection) CollectionsKt.listOf("minis-model-use"), (Iterable) argv), MapsKt.emptyMap(), "/", sessionId);
        try {
            return cmdRun(new OffloadArgs(argv, null, 2, null), req, inputJson);
        } catch (Throwable e) {
            Log.w(TAG, "runForTool: " + e.getMessage(), e);
            JSONObject jSONObjectPut = new JSONObject().put("error", "model_use_failed");
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String string = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(1, string);
        }
    }

    static /* synthetic */ NativeOffloadResult cmdRun$default(ModelUseOffloadHandler modelUseOffloadHandler, OffloadArgs offloadArgs, NativeOffloadRequest nativeOffloadRequest, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return modelUseOffloadHandler.cmdRun(offloadArgs, nativeOffloadRequest, str);
    }

    /* JADX WARN: Code duplicated, block: B:191:0x05a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:194:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:195:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:197:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:198:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:199:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:280:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:286:0x0929  */
    /* JADX WARN: Code duplicated, block: B:288:0x092f  */
    /* JADX WARN: Code duplicated, block: B:292:0x095a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x096e  */
    /* JADX WARN: Code duplicated, block: B:301:0x097e  */
    /* JADX WARN: Code duplicated, block: B:304:0x0984  */
    /* JADX WARN: Code duplicated, block: B:306:0x098a  */
    /* JADX WARN: Code duplicated, block: B:308:0x0990  */
    /* JADX WARN: Code duplicated, block: B:310:0x09df  */
    /* JADX WARN: Code duplicated, block: B:311:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:314:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:319:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:321:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:324:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:327:0x0a98 A[LOOP:4: B:325:0x0a92->B:327:0x0a98, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x0b51  */
    /* JADX WARN: Code duplicated, block: B:330:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:333:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:334:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:337:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:340:0x0bb3  */
    private final NativeOffloadResult cmdRun(OffloadArgs args, NativeOffloadRequest request, String inputOverride) throws Throwable {
        String strTake;
        String lowerCase;
        String requiredModality;
        ModelUseOffloadHandler modelUseOffloadHandler;
        List<String> list;
        boolean z;
        boolean z2;
        Object element$iv;
        String systemPrompt;
        boolean z3;
        String explicitSystem;
        String outputExt;
        boolean mediaRequired;
        List<String> list2;
        String str;
        JSONArray mediaFiles;
        long ts;
        String modelSlug;
        File attachDir;
        Iterator it;
        int i;
        JSONObject $this$cmdRun_u24lambda_u2429;
        LLMUsage u;
        File fileSessionScopedHostFile;
        File hostFile;
        LLMMediaAttachment firstMedia;
        boolean z4;
        boolean outputIsMedia;
        boolean outputIsMedia2;
        File parentFile;
        File parentFile2;
        Integer intOrNull;
        List $this$cmdRun_u24lambda_u2414;
        String strSubstringAfterLast;
        OffloadCallerSession.Caller caller = OffloadCallerSession.resolve$default(OffloadCallerSession.INSTANCE, request.getSessionId(), null, 2, null);
        String callerSid = caller.getSid();
        AppLogger appLogger = AppLogger.INSTANCE;
        if (callerSid == null || (strTake = StringsKt.take(callerSid, 8)) == null) {
            strTake = "nil";
        }
        appLogger.info(TAG, "[ModelUse] run caller=" + strTake + " via=" + caller.getSource());
        String modelArg = args.get("model");
        if (modelArg == null) {
            return new NativeOffloadResult(2, "--model is required. Usage: omega-model-use run --model <id_or_name>\n");
        }
        String providerFilter = args.get("provider");
        ModelEntry entry = resolveEntry(modelArg, providerFilter);
        String str2 = "error";
        if (entry == null) {
            return new NativeOffloadResult(2, new JSONObject().put("error", "model_not_found").put("message", providerFilter != null ? "No model '" + modelArg + "' under provider '" + providerFilter + "'. Use 'omega-model-use list' to see available combinations." : "Model '" + modelArg + "' is not among the user's models. Only use ids printed by 'omega-model-use list' — never guess a name. The user adds models in OmegaBot: 我的 › 模型与服务商 (link: [模型与服务商](minis://settings/providers)).") + StringUtils.LF);
        }
        String outputPath = args.get("output");
        if (outputPath != null && !StringsKt.startsWith$default(outputPath, "/", false, 2, (Object) null) && !StringsKt.startsWith$default(outputPath, "file://", false, 2, (Object) null)) {
            return new NativeOffloadResult(2, new JSONObject().put("error", "invalid_output_path").put("message", "--output must be an absolute path (e.g. /var/minis/workspace/out.jpg). Got the relative path '" + outputPath + "', which cannot be resolved because omega-model-use does not inherit the shell's working directory.") + StringUtils.LF);
        }
        if (outputPath == null || (strSubstringAfterLast = StringsKt.substringAfterLast(outputPath, '.', "")) == null) {
            lowerCase = null;
        } else {
            lowerCase = strSubstringAfterLast.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        String outputExt2 = lowerCase;
        List<String> outputModalities = entry.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        String str3 = "";
        if (isImageExt(outputExt2)) {
            requiredModality = !outputModalities.contains(Verifier.IMAGE) ? "image_output" : null;
        } else if (isAudioExt(outputExt2)) {
            requiredModality = !outputModalities.contains("audio") ? "audio_output" : null;
        } else {
            requiredModality = (!isVideoExt(outputExt2) || outputModalities.contains("video")) ? null : "video_output";
        }
        String str4 = "text";
        String requiredModality2 = requiredModality;
        if (requiredModality2 != null) {
            List $this$cmdRun_u24lambda_u2415 = CollectionsKt.createListBuilder();
            List<String> inputModalities = entry.getModel().getInputModalities();
            if (inputModalities == null) {
                inputModalities = CollectionsKt.emptyList();
            }
            if (inputModalities.contains("text")) {
                $this$cmdRun_u24lambda_u2414 = $this$cmdRun_u24lambda_u2415;
                $this$cmdRun_u24lambda_u2414.add(VoiceCorrectionDb.SOURCE_TEXT);
            } else {
                $this$cmdRun_u24lambda_u2414 = $this$cmdRun_u24lambda_u2415;
            }
            if (outputModalities.contains("text")) {
                $this$cmdRun_u24lambda_u2414.add("text_output");
            }
            List<String> inputModalities2 = entry.getModel().getInputModalities();
            if (inputModalities2 == null) {
                inputModalities2 = CollectionsKt.emptyList();
            }
            if (inputModalities2.contains(Verifier.IMAGE)) {
                $this$cmdRun_u24lambda_u2414.add("image_input");
            }
            if (outputModalities.contains(Verifier.IMAGE)) {
                $this$cmdRun_u24lambda_u2414.add("image_output");
            }
            List<String> inputModalities3 = entry.getModel().getInputModalities();
            if (inputModalities3 == null) {
                inputModalities3 = CollectionsKt.emptyList();
            }
            if (inputModalities3.contains("audio")) {
                $this$cmdRun_u24lambda_u2414.add("audio_input");
            }
            if (outputModalities.contains("audio")) {
                $this$cmdRun_u24lambda_u2414.add("audio_output");
            }
            List<String> inputModalities4 = entry.getModel().getInputModalities();
            if (inputModalities4 == null) {
                inputModalities4 = CollectionsKt.emptyList();
            }
            if (inputModalities4.contains("video")) {
                $this$cmdRun_u24lambda_u2414.add("video_input");
            }
            if (outputModalities.contains("video")) {
                $this$cmdRun_u24lambda_u2414.add("video_output");
            }
            List supported = CollectionsKt.build($this$cmdRun_u24lambda_u2415);
            return new NativeOffloadResult(2, new JSONObject().put("error", "modality_not_supported").put("message", "Model '" + entry.getModel().getDisplayName() + "' does not support " + requiredModality2 + ". Supported modalities: " + CollectionsKt.joinToString$default(supported, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + ". Use 'minis-model-use list' to find a model with the required capability.") + StringUtils.LF);
        }
        String it2 = args.get("system");
        if (it2 == null) {
            String it3 = args.get("system-file");
            if (it3 != null) {
                modelUseOffloadHandler = this;
                it2 = modelUseOffloadHandler.readLinuxPath(it3);
            } else {
                modelUseOffloadHandler = this;
                it2 = null;
            }
        } else {
            modelUseOffloadHandler = this;
        }
        String explicitSystem2 = it2;
        if (inputOverride == null) {
            list = outputModalities;
            if (args.get("input") != null) {
                String str5 = args.get("input");
                Intrinsics.checkNotNull(str5);
                String linuxPath = modelUseOffloadHandler.readLinuxPath(str5);
                if (linuxPath == null) {
                    return new NativeOffloadResult(2, "omega-model-use run: cannot read --input '" + args.get("input") + "'\n");
                }
                str3 = linuxPath;
            }
        } else {
            list = outputModalities;
            str3 = inputOverride;
        }
        String inputText = str3;
        try {
            Iterable messages = modelUseOffloadHandler.parseMessages(inputText);
            Iterable $this$filter$iv = messages;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                String requiredModality3 = requiredModality2;
                String requiredModality4 = ((ParsedMessage) element$iv$iv).getRole();
                if (Intrinsics.areEqual(requiredModality4, "system")) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
                requiredModality2 = requiredModality3;
            }
            String inlineSystem = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.sandbox.offload.ModelUseOffloadHandler$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ModelUseOffloadHandler.cmdRun$lambda$17((ModelUseOffloadHandler.ParsedMessage) obj);
                }
            }, 30, null);
            Iterable $this$filter$iv3 = messages;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv3) {
                Iterable $this$filter$iv4 = $this$filter$iv3;
                String str6 = str4;
                if (!Intrinsics.areEqual(((ParsedMessage) element$iv$iv2).getRole(), "system")) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv4;
                str4 = str6;
            }
            String str7 = str4;
            List nonSystem = (List) destination$iv$iv2;
            List $this$any$iv = nonSystem;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it4 = $this$any$iv.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it4.next();
                    if (!((ParsedMessage) element$iv2).getAudios().isEmpty()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                List<String> inputModalities5 = entry.getModel().getInputModalities();
                if (inputModalities5 == null) {
                    inputModalities5 = CollectionsKt.emptyList();
                }
                if (!inputModalities5.contains("audio")) {
                    return new NativeOffloadResult(2, new JSONObject().put("error", "modality_not_supported").put("message", "Model '" + entry.getModel().getDisplayName() + "' does not support audio_input, but the input contains an input_audio block. Use 'omega-model-use list --modality audio' to find an audio-capable model.") + StringUtils.LF);
                }
            }
            List $this$map$iv = nonSystem;
            int $i$f$map = 0;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                ParsedMessage it5 = (ParsedMessage) item$iv$iv;
                destination$iv$iv3.add(modelUseOffloadHandler.textMessage(it5.getRole(), it5.getContent(), it5.getAudios()));
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            List messages2 = (List) destination$iv$iv3;
            List $this$any$iv2 = messages2;
            if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                Iterator it6 = $this$any$iv2.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv3 = it6.next();
                    if (!((LLMMessage) element$iv3).getAudioParts().isEmpty()) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            boolean hasAudioInput = z2;
            List $this$lastOrNull$iv = nonSystem;
            ListIterator<ParsedMessage> listIterator = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = listIterator.previous();
                List $this$lastOrNull$iv2 = $this$lastOrNull$iv;
                if (Intrinsics.areEqual(((ParsedMessage) element$iv).getRole(), "user")) {
                    break;
                }
                $this$lastOrNull$iv = $this$lastOrNull$iv2;
            }
            ParsedMessage parsedMessage = (ParsedMessage) element$iv;
            List<LLMMessage.ImagePart> images = parsedMessage != null ? parsedMessage.getImages() : null;
            if (images == null) {
                images = CollectionsKt.emptyList();
            }
            List<LLMMessage.ImagePart> list3 = images;
            if (explicitSystem2 != null) {
                if (inlineSystem.length() > 0) {
                    systemPrompt = explicitSystem2 + "\n\n" + inlineSystem;
                } else if (explicitSystem2 == null) {
                    if (inlineSystem.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        systemPrompt = inlineSystem;
                    } else {
                        systemPrompt = null;
                    }
                } else {
                    systemPrompt = explicitSystem2;
                }
            } else if (explicitSystem2 == null) {
                if (inlineSystem.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    systemPrompt = inlineSystem;
                } else {
                    systemPrompt = null;
                }
            } else {
                systemPrompt = explicitSystem2;
            }
            String str8 = args.get("max-tokens");
            int iIntValue = (str8 == null || (intOrNull = StringsKt.toIntOrNull(str8)) == null) ? 4096 : intOrNull.intValue();
            String base = StringUtils.LF;
            int maxTokens = iIntValue;
            String str9 = args.get("temperature");
            Double temperature = str9 != null ? StringsKt.toDoubleOrNull(str9) : null;
            ProviderInstance instance = modelUseOffloadHandler.providerRepository.instance(entry.getProviderInstanceId());
            if (instance == null) {
                return new NativeOffloadResult(2, "omega-model-use run: provider instance not found\n");
            }
            String apiKey = (String) BuildersKt__BuildersKt.runBlocking$default(null, new ModelUseOffloadHandler$cmdRun$apiKey$1(modelUseOffloadHandler, instance, null), 1, null);
            if (apiKey == null) {
                return new NativeOffloadResult(2, new JSONObject().put("error", "missing_api_key").put("message", "No API key configured for provider " + entry.getModel().getProvider() + ".") + base);
            }
            LLMProvider provider = ProviderFactory.INSTANCE.create(instance, apiKey, entry.getModel(), modelUseOffloadHandler.context, callerSid, entry.getOverrides());
            if (hasAudioInput && !(provider instanceof OpenAIProvider)) {
                return new NativeOffloadResult(2, new JSONObject().put("error", "audio_input_unsupported_provider").put("message", "input_audio is only supported for OpenAI-compatible providers (chat/completions and responses paths) for now; provider type '" + instance.getProviderType() + "' would silently drop the audio.") + base);
            }
            PassthroughSpec ptSpec = modelUseOffloadHandler.parsePassthroughEnvelope(inputText);
            if (ptSpec.getActive()) {
                OpenAIProvider openAI = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : null;
                return openAI == null ? new NativeOffloadResult(2, new JSONObject().put("error", "passthrough_unsupported").put("message", "passthrough mode is not supported for provider type '" + instance.getProviderType() + "' yet — only OpenAI-compatible providers. Use the standard OpenAI input format instead.") + base) : performRawPassthrough(ptSpec, entry, openAI, systemPrompt, messages2, maxTokens, outputPath, callerSid);
            }
            List<String> list4 = list;
            List<String> mutableList = CollectionsKt.toMutableList((Collection) ptSpec.getWarnings());
            JSONObject appliedExtras = new JSONObject();
            OpenAIProvider openAI2 = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : null;
            if (openAI2 != null) {
                Map<String, ? extends Object> chatExtraBody = modelUseOffloadHandler.parseChatExtraBody(inputText, mutableList);
                if (chatExtraBody.isEmpty()) {
                    explicitSystem = TAG;
                } else {
                    openAI2.setChatExtraBody(chatExtraBody);
                    appliedExtras.put("extra_body_keys", new JSONArray((Collection) CollectionsKt.sorted(chatExtraBody.keySet())));
                    String str10 = "[ModelUseRoute] CHAT-PASSTHROUGH extra_body keys=[" + CollectionsKt.joinToString$default(CollectionsKt.sorted(chatExtraBody.keySet()), ",", null, null, 0, null, null, 62, null) + "]";
                    explicitSystem = TAG;
                    Log.i(explicitSystem, str10);
                }
                Map<String, String> extraHeaders = modelUseOffloadHandler.parseExtraHeaders(inputText, mutableList);
                if (!extraHeaders.isEmpty()) {
                    openAI2.setChatExtraHeaders(extraHeaders);
                    appliedExtras.put("extra_headers_keys", new JSONArray((Collection) CollectionsKt.sorted(extraHeaders.keySet())));
                }
                String customPath = modelUseOffloadHandler.parseCustomEndpointPath(inputText);
                if (customPath != null) {
                    openAI2.setAbsoluteEndpointOverride(customPath);
                    appliedExtras.put("custom_endpoint", customPath);
                    Integer.valueOf(Log.i(explicitSystem, "[ModelUseRoute] CUSTOM-ENDPOINT absolute path=" + customPath));
                }
            } else {
                str2 = "error";
                explicitSystem2 = explicitSystem2;
                explicitSystem = TAG;
            }
            String str11 = str2;
            String str12 = explicitSystem;
            ModelUseOffloadHandler modelUseOffloadHandler2 = modelUseOffloadHandler;
            NativeOffloadResult imageRouted = tryImageGenerationRoute(entry, instance, provider, inputText, nonSystem, list3, outputPath, outputExt2, callerSid, mutableList);
            if (imageRouted != null) {
                return modelUseOffloadHandler2.attachCallFeedback(imageRouted, mutableList, appliedExtras);
            }
            try {
                LLMResponse response = (LLMResponse) BuildersKt__BuildersKt.runBlocking$default(null, new ModelUseOffloadHandler$cmdRun$response$1(provider, messages2, systemPrompt, maxTokens, temperature, list3, null), 1, null);
                String sessionId = callerSid;
                if (outputPath != null) {
                    outputExt = outputExt2;
                    if (modelUseOffloadHandler2.isImageExt(outputExt) || modelUseOffloadHandler2.isAudioExt(outputExt) || modelUseOffloadHandler2.isVideoExt(outputExt)) {
                        str = str7;
                        list2 = list4;
                    }
                    if (!mediaRequired && response.getMediaAttachments().isEmpty()) {
                        return modelUseOffloadHandler2.noMediaResult(entry, response.getText(), outputPath, "chat");
                    }
                    mediaFiles = new JSONArray();
                    ts = System.currentTimeMillis() / ((long) 1000);
                    modelSlug = StringsKt.replace$default(entry.getModel().getId(), "/", "_", false, 4, (Object) null);
                    if (outputPath != null) {
                        fileSessionScopedHostFile = modelUseOffloadHandler2.sessionScopedHostFile(outputPath, sessionId);
                        if (fileSessionScopedHostFile != null && (fileSessionScopedHostFile = PRootKernel.INSTANCE.resolveHostPath(outputPath)) == null) {
                            return new NativeOffloadResult(2, "omega-model-use run: cannot resolve --output '" + outputPath + "'\n");
                        }
                        hostFile = fileSessionScopedHostFile;
                        firstMedia = (LLMMediaAttachment) CollectionsKt.firstOrNull((List) response.getMediaAttachments());
                        if (!modelUseOffloadHandler2.isImageExt(outputExt) || modelUseOffloadHandler2.isAudioExt(outputExt) || modelUseOffloadHandler2.isVideoExt(outputExt)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        outputIsMedia = z4;
                        if (firstMedia != null) {
                            outputIsMedia2 = outputIsMedia;
                            if (outputIsMedia2) {
                                parentFile2 = hostFile.getParentFile();
                                if (parentFile2 != null) {
                                    Boolean.valueOf(parentFile2.mkdirs());
                                }
                                FilesKt.writeBytes(hostFile, firstMedia.getData());
                                modelUseOffloadHandler2.logModelUseWrite(outputPath, hostFile, sessionId);
                                JSONObject $this$cmdRun_u24lambda_u2425 = new JSONObject();
                                mutableList = mutableList;
                                appliedExtras = appliedExtras;
                                base = base;
                                $this$cmdRun_u24lambda_u2425.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, firstMedia.getType().getValue());
                                $this$cmdRun_u24lambda_u2425.put("mime_type", firstMedia.getMimeType());
                                $this$cmdRun_u24lambda_u2425.put("path", outputPath);
                                $this$cmdRun_u24lambda_u2425.put("size", firstMedia.getData().length);
                                mediaFiles.put($this$cmdRun_u24lambda_u2425);
                            }
                        } else {
                            outputIsMedia2 = outputIsMedia;
                        }
                        Log.d("ModelUseImage", "handler text fallback: path=" + outputPath + " textLen=" + response.getText().length() + " mediaAttachments=" + response.getMediaAttachments().size() + " outputIsMedia=" + outputIsMedia2);
                        parentFile = hostFile.getParentFile();
                        if (parentFile != null) {
                            Boolean.valueOf(parentFile.mkdirs());
                        }
                        FilesKt.writeText$default(hostFile, response.getText(), null, 2, null);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        base = base;
                        mutableList = mutableList;
                        appliedExtras = appliedExtras;
                        if (!response.getMediaAttachments().isEmpty()) {
                            attachDir = modelUseOffloadHandler2.sessionScopedHostFile("/var/minis/attachments", sessionId);
                            if (attachDir == null) {
                                attachDir = PRootKernel.INSTANCE.resolveHostPath("/var/minis/attachments");
                            }
                            if (attachDir != null) {
                                attachDir.mkdirs();
                                it = response.getMediaAttachments().iterator();
                                i = 0;
                                while (it.hasNext()) {
                                    int idx = i;
                                    int i2 = i + 1;
                                    LLMMediaAttachment media = (LLMMediaAttachment) it.next();
                                    String ext = modelUseOffloadHandler2.mimeToExt(media.getMimeType());
                                    Iterator it7 = it;
                                    String fileName = "model-use-" + modelSlug + "-" + ts + "-" + idx + "." + ext;
                                    File hostFile2 = new File(attachDir, fileName);
                                    File attachDir2 = attachDir;
                                    FilesKt.writeBytes(hostFile2, media.getData());
                                    String responsePath = "/var/minis/attachments/" + fileName;
                                    modelUseOffloadHandler2.logModelUseWrite(responsePath, hostFile2, sessionId);
                                    JSONObject $this$cmdRun_u24lambda_u2426 = new JSONObject();
                                    $this$cmdRun_u24lambda_u2426.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, media.getType().getValue());
                                    $this$cmdRun_u24lambda_u2426.put("mime_type", media.getMimeType());
                                    $this$cmdRun_u24lambda_u2426.put("path", responsePath);
                                    $this$cmdRun_u24lambda_u2426.put("size", media.getData().length);
                                    mediaFiles.put($this$cmdRun_u24lambda_u2426);
                                    it = it7;
                                    i = i2;
                                    attachDir = attachDir2;
                                    modelSlug = modelSlug;
                                    sessionId = sessionId;
                                }
                            }
                        }
                    }
                    $this$cmdRun_u24lambda_u2429 = new JSONObject();
                    $this$cmdRun_u24lambda_u2429.put("model", entry.getModel().getId());
                    $this$cmdRun_u24lambda_u2429.put(str, response.getText());
                    u = response.getUsage();
                    if (u != null) {
                        JSONObject $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427 = new JSONObject();
                        $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427.put("input_tokens", u.getInputTokens());
                        $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427.put("output_tokens", u.getOutputTokens());
                        Unit unit2 = Unit.INSTANCE;
                        $this$cmdRun_u24lambda_u2429.put("usage", $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427);
                    }
                    if (outputPath != null) {
                        $this$cmdRun_u24lambda_u2429.put("output_file", outputPath);
                    }
                    if (mediaFiles.length() > 0) {
                        $this$cmdRun_u24lambda_u2429.put("media_files", mediaFiles);
                        $this$cmdRun_u24lambda_u2429.put("markdown", modelUseOffloadHandler2.markdownFor(mediaFiles));
                    }
                    return modelUseOffloadHandler2.attachCallFeedback(new NativeOffloadResult(0, $this$cmdRun_u24lambda_u2429.toString(2) + base), mutableList, appliedExtras);
                }
                outputExt = outputExt2;
                list2 = list4;
                if (list2.contains(Verifier.IMAGE)) {
                    str = str7;
                    mediaRequired = list2.contains(str) ? false : true;
                    if (!mediaRequired) {
                    }
                    mediaFiles = new JSONArray();
                    ts = System.currentTimeMillis() / ((long) 1000);
                    modelSlug = StringsKt.replace$default(entry.getModel().getId(), "/", "_", false, 4, (Object) null);
                    if (outputPath != null) {
                        fileSessionScopedHostFile = modelUseOffloadHandler2.sessionScopedHostFile(outputPath, sessionId);
                        if (fileSessionScopedHostFile != null) {
                            return new NativeOffloadResult(2, "omega-model-use run: cannot resolve --output '" + outputPath + "'\n");
                        }
                        hostFile = fileSessionScopedHostFile;
                        firstMedia = (LLMMediaAttachment) CollectionsKt.firstOrNull((List) response.getMediaAttachments());
                        if (modelUseOffloadHandler2.isImageExt(outputExt)) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        outputIsMedia = z4;
                        if (firstMedia != null) {
                            outputIsMedia2 = outputIsMedia;
                            if (outputIsMedia2) {
                                parentFile2 = hostFile.getParentFile();
                                if (parentFile2 != null) {
                                    Boolean.valueOf(parentFile2.mkdirs());
                                }
                                FilesKt.writeBytes(hostFile, firstMedia.getData());
                                modelUseOffloadHandler2.logModelUseWrite(outputPath, hostFile, sessionId);
                                JSONObject $this$cmdRun_u24lambda_u2427 = new JSONObject();
                                mutableList = mutableList;
                                appliedExtras = appliedExtras;
                                base = base;
                                $this$cmdRun_u24lambda_u2427.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, firstMedia.getType().getValue());
                                $this$cmdRun_u24lambda_u2427.put("mime_type", firstMedia.getMimeType());
                                $this$cmdRun_u24lambda_u2427.put("path", outputPath);
                                $this$cmdRun_u24lambda_u2427.put("size", firstMedia.getData().length);
                                mediaFiles.put($this$cmdRun_u24lambda_u2427);
                            }
                        } else {
                            outputIsMedia2 = outputIsMedia;
                        }
                        Log.d("ModelUseImage", "handler text fallback: path=" + outputPath + " textLen=" + response.getText().length() + " mediaAttachments=" + response.getMediaAttachments().size() + " outputIsMedia=" + outputIsMedia2);
                        parentFile = hostFile.getParentFile();
                        if (parentFile != null) {
                            Boolean.valueOf(parentFile.mkdirs());
                        }
                        FilesKt.writeText$default(hostFile, response.getText(), null, 2, null);
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        base = base;
                        mutableList = mutableList;
                        appliedExtras = appliedExtras;
                        if (!response.getMediaAttachments().isEmpty()) {
                            attachDir = modelUseOffloadHandler2.sessionScopedHostFile("/var/minis/attachments", sessionId);
                            if (attachDir == null) {
                                attachDir = PRootKernel.INSTANCE.resolveHostPath("/var/minis/attachments");
                            }
                            if (attachDir != null) {
                                attachDir.mkdirs();
                                it = response.getMediaAttachments().iterator();
                                i = 0;
                                while (it.hasNext()) {
                                    int idx2 = i;
                                    int i3 = i + 1;
                                    LLMMediaAttachment media2 = (LLMMediaAttachment) it.next();
                                    String ext2 = modelUseOffloadHandler2.mimeToExt(media2.getMimeType());
                                    Iterator it8 = it;
                                    String fileName2 = "model-use-" + modelSlug + "-" + ts + "-" + idx2 + "." + ext2;
                                    File hostFile3 = new File(attachDir, fileName2);
                                    File attachDir3 = attachDir;
                                    FilesKt.writeBytes(hostFile3, media2.getData());
                                    String responsePath2 = "/var/minis/attachments/" + fileName2;
                                    modelUseOffloadHandler2.logModelUseWrite(responsePath2, hostFile3, sessionId);
                                    JSONObject $this$cmdRun_u24lambda_u2428 = new JSONObject();
                                    $this$cmdRun_u24lambda_u2428.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, media2.getType().getValue());
                                    $this$cmdRun_u24lambda_u2428.put("mime_type", media2.getMimeType());
                                    $this$cmdRun_u24lambda_u2428.put("path", responsePath2);
                                    $this$cmdRun_u24lambda_u2428.put("size", media2.getData().length);
                                    mediaFiles.put($this$cmdRun_u24lambda_u2428);
                                    it = it8;
                                    i = i3;
                                    attachDir = attachDir3;
                                    modelSlug = modelSlug;
                                    sessionId = sessionId;
                                }
                            }
                        }
                    }
                    $this$cmdRun_u24lambda_u2429 = new JSONObject();
                    $this$cmdRun_u24lambda_u2429.put("model", entry.getModel().getId());
                    $this$cmdRun_u24lambda_u2429.put(str, response.getText());
                    u = response.getUsage();
                    if (u != null) {
                        JSONObject $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428 = new JSONObject();
                        $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428.put("input_tokens", u.getInputTokens());
                        $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428.put("output_tokens", u.getOutputTokens());
                        Unit unit4 = Unit.INSTANCE;
                        $this$cmdRun_u24lambda_u2429.put("usage", $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428);
                    }
                    if (outputPath != null) {
                        $this$cmdRun_u24lambda_u2429.put("output_file", outputPath);
                    }
                    if (mediaFiles.length() > 0) {
                        $this$cmdRun_u24lambda_u2429.put("media_files", mediaFiles);
                        $this$cmdRun_u24lambda_u2429.put("markdown", modelUseOffloadHandler2.markdownFor(mediaFiles));
                    }
                    return modelUseOffloadHandler2.attachCallFeedback(new NativeOffloadResult(0, $this$cmdRun_u24lambda_u2429.toString(2) + base), mutableList, appliedExtras);
                }
                str = str7;
                if (!mediaRequired) {
                }
                mediaFiles = new JSONArray();
                ts = System.currentTimeMillis() / ((long) 1000);
                modelSlug = StringsKt.replace$default(entry.getModel().getId(), "/", "_", false, 4, (Object) null);
                if (outputPath != null) {
                    fileSessionScopedHostFile = modelUseOffloadHandler2.sessionScopedHostFile(outputPath, sessionId);
                    if (fileSessionScopedHostFile != null) {
                        return new NativeOffloadResult(2, "omega-model-use run: cannot resolve --output '" + outputPath + "'\n");
                    }
                    hostFile = fileSessionScopedHostFile;
                    firstMedia = (LLMMediaAttachment) CollectionsKt.firstOrNull((List) response.getMediaAttachments());
                    if (modelUseOffloadHandler2.isImageExt(outputExt)) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    outputIsMedia = z4;
                    if (firstMedia != null) {
                        outputIsMedia2 = outputIsMedia;
                        if (outputIsMedia2) {
                            parentFile2 = hostFile.getParentFile();
                            if (parentFile2 != null) {
                                Boolean.valueOf(parentFile2.mkdirs());
                            }
                            FilesKt.writeBytes(hostFile, firstMedia.getData());
                            modelUseOffloadHandler2.logModelUseWrite(outputPath, hostFile, sessionId);
                            JSONObject $this$cmdRun_u24lambda_u24210 = new JSONObject();
                            mutableList = mutableList;
                            appliedExtras = appliedExtras;
                            base = base;
                            $this$cmdRun_u24lambda_u24210.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, firstMedia.getType().getValue());
                            $this$cmdRun_u24lambda_u24210.put("mime_type", firstMedia.getMimeType());
                            $this$cmdRun_u24lambda_u24210.put("path", outputPath);
                            $this$cmdRun_u24lambda_u24210.put("size", firstMedia.getData().length);
                            mediaFiles.put($this$cmdRun_u24lambda_u24210);
                        }
                    } else {
                        outputIsMedia2 = outputIsMedia;
                    }
                    Log.d("ModelUseImage", "handler text fallback: path=" + outputPath + " textLen=" + response.getText().length() + " mediaAttachments=" + response.getMediaAttachments().size() + " outputIsMedia=" + outputIsMedia2);
                    parentFile = hostFile.getParentFile();
                    if (parentFile != null) {
                        Boolean.valueOf(parentFile.mkdirs());
                    }
                    FilesKt.writeText$default(hostFile, response.getText(), null, 2, null);
                    Unit unit5 = Unit.INSTANCE;
                } else {
                    base = base;
                    mutableList = mutableList;
                    appliedExtras = appliedExtras;
                    if (!response.getMediaAttachments().isEmpty()) {
                        attachDir = modelUseOffloadHandler2.sessionScopedHostFile("/var/minis/attachments", sessionId);
                        if (attachDir == null) {
                            attachDir = PRootKernel.INSTANCE.resolveHostPath("/var/minis/attachments");
                        }
                        if (attachDir != null) {
                            attachDir.mkdirs();
                            it = response.getMediaAttachments().iterator();
                            i = 0;
                            while (it.hasNext()) {
                                int idx3 = i;
                                int i4 = i + 1;
                                LLMMediaAttachment media3 = (LLMMediaAttachment) it.next();
                                String ext3 = modelUseOffloadHandler2.mimeToExt(media3.getMimeType());
                                Iterator it9 = it;
                                String fileName3 = "model-use-" + modelSlug + "-" + ts + "-" + idx3 + "." + ext3;
                                File hostFile4 = new File(attachDir, fileName3);
                                File attachDir4 = attachDir;
                                FilesKt.writeBytes(hostFile4, media3.getData());
                                String responsePath3 = "/var/minis/attachments/" + fileName3;
                                modelUseOffloadHandler2.logModelUseWrite(responsePath3, hostFile4, sessionId);
                                JSONObject $this$cmdRun_u24lambda_u24211 = new JSONObject();
                                $this$cmdRun_u24lambda_u24211.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, media3.getType().getValue());
                                $this$cmdRun_u24lambda_u24211.put("mime_type", media3.getMimeType());
                                $this$cmdRun_u24lambda_u24211.put("path", responsePath3);
                                $this$cmdRun_u24lambda_u24211.put("size", media3.getData().length);
                                mediaFiles.put($this$cmdRun_u24lambda_u24211);
                                it = it9;
                                i = i4;
                                attachDir = attachDir4;
                                modelSlug = modelSlug;
                                sessionId = sessionId;
                            }
                        }
                    }
                }
                $this$cmdRun_u24lambda_u2429 = new JSONObject();
                $this$cmdRun_u24lambda_u2429.put("model", entry.getModel().getId());
                $this$cmdRun_u24lambda_u2429.put(str, response.getText());
                u = response.getUsage();
                if (u != null) {
                    JSONObject $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2429 = new JSONObject();
                    $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2429.put("input_tokens", u.getInputTokens());
                    $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2429.put("output_tokens", u.getOutputTokens());
                    Unit unit6 = Unit.INSTANCE;
                    $this$cmdRun_u24lambda_u2429.put("usage", $this$cmdRun_u24lambda_u2429_u24lambda_u2428_u24lambda_u2429);
                }
                if (outputPath != null) {
                    $this$cmdRun_u24lambda_u2429.put("output_file", outputPath);
                }
                if (mediaFiles.length() > 0) {
                    $this$cmdRun_u24lambda_u2429.put("media_files", mediaFiles);
                    $this$cmdRun_u24lambda_u2429.put("markdown", modelUseOffloadHandler2.markdownFor(mediaFiles));
                }
                return modelUseOffloadHandler2.attachCallFeedback(new NativeOffloadResult(0, $this$cmdRun_u24lambda_u2429.toString(2) + base), mutableList, appliedExtras);
            } catch (Throwable e) {
                Log.w(str12, "sendMessage failed for " + entry.getModel().getId() + ": " + e.getMessage(), e);
                String base2 = e.getMessage();
                if (base2 == null) {
                    base2 = "model_use_failed";
                }
                String hint = modelUseOffloadHandler2.imageParamHint(entry);
                String combined = hint.length() == 0 ? base2 : base2 + "\n\n" + hint;
                return new NativeOffloadResult(1, new JSONObject().put(str11, "model_use_failed").put("message", combined) + base);
            }
        } catch (AudioInputError e2) {
            JSONObject jSONObjectPut = new JSONObject().put("error", "audio_input_error");
            String message = e2.getMessage();
            if (message == null) {
                message = "audio input could not be parsed";
            }
            return new NativeOffloadResult(2, jSONObjectPut.put("message", message) + StringUtils.LF);
        } catch (ImageInputError e3) {
            JSONObject jSONObjectPut2 = new JSONObject().put("error", "image_input_error");
            String message2 = e3.getMessage();
            if (message2 == null) {
                message2 = "image input could not be resolved";
            }
            return new NativeOffloadResult(2, jSONObjectPut2.put("message", message2) + StringUtils.LF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cmdRun$lambda$17(ParsedMessage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ImageGenConfig;", "", PageDialog.PROMPT, "", "n", "", "size", "quality", "endpointOverride", "Lcom/openminis/app/data/model/ImageEndpointMode;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ImageEndpointMode;)V", "getPrompt", "()Ljava/lang/String;", "getN", "()I", "getSize", "getQuality", "getEndpointOverride", "()Lcom/openminis/app/data/model/ImageEndpointMode;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class ImageGenConfig {
        private final ImageEndpointMode endpointOverride;
        private final int n;
        private final String prompt;
        private final String quality;
        private final String size;

        public ImageGenConfig() {
            this(null, 0, null, null, null, 31, null);
        }

        public static /* synthetic */ ImageGenConfig copy$default(ImageGenConfig imageGenConfig, String str, int i, String str2, String str3, ImageEndpointMode imageEndpointMode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = imageGenConfig.prompt;
            }
            if ((i2 & 2) != 0) {
                i = imageGenConfig.n;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                str2 = imageGenConfig.size;
            }
            String str4 = str2;
            if ((i2 & 8) != 0) {
                str3 = imageGenConfig.quality;
            }
            String str5 = str3;
            if ((i2 & 16) != 0) {
                imageEndpointMode = imageGenConfig.endpointOverride;
            }
            return imageGenConfig.copy(str, i3, str4, str5, imageEndpointMode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getN() {
            return this.n;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getQuality() {
            return this.quality;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ImageEndpointMode getEndpointOverride() {
            return this.endpointOverride;
        }

        public final ImageGenConfig copy(String prompt, int n, String size, String quality, ImageEndpointMode endpointOverride) {
            return new ImageGenConfig(prompt, n, size, quality, endpointOverride);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageGenConfig)) {
                return false;
            }
            ImageGenConfig imageGenConfig = (ImageGenConfig) other;
            return Intrinsics.areEqual(this.prompt, imageGenConfig.prompt) && this.n == imageGenConfig.n && Intrinsics.areEqual(this.size, imageGenConfig.size) && Intrinsics.areEqual(this.quality, imageGenConfig.quality) && this.endpointOverride == imageGenConfig.endpointOverride;
        }

        public int hashCode() {
            return ((((((((this.prompt == null ? 0 : this.prompt.hashCode()) * 31) + Integer.hashCode(this.n)) * 31) + (this.size == null ? 0 : this.size.hashCode())) * 31) + (this.quality == null ? 0 : this.quality.hashCode())) * 31) + (this.endpointOverride != null ? this.endpointOverride.hashCode() : 0);
        }

        public String toString() {
            return "ImageGenConfig(prompt=" + this.prompt + ", n=" + this.n + ", size=" + this.size + ", quality=" + this.quality + ", endpointOverride=" + this.endpointOverride + ")";
        }

        public ImageGenConfig(String prompt, int n, String size, String quality, ImageEndpointMode endpointOverride) {
            this.prompt = prompt;
            this.n = n;
            this.size = size;
            this.quality = quality;
            this.endpointOverride = endpointOverride;
        }

        public /* synthetic */ ImageGenConfig(String str, int i, String str2, String str3, ImageEndpointMode imageEndpointMode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : imageEndpointMode);
        }

        public final String getPrompt() {
            return this.prompt;
        }

        public final int getN() {
            return this.n;
        }

        public final String getSize() {
            return this.size;
        }

        public final String getQuality() {
            return this.quality;
        }

        public final ImageEndpointMode getEndpointOverride() {
            return this.endpointOverride;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:117:0x01bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    private final ImageGenConfig parseImageGenConfig(String inputJson) {
        JSONObject jSONObject;
        ImageEndpointMode imageEndpointMode;
        int iOptInt;
        T t;
        try {
            String string = StringsKt.trim((CharSequence) inputJson).toString();
            jSONObject = StringsKt.startsWith$default(string, "{", false, 2, (Object) null) ? new JSONObject(string) : null;
        } catch (Throwable th) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return new ImageGenConfig(null, 0, null, null, null, 31, null);
        }
        JSONObject jSONObject2 = jSONObject;
        int iMax = 1;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("generation_config");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.has("n")) {
                iOptInt = jSONObjectOptJSONObject.optInt("n", 1);
            } else {
                iOptInt = jSONObjectOptJSONObject.has("number_of_images") ? jSONObjectOptJSONObject.optInt("number_of_images", 1) : 1;
            }
            iMax = Math.max(1, iOptInt);
            String strSafeOptString = JsonExtKt.safeOptString(jSONObjectOptJSONObject, "size", "");
            if (strSafeOptString.length() == 0) {
                String strSafeOptString2 = JsonExtKt.safeOptString(jSONObjectOptJSONObject, "image_size", "");
                if (strSafeOptString2.length() == 0) {
                    strSafeOptString2 = null;
                }
                t = strSafeOptString2;
            } else {
                t = strSafeOptString;
            }
            objectRef.element = t;
            String strSafeOptString3 = JsonExtKt.safeOptString(jSONObjectOptJSONObject, "quality", "");
            if (strSafeOptString3.length() == 0) {
                strSafeOptString3 = 0;
            }
            objectRef2.element = strSafeOptString3;
        }
        String strSafeOptString4 = JsonExtKt.safeOptString(jSONObject2, PageDialog.PROMPT, "");
        if (!(strSafeOptString4.length() > 0)) {
            strSafeOptString4 = null;
        }
        String str = strSafeOptString4 != null ? strSafeOptString4 : null;
        if (jSONObject2.has("n")) {
            iMax = Math.max(1, jSONObject2.optInt("n", iMax));
        }
        T tSafeOptString = JsonExtKt.safeOptString(jSONObject2, "size", "");
        if (!(((CharSequence) tSafeOptString).length() > 0)) {
            tSafeOptString = 0;
        }
        if (tSafeOptString != 0) {
            objectRef.element = tSafeOptString;
        }
        T tSafeOptString2 = JsonExtKt.safeOptString(jSONObject2, "quality", "");
        if (!(((CharSequence) tSafeOptString2).length() > 0)) {
            tSafeOptString2 = 0;
        }
        if (tSafeOptString2 != 0) {
            objectRef2.element = tSafeOptString2;
        }
        String strSafeOptString5 = JsonExtKt.safeOptString(jSONObject2, "image_endpoint", "");
        if (strSafeOptString5.length() == 0) {
            String strSafeOptString6 = JsonExtKt.safeOptString(jSONObject2, "endpoint", "");
            if (strSafeOptString6.length() == 0) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("generation_config");
                String strSafeOptString7 = jSONObjectOptJSONObject2 != null ? JsonExtKt.safeOptString(jSONObjectOptJSONObject2, "image_endpoint", "") : null;
                strSafeOptString6 = strSafeOptString7 != null ? strSafeOptString7 : "";
            }
            strSafeOptString5 = strSafeOptString6;
        }
        String lowerCase = strSafeOptString5.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "images-gen":
                imageEndpointMode = ImageEndpointMode.imagesGenerations;
                break;
            case "chat-completions":
                imageEndpointMode = ImageEndpointMode.chatCompletions;
                break;
            case "images_generations":
                imageEndpointMode = ImageEndpointMode.imagesGenerations;
                break;
            case "auto":
                imageEndpointMode = ImageEndpointMode.auto;
                break;
            case "chat":
            case "chat_completions":
                imageEndpointMode = ImageEndpointMode.chatCompletions;
                break;
            case "images-generations":
                imageEndpointMode = ImageEndpointMode.imagesGenerations;
                break;
            default:
                imageEndpointMode = null;
                break;
        }
        return new ImageGenConfig(str, iMax, (String) objectRef.element, (String) objectRef2.element, imageEndpointMode);
    }

    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003JC\u0010\u0011\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ImagePassthrough;", "", ChatSearchUnits.BODY, "", "", "headers", "path", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "getBody", "()Ljava/util/Map;", "getHeaders", "getPath", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ImagePassthrough {
        private final Map<String, Object> body;
        private final Map<String, String> headers;
        private final String path;

        public ImagePassthrough() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ImagePassthrough copy$default(ImagePassthrough imagePassthrough, Map map, Map map2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                map = imagePassthrough.body;
            }
            if ((i & 2) != 0) {
                map2 = imagePassthrough.headers;
            }
            if ((i & 4) != 0) {
                str = imagePassthrough.path;
            }
            return imagePassthrough.copy(map, map2, str);
        }

        public final Map<String, Object> component1() {
            return this.body;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final ImagePassthrough copy(Map<String, ? extends Object> body, Map<String, String> headers, String path) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new ImagePassthrough(body, headers, path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImagePassthrough)) {
                return false;
            }
            ImagePassthrough imagePassthrough = (ImagePassthrough) other;
            return Intrinsics.areEqual(this.body, imagePassthrough.body) && Intrinsics.areEqual(this.headers, imagePassthrough.headers) && Intrinsics.areEqual(this.path, imagePassthrough.path);
        }

        public int hashCode() {
            return (((this.body.hashCode() * 31) + this.headers.hashCode()) * 31) + (this.path == null ? 0 : this.path.hashCode());
        }

        public String toString() {
            return "ImagePassthrough(body=" + this.body + ", headers=" + this.headers + ", path=" + this.path + ")";
        }

        public ImagePassthrough(Map<String, ? extends Object> body, Map<String, String> headers, String path) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.body = body;
            this.headers = headers;
            this.path = path;
        }

        public /* synthetic */ ImagePassthrough(Map map, Map map2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? null : str);
        }

        public final Map<String, Object> getBody() {
            return this.body;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ImagePassthrough parseImagePassthrough$default(ModelUseOffloadHandler modelUseOffloadHandler, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new ArrayList();
        }
        return modelUseOffloadHandler.parseImagePassthrough(str, list);
    }

    private final ImagePassthrough parseImagePassthrough(String inputJson, List<String> warnings) {
        JSONObject jSONObject;
        try {
            String t = StringsKt.trim((CharSequence) inputJson).toString();
            jSONObject = StringsKt.startsWith$default(t, "{", false, 2, (Object) null) ? new JSONObject(t) : null;
        } catch (Throwable th) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            JSONObject obj = jSONObject;
            LinkedHashMap body = new LinkedHashMap();
            Iterator<String> itKeys = obj.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                if (!this.imageReservedKeys.contains(key)) {
                    body.put(key, obj.opt(key));
                }
            }
            Object raw = obj.opt("extra_body");
            if (raw != null) {
                if (Intrinsics.areEqual(raw, JSONObject.NULL)) {
                    raw = null;
                }
                if (raw != null) {
                    if (raw instanceof JSONObject) {
                        Iterator<String> itKeys2 = ((JSONObject) raw).keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String key2 = itKeys2.next();
                            body.put(key2, ((JSONObject) raw).opt(key2));
                        }
                    } else {
                        warnings.add("extra_body is not a JSON object (actual type: " + jsonTypeName(raw) + ") — ignored. Wrap your fields in an object: \"extra_body\":{...}.");
                    }
                }
            }
            LinkedHashMap headers = new LinkedHashMap();
            Object raw2 = obj.opt("extra_headers");
            if (raw2 != null) {
                if (Intrinsics.areEqual(raw2, JSONObject.NULL)) {
                    raw2 = null;
                }
                if (raw2 != null) {
                    if (raw2 instanceof JSONObject) {
                        Iterator<String> itKeys3 = ((JSONObject) raw2).keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                        while (itKeys3.hasNext()) {
                            String key3 = itKeys3.next();
                            Object v = ((JSONObject) raw2).opt(key3);
                            if (v instanceof String) {
                                headers.put(key3, v);
                            } else {
                                warnings.add("extra_headers." + key3 + " value is not a string (actual type: " + jsonTypeName(v) + ") — this header was ignored. Header values must be JSON strings.");
                            }
                        }
                    } else {
                        warnings.add("extra_headers is not a JSON object (actual type: " + jsonTypeName(raw2) + ") — all custom headers were ignored.");
                    }
                }
            }
            String it = StringsKt.trim((CharSequence) JsonExtKt.safeOptString(obj, "endpoint_path", "")).toString();
            String path = it.length() > 0 ? it : null;
            return new ImagePassthrough(body, headers, path);
        }
        return new ImagePassthrough(null, null, null, 7, null);
    }

    private final String jsonTypeName(Object v) {
        if (v == null || Intrinsics.areEqual(v, JSONObject.NULL)) {
            return AbstractJsonLexerKt.NULL;
        }
        if (v instanceof String) {
            return "string";
        }
        if (v instanceof Boolean) {
            return "bool";
        }
        if (v instanceof Number) {
            return "number";
        }
        if (v instanceof JSONArray) {
            return "array";
        }
        if (v instanceof JSONObject) {
            return "object";
        }
        String simpleName = v.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final NativeOffloadResult attachCallFeedback(NativeOffloadResult result, List<String> warnings, JSONObject extras) throws JSONException {
        if (warnings.isEmpty() && (extras == null || extras.length() == 0)) {
            return result;
        }
        JSONObject body = null;
        try {
            String t = StringsKt.trim((CharSequence) result.getOutput()).toString();
            if (StringsKt.startsWith$default(t, "{", false, 2, (Object) null)) {
                body = new JSONObject(t);
            }
        } catch (Throwable th) {
        }
        if (body == null) {
            return result;
        }
        if (!warnings.isEmpty()) {
            LinkedHashSet merged = new LinkedHashSet();
            JSONArray arr = body.optJSONArray("warnings");
            if (arr != null) {
                int length = arr.length();
                for (int i = 0; i < length; i++) {
                    String it = arr.optString(i);
                    if (it != null) {
                        merged.add(it);
                    }
                }
            }
            merged.addAll(warnings);
            body.put("warnings", new JSONArray((Collection) CollectionsKt.toList(merged)));
        }
        if (extras != null && extras.length() > 0 && !body.has("applied_extras")) {
            body.put("applied_extras", extras);
        }
        return new NativeOffloadResult(result.getExitCode(), body.toString(2) + StringUtils.LF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u0017\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\fHÆ\u0003Jq\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$PassthroughSpec;", "", "active", "", "endpoint", "", "method", "headers", "", ChatSearchUnits.BODY, "bodyMode", "warnings", "", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getActive", "()Z", "getEndpoint", "()Ljava/lang/String;", "getMethod", "getHeaders", "()Ljava/util/Map;", "getBody", "getBodyMode", "getWarnings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class PassthroughSpec {
        private final boolean active;
        private final Map<String, Object> body;
        private final String bodyMode;
        private final String endpoint;
        private final Map<String, String> headers;
        private final String method;
        private final List<String> warnings;

        public PassthroughSpec() {
            this(false, null, null, null, null, null, null, 127, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PassthroughSpec copy$default(PassthroughSpec passthroughSpec, boolean z, String str, String str2, Map map, Map map2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = passthroughSpec.active;
            }
            if ((i & 2) != 0) {
                str = passthroughSpec.endpoint;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = passthroughSpec.method;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                map = passthroughSpec.headers;
            }
            Map map3 = map;
            if ((i & 16) != 0) {
                map2 = passthroughSpec.body;
            }
            Map map4 = map2;
            if ((i & 32) != 0) {
                str3 = passthroughSpec.bodyMode;
            }
            String str6 = str3;
            if ((i & 64) != 0) {
                list = passthroughSpec.warnings;
            }
            return passthroughSpec.copy(z, str4, str5, map3, map4, str6, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEndpoint() {
            return this.endpoint;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        public final Map<String, String> component4() {
            return this.headers;
        }

        public final Map<String, Object> component5() {
            return this.body;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBodyMode() {
            return this.bodyMode;
        }

        public final List<String> component7() {
            return this.warnings;
        }

        public final PassthroughSpec copy(boolean active, String endpoint, String method, Map<String, String> headers, Map<String, ? extends Object> body, String bodyMode, List<String> warnings) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(bodyMode, "bodyMode");
            Intrinsics.checkNotNullParameter(warnings, "warnings");
            return new PassthroughSpec(active, endpoint, method, headers, body, bodyMode, warnings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassthroughSpec)) {
                return false;
            }
            PassthroughSpec passthroughSpec = (PassthroughSpec) other;
            return this.active == passthroughSpec.active && Intrinsics.areEqual(this.endpoint, passthroughSpec.endpoint) && Intrinsics.areEqual(this.method, passthroughSpec.method) && Intrinsics.areEqual(this.headers, passthroughSpec.headers) && Intrinsics.areEqual(this.body, passthroughSpec.body) && Intrinsics.areEqual(this.bodyMode, passthroughSpec.bodyMode) && Intrinsics.areEqual(this.warnings, passthroughSpec.warnings);
        }

        public int hashCode() {
            return (((((((((((Boolean.hashCode(this.active) * 31) + (this.endpoint == null ? 0 : this.endpoint.hashCode())) * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.body.hashCode()) * 31) + this.bodyMode.hashCode()) * 31) + this.warnings.hashCode();
        }

        public String toString() {
            return "PassthroughSpec(active=" + this.active + ", endpoint=" + this.endpoint + ", method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ", bodyMode=" + this.bodyMode + ", warnings=" + this.warnings + ")";
        }

        public PassthroughSpec(boolean active, String endpoint, String method, Map<String, String> headers, Map<String, ? extends Object> body, String bodyMode, List<String> warnings) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(bodyMode, "bodyMode");
            Intrinsics.checkNotNullParameter(warnings, "warnings");
            this.active = active;
            this.endpoint = endpoint;
            this.method = method;
            this.headers = headers;
            this.body = body;
            this.bodyMode = bodyMode;
            this.warnings = warnings;
        }

        public /* synthetic */ PassthroughSpec(boolean z, String str, String str2, Map map, Map map2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? ShareTarget.METHOD_POST : str2, (i & 8) != 0 ? MapsKt.emptyMap() : map, (i & 16) != 0 ? MapsKt.emptyMap() : map2, (i & 32) != 0 ? "merge" : str3, (i & 64) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final boolean getActive() {
            return this.active;
        }

        public final String getEndpoint() {
            return this.endpoint;
        }

        public final String getMethod() {
            return this.method;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final Map<String, Object> getBody() {
            return this.body;
        }

        public final String getBodyMode() {
            return this.bodyMode;
        }

        public final List<String> getWarnings() {
            return this.warnings;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0293  */
    /* JADX WARN: Code duplicated, block: B:80:0x0207  */
    private final PassthroughSpec parsePassthroughEnvelope(String inputJson) {
        JSONObject jSONObject;
        String str;
        String lowerCase;
        String m;
        boolean looksLikeShape;
        char c = 0;
        try {
            String t = StringsKt.trim((CharSequence) inputJson).toString();
            jSONObject = StringsKt.startsWith$default(t, "{", false, 2, (Object) null) ? new JSONObject(t) : null;
        } catch (Throwable th) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return new PassthroughSpec(false, null, null, null, null, null, null, 127, null);
        }
        JSONObject obj = jSONObject;
        List warnings = new ArrayList();
        Object envRaw = obj.opt("passthrough");
        JSONObject env = envRaw instanceof JSONObject ? (JSONObject) envRaw : null;
        if (env == null) {
            if (envRaw != null && !Intrinsics.areEqual(envRaw, JSONObject.NULL)) {
                warnings.add("Top-level 'passthrough' is not a JSON object (actual type: " + jsonTypeName(envRaw) + ") — it was ignored and this call ran in STANDARD mode. Expected shape: {\"passthrough\":{\"endpoint\":...,\"body\":{...}}}.");
                return new PassthroughSpec(false, null, null, null, null, null, warnings, 63, null);
            }
            Set envelopeKeys = SetsKt.setOf((Object[]) new String[]{"endpoint", ChatSearchUnits.BODY, "body_mode", "headers", "method"});
            Iterator<String> itKeys = obj.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                if (Intrinsics.areEqual(key, "passthrough")) {
                    c = 0;
                } else if (!this.imageReservedKeys.contains(key)) {
                    Object objOpt = obj.opt(key);
                    JSONObject v = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                    if (v != null) {
                        Intrinsics.checkNotNull(key);
                        String lowerCase2 = key.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        String normalized = StringsKt.replace$default(StringsKt.replace$default(lowerCase2, "_", "", false, 4, (Object) null), "-", "", false, 4, (Object) null);
                        String[] strArr = new String[4];
                        strArr[c] = "passthrough";
                        strArr[1] = "passthru";
                        strArr[2] = "passthough";
                        strArr[3] = "pathrough";
                        boolean looksLikeName = SetsKt.setOf((Object[]) strArr).contains(normalized);
                        Iterator<String> itKeys2 = v.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        Sequence $this$any$iv = SequencesKt.asSequence(itKeys2);
                        Iterator it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                looksLikeShape = false;
                                break;
                            }
                            Object element$iv = it.next();
                            String it2 = (String) element$iv;
                            if (envelopeKeys.contains(it2)) {
                                looksLikeShape = true;
                                break;
                            }
                        }
                        if (looksLikeName || looksLikeShape) {
                            warnings.add("Top-level key '" + key + "' looks like a passthrough envelope, but the exact key must be lowercase 'passthrough' — it was ignored and this call ran in STANDARD mode.");
                            c = 0;
                        } else {
                            c = 0;
                        }
                    }
                }
            }
            return new PassthroughSpec(false, null, null, null, null, null, warnings, 63, null);
        }
        String str2 = null;
        Object epRaw = env.opt("endpoint");
        if (epRaw != null) {
            if (Intrinsics.areEqual(epRaw, JSONObject.NULL)) {
                epRaw = null;
            }
            if (epRaw != null) {
                String str3 = epRaw instanceof String ? (String) epRaw : null;
                String ep = str3 != null ? StringsKt.trim((CharSequence) str3).toString() : null;
                String str4 = ep;
                if (str4 == null || str4.length() == 0) {
                    warnings.add("passthrough.endpoint is not a non-empty string (actual type: " + jsonTypeName(epRaw) + ") — ignored; the default chat/completions path was used.");
                } else {
                    str2 = ep;
                }
            }
        }
        Object mRaw = env.opt("method");
        if (mRaw == null) {
            str = ShareTarget.METHOD_POST;
        } else {
            if (Intrinsics.areEqual(mRaw, JSONObject.NULL)) {
                mRaw = null;
            }
            if (mRaw != null) {
                Set allowed = SetsKt.setOf((Object[]) new String[]{ShareTarget.METHOD_GET, ShareTarget.METHOD_POST, "PUT", "DELETE", "PATCH"});
                String str5 = mRaw instanceof String ? (String) mRaw : null;
                if (str5 != null) {
                    m = str5.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(m, "toUpperCase(...)");
                } else {
                    m = null;
                }
                if (m == null || !allowed.contains(m)) {
                    String desc = mRaw instanceof String ? (String) mRaw : null;
                    if (desc == null) {
                        desc = jsonTypeName(mRaw);
                    }
                    warnings.add("method value '" + desc + "' is not supported (supported: GET/POST/PUT/DELETE/PATCH) — sent as POST.");
                    str = ShareTarget.METHOD_POST;
                } else {
                    str = m;
                }
            } else {
                str = ShareTarget.METHOD_POST;
            }
        }
        LinkedHashMap headers = new LinkedHashMap();
        Object hRaw = env.opt("headers");
        if (hRaw != null) {
            if (Intrinsics.areEqual(hRaw, JSONObject.NULL)) {
                hRaw = null;
            }
            if (hRaw != null) {
                int i = 0;
                if (hRaw instanceof JSONObject) {
                    Iterator<String> itKeys3 = ((JSONObject) hRaw).keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String key2 = itKeys3.next();
                        Object v2 = ((JSONObject) hRaw).opt(key2);
                        if (v2 instanceof String) {
                            headers.put(key2, v2);
                        } else {
                            warnings.add("passthrough.headers." + key2 + " value is not a string (actual type: " + jsonTypeName(v2) + ") — this header was ignored. Header values must be JSON strings.");
                            i = i;
                            itKeys3 = itKeys3;
                        }
                    }
                } else {
                    warnings.add("passthrough.headers is not a JSON object (actual type: " + jsonTypeName(hRaw) + ") — all custom headers were ignored.");
                }
            }
        }
        LinkedHashMap body = new LinkedHashMap();
        Object bRaw = env.opt(ChatSearchUnits.BODY);
        if (bRaw != null) {
            if (Intrinsics.areEqual(bRaw, JSONObject.NULL)) {
                bRaw = null;
            }
            if (bRaw != null) {
                if (bRaw instanceof JSONObject) {
                    Iterator<String> itKeys4 = ((JSONObject) bRaw).keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys4, "keys(...)");
                    while (itKeys4.hasNext()) {
                        String key3 = itKeys4.next();
                        body.put(key3, ((JSONObject) bRaw).opt(key3));
                    }
                } else {
                    warnings.add("passthrough.body is not a JSON object (actual type: " + jsonTypeName(bRaw) + ") — ignored. Wrap your body fields in an object: \"body\":{...}.");
                }
            }
        }
        String str6 = "merge";
        Object bmRaw = env.opt("body_mode");
        if (bmRaw != null) {
            if (Intrinsics.areEqual(bmRaw, JSONObject.NULL)) {
                bmRaw = null;
            }
            if (bmRaw != null) {
                String str7 = bmRaw instanceof String ? (String) bmRaw : null;
                if (str7 != null) {
                    lowerCase = str7.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                String bm = lowerCase;
                if (bm == null || !SetsKt.setOf((Object[]) new String[]{"merge", "replace"}).contains(bm)) {
                    String desc2 = bmRaw instanceof String ? (String) bmRaw : null;
                    if (desc2 == null) {
                        desc2 = jsonTypeName(bmRaw);
                    }
                    warnings.add("body_mode value '" + desc2 + "' is invalid (only merge/replace are supported) — treated as merge.");
                } else {
                    str6 = bm;
                }
            }
        }
        return new PassthroughSpec(true, str2, str, headers, body, str6, warnings);
    }

    private final Map<String, Object> parseChatExtraBody(String inputJson, List<String> warnings) {
        JSONObject jSONObject;
        try {
            String t = StringsKt.trim((CharSequence) inputJson).toString();
            jSONObject = StringsKt.startsWith$default(t, "{", false, 2, (Object) null) ? new JSONObject(t) : null;
        } catch (Throwable th) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            JSONObject obj = jSONObject;
            Object raw = obj.opt("extra_body");
            if (raw != null) {
                if (Intrinsics.areEqual(raw, JSONObject.NULL)) {
                    raw = null;
                }
                if (raw != null) {
                    JSONObject extra = raw instanceof JSONObject ? (JSONObject) raw : null;
                    if (extra == null) {
                        warnings.add("extra_body is not a JSON object (actual type: " + jsonTypeName(raw) + ") — ignored. Wrap your fields in an object: \"extra_body\":{...}.");
                        return MapsKt.emptyMap();
                    }
                    LinkedHashMap out = new LinkedHashMap();
                    Iterator<String> itKeys = extra.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        out.put(key, extra.opt(key));
                    }
                    return out;
                }
            }
            return MapsKt.emptyMap();
        }
        return MapsKt.emptyMap();
    }

    private final Map<String, String> parseExtraHeaders(String inputJson, List<String> warnings) {
        JSONObject jSONObject;
        try {
            String t = StringsKt.trim((CharSequence) inputJson).toString();
            jSONObject = StringsKt.startsWith$default(t, "{", false, 2, (Object) null) ? new JSONObject(t) : null;
        } catch (Throwable th) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            JSONObject obj = jSONObject;
            Object raw = obj.opt("extra_headers");
            if (raw != null) {
                if (Intrinsics.areEqual(raw, JSONObject.NULL)) {
                    raw = null;
                }
                if (raw != null) {
                    JSONObject hdrs = raw instanceof JSONObject ? (JSONObject) raw : null;
                    if (hdrs == null) {
                        warnings.add("extra_headers is not a JSON object (actual type: " + jsonTypeName(raw) + ") — all custom headers were ignored.");
                        return MapsKt.emptyMap();
                    }
                    LinkedHashMap out = new LinkedHashMap();
                    Iterator<String> itKeys = hdrs.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Object v = hdrs.opt(key);
                        if (v instanceof String) {
                            out.put(key, v);
                        } else {
                            warnings.add("extra_headers." + key + " value is not a string (actual type: " + jsonTypeName(v) + ") — this header was ignored. Header values must be JSON strings.");
                        }
                    }
                    return out;
                }
            }
            return MapsKt.emptyMap();
        }
        return MapsKt.emptyMap();
    }

    private final String parseCustomEndpointPath(String inputJson) {
        JSONObject jSONObject;
        try {
            String t = StringsKt.trim((CharSequence) inputJson).toString();
            jSONObject = StringsKt.startsWith$default(t, "{", false, 2, (Object) null) ? new JSONObject(t) : null;
        } catch (Throwable th) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        JSONObject obj = jSONObject;
        String strSafeOptString = JsonExtKt.safeOptString(obj, "image_endpoint", "");
        if (strSafeOptString.length() == 0) {
            strSafeOptString = JsonExtKt.safeOptString(obj, "endpoint", "");
        }
        String raw = StringsKt.trim((CharSequence) strSafeOptString).toString();
        if (StringsKt.startsWith$default(raw, "/", false, 2, (Object) null)) {
            return raw;
        }
        return null;
    }

    private final NativeOffloadResult performRawPassthrough(PassthroughSpec spec, ModelEntry entry, OpenAIProvider openAI, String systemPrompt, List<LLMMessage> messages, int maxTokens, String outputPath, String sessionId) throws JSONException {
        JSONObject baseline;
        List warnings = CollectionsKt.toMutableList((Collection) spec.getWarnings());
        if (Intrinsics.areEqual(spec.getBodyMode(), "replace")) {
            if (spec.getBody().isEmpty()) {
                warnings.add("body_mode=replace but body is empty or missing — this request was sent with NO body. If that is not what you intended, check that your fields are nested inside passthrough.body (not at the top level).");
                baseline = null;
            } else {
                baseline = new JSONObject();
                for (Map.Entry<String, Object> entry2 : spec.getBody().entrySet()) {
                    String k = entry2.getKey();
                    Object v = entry2.getValue();
                    baseline.put(k, v == null ? JSONObject.NULL : v);
                }
            }
        } else {
            baseline = new JSONObject().put("model", entry.getModel().getId());
            if (!messages.isEmpty()) {
                JSONArray arr = new JSONArray();
                String str = systemPrompt;
                if (!(str == null || str.length() == 0)) {
                    arr.put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "system").put("content", systemPrompt));
                }
                for (LLMMessage m : messages) {
                    arr.put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, m.getRole().getValue()).put("content", m.getContent()));
                }
                baseline.put("messages", arr);
                baseline.put("max_tokens", maxTokens);
                baseline.put("stream", false);
            }
            for (Map.Entry<String, Object> entry3 : spec.getBody().entrySet()) {
                String k2 = entry3.getKey();
                Object v2 = entry3.getValue();
                baseline.put(k2, v2 == null ? JSONObject.NULL : v2);
            }
            baseline.put("model", entry.getModel().getId());
        }
        JSONObject bodyObject = baseline;
        try {
            try {
                OpenAIProvider.RawPassthroughResult result = (OpenAIProvider.RawPassthroughResult) BuildersKt__BuildersKt.runBlocking$default(null, new ModelUseOffloadHandler$performRawPassthrough$result$1(openAI, spec, bodyObject, null), 1, null);
                JSONObject jSONObjectPut = new JSONObject().put("passthrough", true).put("http_status", result.getStatus());
                Object contentType = result.getContentType();
                if (contentType == null) {
                    contentType = JSONObject.NULL;
                }
                JSONObject out = jSONObjectPut.put("content_type", contentType).put("bytes", result.getData().length).put("endpoint_url", result.getUrl()).put("body_mode", spec.getBodyMode()).put("model_id", entry.getModel().getId());
                if (outputPath != null) {
                    File fileSessionScopedHostFile = sessionScopedHostFile(outputPath, sessionId);
                    if (fileSessionScopedHostFile == null) {
                        fileSessionScopedHostFile = PRootKernel.INSTANCE.resolveHostPath(outputPath);
                    }
                    File hostFile = fileSessionScopedHostFile;
                    if (hostFile == null) {
                        out.put("output_error", "Could not resolve --output '" + outputPath + "'");
                        byte[] data = result.getData();
                        Intrinsics.checkNotNull(out);
                        inlineTextIfPossible(data, out);
                    } else {
                        try {
                            File parentFile = hostFile.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FilesKt.writeBytes(hostFile, result.getData());
                            logModelUseWrite(outputPath, hostFile, sessionId);
                            out.put("output_file", outputPath);
                        } catch (Throwable e) {
                            out.put("output_error", "Could not write --output at " + outputPath + ": " + e.getMessage());
                            byte[] data2 = result.getData();
                            Intrinsics.checkNotNull(out);
                            inlineTextIfPossible(data2, out);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                } else {
                    byte[] data3 = result.getData();
                    Intrinsics.checkNotNull(out);
                    inlineTextIfPossible(data3, out);
                }
                if (result.getStatus() < 200 || result.getStatus() >= 300) {
                    out.put("error_hint", "Provider returned HTTP " + result.getStatus() + "; the raw response body (output file or inline) is unmodified.");
                }
                if (!warnings.isEmpty()) {
                    out.put("warnings", new JSONArray((Collection) warnings));
                }
                Log.i(TAG, "[ModelUseRoute] raw-passthrough done status=" + result.getStatus() + " bytes=" + result.getData().length + " url=" + result.getUrl() + " warnings=" + warnings.size());
                int status = result.getStatus();
                int code = ((200 > status || status >= 300) ? 0 : 1) ^ 1;
                return new NativeOffloadResult(code, out.toString(2) + StringUtils.LF);
            } catch (Throwable th) {
                e = th;
                Log.w(TAG, "raw passthrough failed: " + e.getMessage(), e);
                JSONObject jSONObjectPut2 = new JSONObject().put("error", "passthrough_failed");
                String message = e.getMessage();
                if (message == null) {
                    message = "passthrough request failed";
                }
                return new NativeOffloadResult(1, jSONObjectPut2.put("message", message) + StringUtils.LF);
            }
        } catch (Throwable th2) {
            e = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    private final void inlineTextIfPossible(byte[] data, JSONObject out) throws JSONException {
        String capped;
        boolean z;
        String text = null;
        try {
            String it = new String(data, Charsets.UTF_8);
            if (data.length == 0) {
                z = true;
            } else {
                byte[] bytes = it.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (Arrays.equals(bytes, data)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                text = it;
            }
        } catch (Throwable th) {
        }
        if (text != null) {
            if (text.length() > 65536) {
                String strSubstring = text.substring(0, 65536);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                capped = strSubstring + "…[truncated]";
            } else {
                capped = text;
            }
            out.put("response_text", capped);
            if (text.length() > 65536) {
                out.put("truncated", true);
                return;
            }
            return;
        }
        out.put("hint", "Response is binary (" + data.length + " bytes) and no --output was given — re-run with --output <path> to save it.");
    }

    private final boolean looksLikeEndpointMissing(String message) {
        String m = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(m, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) m, (CharSequence) "404", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "not found", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "no such endpoint", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "unknown endpoint", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "invalid url", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "method not allowed", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "unsupported route", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "405", false, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ NativeOffloadResult tryImageGenerationRoute$default(ModelUseOffloadHandler modelUseOffloadHandler, ModelEntry modelEntry, ProviderInstance providerInstance, LLMProvider lLMProvider, String str, List list, List list2, String str2, String str3, String str4, List list3, int i, Object obj) {
        List arrayList;
        if ((i & 512) == 0) {
            arrayList = list3;
        } else {
            arrayList = new ArrayList();
        }
        return modelUseOffloadHandler.tryImageGenerationRoute(modelEntry, providerInstance, lLMProvider, str, list, list2, str2, str3, str4, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008f A[PHI: r1
      0x008f: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v63 java.lang.String) binds: [B:26:0x0056, B:39:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    private final NativeOffloadResult tryImageGenerationRoute(ModelEntry entry, ProviderInstance instance, LLMProvider provider, String inputJson, List<ParsedMessage> fallbackPromptMessages, List<LLMMessage.ImagePart> inputImages, String outputPath, String outputExt, String sessionId, List<String> callWarnings) throws Throwable {
        String prompt;
        ImageEndpointMode imageEndpointMode;
        int i;
        NativeOffloadResult nativeOffloadResult;
        Object element$iv;
        ParsedMessage it;
        List<String> outputModalities = entry.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        List<String> list = outputModalities;
        boolean wantsImageOutput = list.contains(Verifier.IMAGE);
        OpenAIProvider openAI = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : null;
        if (wantsImageOutput && openAI != null) {
            ProviderType pType = instance.getProviderType();
            if ((pType != ProviderType.openAI && pType != ProviderType.openRouter && pType != ProviderType.xAI && pType != ProviderType.openAIResponses) || instance.getCredentialType() == ProviderCredential.oauth) {
                return null;
            }
            ImageGenConfig cfg = parseImageGenConfig(inputJson);
            String prompt2 = cfg.getPrompt();
            if (prompt2 != null) {
                prompt = prompt2;
            } else {
                ListIterator<ParsedMessage> listIterator = fallbackPromptMessages.listIterator(fallbackPromptMessages.size());
                do {
                    if (listIterator.hasPrevious()) {
                        element$iv = listIterator.previous();
                        it = (ParsedMessage) element$iv;
                    } else {
                        element$iv = null;
                        break;
                    }
                } while (!Intrinsics.areEqual(it.getRole(), "user"));
                ParsedMessage parsedMessage = (ParsedMessage) element$iv;
                prompt2 = parsedMessage != null ? parsedMessage.getContent() : null;
                if (prompt2 != null) {
                    prompt = prompt2;
                } else {
                    prompt = "";
                }
            }
            ImagePassthrough passthrough = parseImagePassthrough(inputJson, callWarnings);
            openAI.setImageExtraBody(passthrough.getBody());
            openAI.setImagePathOverride(passthrough.getPath());
            openAI.setImageExtraHeaders(passthrough.getHeaders());
            if (!passthrough.getBody().isEmpty() || passthrough.getPath() != null || !passthrough.getHeaders().isEmpty()) {
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sorted(passthrough.getBody().keySet()), ",", null, null, 0, null, null, 62, null);
                String path = passthrough.getPath();
                if (path == null) {
                    path = "<nil>";
                }
                Log.i(TAG, "[ModelUseRoute] PASSTHROUGH bodyKeys=[" + strJoinToString$default + "] pathOverride=" + path + " extraHeaderKeys=[" + CollectionsKt.joinToString$default(CollectionsKt.sorted(passthrough.getHeaders().keySet()), ",", null, null, 0, null, null, 62, null) + "]");
            }
            boolean isPureImageGenerator = list.contains(Verifier.IMAGE) && !list.contains("text");
            if (!inputImages.isEmpty() && !isPureImageGenerator) {
                Log.i(TAG, "[ModelUseRoute] input images present for " + entry.getModel().getId() + " (text+image model) — declining images route, falling through to chat so images are forwarded");
                return null;
            }
            if (cfg.getEndpointOverride() != null) {
                imageEndpointMode = cfg.getEndpointOverride();
            } else if (isPureImageGenerator) {
                imageEndpointMode = ImageEndpointMode.imagesGenerations;
            } else if (instance.getImageEndpointMode() != ImageEndpointMode.auto || instance.getImageEndpointResolved() == null) {
                imageEndpointMode = instance.getImageEndpointMode();
            } else {
                imageEndpointMode = instance.getImageEndpointResolved();
                Intrinsics.checkNotNull(imageEndpointMode);
            }
            ImageEndpointMode effectiveMode = imageEndpointMode;
            Log.i(TAG, "[ModelUseRoute] image route model=" + entry.getModel().getId() + " mode=" + instance.getImageEndpointMode() + " resolved=" + instance.getImageEndpointResolved() + " pure=" + isPureImageGenerator + " override=" + cfg.getEndpointOverride() + " effective=" + effectiveMode);
            if (effectiveMode == ImageEndpointMode.chatCompletions) {
                return null;
            }
            if (effectiveMode == ImageEndpointMode.imagesGenerations) {
                try {
                    i = 1;
                    try {
                        LLMResponse response = (LLMResponse) BuildersKt__BuildersKt.runBlocking$default(null, new ModelUseOffloadHandler$tryImageGenerationRoute$response$1(this, openAI, prompt, inputImages, cfg, null), 1, null);
                        return writeImageResult(entry, response, outputPath, outputExt, "images_generations", sessionId);
                    } catch (Throwable th) {
                        e = th;
                        Log.w(TAG, "[ModelUseRoute] images/" + (inputImages.isEmpty() ? "generations" : "edits") + " (forced) failed: " + e.getMessage(), e);
                        String hint = imageParamHint(entry);
                        String base = e.getMessage();
                        if (base == null) {
                            base = "image_generation_failed";
                        }
                        return new NativeOffloadResult(i, new JSONObject().put("error", r1).put("message", (hint.length() == 0 ? i : 0) != 0 ? base : base + "\n\n" + hint) + StringUtils.LF);
                    }
                } catch (Throwable th2) {
                    e = th2;
                    i = 1;
                }
            } else {
                try {
                    nativeOffloadResult = null;
                    try {
                        Object objRunBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new ModelUseOffloadHandler$tryImageGenerationRoute$response$2(this, openAI, prompt, inputImages, cfg, null), 1, null);
                        this.providerRepository.setImageEndpointResolved(instance.getId(), ImageEndpointMode.imagesGenerations);
                        LLMResponse response2 = (LLMResponse) objRunBlocking$default;
                        return writeImageResult(entry, response2, outputPath, outputExt, "images_generations", sessionId);
                    } catch (Throwable th3) {
                        e = th3;
                        String msg = e.getMessage();
                        if (msg == null) {
                            msg = "";
                        }
                        boolean routeMissing = ((e instanceof LLMError.ProviderError) || (e instanceof LLMError.InvalidApiKey)) && looksLikeEndpointMissing(msg);
                        if (routeMissing) {
                            Log.i(TAG, "[ModelUseRoute] auto probe → route missing (" + StringsKt.take(msg, 120) + ") — caching chat_completions, falling back");
                            this.providerRepository.setImageEndpointResolved(instance.getId(), ImageEndpointMode.chatCompletions);
                            return nativeOffloadResult;
                        }
                        Log.w(TAG, "[ModelUseRoute] auto probe failed (non-route): " + e.getMessage(), e);
                        String hint2 = imageParamHint(entry);
                        String base2 = e.getMessage();
                        if (base2 == null) {
                            base2 = "image_generation_failed";
                        }
                        return new NativeOffloadResult(1, new JSONObject().put("error", r11).put("message", (hint2.length() == 0 ? 1 : 0) != 0 ? base2 : base2 + "\n\n" + hint2) + StringUtils.LF);
                    }
                } catch (Throwable th4) {
                    e = th4;
                    nativeOffloadResult = null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object genOrEdit(OpenAIProvider openAI, String prompt, List<LLMMessage.ImagePart> list, ImageGenConfig cfg, Continuation<? super LLMResponse> continuation) {
        if (list.isEmpty()) {
            return OpenAIProvider.generateImage$default(openAI, prompt, cfg.getN(), cfg.getSize(), cfg.getQuality(), null, continuation, 16, null);
        }
        if (openAI.isAgnesImageModel()) {
            int n = cfg.getN();
            String size = cfg.getSize();
            String quality = cfg.getQuality();
            List<LLMMessage.ImagePart> $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                LLMMessage.ImagePart it = (LLMMessage.ImagePart) item$iv$iv;
                destination$iv$iv.add("data:" + it.getMimeType() + ";base64," + Base64.encodeToString(it.getData(), 2));
            }
            return openAI.generateImage(prompt, n, size, quality, (List) destination$iv$iv, continuation);
        }
        return openAI.editImage(prompt, list, cfg.getN(), cfg.getSize(), cfg.getQuality(), continuation);
    }

    private final NativeOffloadResult writeImageResult(ModelEntry entry, LLMResponse response, String outputPath, String outputExt, String endpointUsed, String sessionId) throws JSONException {
        String str = sessionId;
        JSONArray mediaFiles = new JSONArray();
        LLMMediaAttachment firstMedia = (LLMMediaAttachment) CollectionsKt.firstOrNull((List) response.getMediaAttachments());
        if (firstMedia == null) {
            return noMediaResult(entry, response.getText(), outputPath, endpointUsed);
        }
        long ts = System.currentTimeMillis() / ((long) 1000);
        String modelSlug = StringsKt.replace$default(entry.getModel().getId(), "/", "_", false, 4, (Object) null);
        if (outputPath != null) {
            File fileSessionScopedHostFile = sessionScopedHostFile(outputPath, str);
            if (fileSessionScopedHostFile != null || (fileSessionScopedHostFile = PRootKernel.INSTANCE.resolveHostPath(outputPath)) != null) {
                File hostFile = fileSessionScopedHostFile;
                boolean outputIsMedia = isImageExt(outputExt);
                if (outputIsMedia) {
                    File parentFile = hostFile.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FilesKt.writeBytes(hostFile, firstMedia.getData());
                    logModelUseWrite(outputPath, hostFile, str);
                    JSONObject $this$writeImageResult_u24lambda_u2468 = new JSONObject();
                    $this$writeImageResult_u24lambda_u2468.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, firstMedia.getType().getValue());
                    $this$writeImageResult_u24lambda_u2468.put("mime_type", firstMedia.getMimeType());
                    $this$writeImageResult_u24lambda_u2468.put("path", outputPath);
                    $this$writeImageResult_u24lambda_u2468.put("size", firstMedia.getData().length);
                    mediaFiles.put($this$writeImageResult_u24lambda_u2468);
                } else {
                    File parentFile2 = hostFile.getParentFile();
                    if (parentFile2 != null) {
                        parentFile2.mkdirs();
                    }
                    FilesKt.writeText$default(hostFile, response.getText(), null, 2, null);
                }
            } else {
                return new NativeOffloadResult(2, "omega-model-use run: cannot resolve --output '" + outputPath + "'\n");
            }
        } else if (!response.getMediaAttachments().isEmpty()) {
            File fileSessionScopedHostFile2 = sessionScopedHostFile("/var/minis/attachments", str);
            if (fileSessionScopedHostFile2 == null) {
                fileSessionScopedHostFile2 = PRootKernel.INSTANCE.resolveHostPath("/var/minis/attachments");
            }
            File attachDir = fileSessionScopedHostFile2;
            if (attachDir != null) {
                attachDir.mkdirs();
                Iterator it = response.getMediaAttachments().iterator();
                int i = 0;
                while (it.hasNext()) {
                    int idx = i;
                    int i2 = i + 1;
                    LLMMediaAttachment media = (LLMMediaAttachment) it.next();
                    LLMMediaAttachment firstMedia2 = firstMedia;
                    String ext = mimeToExt(media.getMimeType());
                    Iterator it2 = it;
                    String fileName = "model-use-" + modelSlug + "-" + ts + "-" + idx + "." + ext;
                    File hostFile2 = new File(attachDir, fileName);
                    File attachDir2 = attachDir;
                    FilesKt.writeBytes(hostFile2, media.getData());
                    String responsePath = "/var/minis/attachments/" + fileName;
                    logModelUseWrite(responsePath, hostFile2, str);
                    JSONObject $this$writeImageResult_u24lambda_u2469 = new JSONObject();
                    $this$writeImageResult_u24lambda_u2469.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, media.getType().getValue());
                    $this$writeImageResult_u24lambda_u2469.put("mime_type", media.getMimeType());
                    $this$writeImageResult_u24lambda_u2469.put("path", responsePath);
                    $this$writeImageResult_u24lambda_u2469.put("size", media.getData().length);
                    mediaFiles.put($this$writeImageResult_u24lambda_u2469);
                    str = sessionId;
                    firstMedia = firstMedia2;
                    it = it2;
                    i = i2;
                    attachDir = attachDir2;
                    modelSlug = modelSlug;
                }
            }
        }
        JSONObject body = new JSONObject();
        body.put("model", entry.getModel().getId());
        body.put("text", response.getText());
        body.put("image_endpoint", endpointUsed);
        if (outputPath != null) {
            body.put("output_file", outputPath);
        }
        if (mediaFiles.length() > 0) {
            body.put("media_files", mediaFiles);
            body.put("markdown", markdownFor(mediaFiles));
        }
        return new NativeOffloadResult(0, body.toString(2) + StringUtils.LF);
    }

    private final String markdownFor(JSONArray files) {
        StringBuilder $this$markdownFor_u24lambda_u2472 = new StringBuilder();
        int length = files.length();
        for (int i = 0; i < length; i++) {
            JSONObject f = files.optJSONObject(i);
            if (f != null) {
                String path = f.optString("path");
                Intrinsics.checkNotNull(path);
                if (StringsKt.startsWith$default(path, "/var/minis/", false, 2, (Object) null)) {
                    String rel = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) StringsKt.removePrefix(path, (CharSequence) "/var/minis/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null), "/", null, null, 0, null, new Function1() { // from class: com.openminis.app.sandbox.offload.ModelUseOffloadHandler$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ModelUseOffloadHandler.markdownFor$lambda$72$lambda$71((String) obj);
                        }
                    }, 30, null);
                    if ($this$markdownFor_u24lambda_u2472.length() > 0) {
                        $this$markdownFor_u24lambda_u2472.append('\n');
                    }
                    $this$markdownFor_u24lambda_u2472.append("![生成的图片](minis://").append(rel).append(')');
                }
            }
        }
        return $this$markdownFor_u24lambda_u2472.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence markdownFor$lambda$72$lambda$71(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strEncode = Uri.encode(it);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    private final NativeOffloadResult noMediaResult(ModelEntry entry, String text, String outputPath, String endpoint) throws JSONException {
        String it;
        Log.w(TAG, "[ModelUseNoMedia] model=" + entry.getModel().getId() + " endpoint=" + endpoint + " output=" + outputPath + " textLen=" + text.length());
        JSONObject body = new JSONObject();
        body.put("error", "no_media_generated");
        if (outputPath == null || (it = " to " + outputPath) == null) {
            it = "";
        }
        body.put("message", "The model returned no image/media (often a content-policy refusal or quota limit). Nothing was saved" + it + ". Do not reference a generated file; tell the user it failed and why.");
        body.put("model", entry.getModel().getId());
        body.put("endpoint", endpoint);
        if (!StringsKt.isBlank(text)) {
            body.put("model_text", StringsKt.take(text, 2000));
        }
        return new NativeOffloadResult(1, body.toString(2) + StringUtils.LF);
    }

    private final File sessionScopedHostFile(String linuxPath, String sessionId) {
        if (sessionId == null) {
            return null;
        }
        MatchResult m = Regex.find$default(new Regex("^/var/minis/(attachments|offloads|workspace|browser)(/.*)?$"), linuxPath, 0, 2, null);
        if (m == null) {
            return null;
        }
        String sub = m.getGroupValues().get(1);
        String rest = StringsKt.removePrefix(m.getGroupValues().get(2), (CharSequence) "/");
        File base = new File(this.context.getFilesDir(), "minis-sessions/" + sessionId + "/" + sub);
        return rest.length() == 0 ? base : new File(base, rest);
    }

    private final void logModelUseWrite(String responsePath, File hostFile, String sessionId) {
        Log.i("ModelUseImage", "[ModelUseWrite] path=" + responsePath + " hostFile=" + hostFile.getAbsolutePath() + " sessionId=" + sessionId);
    }

    private final String imageParamHint(ModelEntry entry) {
        List<String> outputModalities = entry.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        if (!outputModalities.contains(Verifier.IMAGE)) {
            return "";
        }
        ProviderInstance providerInstanceInstance = this.providerRepository.instance(entry.getProviderInstanceId());
        ProviderType pType = providerInstanceInstance != null ? providerInstanceInstance.getProviderType() : null;
        switch (pType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pType.ordinal()]) {
            case -1:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return "";
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return StringsKt.trimIndent("\n                Hint — " + entry.getModel().getDisplayName() + " is a Gemini image model. Pass image params under `generation_config` in the input JSON:\n                  aspect_ratio       \"1:1\" | \"16:9\" | \"9:16\" | \"4:3\" | \"3:4\"\n                  image_size         \"512px\" | \"1K\" | \"2K\" | \"4K\"\n                  number_of_images   1-4\n                  person_generation  \"DONT_ALLOW\" | \"ALLOW_ADULT\"\n                Example:\n                  {\"messages\":[{\"role\":\"user\",\"content\":\"<prompt>\"}],\n                   \"generation_config\":{\"aspect_ratio\":\"16:9\",\"image_size\":\"2K\"}}\n            ");
            case 2:
            case 3:
            case 4:
                return StringsKt.trimIndent("\n                Hint — " + entry.getModel().getDisplayName() + " is an OpenAI-compatible image model. Pass image params at the top level of the input JSON (matches /v1/images/generations):\n                  n         integer, number of images (default 1)\n                  size      \"1024x1024\" | \"1792x1024\" | \"1024x1792\" | etc.\n                  quality   \"standard\" | \"hd\"\n                  prompt    string (overrides last user message)\n                Example:\n                  {\"prompt\":\"<prompt>\",\"size\":\"1792x1024\",\"quality\":\"hd\",\"n\":1}\n\n                Passthrough (topics: image-to-image, extra_body, extra_headers, endpoint_path) — any field our schema doesn't model is forwarded VERBATIM into the /images/generations JSON body, so you can drive provider-specific params (e.g. Volcengine Seedream image-to-image via an `image` field, `seed`, `tools`). Two ways, both optional & additive:\n                  • implicit: any unknown TOP-LEVEL key → request body\n                  • explicit: `extra_body` (object, merged into body), `extra_headers` (string map, added to request headers), `endpoint_path` (string, overrides \"/images/generations\" for non-standard endpoints)\n                Your keys win over our defaults; `model` is always forced to the resolved id. If you set `response_format`, the b64_json auto-probe is skipped.\n                Image-to-image example (Seedream — image goes in the BODY, not messages):\n                  {\"prompt\":\"make the eyes blue\",\"image\":\"data:image/png;base64,<...>\",\"size\":\"2K\"}\n                Explicit-envelope example:\n                  {\"messages\":[{\"role\":\"user\",\"content\":\"<prompt>\"}],\"extra_body\":{\"image\":\"<url-or-data-uri>\",\"seed\":42},\"extra_headers\":{\"X-Custom\":\"1\"},\"endpoint_path\":\"/api/v3/images/generations\"}\n            ");
        }
    }

    private final boolean isImageExt(String ext) {
        return SetsKt.setOf((Object[]) new String[]{"png", "jpg", "jpeg", "webp", "gif", "heic"}).contains(ext);
    }

    private final boolean isAudioExt(String ext) {
        return SetsKt.setOf((Object[]) new String[]{"wav", "mp3", "m4a", "aac", "ogg", "flac"}).contains(ext);
    }

    private final boolean isVideoExt(String ext) {
        return SetsKt.setOf((Object[]) new String[]{"mp4", "mov", "webm", "mkv"}).contains(ext);
    }

    private final String mimeToExt(String mime) {
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "png", false, 2, (Object) null)) {
            return "png";
        }
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "jpeg", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) mime, (CharSequence) "jpg", false, 2, (Object) null)) {
            return "jpg";
        }
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "webp", false, 2, (Object) null)) {
            return "webp";
        }
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "gif", false, 2, (Object) null)) {
            return "gif";
        }
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "wav", false, 2, (Object) null)) {
            return "wav";
        }
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "mp3", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) mime, (CharSequence) "mpeg", false, 2, (Object) null)) {
            return "mp3";
        }
        if (StringsKt.contains$default((CharSequence) mime, (CharSequence) "mp4", false, 2, (Object) null)) {
            return "mp4";
        }
        return StringsKt.contains$default((CharSequence) mime, (CharSequence) "ogg", false, 2, (Object) null) ? "ogg" : StringsKt.substringAfterLast(mime, "/", "bin");
    }

    static /* synthetic */ ModelEntry resolveEntry$default(ModelUseOffloadHandler modelUseOffloadHandler, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return modelUseOffloadHandler.resolveEntry(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    private final ModelEntry resolveEntry(String idOrName, String providerFilter) {
        List<ModelEntry> list;
        boolean z;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        String lowerCase;
        String lowerCase2;
        Object next6;
        boolean z2;
        List<ModelEntry> listResolvedModelUseEntries = this.providerRepository.resolvedModelUseEntries();
        String str = providerFilter;
        if (str == null || str.length() == 0) {
            list = listResolvedModelUseEntries;
        } else {
            String pf = providerFilter.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(pf, "toLowerCase(...)");
            List<ModelEntry> $this$filter$iv = listResolvedModelUseEntries;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ProviderInstance inst = this.providerRepository.instance(((ModelEntry) element$iv$iv).getProviderInstanceId());
                if (inst != null) {
                    String lowerCase3 = inst.getLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(lowerCase3, pf)) {
                        String lowerCase4 = inst.getId().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        if (!Intrinsics.areEqual(lowerCase4, pf)) {
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            list = (List) destination$iv$iv;
        }
        if (list.isEmpty()) {
            return null;
        }
        int slash = StringsKt.indexOf$default((CharSequence) idOrName, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (slash > 0 && slash < idOrName.length() - 1) {
            String strSubstring = idOrName.substring(0, slash);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String labelPart = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(labelPart, "toLowerCase(...)");
            String strSubstring2 = idOrName.substring(slash + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String modelPart = strSubstring2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(modelPart, "toLowerCase(...)");
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next6 = null;
                    break;
                }
                next6 = it.next();
                ModelEntry entry = (ModelEntry) next6;
                ProviderInstance inst2 = this.providerRepository.instance(entry.getProviderInstanceId());
                if (inst2 != null) {
                    String lowerCase5 = inst2.getLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase5, labelPart)) {
                        String lowerCase6 = entry.getModel().getId().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase6, modelPart)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } while (!z2);
            ModelEntry it2 = (ModelEntry) next6;
            if (it2 != null) {
                return it2;
            }
        }
        Iterator<T> it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!Intrinsics.areEqual(((ModelEntry) next).getModel().getId(), idOrName));
        ModelEntry it4 = (ModelEntry) next;
        if (it4 != null) {
            return it4;
        }
        Iterator<T> it5 = list.iterator();
        do {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
        } while (!Intrinsics.areEqual(((ModelEntry) next2).getModel().getDisplayName(), idOrName));
        ModelEntry it6 = (ModelEntry) next2;
        if (it6 != null) {
            return it6;
        }
        Iterator<T> it7 = list.iterator();
        do {
            if (!it7.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it7.next();
        } while (!Intrinsics.areEqual(((ModelEntry) next3).getId(), idOrName));
        ModelEntry it8 = (ModelEntry) next3;
        if (it8 != null) {
            return it8;
        }
        String q = idOrName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        Iterator<T> it9 = list.iterator();
        do {
            if (!it9.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it9.next();
            lowerCase2 = ((ModelEntry) next4).getModel().getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        } while (!StringsKt.startsWith$default(lowerCase2, q, false, 2, (Object) null));
        ModelEntry it10 = (ModelEntry) next4;
        if (it10 != null) {
            return it10;
        }
        Iterator<T> it11 = list.iterator();
        do {
            if (!it11.hasNext()) {
                next5 = null;
                break;
            }
            next5 = it11.next();
            lowerCase = ((ModelEntry) next5).getModel().getDisplayName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } while (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null));
        ModelEntry it12 = (ModelEntry) next5;
        if (it12 != null) {
            return it12;
        }
        return null;
    }

    private final String providerInstanceLabel(ModelEntry entry) {
        ProviderInstance providerInstanceInstance = this.providerRepository.instance(entry.getProviderInstanceId());
        String label = providerInstanceInstance != null ? providerInstanceInstance.getLabel() : null;
        return label == null ? "" : label;
    }

    private final JSONObject entryDict(ModelEntry entry) {
        return ModelUseManager.INSTANCE.entryDict(entry, this.providerRepository.instance(entry.getProviderInstanceId()));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:83:0x017a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean matchesModality(ModelEntry entry, String filter) {
        List<String> inputModalities = entry.getModel().getInputModalities();
        if (inputModalities == null) {
            inputModalities = CollectionsKt.emptyList();
        }
        List<String> outputModalities = entry.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        boolean ok = true;
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) filter, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            String lowerCase = StringsKt.trim((CharSequence) it).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List<String> required = (List) destination$iv$iv2;
        for (String term : required) {
            switch (term.hashCode()) {
                case -2109822408:
                    if (term.equals(VoiceCorrectionDb.SOURCE_TEXT)) {
                        if (inputModalities.contains("text") && !inputModalities.isEmpty()) {
                            ok = false;
                        } else {
                            ok = true;
                        }
                    }
                    break;
                case -1786334234:
                    if (term.equals("image_input")) {
                        ok = inputModalities.contains(Verifier.IMAGE);
                    }
                    break;
                case -1548051062:
                    if (term.equals("audio_output")) {
                        ok = outputModalities.contains("audio");
                    }
                    break;
                case -801631149:
                    if (term.equals("text_output")) {
                        if (outputModalities.contains("text") || outputModalities.isEmpty()) {
                            ok = true;
                        } else {
                            ok = false;
                        }
                    }
                    break;
                case -108850875:
                    if (term.equals("video_output")) {
                        ok = outputModalities.contains("video");
                    }
                    break;
                case 110834:
                    if (term.equals("pdf")) {
                        ok = inputModalities.contains("pdf");
                    }
                    break;
                case 3556653:
                    if (term.equals("text")) {
                        if (inputModalities.contains("text")) {
                            ok = true;
                        } else {
                            ok = true;
                        }
                    }
                    break;
                case 93166550:
                    if (term.equals("audio")) {
                        ok = inputModalities.contains("audio");
                    }
                    break;
                case 100313435:
                    if (term.equals(Verifier.IMAGE)) {
                        ok = inputModalities.contains(Verifier.IMAGE);
                    }
                    break;
                case 112202875:
                    if (term.equals("video")) {
                        ok = inputModalities.contains("video");
                    }
                    break;
                case 636567653:
                    if (term.equals("image_output")) {
                        ok = outputModalities.contains(Verifier.IMAGE);
                    }
                    break;
                case 767127101:
                    if (term.equals("pdf_input")) {
                        ok = inputModalities.contains("pdf");
                    }
                    break;
                case 775593505:
                    if (term.equals("audio_input")) {
                        ok = inputModalities.contains("audio");
                    }
                    break;
                case 1376208646:
                    if (term.equals("video_input")) {
                        ok = inputModalities.contains("video");
                    }
                    break;
                default:
                    break;
            }
            if (!ok) {
                return false;
            }
        }
        return true;
    }

    private final String readLinuxPath(String linuxPath) {
        File hostFile = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
        if (hostFile == null || !hostFile.exists() || !hostFile.isFile()) {
            return null;
        }
        try {
            return FilesKt.readText$default(hostFile, null, 1, null);
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ParsedMessage;", "", InterfacesKt.DESCRIBED_ROLE, "", "content", "images", "", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "audios", "Lcom/openminis/app/data/model/LLMMessage$AudioPart;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRole", "()Ljava/lang/String;", "getContent", "getImages", "()Ljava/util/List;", "getAudios", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class ParsedMessage {
        private final List<LLMMessage.AudioPart> audios;
        private final String content;
        private final List<LLMMessage.ImagePart> images;
        private final String role;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedMessage copy$default(ParsedMessage parsedMessage, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = parsedMessage.role;
            }
            if ((i & 2) != 0) {
                str2 = parsedMessage.content;
            }
            if ((i & 4) != 0) {
                list = parsedMessage.images;
            }
            if ((i & 8) != 0) {
                list2 = parsedMessage.audios;
            }
            return parsedMessage.copy(str, str2, list, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public final List<LLMMessage.ImagePart> component3() {
            return this.images;
        }

        public final List<LLMMessage.AudioPart> component4() {
            return this.audios;
        }

        public final ParsedMessage copy(String role, String content, List<LLMMessage.ImagePart> images, List<LLMMessage.AudioPart> audios) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(audios, "audios");
            return new ParsedMessage(role, content, images, audios);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedMessage)) {
                return false;
            }
            ParsedMessage parsedMessage = (ParsedMessage) other;
            return Intrinsics.areEqual(this.role, parsedMessage.role) && Intrinsics.areEqual(this.content, parsedMessage.content) && Intrinsics.areEqual(this.images, parsedMessage.images) && Intrinsics.areEqual(this.audios, parsedMessage.audios);
        }

        public int hashCode() {
            return (((((this.role.hashCode() * 31) + this.content.hashCode()) * 31) + this.images.hashCode()) * 31) + this.audios.hashCode();
        }

        public String toString() {
            return "ParsedMessage(role=" + this.role + ", content=" + this.content + ", images=" + this.images + ", audios=" + this.audios + ")";
        }

        public ParsedMessage(String role, String content, List<LLMMessage.ImagePart> images, List<LLMMessage.AudioPart> audios) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(audios, "audios");
            this.role = role;
            this.content = content;
            this.images = images;
            this.audios = audios;
        }

        public /* synthetic */ ParsedMessage(String str, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
        }

        public final String getRole() {
            return this.role;
        }

        public final String getContent() {
            return this.content;
        }

        public final List<LLMMessage.ImagePart> getImages() {
            return this.images;
        }

        public final List<LLMMessage.AudioPart> getAudios() {
            return this.audios;
        }
    }

    private final List<ParsedMessage> parseMessages(String text) {
        String trimmed = StringsKt.trim((CharSequence) text).toString();
        if (trimmed.length() == 0) {
            return CollectionsKt.emptyList();
        }
        try {
            if (StringsKt.startsWith$default(trimmed, "{", false, 2, (Object) null)) {
                JSONObject obj = new JSONObject(trimmed);
                JSONArray arr = obj.optJSONArray("messages");
                if (arr == null) {
                    return CollectionsKt.listOf(new ParsedMessage("user", trimmed, CollectionsKt.emptyList(), null, 8, null));
                }
                return parseMessageArray(arr);
            }
            if (StringsKt.startsWith$default(trimmed, "[", false, 2, (Object) null)) {
                return parseMessageArray(new JSONArray(trimmed));
            }
            return CollectionsKt.listOf(new ParsedMessage("user", trimmed, CollectionsKt.emptyList(), null, 8, null));
        } catch (AudioInputError e) {
            throw e;
        } catch (ImageInputError e2) {
            throw e2;
        } catch (Throwable th) {
        }
    }

    private final List<ParsedMessage> parseMessageArray(JSONArray arr) {
        int i;
        boolean z;
        int i2;
        List out = new ArrayList();
        int length = arr.length();
        int i3 = 0;
        while (i3 < length) {
            JSONObject jSONObjectOptJSONObject = arr.optJSONObject(i3);
            if (jSONObjectOptJSONObject == null) {
                i = length;
            } else {
                JSONObject m = jSONObjectOptJSONObject;
                String strOptString = m.optString(InterfacesKt.DESCRIBED_ROLE, "user");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String role = strOptString.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(role, "toLowerCase(...)");
                StringBuilder textBuf = new StringBuilder();
                List imgs = new ArrayList();
                List auds = new ArrayList();
                Object c = m.opt("content");
                if (c instanceof String) {
                    textBuf.append((String) c);
                    i = length;
                    z = false;
                } else if (!(c instanceof JSONArray)) {
                    i = length;
                    z = false;
                } else {
                    int length2 = ((JSONArray) c).length();
                    int j = 0;
                    while (j < length2) {
                        JSONObject part = ((JSONArray) c).optJSONObject(j);
                        if (part == null) {
                            i2 = length;
                            m = m;
                        } else {
                            i2 = length;
                            String type = part.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                            if (!Intrinsics.areEqual(type, "text")) {
                                Intrinsics.checkNotNull(type);
                                if (!(type.length() == 0)) {
                                    if (Intrinsics.areEqual(type, "image_url")) {
                                        JSONObject imgObj = part.optJSONObject("image_url");
                                        if (imgObj == null) {
                                            m = m;
                                        } else {
                                            m = m;
                                            String it = imgObj.optString(ImagesContract.URL, "");
                                            Intrinsics.checkNotNull(it);
                                            if (!(it.length() > 0)) {
                                                it = null;
                                            }
                                            if (it != null) {
                                                String url = it;
                                                try {
                                                    imgs.add(resolveImageUrl(url));
                                                } catch (ImageInputError e) {
                                                    throw e;
                                                }
                                            }
                                        }
                                    } else {
                                        m = m;
                                        if (Intrinsics.areEqual(type, "input_audio")) {
                                            JSONObject audioObj = part.optJSONObject("input_audio");
                                            if (audioObj == null) {
                                                throw new AudioInputError("input_audio block is malformed. Expected {\"type\":\"input_audio\",\"input_audio\":{\"data\":\"<base64>\",\"format\":\"wav\"}}.");
                                            }
                                            String b64 = audioObj.optString("data", "");
                                            Intrinsics.checkNotNull(b64);
                                            if (b64.length() == 0) {
                                                throw new AudioInputError("input_audio.data is missing or empty.");
                                            }
                                            try {
                                                Base64.decode(b64, 0);
                                                String strOptString2 = audioObj.optString("format", "wav");
                                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                                String format = strOptString2.toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue(format, "toLowerCase(...)");
                                                auds.add(new LLMMessage.AudioPart(format, b64));
                                            } catch (IllegalArgumentException e2) {
                                                throw new AudioInputError("input_audio.data is not valid base64: " + e2.getMessage());
                                            }
                                        }
                                    }
                                }
                            }
                            textBuf.append(part.optString("text", ""));
                        }
                        j++;
                        length = i2;
                        m = m;
                    }
                    i = length;
                    z = false;
                }
                if (!(textBuf.length() == 0 ? true : z) || !imgs.isEmpty() || !auds.isEmpty()) {
                    String string = textBuf.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    out.add(new ParsedMessage(role, string, imgs, auds));
                }
            }
            i3++;
            length = i;
        }
        return out;
    }

    private final LLMMessage.ImagePart resolveImageUrl(String url) {
        String linuxPath;
        boolean z = false;
        if (StringsKt.startsWith$default(url, "data:", false, 2, (Object) null)) {
            String rest = url.substring(5);
            Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
            int semi = StringsKt.indexOf$default((CharSequence) rest, ';', 0, false, 6, (Object) null);
            int comma = StringsKt.indexOf$default((CharSequence) rest, AbstractJsonLexerKt.COMMA, 0, false, 6, (Object) null);
            if (semi <= 0 || comma <= semi) {
                throw new ImageInputError("Malformed data: URL — expected `data:<mime>;base64,<...>`");
            }
            String mime = rest.substring(0, semi);
            Intrinsics.checkNotNullExpressionValue(mime, "substring(...)");
            String b64 = rest.substring(comma + 1);
            Intrinsics.checkNotNullExpressionValue(b64, "substring(...)");
            try {
                byte[] bytes = Base64.decode(b64, 0);
                Intrinsics.checkNotNull(bytes);
                return new LLMMessage.ImagePart(bytes, mime, null, null, 12, null);
            } catch (IllegalArgumentException e) {
                throw new ImageInputError("data: URL base64 payload failed to decode: " + e.getMessage());
            }
        }
        if (StringsKt.startsWith$default(url, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "https://", false, 2, (Object) null)) {
            throw new ImageInputError("http(s):// image URLs are not supported by omega-model-use. Download first with `shell_execute` (curl/wget) into /var/minis/workspace/, then reference the local path.");
        }
        if (StringsKt.startsWith$default(url, "file://", false, 2, (Object) null)) {
            linuxPath = StringsKt.removePrefix(url, (CharSequence) "file://");
        } else {
            if (!StringsKt.startsWith$default(url, "/", false, 2, (Object) null)) {
                throw new ImageInputError("Unsupported image_url '" + url + "'. Use a data: URL, file:///host/path, /var/minis/<scope>/<path>, or an absolute Linux path.");
            }
            linuxPath = url;
        }
        File fileResolveHostPath = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
        if (fileResolveHostPath == null) {
            File it = new File(linuxPath);
            if (it.exists() && it.isFile()) {
                z = true;
            }
            File file = z ? it : null;
            if (file == null) {
                throw new ImageInputError("Image file not found at '" + url + "'.");
            }
            fileResolveHostPath = file;
        }
        File hostFile = fileResolveHostPath;
        if (!hostFile.exists() || !hostFile.isFile()) {
            throw new ImageInputError("Image file not found at '" + url + "' (resolved to " + hostFile.getAbsolutePath() + ").");
        }
        try {
            return new LLMMessage.ImagePart(FilesKt.readBytes(hostFile), imageMimeForExtension(linuxPath), linuxPath, null, 8, null);
        } catch (Throwable e2) {
            throw new ImageInputError("Image file at '" + url + "' is unreadable: " + e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN, SYNTHETIC] */
    private final String imageMimeForExtension(String path) {
        String ext = StringsKt.substringAfterLast(path, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        switch (ext.hashCode()) {
            case 97669:
                return !ext.equals("bmp") ? "image/png" : "image/bmp";
            case 102340:
                return !ext.equals("gif") ? "image/png" : "image/gif";
            case 105441:
                if (ext.equals("jpg")) {
                    return Utils.MIME_TYPE_JPEG;
                }
                return "image/png";
            case 111145:
                if (!ext.equals("png")) {
                }
                return "image/png";
            case 3198679:
                return !ext.equals("heic") ? "image/png" : Utils.MIME_TYPE_HEIC;
            case 3198682:
                return !ext.equals("heif") ? "image/png" : Utils.MIME_TYPE_HEIF;
            case 3268712:
                if (ext.equals("jpeg")) {
                    return Utils.MIME_TYPE_JPEG;
                }
                return "image/png";
            case 3645340:
                return !ext.equals("webp") ? "image/png" : Utils.MIME_TYPE_WEBP;
            default:
                return "image/png";
        }
    }

    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$ImageInputError;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ImageInputError extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageInputError(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/offload/ModelUseOffloadHandler$AudioInputError;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class AudioInputError extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AudioInputError(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LLMMessage textMessage$default(ModelUseOffloadHandler modelUseOffloadHandler, String str, String str2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return modelUseOffloadHandler.textMessage(str, str2, list);
    }

    private final LLMMessage textMessage(String role, String content, List<LLMMessage.AudioPart> audios) {
        String lowerCase = role.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LLMMessage.Role r = Intrinsics.areEqual(lowerCase, "assistant") ? LLMMessage.Role.ASSISTANT : LLMMessage.Role.USER;
        return new LLMMessage(r, content, null, audios, null, null, null, 116, null);
    }
}
