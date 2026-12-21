package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatFlatItems.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/AssistantHeaderRule;", "", "<init>", "()V", "isSystemWrittenTurn", "", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AssistantHeaderRule {
    public static final int $stable = 0;
    public static final AssistantHeaderRule INSTANCE = new AssistantHeaderRule();

    private AssistantHeaderRule() {
    }

    public final boolean isSystemWrittenTurn(ChatMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return AgentCallback.INSTANCE.isCallbackText(message.getContent()) || (Intrinsics.areEqual(message.getRole(), "user") && ScheduledTaskMarker.INSTANCE.parse(message.getContent()) != null);
    }
}
