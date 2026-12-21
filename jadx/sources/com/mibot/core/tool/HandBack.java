package com.mibot.core.tool;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tools.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003JR\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\tHÖ\u0001J\t\u0010'\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006("}, d2 = {"Lcom/mibot/core/tool/HandBack;", "", "outcome", "Lcom/mibot/core/tool/HandBackOutcome;", "userFinished", "", "durationMs", "", "inputCount", "", "stoppedAt", "", AppsAfterTask.KEY_NOTE, "<init>", "(Lcom/mibot/core/tool/HandBackOutcome;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getOutcome", "()Lcom/mibot/core/tool/HandBackOutcome;", "getUserFinished", "()Z", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInputCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStoppedAt", "()Ljava/lang/String;", "getNote", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/mibot/core/tool/HandBackOutcome;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/mibot/core/tool/HandBack;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HandBack {
    private final Long durationMs;
    private final Integer inputCount;
    private final String note;
    private final HandBackOutcome outcome;
    private final String stoppedAt;
    private final boolean userFinished;

    public static /* synthetic */ HandBack copy$default(HandBack handBack, HandBackOutcome handBackOutcome, boolean z, Long l, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            handBackOutcome = handBack.outcome;
        }
        if ((i & 2) != 0) {
            z = handBack.userFinished;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            l = handBack.durationMs;
        }
        Long l2 = l;
        if ((i & 8) != 0) {
            num = handBack.inputCount;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            str = handBack.stoppedAt;
        }
        String str3 = str;
        if ((i & 32) != 0) {
            str2 = handBack.note;
        }
        return handBack.copy(handBackOutcome, z2, l2, num2, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HandBackOutcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUserFinished() {
        return this.userFinished;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getInputCount() {
        return this.inputCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStoppedAt() {
        return this.stoppedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final HandBack copy(HandBackOutcome outcome, boolean userFinished, Long durationMs, Integer inputCount, String stoppedAt, String note) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new HandBack(outcome, userFinished, durationMs, inputCount, stoppedAt, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandBack)) {
            return false;
        }
        HandBack handBack = (HandBack) other;
        return this.outcome == handBack.outcome && this.userFinished == handBack.userFinished && Intrinsics.areEqual(this.durationMs, handBack.durationMs) && Intrinsics.areEqual(this.inputCount, handBack.inputCount) && Intrinsics.areEqual(this.stoppedAt, handBack.stoppedAt) && Intrinsics.areEqual(this.note, handBack.note);
    }

    public int hashCode() {
        return (((((((((this.outcome.hashCode() * 31) + Boolean.hashCode(this.userFinished)) * 31) + (this.durationMs == null ? 0 : this.durationMs.hashCode())) * 31) + (this.inputCount == null ? 0 : this.inputCount.hashCode())) * 31) + (this.stoppedAt == null ? 0 : this.stoppedAt.hashCode())) * 31) + (this.note != null ? this.note.hashCode() : 0);
    }

    public String toString() {
        return "HandBack(outcome=" + this.outcome + ", userFinished=" + this.userFinished + ", durationMs=" + this.durationMs + ", inputCount=" + this.inputCount + ", stoppedAt=" + this.stoppedAt + ", note=" + this.note + ")";
    }

    public HandBack(HandBackOutcome outcome, boolean userFinished, Long durationMs, Integer inputCount, String stoppedAt, String note) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.outcome = outcome;
        this.userFinished = userFinished;
        this.durationMs = durationMs;
        this.inputCount = inputCount;
        this.stoppedAt = stoppedAt;
        this.note = note;
    }

    public /* synthetic */ HandBack(HandBackOutcome handBackOutcome, boolean z, Long l, Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(handBackOutcome, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2);
    }

    public final HandBackOutcome getOutcome() {
        return this.outcome;
    }

    public final boolean getUserFinished() {
        return this.userFinished;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final Integer getInputCount() {
        return this.inputCount;
    }

    public final String getStoppedAt() {
        return this.stoppedAt;
    }

    public final String getNote() {
        return this.note;
    }
}
