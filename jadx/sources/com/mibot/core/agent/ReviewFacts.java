package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnswerReview.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/agent/ReviewFacts;", "", "acted", "", "outward", "unreadChange", "<init>", "(ZZZ)V", "getActed", "()Z", "getOutward", "getUnreadChange", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReviewFacts {
    private final boolean acted;
    private final boolean outward;
    private final boolean unreadChange;

    public static /* synthetic */ ReviewFacts copy$default(ReviewFacts reviewFacts, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = reviewFacts.acted;
        }
        if ((i & 2) != 0) {
            z2 = reviewFacts.outward;
        }
        if ((i & 4) != 0) {
            z3 = reviewFacts.unreadChange;
        }
        return reviewFacts.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActed() {
        return this.acted;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOutward() {
        return this.outward;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUnreadChange() {
        return this.unreadChange;
    }

    public final ReviewFacts copy(boolean acted, boolean outward, boolean unreadChange) {
        return new ReviewFacts(acted, outward, unreadChange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewFacts)) {
            return false;
        }
        ReviewFacts reviewFacts = (ReviewFacts) other;
        return this.acted == reviewFacts.acted && this.outward == reviewFacts.outward && this.unreadChange == reviewFacts.unreadChange;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.acted) * 31) + Boolean.hashCode(this.outward)) * 31) + Boolean.hashCode(this.unreadChange);
    }

    public String toString() {
        return "ReviewFacts(acted=" + this.acted + ", outward=" + this.outward + ", unreadChange=" + this.unreadChange + ")";
    }

    public ReviewFacts(boolean acted, boolean outward, boolean unreadChange) {
        this.acted = acted;
        this.outward = outward;
        this.unreadChange = unreadChange;
    }

    public final boolean getActed() {
        return this.acted;
    }

    public final boolean getOutward() {
        return this.outward;
    }

    public final boolean getUnreadChange() {
        return this.unreadChange;
    }
}
