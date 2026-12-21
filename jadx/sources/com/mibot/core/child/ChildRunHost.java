package com.mibot.core.child;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.RunSpec;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/child/ChildRunHost;", "", "spawn", "Lcom/mibot/core/child/ChildResult;", "spec", "Lcom/mibot/core/run/RunSpec;", "format", "", "(Lcom/mibot/core/run/RunSpec;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChildRunHost {
    Object spawn(RunSpec runSpec, String str, Continuation<? super ChildResult> continuation);
}
