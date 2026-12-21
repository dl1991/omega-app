package com.openminis.app.ui.chat;

import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.scheduled.ScriptedToolTurn;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EmptyTurnRecovery.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005J$\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000e2\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnRecovery;", "", "<init>", "()V", "REMINDER", "", "shouldClassifyAsEmptyTurn", "", "hasText", "hasToolCall", "stopReason", "turnHasText", "turnText", "blocks", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "turnStartBlockIndex", "", "plan", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan;", "history", "Lcom/openminis/app/data/model/LLMMessage;", "alreadyFired", "Plan", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmptyTurnRecovery {
    public static final int $stable = 0;
    public static final EmptyTurnRecovery INSTANCE = new EmptyTurnRecovery();
    public static final String REMINDER = "\n\n<system-reminder>The previous response was empty. You MUST continue: if the last message was a completed sub-agent result or a notice, acknowledge it and take the next step or give the user a final answer; if more work is needed, respond with the next tool call(s). Do not return an empty response.</system-reminder>";

    private EmptyTurnRecovery() {
    }

    public final boolean shouldClassifyAsEmptyTurn(boolean hasText, boolean hasToolCall, String stopReason) {
        if (hasText || hasToolCall) {
            return false;
        }
        if (stopReason == null || Intrinsics.areEqual(stopReason, "stop") || Intrinsics.areEqual(stopReason, "end_turn")) {
            return true;
        }
        if (!Intrinsics.areEqual(stopReason, "tool_calls") && !Intrinsics.areEqual(stopReason, ScriptedToolTurn.STOP_REASON)) {
            return false;
        }
        return true;
    }

    public final boolean turnHasText(String turnText, List<AssistantBlock> blocks, int turnStartBlockIndex) {
        boolean z;
        Intrinsics.checkNotNullParameter(turnText, "turnText");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        if (!StringsKt.isBlank(turnText)) {
            return true;
        }
        Iterable $this$any$iv = CollectionsKt.drop(blocks, RangesKt.coerceAtLeast(turnStartBlockIndex, 0));
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                AssistantBlock it = (AssistantBlock) element$iv;
                if (Intrinsics.areEqual(it.getKind(), "text") && !StringsKt.isBlank(it.getContent())) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    /* JADX INFO: compiled from: EmptyTurnRecovery.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan;", "", "<init>", "()V", "NudgeExistingPart", "AppendStandalone", "GiveUp", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan$AppendStandalone;", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan$GiveUp;", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan$NudgeExistingPart;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Plan {
        public static final int $stable = 0;

        public /* synthetic */ Plan(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Plan() {
        }

        /* JADX INFO: compiled from: EmptyTurnRecovery.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan$NudgeExistingPart;", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan;", "tailIndex", "", "partIndex", "isToolResult", "", "<init>", "(IIZ)V", "getTailIndex", "()I", "getPartIndex", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NudgeExistingPart extends Plan {
            public static final int $stable = 0;
            private final boolean isToolResult;
            private final int partIndex;
            private final int tailIndex;

            public static /* synthetic */ NudgeExistingPart copy$default(NudgeExistingPart nudgeExistingPart, int i, int i2, boolean z, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = nudgeExistingPart.tailIndex;
                }
                if ((i3 & 2) != 0) {
                    i2 = nudgeExistingPart.partIndex;
                }
                if ((i3 & 4) != 0) {
                    z = nudgeExistingPart.isToolResult;
                }
                return nudgeExistingPart.copy(i, i2, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getTailIndex() {
                return this.tailIndex;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getPartIndex() {
                return this.partIndex;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsToolResult() {
                return this.isToolResult;
            }

            public final NudgeExistingPart copy(int tailIndex, int partIndex, boolean isToolResult) {
                return new NudgeExistingPart(tailIndex, partIndex, isToolResult);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NudgeExistingPart)) {
                    return false;
                }
                NudgeExistingPart nudgeExistingPart = (NudgeExistingPart) other;
                return this.tailIndex == nudgeExistingPart.tailIndex && this.partIndex == nudgeExistingPart.partIndex && this.isToolResult == nudgeExistingPart.isToolResult;
            }

            public int hashCode() {
                return (((Integer.hashCode(this.tailIndex) * 31) + Integer.hashCode(this.partIndex)) * 31) + Boolean.hashCode(this.isToolResult);
            }

            public String toString() {
                return "NudgeExistingPart(tailIndex=" + this.tailIndex + ", partIndex=" + this.partIndex + ", isToolResult=" + this.isToolResult + ")";
            }

            public NudgeExistingPart(int tailIndex, int partIndex, boolean isToolResult) {
                super(null);
                this.tailIndex = tailIndex;
                this.partIndex = partIndex;
                this.isToolResult = isToolResult;
            }

            public final int getPartIndex() {
                return this.partIndex;
            }

            public final int getTailIndex() {
                return this.tailIndex;
            }

            public final boolean isToolResult() {
                return this.isToolResult;
            }
        }

        /* JADX INFO: compiled from: EmptyTurnRecovery.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan$AppendStandalone;", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AppendStandalone extends Plan {
            public static final int $stable = 0;
            public static final AppendStandalone INSTANCE = new AppendStandalone();

            private AppendStandalone() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: EmptyTurnRecovery.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan$GiveUp;", "Lcom/openminis/app/ui/chat/EmptyTurnRecovery$Plan;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GiveUp extends Plan {
            public static final int $stable = 0;
            public static final GiveUp INSTANCE = new GiveUp();

            private GiveUp() {
                super(null);
            }
        }
    }

    public final Plan plan(List<LLMMessage> history, boolean alreadyFired) {
        int iNextIndex;
        int iNextIndex2;
        Intrinsics.checkNotNullParameter(history, "history");
        if (!alreadyFired && history.size() >= 2) {
            int tailIdx = history.size() - 2;
            LLMMessage tail = history.get(tailIdx);
            if (tail.getRole() != LLMMessage.Role.USER) {
                return Plan.GiveUp.INSTANCE;
            }
            List<AgentContentPart> contentParts = tail.getContentParts();
            ListIterator<AgentContentPart> listIterator = contentParts.listIterator(contentParts.size());
            while (true) {
                iNextIndex = -1;
                if (listIterator.hasPrevious()) {
                    AgentContentPart it = listIterator.previous();
                    if (it instanceof AgentContentPart.ToolResult) {
                        iNextIndex2 = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex2 = -1;
                    break;
                }
            }
            int trPartIdx = iNextIndex2;
            if (trPartIdx >= 0) {
                return new Plan.NudgeExistingPart(tailIdx, trPartIdx, true);
            }
            List<AgentContentPart> contentParts2 = tail.getContentParts();
            ListIterator<AgentContentPart> listIterator2 = contentParts2.listIterator(contentParts2.size());
            while (listIterator2.hasPrevious()) {
                AgentContentPart it2 = listIterator2.previous();
                if (it2 instanceof AgentContentPart.Text) {
                    iNextIndex = listIterator2.nextIndex();
                    break;
                }
            }
            int txtPartIdx = iNextIndex;
            return txtPartIdx >= 0 ? new Plan.NudgeExistingPart(tailIdx, txtPartIdx, false) : Plan.AppendStandalone.INSTANCE;
        }
        return Plan.GiveUp.INSTANCE;
    }
}
