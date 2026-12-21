package com.openminis.app.speech.correction;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionSignalSource.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionCandidate;", "", "phoneticKey", "", "term", "confidence", "", "sourceIdentifier", "evidence", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "getPhoneticKey", "()Ljava/lang/String;", "getTerm", "getConfidence", "()D", "getSourceIdentifier", "getEvidence", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CorrectionCandidate {
    public static final int $stable = 0;
    private final double confidence;
    private final String evidence;
    private final String phoneticKey;
    private final String sourceIdentifier;
    private final String term;

    public static /* synthetic */ CorrectionCandidate copy$default(CorrectionCandidate correctionCandidate, String str, String str2, double d, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = correctionCandidate.phoneticKey;
        }
        if ((i & 2) != 0) {
            str2 = correctionCandidate.term;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            d = correctionCandidate.confidence;
        }
        double d2 = d;
        if ((i & 8) != 0) {
            str3 = correctionCandidate.sourceIdentifier;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = correctionCandidate.evidence;
        }
        return correctionCandidate.copy(str, str5, d2, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhoneticKey() {
        return this.phoneticKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTerm() {
        return this.term;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSourceIdentifier() {
        return this.sourceIdentifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEvidence() {
        return this.evidence;
    }

    public final CorrectionCandidate copy(String phoneticKey, String term, double confidence, String sourceIdentifier, String evidence) {
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(sourceIdentifier, "sourceIdentifier");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        return new CorrectionCandidate(phoneticKey, term, confidence, sourceIdentifier, evidence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorrectionCandidate)) {
            return false;
        }
        CorrectionCandidate correctionCandidate = (CorrectionCandidate) other;
        return Intrinsics.areEqual(this.phoneticKey, correctionCandidate.phoneticKey) && Intrinsics.areEqual(this.term, correctionCandidate.term) && Double.compare(this.confidence, correctionCandidate.confidence) == 0 && Intrinsics.areEqual(this.sourceIdentifier, correctionCandidate.sourceIdentifier) && Intrinsics.areEqual(this.evidence, correctionCandidate.evidence);
    }

    public int hashCode() {
        return (((((((this.phoneticKey.hashCode() * 31) + this.term.hashCode()) * 31) + Double.hashCode(this.confidence)) * 31) + this.sourceIdentifier.hashCode()) * 31) + this.evidence.hashCode();
    }

    public String toString() {
        return "CorrectionCandidate(phoneticKey=" + this.phoneticKey + ", term=" + this.term + ", confidence=" + this.confidence + ", sourceIdentifier=" + this.sourceIdentifier + ", evidence=" + this.evidence + ")";
    }

    public CorrectionCandidate(String phoneticKey, String term, double confidence, String sourceIdentifier, String evidence) {
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(sourceIdentifier, "sourceIdentifier");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        this.phoneticKey = phoneticKey;
        this.term = term;
        this.confidence = confidence;
        this.sourceIdentifier = sourceIdentifier;
        this.evidence = evidence;
    }

    public final String getPhoneticKey() {
        return this.phoneticKey;
    }

    public final String getTerm() {
        return this.term;
    }

    public final double getConfidence() {
        return this.confidence;
    }

    public final String getSourceIdentifier() {
        return this.sourceIdentifier;
    }

    public final String getEvidence() {
        return this.evidence;
    }
}
