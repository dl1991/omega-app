package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/mcp/McpResult;", "", "text", "", "isError", "", "costUnits", "", "<init>", "(Ljava/lang/String;ZJ)V", "getText", "()Ljava/lang/String;", "()Z", "getCostUnits", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpResult {
    private final long costUnits;
    private final boolean isError;
    private final String text;

    public static /* synthetic */ McpResult copy$default(McpResult mcpResult, String str, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpResult.text;
        }
        if ((i & 2) != 0) {
            z = mcpResult.isError;
        }
        if ((i & 4) != 0) {
            j = mcpResult.costUnits;
        }
        return mcpResult.copy(str, z, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCostUnits() {
        return this.costUnits;
    }

    public final McpResult copy(String text, boolean isError, long costUnits) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new McpResult(text, isError, costUnits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpResult)) {
            return false;
        }
        McpResult mcpResult = (McpResult) other;
        return Intrinsics.areEqual(this.text, mcpResult.text) && this.isError == mcpResult.isError && this.costUnits == mcpResult.costUnits;
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + Boolean.hashCode(this.isError)) * 31) + Long.hashCode(this.costUnits);
    }

    public String toString() {
        return "McpResult(text=" + this.text + ", isError=" + this.isError + ", costUnits=" + this.costUnits + ")";
    }

    public McpResult(String text, boolean isError, long costUnits) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.isError = isError;
        this.costUnits = costUnits;
    }

    public /* synthetic */ McpResult(String str, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0L : j);
    }

    public final long getCostUnits() {
        return this.costUnits;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isError() {
        return this.isError;
    }
}
