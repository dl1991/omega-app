package com.openminis.app.provider.voice;

import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.LLMModel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003JM\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceInputRequest;", "", "audioData", "", "model", "", "language", "responseFormat", "Lcom/openminis/app/provider/voice/VoiceInputFormat;", PageDialog.PROMPT, "resolvedModel", "Lcom/openminis/app/data/model/LLMModel;", "<init>", "([BLjava/lang/String;Ljava/lang/String;Lcom/openminis/app/provider/voice/VoiceInputFormat;Ljava/lang/String;Lcom/openminis/app/data/model/LLMModel;)V", "getAudioData", "()[B", "getModel", "()Ljava/lang/String;", "getLanguage", "getResponseFormat", "()Lcom/openminis/app/provider/voice/VoiceInputFormat;", "getPrompt", "getResolvedModel", "()Lcom/openminis/app/data/model/LLMModel;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceInputRequest {
    public static final int $stable = 8;
    private final byte[] audioData;
    private final String language;
    private final String model;
    private final String prompt;
    private final LLMModel resolvedModel;
    private final VoiceInputFormat responseFormat;

    public static /* synthetic */ VoiceInputRequest copy$default(VoiceInputRequest voiceInputRequest, byte[] bArr, String str, String str2, VoiceInputFormat voiceInputFormat, String str3, LLMModel lLMModel, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = voiceInputRequest.audioData;
        }
        if ((i & 2) != 0) {
            str = voiceInputRequest.model;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = voiceInputRequest.language;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            voiceInputFormat = voiceInputRequest.responseFormat;
        }
        VoiceInputFormat voiceInputFormat2 = voiceInputFormat;
        if ((i & 16) != 0) {
            str3 = voiceInputRequest.prompt;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            lLMModel = voiceInputRequest.resolvedModel;
        }
        return voiceInputRequest.copy(bArr, str4, str5, voiceInputFormat2, str6, lLMModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getAudioData() {
        return this.audioData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VoiceInputFormat getResponseFormat() {
        return this.responseFormat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LLMModel getResolvedModel() {
        return this.resolvedModel;
    }

    public final VoiceInputRequest copy(byte[] audioData, String model, String language, VoiceInputFormat responseFormat, String prompt, LLMModel resolvedModel) {
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        Intrinsics.checkNotNullParameter(responseFormat, "responseFormat");
        return new VoiceInputRequest(audioData, model, language, responseFormat, prompt, resolvedModel);
    }

    public String toString() {
        return "VoiceInputRequest(audioData=" + Arrays.toString(this.audioData) + ", model=" + this.model + ", language=" + this.language + ", responseFormat=" + this.responseFormat + ", prompt=" + this.prompt + ", resolvedModel=" + this.resolvedModel + ")";
    }

    public VoiceInputRequest(byte[] audioData, String model, String language, VoiceInputFormat responseFormat, String prompt, LLMModel resolvedModel) {
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        Intrinsics.checkNotNullParameter(responseFormat, "responseFormat");
        this.audioData = audioData;
        this.model = model;
        this.language = language;
        this.responseFormat = responseFormat;
        this.prompt = prompt;
        this.resolvedModel = resolvedModel;
    }

    public /* synthetic */ VoiceInputRequest(byte[] bArr, String str, String str2, VoiceInputFormat voiceInputFormat, String str3, LLMModel lLMModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? VoiceInputFormat.JSON : voiceInputFormat, (i & 16) != 0 ? null : str3, (i & 32) == 0 ? lLMModel : null);
    }

    public final byte[] getAudioData() {
        return this.audioData;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final VoiceInputFormat getResponseFormat() {
        return this.responseFormat;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final LLMModel getResolvedModel() {
        return this.resolvedModel;
    }

    public boolean equals(Object other) {
        return this == other;
    }

    public int hashCode() {
        return System.identityHashCode(this);
    }
}
