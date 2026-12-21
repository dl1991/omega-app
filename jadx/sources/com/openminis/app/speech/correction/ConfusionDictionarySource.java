package com.openminis.app.speech.correction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionSignalSource.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/correction/ConfusionDictionarySource;", "Lcom/openminis/app/speech/correction/CorrectionSignalSource;", "db", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "minConfidence", "", "<init>", "(Lcom/openminis/app/speech/correction/VoiceCorrectionDb;D)V", "sourceIdentifier", "", "getSourceIdentifier", "()Ljava/lang/String;", "defaultWeight", "getDefaultWeight", "()D", "lookupCandidates", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "phoneticKeys", "locale", "limit", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfusionDictionarySource implements CorrectionSignalSource {
    public static final int $stable = 8;
    private final VoiceCorrectionDb db;
    private final double defaultWeight;
    private final double minConfidence;
    private final String sourceIdentifier;

    public ConfusionDictionarySource(VoiceCorrectionDb db, double minConfidence) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
        this.minConfidence = minConfidence;
        this.sourceIdentifier = "confusion_dictionary";
        this.defaultWeight = 1.0d;
    }

    public /* synthetic */ ConfusionDictionarySource(VoiceCorrectionDb voiceCorrectionDb, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceCorrectionDb, (i & 2) != 0 ? 0.3d : d);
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
        Iterable $this$map$iv = this.db.lookupConfusion(phoneticKeys, locale, this.minConfidence, limit);
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ConfusionRow row = (ConfusionRow) item$iv$iv;
            String phoneticKey = row.getPhoneticKey();
            String correctedTerm = row.getCorrectedTerm();
            double confidence = row.getConfidence();
            String sourceIdentifier = getSourceIdentifier();
            String phoneticKey2 = (String) CollectionsKt.firstOrNull((List) row.getVariants());
            if (phoneticKey2 == null) {
                phoneticKey2 = row.getPhoneticKey();
            }
            destination$iv$iv.add(new CorrectionCandidate(phoneticKey, correctedTerm, confidence, sourceIdentifier, phoneticKey2 + "→" + row.getCorrectedTerm() + "（出现" + row.getFrequency() + "次）"));
            $this$map$iv = $this$map$iv;
            $i$f$map = $i$f$map;
        }
        return (List) destination$iv$iv;
    }
}
