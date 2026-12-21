package com.mibot.core.cap.sandbox;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxPort.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/sandbox/PhoneCommandHandler;", "", NotificationCompat.CATEGORY_CALL, "Lkotlinx/serialization/json/JsonObject;", "tool", "", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoneCommandHandler {
    Object call(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation);
}
