package com.openminis.app.agent.jobs;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/openminis/app/agent/jobs/HelperConfig;", "", "parentSessionId", "", "parentToolUseId", "jobId", "maxTurns", "", ChatSearchUnits.TITLE, "tierUsed", "Lcom/openminis/app/agent/jobs/HelperModelTier;", "agentName", "agentInstructions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/openminis/app/agent/jobs/HelperModelTier;Ljava/lang/String;Ljava/lang/String;)V", "getParentSessionId", "()Ljava/lang/String;", "getParentToolUseId", "getJobId", "getMaxTurns", "()I", "getTitle", "getTierUsed", "()Lcom/openminis/app/agent/jobs/HelperModelTier;", "getAgentName", "getAgentInstructions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HelperConfig {
    public static final int $stable = 0;
    private final String agentInstructions;
    private final String agentName;
    private final String jobId;
    private final int maxTurns;
    private final String parentSessionId;
    private final String parentToolUseId;
    private final HelperModelTier tierUsed;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParentSessionId() {
        return this.parentSessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentToolUseId() {
        return this.parentToolUseId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxTurns() {
        return this.maxTurns;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final HelperModelTier getTierUsed() {
        return this.tierUsed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAgentName() {
        return this.agentName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAgentInstructions() {
        return this.agentInstructions;
    }

    public final HelperConfig copy(String parentSessionId, String parentToolUseId, String jobId, int maxTurns, String title, HelperModelTier tierUsed, String agentName, String agentInstructions) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(parentToolUseId, "parentToolUseId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tierUsed, "tierUsed");
        Intrinsics.checkNotNullParameter(agentInstructions, "agentInstructions");
        return new HelperConfig(parentSessionId, parentToolUseId, jobId, maxTurns, title, tierUsed, agentName, agentInstructions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperConfig)) {
            return false;
        }
        HelperConfig helperConfig = (HelperConfig) other;
        return Intrinsics.areEqual(this.parentSessionId, helperConfig.parentSessionId) && Intrinsics.areEqual(this.parentToolUseId, helperConfig.parentToolUseId) && Intrinsics.areEqual(this.jobId, helperConfig.jobId) && this.maxTurns == helperConfig.maxTurns && Intrinsics.areEqual(this.title, helperConfig.title) && this.tierUsed == helperConfig.tierUsed && Intrinsics.areEqual(this.agentName, helperConfig.agentName) && Intrinsics.areEqual(this.agentInstructions, helperConfig.agentInstructions);
    }

    public int hashCode() {
        return (((((((((((((this.parentSessionId.hashCode() * 31) + this.parentToolUseId.hashCode()) * 31) + this.jobId.hashCode()) * 31) + Integer.hashCode(this.maxTurns)) * 31) + this.title.hashCode()) * 31) + this.tierUsed.hashCode()) * 31) + (this.agentName == null ? 0 : this.agentName.hashCode())) * 31) + this.agentInstructions.hashCode();
    }

    public String toString() {
        return "HelperConfig(parentSessionId=" + this.parentSessionId + ", parentToolUseId=" + this.parentToolUseId + ", jobId=" + this.jobId + ", maxTurns=" + this.maxTurns + ", title=" + this.title + ", tierUsed=" + this.tierUsed + ", agentName=" + this.agentName + ", agentInstructions=" + this.agentInstructions + ")";
    }

    public HelperConfig(String parentSessionId, String parentToolUseId, String jobId, int maxTurns, String title, HelperModelTier tierUsed, String agentName, String agentInstructions) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(parentToolUseId, "parentToolUseId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tierUsed, "tierUsed");
        Intrinsics.checkNotNullParameter(agentInstructions, "agentInstructions");
        this.parentSessionId = parentSessionId;
        this.parentToolUseId = parentToolUseId;
        this.jobId = jobId;
        this.maxTurns = maxTurns;
        this.title = title;
        this.tierUsed = tierUsed;
        this.agentName = agentName;
        this.agentInstructions = agentInstructions;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HelperConfig(String str, String str2, String str3, int i, String str4, HelperModelTier helperModelTier, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i2 & 64) == 0) {
            str7 = str5;
        } else {
            str7 = null;
        }
        if ((i2 & 128) == 0) {
            str8 = str6;
        } else {
            str8 = "";
        }
        this(str, str2, str3, i, str4, helperModelTier, str7, str8);
    }

    public final String getParentSessionId() {
        return this.parentSessionId;
    }

    public final String getParentToolUseId() {
        return this.parentToolUseId;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final int getMaxTurns() {
        return this.maxTurns;
    }

    public final String getTitle() {
        return this.title;
    }

    public final HelperModelTier getTierUsed() {
        return this.tierUsed;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final String getAgentInstructions() {
        return this.agentInstructions;
    }
}
