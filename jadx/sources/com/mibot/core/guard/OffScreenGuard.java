package com.mibot.core.guard;

import androidx.core.app.NotificationCompat;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: OffScreenGuard.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H&J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/guard/OffScreenGuard;", "", "stop", "Lcom/mibot/core/guard/GuardVerdict;", "getStop", "()Lcom/mibot/core/guard/GuardVerdict;", "exhausted", "Lkotlinx/serialization/json/JsonObject;", "tool", "", "capTimeout", "Lcom/mibot/core/model/Part$ToolCall;", NotificationCompat.CATEGORY_CALL, "args", "result", "", "content", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OffScreenGuard {
    Part.ToolCall capTimeout(Part.ToolCall call, JsonObject args);

    JsonObject exhausted(String tool);

    GuardVerdict getStop();

    List<GuardVerdict> result(String tool, JsonObject args, JsonObject content);
}
