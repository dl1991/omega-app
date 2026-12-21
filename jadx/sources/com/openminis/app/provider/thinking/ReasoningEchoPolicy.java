package com.openminis.app.provider.thinking;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingRule.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy;", "", "fieldName", "", "timing", "Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy$Timing;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy$Timing;)V", "getFieldName", "()Ljava/lang/String;", "getTiming", "()Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy$Timing;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Timing", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReasoningEchoPolicy {
    public static final int $stable = 0;
    private final String fieldName;
    private final Timing timing;

    public static /* synthetic */ ReasoningEchoPolicy copy$default(ReasoningEchoPolicy reasoningEchoPolicy, String str, Timing timing, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reasoningEchoPolicy.fieldName;
        }
        if ((i & 2) != 0) {
            timing = reasoningEchoPolicy.timing;
        }
        return reasoningEchoPolicy.copy(str, timing);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFieldName() {
        return this.fieldName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Timing getTiming() {
        return this.timing;
    }

    public final ReasoningEchoPolicy copy(String fieldName, Timing timing) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(timing, "timing");
        return new ReasoningEchoPolicy(fieldName, timing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReasoningEchoPolicy)) {
            return false;
        }
        ReasoningEchoPolicy reasoningEchoPolicy = (ReasoningEchoPolicy) other;
        return Intrinsics.areEqual(this.fieldName, reasoningEchoPolicy.fieldName) && this.timing == reasoningEchoPolicy.timing;
    }

    public int hashCode() {
        return (this.fieldName.hashCode() * 31) + this.timing.hashCode();
    }

    public String toString() {
        return "ReasoningEchoPolicy(fieldName=" + this.fieldName + ", timing=" + this.timing + ")";
    }

    public ReasoningEchoPolicy(String fieldName, Timing timing) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(timing, "timing");
        this.fieldName = fieldName;
        this.timing = timing;
    }

    public final String getFieldName() {
        return this.fieldName;
    }

    public final Timing getTiming() {
        return this.timing;
    }

    /* JADX INFO: compiled from: ThinkingRule.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/thinking/ReasoningEchoPolicy$Timing;", "", "<init>", "(Ljava/lang/String;I)V", "EVERY_TURN", "AFTER_TOOL_USE_ONLY", "NEVER", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Timing {
        EVERY_TURN,
        AFTER_TOOL_USE_ONLY,
        NEVER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Timing> getEntries() {
            return $ENTRIES;
        }
    }
}
