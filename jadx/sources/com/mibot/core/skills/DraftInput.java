package com.mibot.core.skills;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.verify.AnswerSource;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/mibot/core/skills/DraftInput;", "", "runId", "", "goal", "answer", "sources", "", "Lcom/mibot/core/verify/AnswerSource;", "events", "Lcom/mibot/core/record/RunEvent;", "toolNames", "", "tools", "Lcom/mibot/core/tool/ToolIndex;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Set;Lcom/mibot/core/tool/ToolIndex;)V", "getRunId", "()Ljava/lang/String;", "getGoal", "getAnswer", "getSources", "()Ljava/util/List;", "getEvents", "getToolNames", "()Ljava/util/Set;", "getTools", "()Lcom/mibot/core/tool/ToolIndex;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DraftInput {
    private final String answer;
    private final List<RunEvent> events;
    private final String goal;
    private final String runId;
    private final List<AnswerSource> sources;
    private final Set<String> toolNames;
    private final ToolIndex tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DraftInput copy$default(DraftInput draftInput, String str, String str2, String str3, List list, List list2, Set set, ToolIndex toolIndex, int i, Object obj) {
        if ((i & 1) != 0) {
            str = draftInput.runId;
        }
        if ((i & 2) != 0) {
            str2 = draftInput.goal;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = draftInput.answer;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            list = draftInput.sources;
        }
        List list3 = list;
        if ((i & 16) != 0) {
            list2 = draftInput.events;
        }
        List list4 = list2;
        if ((i & 32) != 0) {
            set = draftInput.toolNames;
        }
        Set set2 = set;
        if ((i & 64) != 0) {
            toolIndex = draftInput.tools;
        }
        return draftInput.copy(str, str4, str5, list3, list4, set2, toolIndex);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    public final List<AnswerSource> component4() {
        return this.sources;
    }

    public final List<RunEvent> component5() {
        return this.events;
    }

    public final Set<String> component6() {
        return this.toolNames;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ToolIndex getTools() {
        return this.tools;
    }

    public final DraftInput copy(String runId, String goal, String answer, List<AnswerSource> sources, List<? extends RunEvent> events, Set<String> toolNames, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new DraftInput(runId, goal, answer, sources, events, toolNames, tools);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DraftInput)) {
            return false;
        }
        DraftInput draftInput = (DraftInput) other;
        return Intrinsics.areEqual(this.runId, draftInput.runId) && Intrinsics.areEqual(this.goal, draftInput.goal) && Intrinsics.areEqual(this.answer, draftInput.answer) && Intrinsics.areEqual(this.sources, draftInput.sources) && Intrinsics.areEqual(this.events, draftInput.events) && Intrinsics.areEqual(this.toolNames, draftInput.toolNames) && Intrinsics.areEqual(this.tools, draftInput.tools);
    }

    public int hashCode() {
        return (((((((((((this.runId.hashCode() * 31) + this.goal.hashCode()) * 31) + this.answer.hashCode()) * 31) + this.sources.hashCode()) * 31) + this.events.hashCode()) * 31) + this.toolNames.hashCode()) * 31) + this.tools.hashCode();
    }

    public String toString() {
        return "DraftInput(runId=" + this.runId + ", goal=" + this.goal + ", answer=" + this.answer + ", sources=" + this.sources + ", events=" + this.events + ", toolNames=" + this.toolNames + ", tools=" + this.tools + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DraftInput(String runId, String goal, String answer, List<AnswerSource> sources, List<? extends RunEvent> events, Set<String> toolNames, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.runId = runId;
        this.goal = goal;
        this.answer = answer;
        this.sources = sources;
        this.events = events;
        this.toolNames = toolNames;
        this.tools = tools;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final List<RunEvent> getEvents() {
        return this.events;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final List<AnswerSource> getSources() {
        return this.sources;
    }

    public final Set<String> getToolNames() {
        return this.toolNames;
    }

    public final ToolIndex getTools() {
        return this.tools;
    }
}
