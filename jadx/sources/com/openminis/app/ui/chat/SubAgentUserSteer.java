package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.AgentJobState;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentUserSteer;", "", "<init>", "()V", "send", "", "text", "", "childSessionId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubAgentUserSteer {
    public static final int $stable = 0;
    public static final SubAgentUserSteer INSTANCE = new SubAgentUserSteer();

    private SubAgentUserSteer() {
    }

    public final boolean send(String text, String childSessionId) {
        AgentJob job;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        String message = StringsKt.trim((CharSequence) text).toString();
        if ((message.length() == 0) || (job = AgentJobRegistry.INSTANCE.jobForSession(childSessionId)) == null) {
            return false;
        }
        if (job.getState() != AgentJobState.RUNNING && job.getState() != AgentJobState.PENDING) {
            return false;
        }
        boolean delivered = AgentJobRegistry.INSTANCE.steer(job.getId(), "(sent directly by the user) " + message);
        AppLogger.INSTANCE.info("SubAgentDetail", "[subagent_task] user steer " + (delivered ? "queued" : "refused") + " job=" + StringsKt.take(job.getId(), 8) + " child=" + StringsKt.take(childSessionId, 8) + " chars=" + message.length());
        return delivered;
    }
}
