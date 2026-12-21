package com.openminis.app.speech.correction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionSignalSource.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/speech/correction/TypedVocabularySource;", "Lcom/openminis/app/speech/correction/CorrectionSignalSource;", "db", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "<init>", "(Lcom/openminis/app/speech/correction/VoiceCorrectionDb;)V", "sourceIdentifier", "", "getSourceIdentifier", "()Ljava/lang/String;", "defaultWeight", "", "getDefaultWeight", "()D", "lookupCandidates", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "phoneticKeys", "locale", "limit", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypedVocabularySource implements CorrectionSignalSource {
    public static final int $stable = 8;
    private final VoiceCorrectionDb db;
    private final double defaultWeight;
    private final String sourceIdentifier;

    public TypedVocabularySource(VoiceCorrectionDb db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
        this.sourceIdentifier = "typed_vocabulary";
        this.defaultWeight = 0.6d;
    }

    @Override // com.openminis.app.speech.correction.CorrectionSignalSource
    public String getSourceIdentifier() {
        return this.sourceIdentifier;
    }

    @Override // com.openminis.app.speech.correction.CorrectionSignalSource
    public double getDefaultWeight() {
        return this.defaultWeight;
    }

    @Override // com.openminis.app.speech.correction.CorrectionSignalSource
    public List<CorrectionCandidate> lookupCandidates(List<String> phoneticKeys, String locale, int limit) {
        Intrinsics.checkNotNullParameter(phoneticKeys, "phoneticKeys");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Iterable $this$map$iv = VoiceCorrectionDb.lookupVocabulary$default(this.db, phoneticKeys, locale, limit, 0, 0, 24, null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        int $i$f$mapTo = 0;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            VocabularyRow row = (VocabularyRow) item$iv$iv;
            Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            destination$iv$iv.add(new CorrectionCandidate(row.getPhoneticKey(), row.getTerm(), Math.min(1.0d, ((double) row.getFrequency()) / 10.0d), getSourceIdentifier(), row.getTerm() + "（常用词，出现" + row.getFrequency() + "次）"));
            $this$map$iv = $this$map$iv;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            $i$f$mapTo = $i$f$mapTo;
        }
        return (List) destination$iv$iv;
    }
}
