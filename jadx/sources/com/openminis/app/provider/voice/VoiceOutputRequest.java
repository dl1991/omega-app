package com.openminis.app.provider.voice;

import com.openminis.app.data.model.LLMModel;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JR\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "", "input", "", "model", VoiceCorrectionDb.SOURCE_VOICE, "speed", "", "responseFormat", "Lcom/openminis/app/provider/voice/VoiceOutputFormat;", "resolvedModel", "Lcom/openminis/app/data/model/LLMModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lcom/openminis/app/provider/voice/VoiceOutputFormat;Lcom/openminis/app/data/model/LLMModel;)V", "getInput", "()Ljava/lang/String;", "getModel", "getVoice", "getSpeed", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getResponseFormat", "()Lcom/openminis/app/provider/voice/VoiceOutputFormat;", "getResolvedModel", "()Lcom/openminis/app/data/model/LLMModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lcom/openminis/app/provider/voice/VoiceOutputFormat;Lcom/openminis/app/data/model/LLMModel;)Lcom/openminis/app/provider/voice/VoiceOutputRequest;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceOutputRequest {
    public static final int $stable = 8;
    private final String input;
    private final String model;
    private final LLMModel resolvedModel;
    private final VoiceOutputFormat responseFormat;
    private final Float speed;
    private final String voice;

    public static /* synthetic */ VoiceOutputRequest copy$default(VoiceOutputRequest voiceOutputRequest, String str, String str2, String str3, Float f, VoiceOutputFormat voiceOutputFormat, LLMModel lLMModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voiceOutputRequest.input;
        }
        if ((i & 2) != 0) {
            str2 = voiceOutputRequest.model;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = voiceOutputRequest.voice;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            f = voiceOutputRequest.speed;
        }
        Float f2 = f;
        if ((i & 16) != 0) {
            voiceOutputFormat = voiceOutputRequest.responseFormat;
        }
        VoiceOutputFormat voiceOutputFormat2 = voiceOutputFormat;
        if ((i & 32) != 0) {
            lLMModel = voiceOutputRequest.resolvedModel;
        }
        return voiceOutputRequest.copy(str, str4, str5, f2, voiceOutputFormat2, lLMModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVoice() {
        return this.voice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VoiceOutputFormat getResponseFormat() {
        return this.responseFormat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LLMModel getResolvedModel() {
        return this.resolvedModel;
    }

    public final VoiceOutputRequest copy(String input, String model, String voice, Float speed, VoiceOutputFormat responseFormat, LLMModel resolvedModel) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(responseFormat, "responseFormat");
        return new VoiceOutputRequest(input, model, voice, speed, responseFormat, resolvedModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceOutputRequest)) {
            return false;
        }
        VoiceOutputRequest voiceOutputRequest = (VoiceOutputRequest) other;
        return Intrinsics.areEqual(this.input, voiceOutputRequest.input) && Intrinsics.areEqual(this.model, voiceOutputRequest.model) && Intrinsics.areEqual(this.voice, voiceOutputRequest.voice) && Intrinsics.areEqual((Object) this.speed, (Object) voiceOutputRequest.speed) && this.responseFormat == voiceOutputRequest.responseFormat && Intrinsics.areEqual(this.resolvedModel, voiceOutputRequest.resolvedModel);
    }

    public int hashCode() {
        return (((((((((this.input.hashCode() * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + (this.voice == null ? 0 : this.voice.hashCode())) * 31) + (this.speed == null ? 0 : this.speed.hashCode())) * 31) + this.responseFormat.hashCode()) * 31) + (this.resolvedModel != null ? this.resolvedModel.hashCode() : 0);
    }

    public String toString() {
        return "VoiceOutputRequest(input=" + this.input + ", model=" + this.model + ", voice=" + this.voice + ", speed=" + this.speed + ", responseFormat=" + this.responseFormat + ", resolvedModel=" + this.resolvedModel + ")";
    }

    public VoiceOutputRequest(String input, String model, String voice, Float speed, VoiceOutputFormat responseFormat, LLMModel resolvedModel) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(responseFormat, "responseFormat");
        this.input = input;
        this.model = model;
        this.voice = voice;
        this.speed = speed;
        this.responseFormat = responseFormat;
        this.resolvedModel = resolvedModel;
    }

    public /* synthetic */ VoiceOutputRequest(String str, String str2, String str3, Float f, VoiceOutputFormat voiceOutputFormat, LLMModel lLMModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : f, (i & 16) != 0 ? VoiceOutputFormat.MP3 : voiceOutputFormat, (i & 32) == 0 ? lLMModel : null);
    }

    public final String getInput() {
        return this.input;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getVoice() {
        return this.voice;
    }

    public final Float getSpeed() {
        return this.speed;
    }

    public final VoiceOutputFormat getResponseFormat() {
        return this.responseFormat;
    }

    public final LLMModel getResolvedModel() {
        return this.resolvedModel;
    }
}
