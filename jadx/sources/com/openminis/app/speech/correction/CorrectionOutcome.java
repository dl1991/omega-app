package com.openminis.app.speech.correction;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionStrategy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionOutcome;", "", "correctedText", "", "modelGroupUsed", "durationMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getCorrectedText", "()Ljava/lang/String;", "getModelGroupUsed", "getDurationMs", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CorrectionOutcome {
    public static final int $stable = 0;
    private final String correctedText;
    private final int durationMs;
    private final String modelGroupUsed;

    public static /* synthetic */ CorrectionOutcome copy$default(CorrectionOutcome correctionOutcome, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = correctionOutcome.correctedText;
        }
        if ((i2 & 2) != 0) {
            str2 = correctionOutcome.modelGroupUsed;
        }
        if ((i2 & 4) != 0) {
            i = correctionOutcome.durationMs;
        }
        return correctionOutcome.copy(str, str2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCorrectedText() {
        return this.correctedText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelGroupUsed() {
        return this.modelGroupUsed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDurationMs() {
        return this.durationMs;
    }

    public final CorrectionOutcome copy(String correctedText, String modelGroupUsed, int durationMs) {
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(modelGroupUsed, "modelGroupUsed");
        return new CorrectionOutcome(correctedText, modelGroupUsed, durationMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorrectionOutcome)) {
            return false;
        }
        CorrectionOutcome correctionOutcome = (CorrectionOutcome) other;
        return Intrinsics.areEqual(this.correctedText, correctionOutcome.correctedText) && Intrinsics.areEqual(this.modelGroupUsed, correctionOutcome.modelGroupUsed) && this.durationMs == correctionOutcome.durationMs;
    }

    public int hashCode() {
        return (((this.correctedText.hashCode() * 31) + this.modelGroupUsed.hashCode()) * 31) + Integer.hashCode(this.durationMs);
    }

    public String toString() {
        return "CorrectionOutcome(correctedText=" + this.correctedText + ", modelGroupUsed=" + this.modelGroupUsed + ", durationMs=" + this.durationMs + ")";
    }

    public CorrectionOutcome(String correctedText, String modelGroupUsed, int durationMs) {
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(modelGroupUsed, "modelGroupUsed");
        this.correctedText = correctedText;
        this.modelGroupUsed = modelGroupUsed;
        this.durationMs = durationMs;
    }

    public final String getCorrectedText() {
        return this.correctedText;
    }

    public final String getModelGroupUsed() {
        return this.modelGroupUsed;
    }

    public final int getDurationMs() {
        return this.durationMs;
    }
}
