package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\tHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u0006-"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionSuggestion;", "", "original", "", "corrected", "hasChange", "", "modelGroupUsed", "durationMs", "", "rejectedReason", "diffSummary", "appliedPairs", "", "Lcom/openminis/app/speech/correction/VoiceCorrectionDiff$Pair;", "failureDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getOriginal", "()Ljava/lang/String;", "getCorrected", "getHasChange", "()Z", "getModelGroupUsed", "getDurationMs", "()I", "getRejectedReason", "getDiffSummary", "getAppliedPairs", "()Ljava/util/List;", "getFailureDetail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CorrectionSuggestion {
    public static final int $stable = 8;
    private final List<VoiceCorrectionDiff.Pair> appliedPairs;
    private final String corrected;
    private final String diffSummary;
    private final int durationMs;
    private final String failureDetail;
    private final boolean hasChange;
    private final String modelGroupUsed;
    private final String original;
    private final String rejectedReason;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginal() {
        return this.original;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCorrected() {
        return this.corrected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasChange() {
        return this.hasChange;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModelGroupUsed() {
        return this.modelGroupUsed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRejectedReason() {
        return this.rejectedReason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDiffSummary() {
        return this.diffSummary;
    }

    public final List<VoiceCorrectionDiff.Pair> component8() {
        return this.appliedPairs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFailureDetail() {
        return this.failureDetail;
    }

    public final CorrectionSuggestion copy(String original, String corrected, boolean hasChange, String modelGroupUsed, int durationMs, String rejectedReason, String diffSummary, List<VoiceCorrectionDiff.Pair> appliedPairs, String failureDetail) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(corrected, "corrected");
        Intrinsics.checkNotNullParameter(modelGroupUsed, "modelGroupUsed");
        Intrinsics.checkNotNullParameter(diffSummary, "diffSummary");
        Intrinsics.checkNotNullParameter(appliedPairs, "appliedPairs");
        return new CorrectionSuggestion(original, corrected, hasChange, modelGroupUsed, durationMs, rejectedReason, diffSummary, appliedPairs, failureDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorrectionSuggestion)) {
            return false;
        }
        CorrectionSuggestion correctionSuggestion = (CorrectionSuggestion) other;
        return Intrinsics.areEqual(this.original, correctionSuggestion.original) && Intrinsics.areEqual(this.corrected, correctionSuggestion.corrected) && this.hasChange == correctionSuggestion.hasChange && Intrinsics.areEqual(this.modelGroupUsed, correctionSuggestion.modelGroupUsed) && this.durationMs == correctionSuggestion.durationMs && Intrinsics.areEqual(this.rejectedReason, correctionSuggestion.rejectedReason) && Intrinsics.areEqual(this.diffSummary, correctionSuggestion.diffSummary) && Intrinsics.areEqual(this.appliedPairs, correctionSuggestion.appliedPairs) && Intrinsics.areEqual(this.failureDetail, correctionSuggestion.failureDetail);
    }

    public int hashCode() {
        return (((((((((((((((this.original.hashCode() * 31) + this.corrected.hashCode()) * 31) + Boolean.hashCode(this.hasChange)) * 31) + this.modelGroupUsed.hashCode()) * 31) + Integer.hashCode(this.durationMs)) * 31) + (this.rejectedReason == null ? 0 : this.rejectedReason.hashCode())) * 31) + this.diffSummary.hashCode()) * 31) + this.appliedPairs.hashCode()) * 31) + (this.failureDetail != null ? this.failureDetail.hashCode() : 0);
    }

    public String toString() {
        return "CorrectionSuggestion(original=" + this.original + ", corrected=" + this.corrected + ", hasChange=" + this.hasChange + ", modelGroupUsed=" + this.modelGroupUsed + ", durationMs=" + this.durationMs + ", rejectedReason=" + this.rejectedReason + ", diffSummary=" + this.diffSummary + ", appliedPairs=" + this.appliedPairs + ", failureDetail=" + this.failureDetail + ")";
    }

    public CorrectionSuggestion(String original, String corrected, boolean hasChange, String modelGroupUsed, int durationMs, String rejectedReason, String diffSummary, List<VoiceCorrectionDiff.Pair> appliedPairs, String failureDetail) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(corrected, "corrected");
        Intrinsics.checkNotNullParameter(modelGroupUsed, "modelGroupUsed");
        Intrinsics.checkNotNullParameter(diffSummary, "diffSummary");
        Intrinsics.checkNotNullParameter(appliedPairs, "appliedPairs");
        this.original = original;
        this.corrected = corrected;
        this.hasChange = hasChange;
        this.modelGroupUsed = modelGroupUsed;
        this.durationMs = durationMs;
        this.rejectedReason = rejectedReason;
        this.diffSummary = diffSummary;
        this.appliedPairs = appliedPairs;
        this.failureDetail = failureDetail;
    }

    public /* synthetic */ CorrectionSuggestion(String str, String str2, boolean z, String str3, int i, String str4, String str5, List list, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, str3, i, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list, (i2 & 256) != 0 ? null : str6);
    }

    public final String getOriginal() {
        return this.original;
    }

    public final String getCorrected() {
        return this.corrected;
    }

    public final boolean getHasChange() {
        return this.hasChange;
    }

    public final String getModelGroupUsed() {
        return this.modelGroupUsed;
    }

    public final int getDurationMs() {
        return this.durationMs;
    }

    public final String getRejectedReason() {
        return this.rejectedReason;
    }

    public final String getDiffSummary() {
        return this.diffSummary;
    }

    public final List<VoiceCorrectionDiff.Pair> getAppliedPairs() {
        return this.appliedPairs;
    }

    public final String getFailureDetail() {
        return this.failureDetail;
    }
}
