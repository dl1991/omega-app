package com.openminis.app.sandbox.offload;

import androidx.core.app.NotificationCompat;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.speech.RecognizerFallback;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SpeechCliEngine.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0007J$\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ \u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u001c0\u0018¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechEngines;", "", "<init>", "()V", "parse", "Lcom/openminis/app/sandbox/offload/SpeechEngines$Engine;", "raw", "", "destination", "m", "Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "sentNotice", "autoStartsWithProvider", "", "servicesListed", "systemUsable", "haveModel", "autoFallsBack", "outcome", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "noModelMessage", NotificationCompat.CATEGORY_STATUS, "Lorg/json/JSONObject;", "models", "", "providerErrors", "Lorg/json/JSONArray;", "errors", "Lkotlin/Pair;", "Engine", "VoiceModel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechEngines {
    public static final int $stable = 0;
    public static final SpeechEngines INSTANCE = new SpeechEngines();

    /* JADX INFO: compiled from: SpeechCliEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechEngines$Engine;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "SYSTEM", "PROVIDER", "AUTO", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Engine {
        SYSTEM("system"),
        PROVIDER("provider"),
        AUTO(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Engine(String label) {
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }

        public static EnumEntries<Engine> getEntries() {
            return $ENTRIES;
        }
    }

    private SpeechEngines() {
    }

    public final Engine parse(String raw) {
        String string;
        Object element$iv;
        if (raw != null && (string = StringsKt.trim((CharSequence) raw).toString()) != null) {
            String s = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
            if (s != null) {
                Iterable $this$firstOrNull$iv = Engine.getEntries();
                Iterator<Engine> it = $this$firstOrNull$iv.iterator();
                while (it.hasNext()) {
                    element$iv = it.next();
                    Engine it2 = (Engine) element$iv;
                    if (Intrinsics.areEqual(it2.getLabel(), s)) {
                        return (Engine) element$iv;
                    }
                }
                element$iv = null;
                return (Engine) element$iv;
            }
        }
        return Engine.SYSTEM;
    }

    /* JADX INFO: compiled from: SpeechCliEngine.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechEngines$VoiceModel;", "", "providerLabel", "", "modelId", "host", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProviderLabel", "()Ljava/lang/String;", "getModelId", "getHost", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VoiceModel {
        public static final int $stable = 0;
        private final String host;
        private final String modelId;
        private final String providerLabel;

        public static /* synthetic */ VoiceModel copy$default(VoiceModel voiceModel, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = voiceModel.providerLabel;
            }
            if ((i & 2) != 0) {
                str2 = voiceModel.modelId;
            }
            if ((i & 4) != 0) {
                str3 = voiceModel.host;
            }
            return voiceModel.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProviderLabel() {
            return this.providerLabel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        public final VoiceModel copy(String providerLabel, String modelId, String host) {
            Intrinsics.checkNotNullParameter(providerLabel, "providerLabel");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Intrinsics.checkNotNullParameter(host, "host");
            return new VoiceModel(providerLabel, modelId, host);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceModel)) {
                return false;
            }
            VoiceModel voiceModel = (VoiceModel) other;
            return Intrinsics.areEqual(this.providerLabel, voiceModel.providerLabel) && Intrinsics.areEqual(this.modelId, voiceModel.modelId) && Intrinsics.areEqual(this.host, voiceModel.host);
        }

        public int hashCode() {
            return (((this.providerLabel.hashCode() * 31) + this.modelId.hashCode()) * 31) + this.host.hashCode();
        }

        public String toString() {
            return "VoiceModel(providerLabel=" + this.providerLabel + ", modelId=" + this.modelId + ", host=" + this.host + ")";
        }

        public VoiceModel(String providerLabel, String modelId, String host) {
            Intrinsics.checkNotNullParameter(providerLabel, "providerLabel");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Intrinsics.checkNotNullParameter(host, "host");
            this.providerLabel = providerLabel;
            this.modelId = modelId;
            this.host = host;
        }

        public final String getHost() {
            return this.host;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final String getProviderLabel() {
            return this.providerLabel;
        }
    }

    public final String destination(VoiceModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "provider \"" + m.getProviderLabel() + "\" (model " + m.getModelId() + ReadableCore.listSeparatorKey + m.getHost() + ")";
    }

    public final String sentNotice(VoiceModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "Audio was sent to " + destination(m) + ".";
    }

    public final boolean autoStartsWithProvider(boolean servicesListed, boolean systemUsable, boolean haveModel) {
        return haveModel && !(servicesListed && systemUsable);
    }

    public final boolean autoFallsBack(RecognizeOutcome outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (outcome instanceof RecognizeOutcome.Failure) {
            return RecognizerFallback.INSTANCE.shouldSwitch(((RecognizeOutcome.Failure) outcome).getCode());
        }
        return outcome instanceof RecognizeOutcome.CreationFailed;
    }

    public final String noModelMessage() {
        return "No voice-input model is configured. Add a speech-to-text model (e.g. whisper-1 or gpt-4o-transcribe) from a provider to Settings > Model Groups > Voice Input, and make sure voice input is not set to System. Then run `android-speech transcribe --engine provider`.";
    }

    public final JSONObject status(List<VoiceModel> models, boolean servicesListed, boolean systemUsable) throws JSONException {
        String auto;
        Object providerLabel;
        Object modelId;
        Object host;
        Intrinsics.checkNotNullParameter(models, "models");
        VoiceModel first = (VoiceModel) CollectionsKt.firstOrNull((List) models);
        if (autoStartsWithProvider(servicesListed, systemUsable, !models.isEmpty())) {
            auto = "provider";
        } else if (!models.isEmpty()) {
            auto = "system, then provider if the system recognizer cannot be reached";
        } else {
            auto = "system";
        }
        JSONObject jSONObjectPut = new JSONObject().put("default", Engine.SYSTEM.getLabel()).put("auto_would_use", auto);
        JSONObject jSONObjectPut2 = new JSONObject().put("configured", first != null);
        if (first == null || (providerLabel = first.getProviderLabel()) == null) {
            providerLabel = JSONObject.NULL;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("provider_label", providerLabel);
        if (first == null || (modelId = first.getModelId()) == null) {
            modelId = JSONObject.NULL;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("model", modelId);
        if (first == null || (host = first.getHost()) == null) {
            host = JSONObject.NULL;
        }
        JSONObject jSONObjectPut5 = jSONObjectPut.put("voice_input_model", jSONObjectPut4.put("host", host).put("candidates", models.size()));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
        return jSONObjectPut5;
    }

    public final JSONArray providerErrors(List<Pair<VoiceModel, String>> errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        JSONArray $this$providerErrors_u24lambda_u242 = new JSONArray();
        List<Pair<VoiceModel, String>> $this$forEach$iv = errors;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            VoiceModel m = (VoiceModel) pair.component1();
            String msg = (String) pair.component2();
            $this$providerErrors_u24lambda_u242.put(new JSONObject().put("provider_label", m.getProviderLabel()).put("model", m.getModelId()).put("host", m.getHost()).put("message", msg));
        }
        return $this$providerErrors_u24lambda_u242;
    }
}
