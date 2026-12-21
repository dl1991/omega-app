package com.openminis.app.ui.chat;

import com.openminis.app.config.readable.ReadableCore;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StopScope.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/chat/StopScopePolicy;", "", "<init>", "()V", "toolOnlyStop", "Lcom/openminis/app/ui/chat/ToolOnlyStop;", "toolsRunning", "", "endsTurnAtBoundary", "stopRequestedThisTurn", "insertPending", "scheduledCancelledNotice", "", "labels", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopScopePolicy {
    public static final int $stable = 0;
    public static final StopScopePolicy INSTANCE = new StopScopePolicy();

    private StopScopePolicy() {
    }

    public final ToolOnlyStop toolOnlyStop(boolean toolsRunning) {
        return toolsRunning ? ToolOnlyStop.INTERRUPT_TOOLS : ToolOnlyStop.END_TURN;
    }

    public final boolean endsTurnAtBoundary(boolean stopRequestedThisTurn, boolean insertPending) {
        return stopRequestedThisTurn && !insertPending;
    }

    public final String scheduledCancelledNotice(List<String> labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        if (labels.isEmpty()) {
            return null;
        }
        String names = CollectionsKt.joinToString$default(labels, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.StopScopePolicy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StopScopePolicy.scheduledCancelledNotice$lambda$0((String) obj);
            }
        }, 30, null);
        return "<system-reminder>The user pressed Stop All in this conversation. This also cancelled " + labels.size() + " scheduled task(s) created here: " + names + ". They are disabled and will not fire again unless the user turns them back on - do not wait for them or reschedule them unless asked.</system-reminder>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scheduledCancelledNotice$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\"" + StringsKt.take(it, 80) + "\"";
    }
}
