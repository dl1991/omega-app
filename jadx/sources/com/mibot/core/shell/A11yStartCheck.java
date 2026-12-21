package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/core/shell/A11yStartCheck;", "", "<init>", "()V", "CONNECT_WAIT_MS", "", "loss", "Lcom/mibot/core/shell/A11yLoss;", "initial", "Lcom/mibot/core/shell/A11yObservation;", "connectedSoon", "", "expected", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A11yStartCheck {
    public static final long CONNECT_WAIT_MS = 5000;
    public static final A11yStartCheck INSTANCE = new A11yStartCheck();

    private A11yStartCheck() {
    }

    public final A11yLoss loss(A11yObservation initial, boolean connectedSoon, boolean expected) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        if (!expected || initial.getConnected()) {
            return null;
        }
        if (!initial.getEnabled()) {
            return A11yLoss.Removed;
        }
        if (connectedSoon) {
            return null;
        }
        return A11yLoss.Unbound;
    }
}
