package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeptPageSlot.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/web/KeptOrigin;", "", "conversationId", "", "runId", "goal", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "getRunId", "getGoal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KeptOrigin {
    public static final int $stable = 0;
    private final String conversationId;
    private final String goal;
    private final String runId;

    public static /* synthetic */ KeptOrigin copy$default(KeptOrigin keptOrigin, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = keptOrigin.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = keptOrigin.runId;
        }
        if ((i & 4) != 0) {
            str3 = keptOrigin.goal;
        }
        return keptOrigin.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final KeptOrigin copy(String conversationId, String runId, String goal) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        return new KeptOrigin(conversationId, runId, goal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeptOrigin)) {
            return false;
        }
        KeptOrigin keptOrigin = (KeptOrigin) other;
        return Intrinsics.areEqual(this.conversationId, keptOrigin.conversationId) && Intrinsics.areEqual(this.runId, keptOrigin.runId) && Intrinsics.areEqual(this.goal, keptOrigin.goal);
    }

    public int hashCode() {
        return (((this.conversationId.hashCode() * 31) + (this.runId == null ? 0 : this.runId.hashCode())) * 31) + this.goal.hashCode();
    }

    public String toString() {
        return "KeptOrigin(conversationId=" + this.conversationId + ", runId=" + this.runId + ", goal=" + this.goal + ")";
    }

    public KeptOrigin(String conversationId, String runId, String goal) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        this.conversationId = conversationId;
        this.runId = runId;
        this.goal = goal;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getRunId() {
        return this.runId;
    }
}
