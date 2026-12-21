package com.openminis.app.speech.correction;

import com.openminis.app.agent.jobs.HelperRunner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CorrectionFallback.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFailureReason;", "", "<init>", "()V", "res", "", "suggestion", "Lcom/openminis/app/speech/correction/CorrectionSuggestion;", "(Lcom/openminis/app/speech/correction/CorrectionSuggestion;)Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CorrectionFailureReason {
    public static final int $stable = 0;
    public static final CorrectionFailureReason INSTANCE = new CorrectionFailureReason();

    private CorrectionFailureReason() {
    }

    public final Integer res(CorrectionSuggestion suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        String reason = suggestion.getRejectedReason();
        if (reason == null) {
            return null;
        }
        if (!StringsKt.startsWith$default(reason, "llm_error:", false, 2, (Object) null)) {
            return null;
        }
        HelperRunner helperRunner = HelperRunner.INSTANCE;
        String failureDetail = suggestion.getFailureDetail();
        if (failureDetail == null) {
            failureDetail = reason;
        }
        HelperRunner.ErrorKind it = helperRunner.errorKind(failureDetail);
        if (it == null) {
            return null;
        }
        if (!(it != HelperRunner.ErrorKind.CANCELLED)) {
            it = null;
        }
        if (it != null) {
            return Integer.valueOf(it.getRes());
        }
        return null;
    }
}
