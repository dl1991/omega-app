package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CorrectionSignalSource.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionSignalSource;", "", "sourceIdentifier", "", "getSourceIdentifier", "()Ljava/lang/String;", "defaultWeight", "", "getDefaultWeight", "()D", "lookupCandidates", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "phoneticKeys", "locale", "limit", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CorrectionSignalSource {
    double getDefaultWeight();

    String getSourceIdentifier();

    List<CorrectionCandidate> lookupCandidates(List<String> phoneticKeys, String locale, int limit);
}
