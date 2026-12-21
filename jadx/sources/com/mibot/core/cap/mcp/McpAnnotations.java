package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/mcp/McpAnnotations;", "", "readOnlyHint", "", "destructiveHint", "openWorldHint", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getReadOnlyHint", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDestructiveHint", "getOpenWorldHint", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/mibot/core/cap/mcp/McpAnnotations;", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpAnnotations {
    private final Boolean destructiveHint;
    private final Boolean openWorldHint;
    private final Boolean readOnlyHint;

    public McpAnnotations() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ McpAnnotations copy$default(McpAnnotations mcpAnnotations, Boolean bool, Boolean bool2, Boolean bool3, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = mcpAnnotations.readOnlyHint;
        }
        if ((i & 2) != 0) {
            bool2 = mcpAnnotations.destructiveHint;
        }
        if ((i & 4) != 0) {
            bool3 = mcpAnnotations.openWorldHint;
        }
        return mcpAnnotations.copy(bool, bool2, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getReadOnlyHint() {
        return this.readOnlyHint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getDestructiveHint() {
        return this.destructiveHint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getOpenWorldHint() {
        return this.openWorldHint;
    }

    public final McpAnnotations copy(Boolean readOnlyHint, Boolean destructiveHint, Boolean openWorldHint) {
        return new McpAnnotations(readOnlyHint, destructiveHint, openWorldHint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpAnnotations)) {
            return false;
        }
        McpAnnotations mcpAnnotations = (McpAnnotations) other;
        return Intrinsics.areEqual(this.readOnlyHint, mcpAnnotations.readOnlyHint) && Intrinsics.areEqual(this.destructiveHint, mcpAnnotations.destructiveHint) && Intrinsics.areEqual(this.openWorldHint, mcpAnnotations.openWorldHint);
    }

    public int hashCode() {
        return ((((this.readOnlyHint == null ? 0 : this.readOnlyHint.hashCode()) * 31) + (this.destructiveHint == null ? 0 : this.destructiveHint.hashCode())) * 31) + (this.openWorldHint != null ? this.openWorldHint.hashCode() : 0);
    }

    public String toString() {
        return "McpAnnotations(readOnlyHint=" + this.readOnlyHint + ", destructiveHint=" + this.destructiveHint + ", openWorldHint=" + this.openWorldHint + ")";
    }

    public McpAnnotations(Boolean readOnlyHint, Boolean destructiveHint, Boolean openWorldHint) {
        this.readOnlyHint = readOnlyHint;
        this.destructiveHint = destructiveHint;
        this.openWorldHint = openWorldHint;
    }

    public /* synthetic */ McpAnnotations(Boolean bool, Boolean bool2, Boolean bool3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3);
    }

    public final Boolean getReadOnlyHint() {
        return this.readOnlyHint;
    }

    public final Boolean getDestructiveHint() {
        return this.destructiveHint;
    }

    public final Boolean getOpenWorldHint() {
        return this.openWorldHint;
    }
}
