package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.ScreenFamily;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: PhoneGroup.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"PHONE", "", "PHONE_SNAPSHOT_PREFIX", "PHONE_FAMILY", "Lcom/mibot/core/uistate/ScreenFamily;", "getPHONE_FAMILY", "()Lcom/mibot/core/uistate/ScreenFamily;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneGroupKt {
    public static final String PHONE = "phone";
    public static final String PHONE_SNAPSHOT_PREFIX = "p";
    private static final ScreenFamily PHONE_FAMILY = new ScreenFamily("phone", PHONE_SNAPSHOT_PREFIX, null, null, null, true, true, SetsKt.setOf((Object[]) new String[]{"observe", "back", "scroll", "type_text", "clear_text"}), null, 284, null);

    public static final ScreenFamily getPHONE_FAMILY() {
        return PHONE_FAMILY;
    }
}
