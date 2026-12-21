package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DwellStop.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"PAGE_LIMIT", "", "dwellStopped", "Lcom/mibot/core/tool/ToolExecution;", "e", "Lcom/mibot/core/uistate/DwellStop;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DwellStopKt {
    public static final String PAGE_LIMIT = "page_limit";

    /* JADX WARN: Multi-variable type inference failed */
    public static final ToolExecution dwellStopped(DwellStop e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return ToolResultsKt.fail$default(e.getCode(), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), e.getCode()), e.getDetail()}), StringUtils.SPACE, null, null, 0, null, null, 62, null), false, 4, null);
    }
}
