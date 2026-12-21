package com.openminis.app.mibot.groups;

import com.mibot.core.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/mibot/groups/TurnResult;", "", "replies", "", "Lcom/openminis/app/mibot/groups/GroupMessage;", HelperHandoff.KEY_REASON, "Lcom/openminis/app/mibot/groups/StopReason;", "tokensUsed", "", "usedRanking", "", "<init>", "(Ljava/util/List;Lcom/openminis/app/mibot/groups/StopReason;IZ)V", "getReplies", "()Ljava/util/List;", "getReason", "()Lcom/openminis/app/mibot/groups/StopReason;", "getTokensUsed", "()I", "getUsedRanking", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TurnResult {
    public static final int $stable = 8;
    private final StopReason reason;
    private final List<GroupMessage> replies;
    private final int tokensUsed;
    private final boolean usedRanking;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TurnResult copy$default(TurnResult turnResult, List list, StopReason stopReason, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = turnResult.replies;
        }
        if ((i2 & 2) != 0) {
            stopReason = turnResult.reason;
        }
        if ((i2 & 4) != 0) {
            i = turnResult.tokensUsed;
        }
        if ((i2 & 8) != 0) {
            z = turnResult.usedRanking;
        }
        return turnResult.copy(list, stopReason, i, z);
    }

    public final List<GroupMessage> component1() {
        return this.replies;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StopReason getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTokensUsed() {
        return this.tokensUsed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUsedRanking() {
        return this.usedRanking;
    }

    public final TurnResult copy(List<GroupMessage> replies, StopReason reason, int tokensUsed, boolean usedRanking) {
        Intrinsics.checkNotNullParameter(replies, "replies");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new TurnResult(replies, reason, tokensUsed, usedRanking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurnResult)) {
            return false;
        }
        TurnResult turnResult = (TurnResult) other;
        return Intrinsics.areEqual(this.replies, turnResult.replies) && this.reason == turnResult.reason && this.tokensUsed == turnResult.tokensUsed && this.usedRanking == turnResult.usedRanking;
    }

    public int hashCode() {
        return (((((this.replies.hashCode() * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.tokensUsed)) * 31) + Boolean.hashCode(this.usedRanking);
    }

    public String toString() {
        return "TurnResult(replies=" + this.replies + ", reason=" + this.reason + ", tokensUsed=" + this.tokensUsed + ", usedRanking=" + this.usedRanking + ")";
    }

    public TurnResult(List<GroupMessage> replies, StopReason reason, int tokensUsed, boolean usedRanking) {
        Intrinsics.checkNotNullParameter(replies, "replies");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.replies = replies;
        this.reason = reason;
        this.tokensUsed = tokensUsed;
        this.usedRanking = usedRanking;
    }

    public final StopReason getReason() {
        return this.reason;
    }

    public final List<GroupMessage> getReplies() {
        return this.replies;
    }

    public final int getTokensUsed() {
        return this.tokensUsed;
    }

    public final boolean getUsedRanking() {
        return this.usedRanking;
    }
}
