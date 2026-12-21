package com.openminis.app.agent.jobs;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003Jo\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00061"}, d2 = {"Lcom/openminis/app/agent/jobs/DelegateTaskArgs;", "", ChatSearchUnits.TITLE, "", MainScreenWatch.KEY_TASK, "context", "tier", "Lcom/openminis/app/agent/jobs/HelperModelTier;", "tierRequested", "agentName", "modelChoice", "Lcom/openminis/app/agent/jobs/SubAgentModelChoice;", "minutes", "", "wait", "", "progressLevel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/HelperModelTier;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/SubAgentModelChoice;IZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTask", "getContext", "getTier", "()Lcom/openminis/app/agent/jobs/HelperModelTier;", "getTierRequested", "getAgentName", "getModelChoice", "()Lcom/openminis/app/agent/jobs/SubAgentModelChoice;", "getMinutes", "()I", "getWait", "()Z", "getProgressLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DelegateTaskArgs {
    public static final int $stable = 0;
    private final String agentName;
    private final String context;
    private final int minutes;
    private final SubAgentModelChoice modelChoice;
    private final String progressLevel;
    private final String task;
    private final HelperModelTier tier;
    private final String tierRequested;
    private final String title;
    private final boolean wait;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getProgressLevel() {
        return this.progressLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HelperModelTier getTier() {
        return this.tier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTierRequested() {
        return this.tierRequested;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAgentName() {
        return this.agentName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SubAgentModelChoice getModelChoice() {
        return this.modelChoice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getMinutes() {
        return this.minutes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getWait() {
        return this.wait;
    }

    public final DelegateTaskArgs copy(String title, String task, String context, HelperModelTier tier, String tierRequested, String agentName, SubAgentModelChoice modelChoice, int minutes, boolean wait, String progressLevel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(tierRequested, "tierRequested");
        Intrinsics.checkNotNullParameter(modelChoice, "modelChoice");
        Intrinsics.checkNotNullParameter(progressLevel, "progressLevel");
        return new DelegateTaskArgs(title, task, context, tier, tierRequested, agentName, modelChoice, minutes, wait, progressLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DelegateTaskArgs)) {
            return false;
        }
        DelegateTaskArgs delegateTaskArgs = (DelegateTaskArgs) other;
        return Intrinsics.areEqual(this.title, delegateTaskArgs.title) && Intrinsics.areEqual(this.task, delegateTaskArgs.task) && Intrinsics.areEqual(this.context, delegateTaskArgs.context) && this.tier == delegateTaskArgs.tier && Intrinsics.areEqual(this.tierRequested, delegateTaskArgs.tierRequested) && Intrinsics.areEqual(this.agentName, delegateTaskArgs.agentName) && this.modelChoice == delegateTaskArgs.modelChoice && this.minutes == delegateTaskArgs.minutes && this.wait == delegateTaskArgs.wait && Intrinsics.areEqual(this.progressLevel, delegateTaskArgs.progressLevel);
    }

    public int hashCode() {
        return (((((((((((((((((this.title.hashCode() * 31) + this.task.hashCode()) * 31) + this.context.hashCode()) * 31) + this.tier.hashCode()) * 31) + this.tierRequested.hashCode()) * 31) + (this.agentName == null ? 0 : this.agentName.hashCode())) * 31) + this.modelChoice.hashCode()) * 31) + Integer.hashCode(this.minutes)) * 31) + Boolean.hashCode(this.wait)) * 31) + this.progressLevel.hashCode();
    }

    public String toString() {
        return "DelegateTaskArgs(title=" + this.title + ", task=" + this.task + ", context=" + this.context + ", tier=" + this.tier + ", tierRequested=" + this.tierRequested + ", agentName=" + this.agentName + ", modelChoice=" + this.modelChoice + ", minutes=" + this.minutes + ", wait=" + this.wait + ", progressLevel=" + this.progressLevel + ")";
    }

    public DelegateTaskArgs(String title, String task, String context, HelperModelTier tier, String tierRequested, String agentName, SubAgentModelChoice modelChoice, int minutes, boolean wait, String progressLevel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(tierRequested, "tierRequested");
        Intrinsics.checkNotNullParameter(modelChoice, "modelChoice");
        Intrinsics.checkNotNullParameter(progressLevel, "progressLevel");
        this.title = title;
        this.task = task;
        this.context = context;
        this.tier = tier;
        this.tierRequested = tierRequested;
        this.agentName = agentName;
        this.modelChoice = modelChoice;
        this.minutes = minutes;
        this.wait = wait;
        this.progressLevel = progressLevel;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTask() {
        return this.task;
    }

    public final String getContext() {
        return this.context;
    }

    public final HelperModelTier getTier() {
        return this.tier;
    }

    public final String getTierRequested() {
        return this.tierRequested;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final SubAgentModelChoice getModelChoice() {
        return this.modelChoice;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public final boolean getWait() {
        return this.wait;
    }

    public final String getProgressLevel() {
        return this.progressLevel;
    }
}
