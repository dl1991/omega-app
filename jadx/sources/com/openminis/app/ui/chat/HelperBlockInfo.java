package com.openminis.app.ui.chat;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/HelperBlockInfo;", "", ChatSearchUnits.TITLE, "", "phase", "Lcom/openminis/app/ui/chat/HelperPhase;", "childSessionId", "result", "runSummary", "agent", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/HelperPhase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPhase", "()Lcom/openminis/app/ui/chat/HelperPhase;", "getChildSessionId", "getResult", "getRunSummary", "getAgent", "isRunning", "", "()Z", "finished", "Lcom/openminis/app/ui/chat/HelperPhase$Finished;", "getFinished", "()Lcom/openminis/app/ui/chat/HelperPhase$Finished;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HelperBlockInfo {
    public static final int $stable = 0;
    private final String agent;
    private final String childSessionId;
    private final HelperPhase phase;
    private final String result;
    private final String runSummary;
    private final String title;

    public static /* synthetic */ HelperBlockInfo copy$default(HelperBlockInfo helperBlockInfo, String str, HelperPhase helperPhase, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = helperBlockInfo.title;
        }
        if ((i & 2) != 0) {
            helperPhase = helperBlockInfo.phase;
        }
        HelperPhase helperPhase2 = helperPhase;
        if ((i & 4) != 0) {
            str2 = helperBlockInfo.childSessionId;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = helperBlockInfo.result;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = helperBlockInfo.runSummary;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = helperBlockInfo.agent;
        }
        return helperBlockInfo.copy(str, helperPhase2, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HelperPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChildSessionId() {
        return this.childSessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRunSummary() {
        return this.runSummary;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAgent() {
        return this.agent;
    }

    public final HelperBlockInfo copy(String title, HelperPhase phase, String childSessionId, String result, String runSummary, String agent) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new HelperBlockInfo(title, phase, childSessionId, result, runSummary, agent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperBlockInfo)) {
            return false;
        }
        HelperBlockInfo helperBlockInfo = (HelperBlockInfo) other;
        return Intrinsics.areEqual(this.title, helperBlockInfo.title) && Intrinsics.areEqual(this.phase, helperBlockInfo.phase) && Intrinsics.areEqual(this.childSessionId, helperBlockInfo.childSessionId) && Intrinsics.areEqual(this.result, helperBlockInfo.result) && Intrinsics.areEqual(this.runSummary, helperBlockInfo.runSummary) && Intrinsics.areEqual(this.agent, helperBlockInfo.agent);
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.phase.hashCode()) * 31) + (this.childSessionId == null ? 0 : this.childSessionId.hashCode())) * 31) + (this.result == null ? 0 : this.result.hashCode())) * 31) + (this.runSummary == null ? 0 : this.runSummary.hashCode())) * 31) + (this.agent != null ? this.agent.hashCode() : 0);
    }

    public String toString() {
        return "HelperBlockInfo(title=" + this.title + ", phase=" + this.phase + ", childSessionId=" + this.childSessionId + ", result=" + this.result + ", runSummary=" + this.runSummary + ", agent=" + this.agent + ")";
    }

    public HelperBlockInfo(String title, HelperPhase phase, String childSessionId, String result, String runSummary, String agent) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.title = title;
        this.phase = phase;
        this.childSessionId = childSessionId;
        this.result = result;
        this.runSummary = runSummary;
        this.agent = agent;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HelperBlockInfo(String str, HelperPhase helperPhase, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i & 32) == 0) {
            str6 = str5;
        } else {
            str6 = null;
        }
        this(str, helperPhase, str2, str3, str4, str6);
    }

    public final String getTitle() {
        return this.title;
    }

    public final HelperPhase getPhase() {
        return this.phase;
    }

    public final String getChildSessionId() {
        return this.childSessionId;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getRunSummary() {
        return this.runSummary;
    }

    public final String getAgent() {
        return this.agent;
    }

    public final boolean isRunning() {
        return ((this.phase instanceof HelperPhase.Finished) || (this.phase instanceof HelperPhase.NeverStarted)) ? false : true;
    }

    public final HelperPhase.Finished getFinished() {
        HelperPhase helperPhase = this.phase;
        if (helperPhase instanceof HelperPhase.Finished) {
            return (HelperPhase.Finished) helperPhase;
        }
        return null;
    }
}
