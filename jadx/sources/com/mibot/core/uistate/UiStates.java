package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/uistate/UiStates;", "", "<init>", "()V", "CHECKED", "", "SELECTED", "EXPANDED", "PRESSED", "DISABLED", Rule.ALL, "", "getALL", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UiStates {
    public static final UiStates INSTANCE = new UiStates();
    public static final String CHECKED = "checked";
    public static final String SELECTED = "selected";
    public static final String EXPANDED = "expanded";
    public static final String PRESSED = "pressed";
    public static final String DISABLED = "disabled";
    private static final Set<String> ALL = SetsKt.setOf((Object[]) new String[]{CHECKED, SELECTED, EXPANDED, PRESSED, DISABLED});

    private UiStates() {
    }

    public final Set<String> getALL() {
        return ALL;
    }
}
