package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Until;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BatchRunner.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/agent/BatchStep;", "", "tool", "", "argsJson", "until", "Lcom/mibot/core/tool/Until;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/tool/Until;)V", "getTool", "()Ljava/lang/String;", "getArgsJson", "getUntil", "()Lcom/mibot/core/tool/Until;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BatchStep {
    private final String argsJson;
    private final String tool;
    private final Until until;

    public static /* synthetic */ BatchStep copy$default(BatchStep batchStep, String str, String str2, Until until, int i, Object obj) {
        if ((i & 1) != 0) {
            str = batchStep.tool;
        }
        if ((i & 2) != 0) {
            str2 = batchStep.argsJson;
        }
        if ((i & 4) != 0) {
            until = batchStep.until;
        }
        return batchStep.copy(str, str2, until);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArgsJson() {
        return this.argsJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Until getUntil() {
        return this.until;
    }

    public final BatchStep copy(String tool, String argsJson, Until until) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        return new BatchStep(tool, argsJson, until);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchStep)) {
            return false;
        }
        BatchStep batchStep = (BatchStep) other;
        return Intrinsics.areEqual(this.tool, batchStep.tool) && Intrinsics.areEqual(this.argsJson, batchStep.argsJson) && Intrinsics.areEqual(this.until, batchStep.until);
    }

    public int hashCode() {
        return (((this.tool.hashCode() * 31) + this.argsJson.hashCode()) * 31) + (this.until == null ? 0 : this.until.hashCode());
    }

    public String toString() {
        return "BatchStep(tool=" + this.tool + ", argsJson=" + this.argsJson + ", until=" + this.until + ")";
    }

    public BatchStep(String tool, String argsJson, Until until) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        this.tool = tool;
        this.argsJson = argsJson;
        this.until = until;
    }

    public /* synthetic */ BatchStep(String str, String str2, Until until, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : until);
    }

    public final String getArgsJson() {
        return this.argsJson;
    }

    public final String getTool() {
        return this.tool;
    }

    public final Until getUntil() {
        return this.until;
    }
}
