package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.speech.TextToSpeechManager;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SpeakOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001bX\u0082D¢\u0006\b\n\u0000\u0012\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeakOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", VoiceRole.TTS, "Lcom/openminis/app/speech/TextToSpeechManager;", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "cmdSpeak", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "dropFirstPositional", "", "cmdStop", "cmdVoices", "buildStatus", "waitForInit", "timeoutMs", "", "probeEngineNames", "", "", "androidApiLevel", "", "getAndroidApiLevel$annotations", "()V", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeakOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-speak — speak text aloud via Android TTS\n\nUsage:\n  android-speak <command> [options]\n\nCOMMANDS:\n  speak       Synthesize speech from text\n  voices      List available voices\n  stop        Stop current speech\n\nCOMMON OPTIONS:\n  --help, -h           Show this help message\n  --compact            Minimize JSON output\n  -q, --quiet          Output only data field\n\nSPEAK OPTIONS:\n  --text <string>      Text to speak (positional also accepted)\n  --voice <tag>        BCP-47 language tag (e.g. en-US, zh-CN)\n  --rate <0.1-3.0>     Speech rate (default: 1.0)\n  --pitch <0.5-2.0>    Pitch multiplier (default: 1.0)\n  --volume <0.0-1.0>   Volume (default: 1.0)\n\nVOICES OPTIONS:\n  --language <prefix>  Filter by language prefix (e.g. \"en\")\n\nEXAMPLES:\n  android-speak speak \"Hello world\"\n  android-speak speak --text \"Bonjour\" --voice fr-FR --rate 0.5\n  android-speak voices --language en\n  android-speak stop\n\nReturns structured JSON on errors:\n  {\"error\":\"tts_unavailable\",\"message\":\"...\",\"available_engines\":[...]}\n";
    private static final String TAG = "SpeakOffload";
    private final int androidApiLevel;
    private final Context context;
    private final TextToSpeechManager tts;
    public static final int $stable = 8;

    private static /* synthetic */ void getAndroidApiLevel$annotations() {
    }

    public SpeakOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        TextToSpeechManager it = new TextToSpeechManager();
        it.init(this.context);
        this.tts = it;
        this.androidApiLevel = Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.openminis.app.sandbox.NativeOffloadResult] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        NativeOffloadResult nativeOffloadResult = 1;
        OffloadArgs offloadArgs = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (offloadArgs.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        if (offloadArgs.hasFlag("stop")) {
            return cmdStop(offloadArgs);
        }
        if (offloadArgs.hasFlag(NotificationCompat.CATEGORY_STATUS)) {
            return buildStatus(offloadArgs);
        }
        String str = (String) CollectionsKt.firstOrNull((List) offloadArgs.getPositional());
        try {
            if (str != null) {
                switch (str.hashCode()) {
                    case -810990207:
                        if (str.equals("voices")) {
                            nativeOffloadResult = cmdVoices(offloadArgs);
                        } else {
                            nativeOffloadResult = cmdSpeak(offloadArgs, false);
                        }
                        break;
                    case 3540994:
                        if (str.equals("stop")) {
                            nativeOffloadResult = cmdStop(offloadArgs);
                        } else {
                            nativeOffloadResult = cmdSpeak(offloadArgs, false);
                        }
                        break;
                    case 109641682:
                        if (str.equals("speak")) {
                            nativeOffloadResult = cmdSpeak(offloadArgs, true);
                        } else {
                            nativeOffloadResult = cmdSpeak(offloadArgs, false);
                        }
                        break;
                    default:
                        nativeOffloadResult = cmdSpeak(offloadArgs, false);
                        break;
                }
            } else {
                nativeOffloadResult = new NativeOffloadResult(2, "android-speak: missing command\nandroid-speak — speak text aloud via Android TTS\n\nUsage:\n  android-speak <command> [options]\n\nCOMMANDS:\n  speak       Synthesize speech from text\n  voices      List available voices\n  stop        Stop current speech\n\nCOMMON OPTIONS:\n  --help, -h           Show this help message\n  --compact            Minimize JSON output\n  -q, --quiet          Output only data field\n\nSPEAK OPTIONS:\n  --text <string>      Text to speak (positional also accepted)\n  --voice <tag>        BCP-47 language tag (e.g. en-US, zh-CN)\n  --rate <0.1-3.0>     Speech rate (default: 1.0)\n  --pitch <0.5-2.0>    Pitch multiplier (default: 1.0)\n  --volume <0.0-1.0>   Volume (default: 1.0)\n\nVOICES OPTIONS:\n  --language <prefix>  Filter by language prefix (e.g. \"en\")\n\nEXAMPLES:\n  android-speak speak \"Hello world\"\n  android-speak speak --text \"Bonjour\" --voice fr-FR --rate 0.5\n  android-speak voices --language en\n  android-speak stop\n\nReturns structured JSON on errors:\n  {\"error\":\"tts_unavailable\",\"message\":\"...\",\"available_engines\":[...]}\n");
            }
            return nativeOffloadResult;
        } catch (Throwable th) {
            Log.w(TAG, "uncaught: " + th.getMessage(), th);
            JSONObject jSONObjectPut = new JSONObject().put("error", "internal");
            String message = th.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String string = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(nativeOffloadResult, OffloadOutput.INSTANCE.formatBody(string, offloadArgs) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult cmdSpeak(OffloadArgs args, boolean dropFirstPositional) {
        List<String> positional = args.getPositional();
        if (dropFirstPositional) {
            positional = CollectionsKt.drop(positional, 1);
        }
        String strJoinToString$default = args.get("text");
        if (strJoinToString$default == null) {
            strJoinToString$default = CollectionsKt.joinToString$default(positional, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        }
        String text = StringsKt.trim((CharSequence) strJoinToString$default).toString();
        if (!StringsKt.isBlank(text)) {
            if (!waitForInit(4000L)) {
                String body = new JSONObject().put("error", "tts_unavailable").put("message", "No usable text-to-speech engine is installed on this device (common on Huawei HMS-only devices and some stripped China ROMs). Ask the user to install a TTS engine — on most devices 'Google Text-to-speech' from the Play Store or an OEM equivalent works.").put("available_engines", new JSONArray((Collection) probeEngineNames())).toString();
                Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
            }
            String voiceTag = args.get(VoiceCorrectionDb.SOURCE_VOICE);
            String str = voiceTag;
            if (!(str == null || StringsKt.isBlank(str))) {
                TextToSpeechManager textToSpeechManager = this.tts;
                Locale localeForLanguageTag = Locale.forLanguageTag(voiceTag);
                Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
                textToSpeechManager.setLanguage(localeForLanguageTag);
            }
            Double d = args.getDouble("rate");
            if (d != null) {
                double it = d.doubleValue();
                this.tts.setSpeechRate((float) it);
            }
            Double d2 = args.getDouble("pitch");
            if (d2 != null) {
                double it2 = d2.doubleValue();
                this.tts.setSpeechPitch((float) it2);
            }
            Double d3 = args.getDouble("volume");
            if (d3 != null) {
                double it3 = d3.doubleValue();
                this.tts.setSpeechVolume((float) it3);
            }
            this.tts.speak(text);
            String preview = text.length() > 100 ? StringsKt.take(text, 100) + "..." : text;
            String body2 = new JSONObject().put("text", preview).put(VoiceCorrectionDb.SOURCE_VOICE, voiceTag == null ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : voiceTag).put("rate", this.tts.getSpeechRate()).put("pitch", this.tts.getSpeechPitch()).put("characters", text.length()).put(NotificationCompat.CATEGORY_STATUS, "speaking").toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        }
        return new NativeOffloadResult(2, "android-speak: missing <text>\nandroid-speak — speak text aloud via Android TTS\n\nUsage:\n  android-speak <command> [options]\n\nCOMMANDS:\n  speak       Synthesize speech from text\n  voices      List available voices\n  stop        Stop current speech\n\nCOMMON OPTIONS:\n  --help, -h           Show this help message\n  --compact            Minimize JSON output\n  -q, --quiet          Output only data field\n\nSPEAK OPTIONS:\n  --text <string>      Text to speak (positional also accepted)\n  --voice <tag>        BCP-47 language tag (e.g. en-US, zh-CN)\n  --rate <0.1-3.0>     Speech rate (default: 1.0)\n  --pitch <0.5-2.0>    Pitch multiplier (default: 1.0)\n  --volume <0.0-1.0>   Volume (default: 1.0)\n\nVOICES OPTIONS:\n  --language <prefix>  Filter by language prefix (e.g. \"en\")\n\nEXAMPLES:\n  android-speak speak \"Hello world\"\n  android-speak speak --text \"Bonjour\" --voice fr-FR --rate 0.5\n  android-speak voices --language en\n  android-speak stop\n\nReturns structured JSON on errors:\n  {\"error\":\"tts_unavailable\",\"message\":\"...\",\"available_engines\":[...]}\n");
    }

    private final NativeOffloadResult cmdStop(OffloadArgs args) {
        this.tts.stop();
        String body = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "stopped").toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }

    private final NativeOffloadResult cmdVoices(OffloadArgs args) {
        String languageTag;
        Set voices;
        String tag;
        String quality;
        boolean z = true;
        boolean z2 = false;
        if (!waitForInit(4000L)) {
            String body = new JSONObject().put("error", "tts_unavailable").put("voices", new JSONArray()).put("count", 0).toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        }
        String languagePrefix = args.get("language");
        JSONArray items = new JSONArray();
        Object obj = null;
        TextToSpeech probe = new TextToSpeech(this.context.getApplicationContext(), null);
        try {
            Thread.sleep(200L);
            Set voices2 = probe.getVoices();
            if (voices2 != null) {
                Set $this$forEach$iv = voices2;
                for (Object element$iv : $this$forEach$iv) {
                    Voice v = (Voice) element$iv;
                    Locale locale = v.getLocale();
                    if (locale == null || (languageTag = locale.toLanguageTag()) == null) {
                        languageTag = "";
                    }
                    String tag2 = languageTag;
                    String str = languagePrefix;
                    if ((str == null || StringsKt.isBlank(str)) ? z : z2) {
                        voices = voices2;
                        tag = tag2;
                    } else {
                        voices = voices2;
                        tag = tag2;
                        if (!StringsKt.startsWith$default(tag, languagePrefix, z2, 2, obj)) {
                        }
                        z = true;
                        z2 = false;
                        obj = null;
                        voices2 = voices;
                    }
                    switch (v.getQuality()) {
                        case 300:
                            quality = "enhanced";
                            break;
                        case 400:
                        case 500:
                            quality = "premium";
                            break;
                        default:
                            quality = "default";
                            break;
                    }
                    JSONObject jSONObject = new JSONObject();
                    String name = v.getName();
                    JSONObject jSONObjectPut = jSONObject.put("id", name == null ? "" : name);
                    String name2 = v.getName();
                    if (name2 == null) {
                        name2 = "";
                    }
                    items.put(jSONObjectPut.put(HintConstants.AUTOFILL_HINT_NAME, name2).put("language", tag).put("quality", quality).put(HintConstants.AUTOFILL_HINT_GENDER, "unspecified"));
                    z = true;
                    z2 = false;
                    obj = null;
                    voices2 = voices;
                }
            }
            try {
                probe.shutdown();
            } catch (Throwable th) {
            }
            String body2 = new JSONObject().put("voices", items).put("count", items.length()).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        } catch (Throwable th2) {
            try {
                probe.shutdown();
                throw th2;
            } catch (Throwable th3) {
                throw th2;
            }
        }
    }

    private final NativeOffloadResult buildStatus(OffloadArgs args) throws JSONException {
        List<String> listProbeEngineNames = probeEngineNames();
        boolean ready = waitForInit(500L);
        JSONObject body = new JSONObject().put("ready", ready).put("speaking", this.tts.isSpeaking().getValue().booleanValue()).put("rate", this.tts.getSpeechRate()).put("pitch", this.tts.getSpeechPitch()).put("available_engines", new JSONArray((Collection) listProbeEngineNames));
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = body.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final boolean waitForInit(long timeoutMs) {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (!this.tts.getIsInitialized() && System.currentTimeMillis() < deadline) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
            }
        }
        return this.tts.getIsInitialized();
    }

    private final List<String> probeEngineNames() {
        try {
            PackageManager pm = this.context.getPackageManager();
            Intent intent = new Intent("android.intent.action.TTS_SERVICE");
            Iterable iterableQueryIntentServices = Build.VERSION.SDK_INT >= 33 ? pm.queryIntentServices(intent, PackageManager.ResolveInfoFlags.of(0L)) : pm.queryIntentServices(intent, 0);
            Intrinsics.checkNotNull(iterableQueryIntentServices);
            Iterable $this$mapNotNull$iv = iterableQueryIntentServices;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                ResolveInfo it = (ResolveInfo) element$iv$iv$iv;
                PackageManager pm2 = pm;
                ServiceInfo serviceInfo = it.serviceInfo;
                String str = serviceInfo != null ? serviceInfo.packageName : null;
                if (str != null) {
                    destination$iv$iv.add(str);
                }
                pm = pm2;
            }
            return CollectionsKt.distinct((List) destination$iv$iv);
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }
}
