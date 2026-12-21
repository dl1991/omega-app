package com.mibot.core.action;

import com.mibot.core.gate.Irreversible;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenSnapshot;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: RiskJudge.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH&¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/action/RiskJudge;", "", "assess", "Lcom/mibot/core/action/Risk;", "verb", "Lcom/mibot/core/tool/Verb;", "hit", "Lcom/mibot/core/gate/Irreversible;", "screen", "Lkotlin/Function0;", "Lcom/mibot/core/uistate/ScreenSnapshot;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RiskJudge {
    Risk assess(Verb verb, Irreversible hit, Function0<ScreenSnapshot> screen);
}
