package com.mibot.core.tool;

import androidx.core.app.NotificationCompat;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SubActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/tool/SubActions;", "", "run", "Lcom/mibot/core/tool/ToolExecution;", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/model/Part$ToolCall;", "(Lcom/mibot/core/model/Part$ToolCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SubActions {
    Object run(Part.ToolCall toolCall, Continuation<? super ToolExecution> continuation);
}
