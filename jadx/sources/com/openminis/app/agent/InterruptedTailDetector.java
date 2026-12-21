package com.openminis.app.agent;

import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InterruptedTailDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/agent/InterruptedTailDetector;", "", "<init>", "()V", "awaitsUserAnswer", "", "lastEntry", "Lcom/openminis/app/data/model/LLMMessage;", "pendingToolCallIds", "", "", "CONTINUE_REMINDER_MARKER", "classify", "Lcom/openminis/app/agent/InterruptedTailShape;", "isInterrupted", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterruptedTailDetector {
    public static final int $stable = 0;
    public static final String CONTINUE_REMINDER_MARKER = "The user stopped the previous response";
    public static final InterruptedTailDetector INSTANCE = new InterruptedTailDetector();

    /* JADX INFO: compiled from: InterruptedTailDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LLMMessage.Role.values().length];
            try {
                iArr[LLMMessage.Role.USER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[LLMMessage.Role.ASSISTANT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private InterruptedTailDetector() {
    }

    public final boolean awaitsUserAnswer(LLMMessage lastEntry, Set<String> pendingToolCallIds) {
        Intrinsics.checkNotNullParameter(pendingToolCallIds, "pendingToolCallIds");
        if (lastEntry == null || pendingToolCallIds.isEmpty() || lastEntry.getRole() != LLMMessage.Role.ASSISTANT) {
            return false;
        }
        Iterable $this$any$iv = lastEntry.getContentParts();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            AgentContentPart it = (AgentContentPart) element$iv;
            if ((it instanceof AgentContentPart.ToolUse) && pendingToolCallIds.contains(((AgentContentPart.ToolUse) it).getId())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    public final InterruptedTailShape classify(LLMMessage lastEntry) {
        boolean allToolResults;
        String text;
        boolean z;
        if (lastEntry == null) {
            return InterruptedTailShape.NONE;
        }
        boolean isContinueReminder = true;
        switch (WhenMappings.$EnumSwitchMapping$0[lastEntry.getRole().ordinal()]) {
            case 1:
                List<AgentContentPart> contentParts = lastEntry.getContentParts();
                if (contentParts.isEmpty()) {
                    allToolResults = false;
                } else {
                    List<AgentContentPart> $this$all$iv = contentParts;
                    if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                AgentContentPart it2 = (AgentContentPart) element$iv;
                                if (!(it2 instanceof AgentContentPart.ToolResult)) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        allToolResults = true;
                    } else {
                        allToolResults = false;
                    }
                }
                if (contentParts.size() == 1) {
                    Object objFirst = CollectionsKt.first((List<? extends Object>) contentParts);
                    AgentContentPart.Text text2 = objFirst instanceof AgentContentPart.Text ? (AgentContentPart.Text) objFirst : null;
                    isContinueReminder = text2 != null && (text = text2.getText()) != null && StringsKt.contains$default((CharSequence) text, (CharSequence) CONTINUE_REMINDER_MARKER, false, 2, (Object) null);
                }
                if (allToolResults) {
                    return InterruptedTailShape.TOOL_RESULT_TAIL;
                }
                if (isContinueReminder) {
                    return InterruptedTailShape.CONTINUE_REMINDER;
                }
                return contentParts.isEmpty() ? InterruptedTailShape.NONE : InterruptedTailShape.UNANSWERED_USER_TURN;
            case 2:
                Iterable $this$any$iv = lastEntry.getContentParts();
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    isContinueReminder = false;
                } else {
                    for (Object element$iv2 : $this$any$iv) {
                        AgentContentPart it3 = (AgentContentPart) element$iv2;
                        if (it3 instanceof AgentContentPart.ToolUse) {
                        }
                    }
                    isContinueReminder = false;
                }
                return isContinueReminder ? InterruptedTailShape.ASSISTANT_TOOL_USE : InterruptedTailShape.NONE;
            default:
                return InterruptedTailShape.NONE;
        }
    }

    public final boolean isInterrupted(LLMMessage lastEntry) {
        return classify(lastEntry) != InterruptedTailShape.NONE;
    }
}
