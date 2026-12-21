package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: StreamFollowDeadband.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/StreamFollowDeadband;", "", "<init>", "()V", "SHRINK_DEADBAND_PX", "", "SHRINK_SETTLE_MS", "", "shouldSuppress", "", "current", "previous", "msSinceGrowth", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamFollowDeadband {
    public static final int $stable = 0;
    public static final StreamFollowDeadband INSTANCE = new StreamFollowDeadband();
    public static final float SHRINK_DEADBAND_PX = 24.0f;
    public static final long SHRINK_SETTLE_MS = 250;

    private StreamFollowDeadband() {
    }

    public final boolean shouldSuppress(float current, float previous, long msSinceGrowth) {
        float delta = current - previous;
        return delta < 0.0f && (-delta) < 24.0f && msSinceGrowth < 250;
    }
}
