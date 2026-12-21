package com.openminis.app.mibot.groups;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mibot/groups/RankResult;", "", "botIds", "", "", "tokensUsed", "", "<init>", "(Ljava/util/List;I)V", "getBotIds", "()Ljava/util/List;", "getTokensUsed", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RankResult {
    public static final int $stable = 8;
    private final List<String> botIds;
    private final int tokensUsed;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RankResult copy$default(RankResult rankResult, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = rankResult.botIds;
        }
        if ((i2 & 2) != 0) {
            i = rankResult.tokensUsed;
        }
        return rankResult.copy(list, i);
    }

    public final List<String> component1() {
        return this.botIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTokensUsed() {
        return this.tokensUsed;
    }

    public final RankResult copy(List<String> botIds, int tokensUsed) {
        Intrinsics.checkNotNullParameter(botIds, "botIds");
        return new RankResult(botIds, tokensUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankResult)) {
            return false;
        }
        RankResult rankResult = (RankResult) other;
        return Intrinsics.areEqual(this.botIds, rankResult.botIds) && this.tokensUsed == rankResult.tokensUsed;
    }

    public int hashCode() {
        return (this.botIds.hashCode() * 31) + Integer.hashCode(this.tokensUsed);
    }

    public String toString() {
        return "RankResult(botIds=" + this.botIds + ", tokensUsed=" + this.tokensUsed + ")";
    }

    public RankResult(List<String> botIds, int tokensUsed) {
        Intrinsics.checkNotNullParameter(botIds, "botIds");
        this.botIds = botIds;
        this.tokensUsed = tokensUsed;
    }

    public final List<String> getBotIds() {
        return this.botIds;
    }

    public final int getTokensUsed() {
        return this.tokensUsed;
    }
}
