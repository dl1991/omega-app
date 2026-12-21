package com.omegabot.ui;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import com.mibot.core.uistate.PageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaNav.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/omegabot/ui/OmegaHaptics;", "", "h", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "<init>", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", PageDialog.CONFIRM, "", "reject", "long", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaHaptics {
    public static final int $stable = 8;
    private final HapticFeedback h;

    public OmegaHaptics(HapticFeedback h) {
        Intrinsics.checkNotNullParameter(h, "h");
        this.h = h;
    }

    public final void confirm() {
        this.h.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5985getConfirm5zf0vsI());
    }

    public final void reject() {
        this.h.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5991getReject5zf0vsI());
    }

    /* JADX INFO: renamed from: long, reason: not valid java name */
    public final void m9197long() {
        this.h.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
    }
}
