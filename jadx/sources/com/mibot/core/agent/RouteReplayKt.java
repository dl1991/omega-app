package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import kotlin.Metadata;

/* JADX INFO: compiled from: RouteReplay.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\"\u0014\u0010\u0000\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\b"}, d2 = {"REPLAY_SOURCE", "", "getREPLAY_SOURCE", "()Ljava/lang/String;", "REPLAY_SCREEN_HEADER", "getREPLAY_SCREEN_HEADER", "REPLAY_NO_SCREEN", "getREPLAY_NO_SCREEN", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RouteReplayKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getREPLAY_SOURCE() {
        return Feedback.INSTANCE.get("replay_source");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getREPLAY_SCREEN_HEADER() {
        return Feedback.INSTANCE.get("replay_screen_header");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getREPLAY_NO_SCREEN() {
        return Feedback.INSTANCE.get("replay_no_screen");
    }
}
