package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.ScreenFamily;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: WebTool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"WEB", "", "KEYS", "", "", "KEYS_HINT", "WEB_FAMILY", "Lcom/mibot/core/uistate/ScreenFamily;", "getWEB_FAMILY", "()Lcom/mibot/core/uistate/ScreenFamily;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebToolKt {
    private static final Set<Integer> KEYS = SetsKt.setOf((Object[]) new Integer[]{66, 160, 67, 112, 61, 19, 20, 21, 22, 92, 93});
    public static final String WEB = "web";
    private static final String KEYS_HINT = "on a web page only Enter, Backspace, Delete, Tab, arrow and page keys are allowed";
    private static final ScreenFamily WEB_FAMILY = new ScreenFamily(WEB, "w", ScreenFamily.SITE_PLACE, KEYS, KEYS_HINT, false, false, SetsKt.setOf((Object[]) new String[]{"observe", "back"}), "empty_page", 96, null);

    public static final ScreenFamily getWEB_FAMILY() {
        return WEB_FAMILY;
    }
}
