package com.openminis.app.ui.chat;

import com.openminis.app.ui.components.DecorativeAnimationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: SessionEnteringDots.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/SessionEnteringDots;", "", "<init>", "()V", "PERIOD_MS", "", "STAGGER_MS", "MIN_SCALE", "", "MIN_ALPHA", "MAX_ALPHA", "ENTER_DELAY_MS", "ENTER_MS", "EXIT_MS", "level", "nanos", "", "index", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionEnteringDots {
    public static final int $stable = 0;
    public static final int ENTER_DELAY_MS = 120;
    public static final int ENTER_MS = 200;
    public static final int EXIT_MS = 280;
    public static final SessionEnteringDots INSTANCE = new SessionEnteringDots();
    public static final float MAX_ALPHA = 0.95f;
    public static final float MIN_ALPHA = 0.3f;
    public static final float MIN_SCALE = 0.55f;
    public static final int PERIOD_MS = 1000;
    public static final int STAGGER_MS = 160;

    private SessionEnteringDots() {
    }

    public final float level(long nanos, int index) {
        float x = DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase(nanos, 1000, index * 160));
        return x * x * (3.0f - (2.0f * x));
    }
}
