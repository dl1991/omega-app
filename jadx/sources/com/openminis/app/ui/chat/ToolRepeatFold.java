package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.userask.UserAskPromptText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatFlatItems.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/ToolRepeatFold;", "", "<init>", "()V", "foldable", "", "b", "Lcom/openminis/app/ui/chat/AssistantBlock;", "same", "a", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolRepeatFold {
    public static final int $stable = 0;
    public static final ToolRepeatFold INSTANCE = new ToolRepeatFold();

    private ToolRepeatFold() {
    }

    public final boolean foldable(AssistantBlock b) {
        Intrinsics.checkNotNullParameter(b, "b");
        return (Intrinsics.areEqual(b.getToolName(), UserAskPromptText.TOOL_NAME) || HelperRunner.INSTANCE.isSubAgentToolName(b.getToolName())) ? false : true;
    }

    public final boolean same(AssistantBlock a, AssistantBlock b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!foldable(b) || !Intrinsics.areEqual(a.getToolName(), b.getToolName())) {
            return false;
        }
        String ta = StringsKt.trim((CharSequence) a.getToolTitle()).toString();
        String tb = StringsKt.trim((CharSequence) b.getToolTitle()).toString();
        return (ta.length() > 0) && StringsKt.equals(ta, tb, true);
    }
}
