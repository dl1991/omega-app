package com.mibot.core.uistate;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"DOUBLE_TAP_UNSUPPORTED", "", "DOUBLE_TAP_GAP_MS", "", "DEFAULT_SWIPE_MS", "normalize", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "size", "APP_IN_USE_BY_OTHER_TASK", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenPortKt {
    public static final String APP_IN_USE_BY_OTHER_TASK = "app_in_use_by_other_task";
    public static final long DEFAULT_SWIPE_MS = 400;
    public static final long DOUBLE_TAP_GAP_MS = 120;
    public static final String DOUBLE_TAP_UNSUPPORTED = "double_tap_unsupported";

    public static final int normalize(int p, int size) {
        if (size <= 1) {
            return 0;
        }
        return Math.min(999, Math.max(0, MathKt.roundToInt((((double) p) * 999.0d) / ((double) (size - 1)))));
    }
}
