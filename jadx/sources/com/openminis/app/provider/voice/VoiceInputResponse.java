package com.openminis.app.provider.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/provider/voice/VoiceInputResponse;", "", "text", "", "language", "durationSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getText", "()Ljava/lang/String;", "getLanguage", "getDurationSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/openminis/app/provider/voice/VoiceInputResponse;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceInputResponse {
    public static final int $stable = 0;
    private final Double durationSeconds;
    private final String language;
    private final String text;

    public static /* synthetic */ VoiceInputResponse copy$default(VoiceInputResponse voiceInputResponse, String str, String str2, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voiceInputResponse.text;
        }
        if ((i & 2) != 0) {
            str2 = voiceInputResponse.language;
        }
        if ((i & 4) != 0) {
            d = voiceInputResponse.durationSeconds;
        }
        return voiceInputResponse.copy(str, str2, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getDurationSeconds() {
        return this.durationSeconds;
    }

    public final VoiceInputResponse copy(String text, String language, Double durationSeconds) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new VoiceInputResponse(text, language, durationSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceInputResponse)) {
            return false;
        }
        VoiceInputResponse voiceInputResponse = (VoiceInputResponse) other;
        return Intrinsics.areEqual(this.text, voiceInputResponse.text) && Intrinsics.areEqual(this.language, voiceInputResponse.language) && Intrinsics.areEqual((Object) this.durationSeconds, (Object) voiceInputResponse.durationSeconds);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + (this.language == null ? 0 : this.language.hashCode())) * 31) + (this.durationSeconds != null ? this.durationSeconds.hashCode() : 0);
    }

    public String toString() {
        return "VoiceInputResponse(text=" + this.text + ", language=" + this.language + ", durationSeconds=" + this.durationSeconds + ")";
    }

    public VoiceInputResponse(String text, String language, Double durationSeconds) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.language = language;
        this.durationSeconds = durationSeconds;
    }

    public /* synthetic */ VoiceInputResponse(String str, String str2, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : d);
    }

    public final String getText() {
        return this.text;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Double getDurationSeconds() {
        return this.durationSeconds;
    }
}
