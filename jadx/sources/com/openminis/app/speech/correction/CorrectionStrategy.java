package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CorrectionStrategy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionStrategy;", "", "strategyIdentifier", "", "getStrategyIdentifier", "()Ljava/lang/String;", "correct", "Lcom/openminis/app/speech/correction/CorrectionOutcome;", "transcript", "candidates", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "context", "Lcom/openminis/app/speech/correction/ConversationContext;", "locale", "(Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/speech/correction/ConversationContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CorrectionStrategy {
    Object correct(String str, List<CorrectionCandidate> list, ConversationContext conversationContext, String str2, Continuation<? super CorrectionOutcome> continuation);

    String getStrategyIdentifier();
}
