package com.openminis.app.sandbox.offload;

import android.content.Context;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.speech.RecognizerErrorCodes;
import com.openminis.app.speech.RecognizerFallback;
import com.openminis.app.speech.RecognizerLocales;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SpeechOffloadHandler.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 E2\u00020\u0001:\u0002DEB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0011H\u0002J\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0014H\u0002J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002JB\u0010\"\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u001c2\b\u0010'\u001a\u0004\u0018\u00010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140*H\u0002JF\u0010+\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140*H\u0002J<\u0010-\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u0010#\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u001c2\u0006\u00100\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u001e\u00101\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0*H\u0002J\u0018\u00103\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u001cH\u0002JJ\u00105\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010.\u001a\u0002062\b\u0010&\u001a\u0004\u0018\u00010\u001c2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00107\u001a\u0002082\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0011H\u0002J \u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u001cH\u0002J \u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020?2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001aH\u0002J\u0012\u0010@\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010A\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u001a2\u0006\u00102\u001a\u00020(H\u0002J\u0010\u0010C\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "system", "Lcom/openminis/app/sandbox/offload/SpeechSystem;", "<init>", "(Lcom/openminis/app/sandbox/offload/SpeechSystem;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "cmdStatus", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "plan", "", "Lcom/openminis/app/speech/RecognizerFallback$Kind;", "preferOnDevice", "", "env", "Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "cmdLanguages", "cmdTranscribe", "callerPid", "", "providerHint", "", "models", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "cancelled", "uploaded", "noModel", "providerFromMic", "engine", "Lcom/openminis/app/sandbox/offload/SpeechEngines$Engine;", "durationSec", "language", "fallbackFrom", "Lorg/json/JSONObject;", "callerGone", "Lkotlin/Function0;", "transcribeFile", "source", "providerResult", "outcome", "Lcom/openminis/app/sandbox/offload/ProviderOutcome;", "sourceInfo", "withMic", "body", "busy", "why", "transcribeResult", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "attempts", "Lcom/openminis/app/sandbox/offload/SpeechOffloadHandler$Attempts;", "extraHints", "baseData", "locale", "recognizer", "successData", "s", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Success;", "permissionGate", "emit", "exit", "sourceIsMic", "Attempts", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechOffloadHandler implements NativeOffloadHandler {
    private static final int DEFAULT_DURATION_SEC = 30;
    private static final String HELP = "android-speech — speech recognition (audio → text)\n\nUsage:\n  android-speech <command> [options]\n\nCOMMANDS:\n  transcribe   Transcribe speech from the microphone or an audio file\n  listen       Alias for transcribe (legacy)\n  languages    List the recognition locales the system reports\n  status       Check speech recognition availability (and why it may fail)\n\nOPTIONS:\n  --help, -h           Show this help message\n  --compact            Minimize JSON output\n  -q, --quiet          Output only the data (or error) field\n  --engine <name>      system (default): Android's speech recognizer; audio\n                       stays with the system recognition service.\n                       provider: the speech-to-text model in Settings > Model\n                       Groups > Voice Input. Audio is UPLOADED to that service,\n                       which may charge per minute.\n                       auto: system, but the provider when the system\n                       recognizer cannot be reached; the result then says\n                       \"Audio was sent to provider ...\" (audio_sent_to).\n  --source <mic|path>  Source: system mic (default) or an audio file path\n                       (needs --engine provider or auto). WAV up to 25 MB is\n                       sent as-is; MP3, M4A/AAC, FLAC, OGG/Opus, AMR, WebM and\n                       larger WAV are decoded to 16 kHz WAV on the device\n                       first. Limits: 100 MB file, 10 min audio.\n  --duration <sec>     Recording duration for mic source (default: 30, max: 60)\n  --language <locale>  Recognition locale (e.g. en-US, zh-CN)\n  --max <N>            Maximum number of result candidates (default: 3)\n  --on-device          Prefer the on-device recognizer (Android 12+). Default\n                       is the regular system recognizer. Either one falls back\n                       to the other once on a connection or language error;\n                       the result says which one answered (recognizer,\n                       fallback_used, failed_attempts).\n  --probe              (status) Open and cancel one recognizer session to test\n                       the connection. Uses the microphone briefly.\n\nOUTPUT:\n  JSON envelope {ok, tool, action, data|error, timestamp}. Success data fields\n  are also repeated at the top level. Errors have error.code / error.message.\n  Exit codes: 0 ok, 1 error, 2 invalid arguments, 4 not available,\n  77 permission denied.\n\nEXAMPLES:\n  android-speech transcribe --duration 5\n  android-speech transcribe --source mic --language zh-CN --duration 15\n  android-speech transcribe --on-device --language en-US\n  android-speech transcribe --engine provider --duration 10\n  android-speech transcribe --engine provider --source /var/minis/attachments/meeting.m4a\n  android-speech transcribe --engine auto --language zh-CN\n  android-speech languages\n  android-speech languages --language en\n  android-speech status\n  android-speech status --probe\n\nNotes:\n  - Requires RECORD_AUDIO permission for mic transcription.\n  - `status` shows the Voice Input model (name and host, never the key) and\n    what `--engine auto` would use.\n  - `languages` fails with error.code \"unavailable\" when the system does not\n    report its languages; error.fallback then lists Minis' built-in locales,\n    which are not a report from this device.\n";
    private static final long LANGUAGES_TIMEOUT_MS = 3000;
    private static final int MAX_DURATION_SEC = 60;
    private static final long PROBE_TIMEOUT_MS = 3000;
    private static final String TAG = "SpeechOffload";
    private final SpeechSystem system;
    public static final int $stable = 8;
    private static final Set<String> BOOLEAN_FLAGS = SetsKt.setOf(new String[]{"h", "help", "probe", "on-device"});
    private static final AtomicBoolean micInUse = new AtomicBoolean(false);

    /* JADX INFO: compiled from: SpeechOffloadHandler.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OffloadPermissionManager.AndroidPermissionResult.values().length];
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SpeechOffloadHandler(SpeechSystem system) {
        Intrinsics.checkNotNullParameter(system, "system");
        this.system = system;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpeechOffloadHandler(Context context) {
        this(new AndroidSpeechSystem(context));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), BOOLEAN_FLAGS);
        if (args.hasFlag("h", "help") || args.getPositional().isEmpty()) {
            return new NativeOffloadResult(args.getPositional().isEmpty() ? 2 : 0, HELP);
        }
        try {
            String sub = args.getPositional().get(0);
            switch (sub.hashCode()) {
                case -1729759755:
                    if (!sub.equals("transcribe")) {
                        return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, sub, "invalid_args", "Unknown command '" + sub + "'. Valid commands: transcribe, languages, status. Use --help for details.", null, null, 24, null));
                    }
                    return cmdTranscribe(args, request.getPid());
                case -1102508601:
                    if (!sub.equals("listen")) {
                        return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, sub, "invalid_args", "Unknown command '" + sub + "'. Valid commands: transcribe, languages, status. Use --help for details.", null, null, 24, null));
                    }
                    return cmdTranscribe(args, request.getPid());
                case -892481550:
                    if (sub.equals("status")) {
                        return cmdStatus(args);
                    }
                    return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, sub, "invalid_args", "Unknown command '" + sub + "'. Valid commands: transcribe, languages, status. Use --help for details.", null, null, 24, null));
                case 1518327835:
                    if (sub.equals("languages")) {
                        return cmdLanguages(args);
                    }
                    return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, sub, "invalid_args", "Unknown command '" + sub + "'. Valid commands: transcribe, languages, status. Use --help for details.", null, null, 24, null));
                default:
                    return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, sub, "invalid_args", "Unknown command '" + sub + "'. Valid commands: transcribe, languages, status. Use --help for details.", null, null, 24, null));
            }
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e.getMessage());
            SpeechCli speechCli = SpeechCli.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return emit(args, 1, SpeechCli.error$default(speechCli, "internal", "internal", message, null, null, 24, null));
        }
    }

    private final NativeOffloadResult cmdStatus(OffloadArgs args) throws JSONException {
        JSONObject probe = args.hasFlag("probe") ? this.system.probe(3000L) : null;
        SpeechCli.Environment env = this.system.environment();
        JSONObject jSONObjectStatus = SpeechCli.INSTANCE.status(env, probe);
        Iterable $this$map$iv = plan(false, env);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            RecognizerFallback.Kind it = (RecognizerFallback.Kind) item$iv$iv;
            destination$iv$iv.add(it.getLabel());
        }
        JSONObject jSONObjectPut = jSONObjectStatus.put("recognizer_order", new JSONArray(destination$iv$iv));
        Iterable $this$map$iv2 = plan(true, env);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            RecognizerFallback.Kind it2 = (RecognizerFallback.Kind) item$iv$iv2;
            destination$iv$iv2.add(it2.getLabel());
        }
        JSONObject data = jSONObjectPut.put("recognizer_order_on_device", new JSONArray(destination$iv$iv2)).put("engine", SpeechEngines.INSTANCE.status(this.system.voiceInputModels(), true ^ env.getServices().isEmpty(), ((Boolean) SpeechCli.INSTANCE.assess(env).getFirst()).booleanValue()));
        SpeechCli speechCli = SpeechCli.INSTANCE;
        Intrinsics.checkNotNull(data);
        return emit(args, 0, SpeechCli.ok$default(speechCli, "status", data, null, 4, null));
    }

    private final List<RecognizerFallback.Kind> plan(boolean preferOnDevice, SpeechCli.Environment env) {
        return RecognizerFallback.INSTANCE.plan(preferOnDevice, env.getSdkInt(), env.getOnDeviceAvailable());
    }

    private final NativeOffloadResult cmdLanguages(OffloadArgs args) {
        SpeechCli.VoiceDetails details = this.system.voiceDetails(3000L);
        SpeechCli.Support support = this.system.recognitionSupport(3000L);
        SpeechCli.LanguagesResult result = SpeechCli.languages$default(SpeechCli.INSTANCE, details, support, RecognizerLocales.INSTANCE.getBUILTIN_TAGS(), args.get("language"), null, 16, null);
        return emit(args, result.getExitCode(), result.getBody());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:14:0x0067  */
    private final NativeOffloadResult cmdTranscribe(final OffloadArgs args, final int callerPid) throws NoWhenBranchMatchedException {
        String language;
        final Function0<Boolean> function0 = new Function0() { // from class: com.openminis.app.sandbox.offload.SpeechOffloadHandler$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Boolean.valueOf(SpeechOffloadHandler.cmdTranscribe$lambda$2(this.f$0, callerPid));
            }
        };
        boolean z = true;
        final SpeechEngines.Engine engine = SpeechEngines.INSTANCE.parse(args.get("engine"));
        if (engine == null) {
            return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "invalid_args", "--engine must be system, provider or auto.", null, null, 24, null));
        }
        final SpeechCli.Environment env = this.system.environment();
        String it = args.get("language");
        if (it == null) {
            language = null;
        } else {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                language = RecognizerLocales.INSTANCE.recognizerTag(it);
            } else {
                language = null;
            }
        }
        Integer num = args.getInt("max");
        final int maxResults = num != null ? num.intValue() : 3;
        Integer num2 = args.getInt("duration");
        final int durationSec = RangesKt.coerceIn((num2 == null && (num2 = args.getInt("timeout")) == null) ? DEFAULT_DURATION_SEC : num2.intValue(), 1, 60);
        final boolean onDeviceRequested = args.hasFlag("on-device");
        final List<SpeechEngines.VoiceModel> listVoiceInputModels = this.system.voiceInputModels();
        String source = args.get("source");
        if (source != null && !sourceIsMic(source)) {
            return transcribeFile(args, engine, source, language, listVoiceInputModels, function0);
        }
        if (engine == SpeechEngines.Engine.PROVIDER && listVoiceInputModels.isEmpty()) {
            return noModel(args);
        }
        if (engine != SpeechEngines.Engine.PROVIDER && (engine != SpeechEngines.Engine.AUTO || !SpeechEngines.INSTANCE.autoStartsWithProvider(!env.getServices().isEmpty(), ((Boolean) SpeechCli.INSTANCE.assess(env).getFirst()).booleanValue(), !listVoiceInputModels.isEmpty()))) {
            z = false;
        }
        final boolean providerFirst = z;
        if (!providerFirst && env.getServices().isEmpty()) {
            return emit(args, 4, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "recognizer_unavailable", "No speech recognition service is registered on this device. This is common on devices without Google Mobile Services (Huawei HMS-only, some stripped China ROMs). Ask the user to install a speech recognition engine (e.g. Google, or an OEM-provided alternative). " + providerHint(listVoiceInputModels), null, null, 24, null));
        }
        NativeOffloadResult it2 = permissionGate(args);
        if (it2 == null) {
            final String str = language;
            return withMic(args, new Function0() { // from class: com.openminis.app.sandbox.offload.SpeechOffloadHandler$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return SpeechOffloadHandler.cmdTranscribe$lambda$8(providerFirst, engine, env, this, args, durationSec, str, function0, onDeviceRequested, maxResults, listVoiceInputModels);
                }
            });
        }
        return it2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cmdTranscribe$lambda$2(SpeechOffloadHandler this$0, int $callerPid) {
        return !this$0.system.callerAlive($callerPid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeOffloadResult cmdTranscribe$lambda$8(boolean $providerFirst, SpeechEngines.Engine $engine, SpeechCli.Environment $env, SpeechOffloadHandler this$0, OffloadArgs $args, int $durationSec, String $language, Function0 $callerGone, boolean $onDeviceRequested, int $maxResults, List $models) throws JSONException {
        RecognizeOutcome outcome;
        JSONObject from;
        if ($providerFirst) {
            if ($engine == SpeechEngines.Engine.AUTO) {
                JSONObject jSONObjectPut = new JSONObject().put("engine", "system");
                String str = (String) SpeechCli.INSTANCE.assess($env).getSecond();
                if (str == null) {
                    str = "system recognizer not usable";
                }
                from = jSONObjectPut.put("reason", str);
            } else {
                from = null;
            }
            return this$0.providerFromMic($args, $engine, $durationSec, $language, from, $callerGone);
        }
        List<RecognizerFallback.Kind> listPlan = this$0.plan($onDeviceRequested, $env);
        List failed = new ArrayList();
        RecognizeOutcome outcome2 = null;
        int i = 0;
        while (true) {
            RecognizerFallback.Kind kind = listPlan.get(i);
            outcome = this$0.system.recognize(new RecognizeRequest($language, $maxResults, $durationSec, kind == RecognizerFallback.Kind.ON_DEVICE, $callerGone));
            RecognizeOutcome.Failure it = outcome instanceof RecognizeOutcome.Failure ? (RecognizeOutcome.Failure) outcome : null;
            RecognizerFallback.Kind next = it != null ? RecognizerFallback.INSTANCE.next(listPlan, i, it.getCode()) : null;
            if (next == null) {
                break;
            }
            AppLogger appLogger = AppLogger.INSTANCE;
            String label = kind.getLabel();
            RecognizerErrorCodes recognizerErrorCodes = RecognizerErrorCodes.INSTANCE;
            Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.openminis.app.sandbox.offload.RecognizeOutcome.Failure");
            appLogger.info(TAG, "transcribe: " + label + " failed (" + recognizerErrorCodes.name(((RecognizeOutcome.Failure) outcome).getCode()) + "), trying " + next.getLabel());
            failed.add(outcome);
            i++;
            outcome2 = outcome;
        }
        Attempts attempts = new Attempts(listPlan, failed, $onDeviceRequested);
        if ($engine != SpeechEngines.Engine.AUTO || $models.isEmpty() || !SpeechEngines.INSTANCE.autoFallsBack(outcome)) {
            return this$0.transcribeResult($args, outcome, $language, $durationSec, $env, attempts, CollectionsKt.listOf(this$0.providerHint($models)));
        }
        JSONObject from2 = new JSONObject().put("engine", "system").put("failed_attempts", attempts.json());
        RecognizeOutcome.Failure failure = outcome instanceof RecognizeOutcome.Failure ? (RecognizeOutcome.Failure) outcome : null;
        if (failure != null) {
            RecognizeOutcome.Failure it2 = failure;
            this$0.system.recordLastError(Integer.valueOf(it2.getCode()), it2.getRecognizer());
            from2.put("error_code", it2.getCode()).put("error_name", RecognizerErrorCodes.INSTANCE.name(it2.getCode())).put("recognizer", it2.getRecognizer());
        }
        return this$0.providerFromMic($args, $engine, $durationSec, $language, from2, $callerGone);
    }

    private final String providerHint(List<SpeechEngines.VoiceModel> models) {
        SpeechEngines.VoiceModel m = (SpeechEngines.VoiceModel) CollectionsKt.firstOrNull(models);
        if (m == null) {
            return "To transcribe with a model service instead, add a speech-to-text model to Settings > Model Groups > Voice Input and use `--engine provider`.";
        }
        return "`--engine provider` (or `--engine auto`) transcribes with the Voice Input model instead; the audio is then uploaded to " + SpeechEngines.INSTANCE.destination(m) + ".";
    }

    private final NativeOffloadResult cancelled(OffloadArgs args, boolean uploaded) {
        AppLogger.INSTANCE.info(TAG, "transcribe: caller exited - stopped" + (uploaded ? "" : ", nothing uploaded"));
        return emit(args, 130, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "cancelled", "The caller exited; recording stopped" + (uploaded ? "." : " and no audio was uploaded."), null, null, 24, null));
    }

    private final NativeOffloadResult noModel(OffloadArgs args) {
        return emit(args, 4, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "no_voice_input_model", SpeechEngines.INSTANCE.noModelMessage(), null, null, 24, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult providerFromMic(OffloadArgs args, SpeechEngines.Engine engine, int durationSec, String language, JSONObject fallbackFrom, Function0<Boolean> callerGone) throws JSONException, NoWhenBranchMatchedException {
        CaptureOutcome capture = this.system.recordMic(durationSec, callerGone);
        if (capture instanceof CaptureOutcome.Failed) {
            return emit(args, 1, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", ((CaptureOutcome.Failed) capture).getCode(), ((CaptureOutcome.Failed) capture).getMessage(), new JSONObject().put("engine_used", "provider"), null, 16, null));
        }
        if (Intrinsics.areEqual(capture, CaptureOutcome.Cancelled.INSTANCE)) {
            return cancelled(args, false);
        }
        if (!(capture instanceof CaptureOutcome.Ok)) {
            throw new NoWhenBranchMatchedException();
        }
        if (((Boolean) callerGone.invoke()).booleanValue()) {
            return cancelled(args, false);
        }
        ProviderOutcome providerOutcomeProviderTranscribe = this.system.providerTranscribe(((CaptureOutcome.Ok) capture).getWav(), language);
        JSONObject jSONObjectPut = new JSONObject().put("source", "mic").put("source_type", "mic").put("duration_seconds", durationSec);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return providerResult(args, providerOutcomeProviderTranscribe, engine, language, jSONObjectPut, fallbackFrom);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    private final NativeOffloadResult transcribeFile(OffloadArgs args, SpeechEngines.Engine engine, String source, String language, List<SpeechEngines.VoiceModel> models, Function0<Boolean> callerGone) throws JSONException, NoWhenBranchMatchedException {
        String absolutePath;
        String str;
        File resolved = this.system.resolveSourcePath(source);
        File file = null;
        if (resolved != null && resolved.isFile()) {
            file = resolved;
        }
        File file2 = file;
        boolean exists = file2 != null;
        AppLogger.INSTANCE.info(TAG, "transcribe --source=" + source + " engine=" + engine.getLabel() + " exists=" + exists);
        JSONObject jSONObjectPut = new JSONObject().put("requested_path", source);
        if (resolved == null || (absolutePath = resolved.getAbsolutePath()) == null) {
            absolutePath = "";
        }
        JSONObject pathInfo = jSONObjectPut.put("resolved_host_path", absolutePath).put("file_exists", exists);
        if (engine == SpeechEngines.Engine.SYSTEM) {
            SpeechCli speechCli = SpeechCli.INSTANCE;
            SpeechEngines.VoiceModel it = (SpeechEngines.VoiceModel) CollectionsKt.firstOrNull(models);
            if (it != null) {
                str = " Configured: " + SpeechEngines.INSTANCE.destination(it) + ".";
                if (str == null) {
                    str = " No Voice Input model is configured yet: add one in Settings > Model Groups > Voice Input.";
                }
            } else {
                str = " No Voice Input model is configured yet: add one in Settings > Model Groups > Voice Input.";
            }
            return emit(args, 2, SpeechCli.error$default(speechCli, "transcribe", "not_supported", "The Android system recognizer only takes the microphone, not audio files. Use `--engine provider` to transcribe the file with the Voice Input model (the audio is uploaded to that service)." + str, pathInfo, null, 16, null));
        }
        if (models.isEmpty()) {
            return noModel(args);
        }
        if (file2 == null) {
            return emit(args, 2, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "invalid_args", "Audio file not found: " + source, pathInfo, null, 16, null));
        }
        DecodeOutcome decoded = this.system.decodeAudioFile(file2, callerGone);
        if (((Boolean) callerGone.invoke()).booleanValue()) {
            return cancelled(args, false);
        }
        if (decoded instanceof DecodeOutcome.Failed) {
            return emit(args, (Intrinsics.areEqual(((DecodeOutcome.Failed) decoded).getCode(), "file_too_large") || Intrinsics.areEqual(((DecodeOutcome.Failed) decoded).getCode(), "audio_too_long")) ? 2 : 1, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", ((DecodeOutcome.Failed) decoded).getCode(), ((DecodeOutcome.Failed) decoded).getMessage() + " Supported: WAV up to 25 MB as-is; MP3, M4A/AAC, FLAC, OGG/Opus, AMR, WebM and larger WAV are decoded on the device (max 10 min, 100 MB).", pathInfo, null, 16, null));
        }
        if (!(decoded instanceof DecodeOutcome.Ok)) {
            throw new NoWhenBranchMatchedException();
        }
        if (((Boolean) callerGone.invoke()).booleanValue()) {
            return cancelled(args, false);
        }
        ProviderOutcome providerOutcomeProviderTranscribe = this.system.providerTranscribe(((DecodeOutcome.Ok) decoded).getWav(), language);
        JSONObject jSONObjectPut2 = new JSONObject().put("source", source).put("source_type", "audio_file");
        Object seconds = ((DecodeOutcome.Ok) decoded).getSeconds();
        if (seconds == null) {
            seconds = JSONObject.NULL;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("duration_seconds", seconds).put("file_format", ((DecodeOutcome.Ok) decoded).getFormat().getLabel()).put("decoded_on_device", ((DecodeOutcome.Ok) decoded).getDecoded());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return providerResult(args, providerOutcomeProviderTranscribe, engine, language, jSONObjectPut3, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult providerResult(OffloadArgs args, ProviderOutcome outcome, SpeechEngines.Engine engine, String language, JSONObject sourceInfo, JSONObject fallbackFrom) throws JSONException, NoWhenBranchMatchedException {
        String str;
        if (Intrinsics.areEqual(outcome, ProviderOutcome.NoModel.INSTANCE)) {
            return noModel(args);
        }
        if (outcome instanceof ProviderOutcome.Success) {
            JSONObject data = new JSONObject().put("text", ((ProviderOutcome.Success) outcome).getText()).put("engine_used", "provider").put("engine_requested", engine.getLabel()).put("provider_label", ((ProviderOutcome.Success) outcome).getModel().getProviderLabel()).put("model", ((ProviderOutcome.Success) outcome).getModel().getModelId()).put("audio_sent_to", SpeechEngines.INSTANCE.destination(((ProviderOutcome.Success) outcome).getModel())).put("notice", SpeechEngines.INSTANCE.sentNotice(((ProviderOutcome.Success) outcome).getModel())).put("locale", language == null ? JSONObject.NULL : language);
            Iterator<String> itKeys = sourceInfo.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                data.put(key, sourceInfo.get(key));
            }
            if (((ProviderOutcome.Success) outcome).getText().length() == 0) {
                data.put("no_speech", true);
            }
            if (fallbackFrom != null) {
                data.put("fallback_from", fallbackFrom);
            }
            SpeechCli speechCli = SpeechCli.INSTANCE;
            Intrinsics.checkNotNull(data);
            return emit(args, 0, SpeechCli.ok$default(speechCli, "transcribe", data, null, 4, null));
        }
        if (!(outcome instanceof ProviderOutcome.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable $this$map$iv = ((ProviderOutcome.Failed) outcome).getErrors();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add(SpeechEngines.INSTANCE.destination((SpeechEngines.VoiceModel) it.getFirst()));
            $this$map$iv = $this$map$iv;
        }
        List sentTo = (List) destination$iv$iv;
        JSONObject extra = new JSONObject().put("engine_used", "provider").put("engine_requested", engine.getLabel()).put("providers", SpeechEngines.INSTANCE.providerErrors(((ProviderOutcome.Failed) outcome).getErrors())).put("audio_sent_to", new JSONArray((Collection) sentTo));
        if (fallbackFrom != null) {
            extra.put("fallback_from", fallbackFrom);
        }
        SpeechCli speechCli2 = SpeechCli.INSTANCE;
        String strJoinToString$default = CollectionsKt.joinToString$default(sentTo, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        Pair pair = (Pair) CollectionsKt.lastOrNull(((ProviderOutcome.Failed) outcome).getErrors());
        if (pair == null || (str = (String) pair.getSecond()) == null) {
            str = "unknown";
        }
        return emit(args, 1, SpeechCli.error$default(speechCli2, "transcribe", "provider_error", "Every Voice Input model failed. Audio was sent to: " + strJoinToString$default + ". Last error: " + str, extra, null, 16, null));
    }

    /* JADX INFO: compiled from: SpeechOffloadHandler.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0006\u0010\u0015\u001a\u00020\u0016J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J3\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechOffloadHandler$Attempts;", "", "order", "", "Lcom/openminis/app/speech/RecognizerFallback$Kind;", "failed", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Failure;", "onDeviceRequested", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getOrder", "()Ljava/util/List;", "getFailed", "getOnDeviceRequested", "()Z", "json", "Lorg/json/JSONArray;", "annotate", "Lorg/json/JSONObject;", "data", "env", "Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "hints", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Attempts {
        private final List<RecognizeOutcome.Failure> failed;
        private final boolean onDeviceRequested;
        private final List<RecognizerFallback.Kind> order;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Attempts copy$default(Attempts attempts, List list, List list2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = attempts.order;
            }
            if ((i & 2) != 0) {
                list2 = attempts.failed;
            }
            if ((i & 4) != 0) {
                z = attempts.onDeviceRequested;
            }
            return attempts.copy(list, list2, z);
        }

        public final List<RecognizerFallback.Kind> component1() {
            return this.order;
        }

        public final List<RecognizeOutcome.Failure> component2() {
            return this.failed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getOnDeviceRequested() {
            return this.onDeviceRequested;
        }

        public final Attempts copy(List<? extends RecognizerFallback.Kind> order, List<RecognizeOutcome.Failure> failed, boolean onDeviceRequested) {
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(failed, "failed");
            return new Attempts(order, failed, onDeviceRequested);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attempts)) {
                return false;
            }
            Attempts attempts = (Attempts) other;
            return Intrinsics.areEqual(this.order, attempts.order) && Intrinsics.areEqual(this.failed, attempts.failed) && this.onDeviceRequested == attempts.onDeviceRequested;
        }

        public int hashCode() {
            return (((this.order.hashCode() * 31) + this.failed.hashCode()) * 31) + Boolean.hashCode(this.onDeviceRequested);
        }

        public String toString() {
            return "Attempts(order=" + this.order + ", failed=" + this.failed + ", onDeviceRequested=" + this.onDeviceRequested + ")";
        }

        public Attempts(List<? extends RecognizerFallback.Kind> list, List<RecognizeOutcome.Failure> list2, boolean onDeviceRequested) {
            Intrinsics.checkNotNullParameter(list, "order");
            Intrinsics.checkNotNullParameter(list2, "failed");
            this.order = list;
            this.failed = list2;
            this.onDeviceRequested = onDeviceRequested;
        }

        public final List<RecognizerFallback.Kind> getOrder() {
            return this.order;
        }

        public final List<RecognizeOutcome.Failure> getFailed() {
            return this.failed;
        }

        public final boolean getOnDeviceRequested() {
            return this.onDeviceRequested;
        }

        public final JSONArray json() {
            JSONArray $this$json_u24lambda_u241 = new JSONArray();
            Iterable $this$forEach$iv = this.failed;
            for (Object element$iv : $this$forEach$iv) {
                RecognizeOutcome.Failure it = (RecognizeOutcome.Failure) element$iv;
                $this$json_u24lambda_u241.put(new JSONObject().put("recognizer", it.getRecognizer()).put("error_code", it.getCode()).put("error_name", RecognizerErrorCodes.INSTANCE.name(it.getCode())));
            }
            return $this$json_u24lambda_u241;
        }

        public final JSONObject annotate(JSONObject data, SpeechCli.Environment env) throws JSONException {
            String str;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(env, "env");
            data.put("fallback_used", !this.failed.isEmpty());
            data.put("on_device_requested", this.onDeviceRequested);
            if (!this.failed.isEmpty()) {
                data.put("failed_attempts", json());
            }
            if (this.onDeviceRequested && CollectionsKt.first(this.order) != RecognizerFallback.Kind.ON_DEVICE) {
                if (env.getSdkInt() < 31) {
                    str = "On-device recognition needs Android 12; used the regular recognizer.";
                } else {
                    str = "No on-device recognizer is available on this device; used the regular recognizer.";
                }
                data.put("note", str);
            }
            return data;
        }

        public final List<String> hints(SpeechCli.Environment env) {
            Intrinsics.checkNotNullParameter(env, "env");
            List tried = CollectionsKt.take(this.order, this.failed.size() + 1);
            if (tried.size() > 1) {
                return CollectionsKt.listOf("Both the regular and the on-device recognizer failed.");
            }
            return !Intrinsics.areEqual(env.getOnDeviceAvailable(), true) ? CollectionsKt.listOf("This device has no on-device recognizer to fall back to.") : CollectionsKt.emptyList();
        }
    }

    private final NativeOffloadResult withMic(OffloadArgs args, Function0<NativeOffloadResult> body) {
        String it = this.system.micBusyReason();
        if (it != null) {
            return busy(args, it);
        }
        if (!micInUse.compareAndSet(false, true)) {
            return busy(args, "Another android-speech transcribe is already using the microphone.");
        }
        try {
            return (NativeOffloadResult) body.invoke();
        } finally {
            micInUse.set(false);
        }
    }

    private final NativeOffloadResult busy(OffloadArgs args, String why) {
        return emit(args, 1, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "busy", why + " Try again when it has finished.", null, null, 24, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ NativeOffloadResult transcribeResult$default(SpeechOffloadHandler speechOffloadHandler, OffloadArgs offloadArgs, RecognizeOutcome recognizeOutcome, String str, int i, SpeechCli.Environment environment, Attempts attempts, List list, int i2, Object obj) {
        List listEmptyList;
        if ((i2 & 64) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return speechOffloadHandler.transcribeResult(offloadArgs, recognizeOutcome, str, i, environment, attempts, listEmptyList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult transcribeResult(OffloadArgs args, RecognizeOutcome outcome, String language, int durationSec, SpeechCli.Environment env, Attempts attempts, List<String> extraHints) throws JSONException, NoWhenBranchMatchedException {
        String locale = language == null ? env.getLocale() : language;
        if (outcome instanceof RecognizeOutcome.Success) {
            this.system.recordLastError(null, null);
            return emit(args, 0, SpeechCli.ok$default(SpeechCli.INSTANCE, "transcribe", attempts.annotate(successData((RecognizeOutcome.Success) outcome, locale, durationSec), env), null, 4, null));
        }
        if (outcome instanceof RecognizeOutcome.Failure) {
            if (((RecognizeOutcome.Failure) outcome).getCode() == 7 || ((RecognizeOutcome.Failure) outcome).getCode() == 6) {
                this.system.recordLastError(null, null);
                JSONObject data = attempts.annotate(baseData(locale, durationSec, ((RecognizeOutcome.Failure) outcome).getRecognizer()), env).put("text", "").put("no_speech", true);
                SpeechCli speechCli = SpeechCli.INSTANCE;
                Intrinsics.checkNotNull(data);
                return emit(args, 0, SpeechCli.ok$default(speechCli, "transcribe", data, null, 4, null));
            }
            this.system.recordLastError(Integer.valueOf(((RecognizeOutcome.Failure) outcome).getCode()), ((RecognizeOutcome.Failure) outcome).getRecognizer());
            SpeechCli speechCli2 = SpeechCli.INSTANCE;
            String strErrorCode = SpeechCli.INSTANCE.errorCode(((RecognizeOutcome.Failure) outcome).getCode());
            String strRecognizerErrorMessage = SpeechCli.INSTANCE.recognizerErrorMessage(((RecognizeOutcome.Failure) outcome).getCode(), language, env.getDefaultService(), CollectionsKt.plus(attempts.hints(env), extraHints));
            JSONObject jSONObjectPut = new JSONObject().put("android_error", ((RecognizeOutcome.Failure) outcome).getCode()).put("android_error_name", RecognizerErrorCodes.INSTANCE.name(((RecognizeOutcome.Failure) outcome).getCode())).put("recognizer", ((RecognizeOutcome.Failure) outcome).getRecognizer());
            Object defaultService = env.getDefaultService();
            if (defaultService == null) {
                defaultService = JSONObject.NULL;
            }
            return emit(args, 1, SpeechCli.error$default(speechCli2, "transcribe", strErrorCode, strRecognizerErrorMessage, jSONObjectPut.put("default_service", defaultService).put("failed_attempts", attempts.json()), null, 16, null));
        }
        if (outcome instanceof RecognizeOutcome.Timeout) {
            return emit(args, 1, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "timeout", "Speech recognition timed out after " + ((RecognizeOutcome.Timeout) outcome).getSeconds() + "s without a result.", new JSONObject().put("recognizer", ((RecognizeOutcome.Timeout) outcome).getRecognizer()).put("failed_attempts", attempts.json()), null, 16, null));
        }
        if (outcome instanceof RecognizeOutcome.Cancelled) {
            return cancelled(args, false);
        }
        if (outcome instanceof RecognizeOutcome.CreationFailed) {
            return emit(args, 1, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "recognizer_creation_failed", ((RecognizeOutcome.CreationFailed) outcome).getMessage(), new JSONObject().put("recognizer", ((RecognizeOutcome.CreationFailed) outcome).getRecognizer()), null, 16, null));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final JSONObject baseData(String locale, int durationSec, String recognizer) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("locale", locale).put("source", "mic").put("source_type", "mic").put("duration_seconds", durationSec).put("engine_used", "system").put("recognizer", recognizer).put(Recognizers.ON_DEVICE, Intrinsics.areEqual(recognizer, Recognizers.ON_DEVICE));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final JSONObject successData(RecognizeOutcome.Success s, String locale, int durationSec) throws JSONException {
        Float f;
        JSONObject jSONObjectBaseData = baseData(locale, durationSec, s.getRecognizer());
        String str = (String) CollectionsKt.firstOrNull(s.getTexts());
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObjectBaseData.put("text", str);
        if (s.getTexts().size() > 1) {
            JSONArray alts = new JSONArray();
            Iterable $this$forEachIndexed$iv = s.getTexts();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String t = (String) item$iv;
                JSONObject a = new JSONObject().put("text", t);
                List<Float> confidences = s.getConfidences();
                if (confidences != null && (f = (Float) CollectionsKt.getOrNull(confidences, index$iv)) != null) {
                    float it = f.floatValue();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(it)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    a.put("confidence", str2);
                }
                alts.put(a);
                index$iv = index$iv2;
            }
            jSONObjectPut.put("alternatives", alts);
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final NativeOffloadResult permissionGate(OffloadArgs args) throws NoWhenBranchMatchedException {
        if (this.system.hasMicPermission()) {
            return null;
        }
        AppLogger.INSTANCE.warning(TAG, "RECORD_AUDIO not granted — routing through permission flow");
        switch (WhenMappings.$EnumSwitchMapping$0[this.system.requestMicPermission().ordinal()]) {
            case 1:
                return null;
            case 2:
                return emit(args, 77, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "permission_denied", "The user declined the microphone permission.", null, null, 24, null));
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                return emit(args, 77, SpeechCli.error$default(SpeechCli.INSTANCE, "transcribe", "timeout", "Timed out waiting for the user to grant the microphone permission.", null, null, 24, null));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final NativeOffloadResult emit(OffloadArgs args, int exit, JSONObject body) throws JSONException {
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = body.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(exit, offloadOutput.formatBody(string, args) + "\n");
    }

    private final boolean sourceIsMic(String source) {
        String s = StringsKt.trim(source).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
        return (s.length() == 0) || Intrinsics.areEqual(s, "mic") || Intrinsics.areEqual(s, "system-mic") || Intrinsics.areEqual(s, "system_mic") || Intrinsics.areEqual(s, "microphone");
    }
}
