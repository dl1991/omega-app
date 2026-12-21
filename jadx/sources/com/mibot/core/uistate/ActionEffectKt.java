package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¨\u0006\u0005"}, d2 = {"distance", "", "a", "Lcom/mibot/core/uistate/UiElement;", "b", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionEffectKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int distance(UiElement a, UiElement b) {
        if (a.getBounds().size() != 4 || b.getBounds().size() != 4) {
            return 0;
        }
        int dx = ((a.getBounds().get(0).intValue() + a.getBounds().get(2).intValue()) / 2) - ((b.getBounds().get(0).intValue() + b.getBounds().get(2).intValue()) / 2);
        int dy = ((a.getBounds().get(1).intValue() + a.getBounds().get(3).intValue()) / 2) - ((b.getBounds().get(1).intValue() + b.getBounds().get(3).intValue()) / 2);
        return (int) Math.sqrt((dx * dx) + (dy * dy));
    }
}
