package com.openminis.app.agent.jobs;

import com.google.common.net.HttpHeaders;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AgentJobRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\bJ\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b!\u0010\"J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0007HÆ\u0003J\t\u0010O\u001a\u00020\tHÆ\u0003J\t\u0010P\u001a\u00020\u000bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u000eHÆ\u0003J\t\u0010S\u001a\u00020\u0010HÆ\u0003J\t\u0010T\u001a\u00020\u0012HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0019HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u001dHÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010BJ\u0010\u0010_\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0080\u0002\u0010a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010bJ\u0013\u0010c\u001a\u00020\u00192\b\u0010d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010e\u001a\u00020\u0012HÖ\u0001J\t\u0010f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010$R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010C\u001a\u0004\bA\u0010BR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010C\u001a\u0004\bD\u0010BR\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010$R\u0011\u0010F\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bF\u0010<R\u0013\u0010G\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\bH\u0010BR\u0011\u0010I\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bJ\u0010$¨\u0006g"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJob;", "", "id", "", "label", ChatSearchUnits.TITLE, HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/openminis/app/agent/jobs/AgentJobOrigin;", "trigger", "Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "target", "Lcom/openminis/app/agent/jobs/AgentJobTarget;", PageDialog.PROMPT, "then", "Lcom/openminis/app/agent/jobs/AgentJobThen;", "state", "Lcom/openminis/app/agent/jobs/AgentJobState;", "firedCount", "", "remaining", "runSessionId", "tierUsed", "modelOrigin", "agentName", "wasResumed", "", "progressLevel", "summaryLine", "createdAtMs", "", "startedAtMs", "finishedAtMs", "resultText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/AgentJobOrigin;Lcom/openminis/app/agent/jobs/AgentJobTrigger;Lcom/openminis/app/agent/jobs/AgentJobTarget;Ljava/lang/String;Lcom/openminis/app/agent/jobs/AgentJobThen;Lcom/openminis/app/agent/jobs/AgentJobState;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getTitle", "getOrigin", "()Lcom/openminis/app/agent/jobs/AgentJobOrigin;", "getTrigger", "()Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "getTarget", "()Lcom/openminis/app/agent/jobs/AgentJobTarget;", "getPrompt", "getThen", "()Lcom/openminis/app/agent/jobs/AgentJobThen;", "getState", "()Lcom/openminis/app/agent/jobs/AgentJobState;", "getFiredCount", "()I", "getRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRunSessionId", "getTierUsed", "getModelOrigin", "getAgentName", "getWasResumed", "()Z", "getProgressLevel", "getSummaryLine", "getCreatedAtMs", "()J", "getStartedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFinishedAtMs", "getResultText", "isActive", "elapsedMs", "getElapsedMs", "logLabel", "getLogLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/AgentJobOrigin;Lcom/openminis/app/agent/jobs/AgentJobTrigger;Lcom/openminis/app/agent/jobs/AgentJobTarget;Ljava/lang/String;Lcom/openminis/app/agent/jobs/AgentJobThen;Lcom/openminis/app/agent/jobs/AgentJobState;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/openminis/app/agent/jobs/AgentJob;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AgentJob {
    public static final int $stable = 0;
    private final String agentName;
    private final long createdAtMs;
    private final Long finishedAtMs;
    private final int firedCount;
    private final String id;
    private final String label;
    private final String modelOrigin;
    private final AgentJobOrigin origin;
    private final String progressLevel;
    private final String prompt;
    private final Integer remaining;
    private final String resultText;
    private final String runSessionId;
    private final Long startedAtMs;
    private final AgentJobState state;
    private final String summaryLine;
    private final AgentJobTarget target;
    private final AgentJobThen then;
    private final String tierUsed;
    private final String title;
    private final AgentJobTrigger trigger;
    private final boolean wasResumed;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getFiredCount() {
        return this.firedCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getRemaining() {
        return this.remaining;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRunSessionId() {
        return this.runSessionId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTierUsed() {
        return this.tierUsed;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getModelOrigin() {
        return this.modelOrigin;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAgentName() {
        return this.agentName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getWasResumed() {
        return this.wasResumed;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getProgressLevel() {
        return this.progressLevel;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSummaryLine() {
        return this.summaryLine;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Long getFinishedAtMs() {
        return this.finishedAtMs;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getResultText() {
        return this.resultText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AgentJobOrigin getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AgentJobTrigger getTrigger() {
        return this.trigger;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AgentJobTarget getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AgentJobThen getThen() {
        return this.then;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AgentJobState getState() {
        return this.state;
    }

    public final AgentJob copy(String id, String label, String title, AgentJobOrigin origin, AgentJobTrigger trigger, AgentJobTarget target, String prompt, AgentJobThen then, AgentJobState state, int firedCount, Integer remaining, String runSessionId, String tierUsed, String modelOrigin, String agentName, boolean wasResumed, String progressLevel, String summaryLine, long createdAtMs, Long startedAtMs, Long finishedAtMs, String resultText) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(then, "then");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(progressLevel, "progressLevel");
        return new AgentJob(id, label, title, origin, trigger, target, prompt, then, state, firedCount, remaining, runSessionId, tierUsed, modelOrigin, agentName, wasResumed, progressLevel, summaryLine, createdAtMs, startedAtMs, finishedAtMs, resultText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentJob)) {
            return false;
        }
        AgentJob agentJob = (AgentJob) other;
        return Intrinsics.areEqual(this.id, agentJob.id) && Intrinsics.areEqual(this.label, agentJob.label) && Intrinsics.areEqual(this.title, agentJob.title) && this.origin == agentJob.origin && Intrinsics.areEqual(this.trigger, agentJob.trigger) && Intrinsics.areEqual(this.target, agentJob.target) && Intrinsics.areEqual(this.prompt, agentJob.prompt) && Intrinsics.areEqual(this.then, agentJob.then) && this.state == agentJob.state && this.firedCount == agentJob.firedCount && Intrinsics.areEqual(this.remaining, agentJob.remaining) && Intrinsics.areEqual(this.runSessionId, agentJob.runSessionId) && Intrinsics.areEqual(this.tierUsed, agentJob.tierUsed) && Intrinsics.areEqual(this.modelOrigin, agentJob.modelOrigin) && Intrinsics.areEqual(this.agentName, agentJob.agentName) && this.wasResumed == agentJob.wasResumed && Intrinsics.areEqual(this.progressLevel, agentJob.progressLevel) && Intrinsics.areEqual(this.summaryLine, agentJob.summaryLine) && this.createdAtMs == agentJob.createdAtMs && Intrinsics.areEqual(this.startedAtMs, agentJob.startedAtMs) && Intrinsics.areEqual(this.finishedAtMs, agentJob.finishedAtMs) && Intrinsics.areEqual(this.resultText, agentJob.resultText);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + (this.label == null ? 0 : this.label.hashCode())) * 31) + this.title.hashCode()) * 31) + this.origin.hashCode()) * 31) + this.trigger.hashCode()) * 31) + this.target.hashCode()) * 31) + (this.prompt == null ? 0 : this.prompt.hashCode())) * 31) + this.then.hashCode()) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.firedCount)) * 31) + (this.remaining == null ? 0 : this.remaining.hashCode())) * 31) + (this.runSessionId == null ? 0 : this.runSessionId.hashCode())) * 31) + (this.tierUsed == null ? 0 : this.tierUsed.hashCode())) * 31) + (this.modelOrigin == null ? 0 : this.modelOrigin.hashCode())) * 31) + (this.agentName == null ? 0 : this.agentName.hashCode())) * 31) + Boolean.hashCode(this.wasResumed)) * 31) + this.progressLevel.hashCode()) * 31) + (this.summaryLine == null ? 0 : this.summaryLine.hashCode())) * 31) + Long.hashCode(this.createdAtMs)) * 31) + (this.startedAtMs == null ? 0 : this.startedAtMs.hashCode())) * 31) + (this.finishedAtMs == null ? 0 : this.finishedAtMs.hashCode())) * 31) + (this.resultText != null ? this.resultText.hashCode() : 0);
    }

    public String toString() {
        return "AgentJob(id=" + this.id + ", label=" + this.label + ", title=" + this.title + ", origin=" + this.origin + ", trigger=" + this.trigger + ", target=" + this.target + ", prompt=" + this.prompt + ", then=" + this.then + ", state=" + this.state + ", firedCount=" + this.firedCount + ", remaining=" + this.remaining + ", runSessionId=" + this.runSessionId + ", tierUsed=" + this.tierUsed + ", modelOrigin=" + this.modelOrigin + ", agentName=" + this.agentName + ", wasResumed=" + this.wasResumed + ", progressLevel=" + this.progressLevel + ", summaryLine=" + this.summaryLine + ", createdAtMs=" + this.createdAtMs + ", startedAtMs=" + this.startedAtMs + ", finishedAtMs=" + this.finishedAtMs + ", resultText=" + this.resultText + ")";
    }

    public AgentJob(String id, String label, String title, AgentJobOrigin origin, AgentJobTrigger trigger, AgentJobTarget target, String prompt, AgentJobThen then, AgentJobState state, int firedCount, Integer remaining, String runSessionId, String tierUsed, String modelOrigin, String agentName, boolean wasResumed, String progressLevel, String summaryLine, long createdAtMs, Long startedAtMs, Long finishedAtMs, String resultText) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(then, "then");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(progressLevel, "progressLevel");
        this.id = id;
        this.label = label;
        this.title = title;
        this.origin = origin;
        this.trigger = trigger;
        this.target = target;
        this.prompt = prompt;
        this.then = then;
        this.state = state;
        this.firedCount = firedCount;
        this.remaining = remaining;
        this.runSessionId = runSessionId;
        this.tierUsed = tierUsed;
        this.modelOrigin = modelOrigin;
        this.agentName = agentName;
        this.wasResumed = wasResumed;
        this.progressLevel = progressLevel;
        this.summaryLine = summaryLine;
        this.createdAtMs = createdAtMs;
        this.startedAtMs = startedAtMs;
        this.finishedAtMs = finishedAtMs;
        this.resultText = resultText;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AgentJob(String str, String str2, String str3, AgentJobOrigin agentJobOrigin, AgentJobTrigger agentJobTrigger, AgentJobTarget agentJobTarget, String str4, AgentJobThen agentJobThen, AgentJobState agentJobState, int i, Integer num, String str5, String str6, String str7, String str8, boolean z, String str9, String str10, long j, Long l, Long l2, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Integer count;
        AgentJobState agentJobState2 = (i2 & 256) != 0 ? AgentJobState.PENDING : agentJobState;
        int i3 = (i2 & 512) != 0 ? 0 : i;
        if ((i2 & 1024) != 0) {
            AgentJobTrigger.Loop loop = agentJobTrigger instanceof AgentJobTrigger.Loop ? (AgentJobTrigger.Loop) agentJobTrigger : null;
            count = loop != null ? loop.getCount() : null;
        } else {
            count = num;
        }
        this(str, str2, str3, agentJobOrigin, agentJobTrigger, agentJobTarget, str4, agentJobThen, agentJobState2, i3, count, (i2 & 2048) != 0 ? null : str5, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : str8, (32768 & i2) != 0 ? false : z, (65536 & i2) != 0 ? VoiceRole.NONE : str9, (131072 & i2) != 0 ? null : str10, (262144 & i2) != 0 ? System.currentTimeMillis() : j, (524288 & i2) != 0 ? null : l, (1048576 & i2) != 0 ? null : l2, (i2 & 2097152) != 0 ? null : str11);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTitle() {
        return this.title;
    }

    public final AgentJobOrigin getOrigin() {
        return this.origin;
    }

    public final AgentJobTrigger getTrigger() {
        return this.trigger;
    }

    public final AgentJobTarget getTarget() {
        return this.target;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final AgentJobThen getThen() {
        return this.then;
    }

    public final AgentJobState getState() {
        return this.state;
    }

    public final int getFiredCount() {
        return this.firedCount;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final String getRunSessionId() {
        return this.runSessionId;
    }

    public final String getTierUsed() {
        return this.tierUsed;
    }

    public final String getModelOrigin() {
        return this.modelOrigin;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final boolean getWasResumed() {
        return this.wasResumed;
    }

    public final String getProgressLevel() {
        return this.progressLevel;
    }

    public final String getSummaryLine() {
        return this.summaryLine;
    }

    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    public final Long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final Long getFinishedAtMs() {
        return this.finishedAtMs;
    }

    public final String getResultText() {
        return this.resultText;
    }

    public final boolean isActive() {
        return this.state == AgentJobState.RUNNING || this.state == AgentJobState.PENDING;
    }

    public final Long getElapsedMs() {
        Long l = this.startedAtMs;
        if (l == null) {
            return null;
        }
        long it = l.longValue();
        Long l2 = this.finishedAtMs;
        return Long.valueOf((l2 != null ? l2.longValue() : System.currentTimeMillis()) - it);
    }

    public final String getLogLabel() {
        return "job " + StringsKt.take(this.id, 8) + " '" + this.title + "' origin=" + this.origin + " trigger=" + this.trigger.getLogLabel() + " target=" + this.target.getLogLabel() + " state=" + this.state;
    }
}
