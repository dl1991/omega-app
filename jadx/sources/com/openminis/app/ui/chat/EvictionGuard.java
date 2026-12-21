package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: EvictionGuard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/EvictionGuard;", "", "<init>", "()V", "hasWorkInFlight", "", "isStreaming", "streamJobActive", "hasAgentWork", "hasQueuedPrompts", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvictionGuard {
    public static final int $stable = 0;
    public static final EvictionGuard INSTANCE = new EvictionGuard();

    private EvictionGuard() {
    }

    public final boolean hasWorkInFlight(boolean isStreaming, boolean streamJobActive, boolean hasAgentWork, boolean hasQueuedPrompts) {
        return isStreaming || streamJobActive || hasAgentWork || hasQueuedPrompts;
    }
}
