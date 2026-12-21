package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCorrectionDb.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\nHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006-"}, d2 = {"Lcom/openminis/app/speech/correction/ConfusionRow;", "", "id", "", "phoneticKey", "variants", "", "correctedTerm", "locale", "frequency", "", "negativeFeedbackCount", "confidence", "", "lastSeen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIDD)V", "getId", "()Ljava/lang/String;", "getPhoneticKey", "getVariants", "()Ljava/util/List;", "getCorrectedTerm", "getLocale", "getFrequency", "()I", "getNegativeFeedbackCount", "getConfidence", "()D", "getLastSeen", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConfusionRow {
    public static final int $stable = 8;
    private final double confidence;
    private final String correctedTerm;
    private final int frequency;
    private final String id;
    private final double lastSeen;
    private final String locale;
    private final int negativeFeedbackCount;
    private final String phoneticKey;
    private final List<String> variants;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneticKey() {
        return this.phoneticKey;
    }

    public final List<String> component3() {
        return this.variants;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCorrectedTerm() {
        return this.correctedTerm;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getNegativeFeedbackCount() {
        return this.negativeFeedbackCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getLastSeen() {
        return this.lastSeen;
    }

    public final ConfusionRow copy(String id, String phoneticKey, List<String> variants, String correctedTerm, String locale, int frequency, int negativeFeedbackCount, double confidence, double lastSeen) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(correctedTerm, "correctedTerm");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new ConfusionRow(id, phoneticKey, variants, correctedTerm, locale, frequency, negativeFeedbackCount, confidence, lastSeen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfusionRow)) {
            return false;
        }
        ConfusionRow confusionRow = (ConfusionRow) other;
        return Intrinsics.areEqual(this.id, confusionRow.id) && Intrinsics.areEqual(this.phoneticKey, confusionRow.phoneticKey) && Intrinsics.areEqual(this.variants, confusionRow.variants) && Intrinsics.areEqual(this.correctedTerm, confusionRow.correctedTerm) && Intrinsics.areEqual(this.locale, confusionRow.locale) && this.frequency == confusionRow.frequency && this.negativeFeedbackCount == confusionRow.negativeFeedbackCount && Double.compare(this.confidence, confusionRow.confidence) == 0 && Double.compare(this.lastSeen, confusionRow.lastSeen) == 0;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.phoneticKey.hashCode()) * 31) + this.variants.hashCode()) * 31) + this.correctedTerm.hashCode()) * 31) + this.locale.hashCode()) * 31) + Integer.hashCode(this.frequency)) * 31) + Integer.hashCode(this.negativeFeedbackCount)) * 31) + Double.hashCode(this.confidence)) * 31) + Double.hashCode(this.lastSeen);
    }

    public String toString() {
        return "ConfusionRow(id=" + this.id + ", phoneticKey=" + this.phoneticKey + ", variants=" + this.variants + ", correctedTerm=" + this.correctedTerm + ", locale=" + this.locale + ", frequency=" + this.frequency + ", negativeFeedbackCount=" + this.negativeFeedbackCount + ", confidence=" + this.confidence + ", lastSeen=" + this.lastSeen + ")";
    }

    public ConfusionRow(String id, String phoneticKey, List<String> variants, String correctedTerm, String locale, int frequency, int negativeFeedbackCount, double confidence, double lastSeen) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(correctedTerm, "correctedTerm");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.id = id;
        this.phoneticKey = phoneticKey;
        this.variants = variants;
        this.correctedTerm = correctedTerm;
        this.locale = locale;
        this.frequency = frequency;
        this.negativeFeedbackCount = negativeFeedbackCount;
        this.confidence = confidence;
        this.lastSeen = lastSeen;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPhoneticKey() {
        return this.phoneticKey;
    }

    public final List<String> getVariants() {
        return this.variants;
    }

    public final String getCorrectedTerm() {
        return this.correctedTerm;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int getNegativeFeedbackCount() {
        return this.negativeFeedbackCount;
    }

    public final double getConfidence() {
        return this.confidence;
    }

    public final double getLastSeen() {
        return this.lastSeen;
    }
}
