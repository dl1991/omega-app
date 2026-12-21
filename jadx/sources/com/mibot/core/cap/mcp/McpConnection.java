package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003JV\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\tHÖ\u0001J\t\u0010*\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/mibot/core/cap/mcp/McpConnection;", "", "endpoint", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "resultStore", "Lcom/mibot/core/cap/mcp/McpResultStore;", "maxCostUnits", "", "previewChars", "", "trust", "Lcom/mibot/core/cap/mcp/McpTrust;", "allowedTools", "", "", "<init>", "(Lcom/mibot/core/cap/mcp/McpEndpoint;Lcom/mibot/core/cap/mcp/McpResultStore;Ljava/lang/Long;ILcom/mibot/core/cap/mcp/McpTrust;Ljava/util/Set;)V", "getEndpoint", "()Lcom/mibot/core/cap/mcp/McpEndpoint;", "getResultStore", "()Lcom/mibot/core/cap/mcp/McpResultStore;", "getMaxCostUnits", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPreviewChars", "()I", "getTrust", "()Lcom/mibot/core/cap/mcp/McpTrust;", "getAllowedTools", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/mibot/core/cap/mcp/McpEndpoint;Lcom/mibot/core/cap/mcp/McpResultStore;Ljava/lang/Long;ILcom/mibot/core/cap/mcp/McpTrust;Ljava/util/Set;)Lcom/mibot/core/cap/mcp/McpConnection;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpConnection {
    private final Set<String> allowedTools;
    private final McpEndpoint endpoint;
    private final Long maxCostUnits;
    private final int previewChars;
    private final McpResultStore resultStore;
    private final McpTrust trust;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ McpConnection copy$default(McpConnection mcpConnection, McpEndpoint mcpEndpoint, McpResultStore mcpResultStore, Long l, int i, McpTrust mcpTrust, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mcpEndpoint = mcpConnection.endpoint;
        }
        if ((i2 & 2) != 0) {
            mcpResultStore = mcpConnection.resultStore;
        }
        McpResultStore mcpResultStore2 = mcpResultStore;
        if ((i2 & 4) != 0) {
            l = mcpConnection.maxCostUnits;
        }
        Long l2 = l;
        if ((i2 & 8) != 0) {
            i = mcpConnection.previewChars;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            mcpTrust = mcpConnection.trust;
        }
        McpTrust mcpTrust2 = mcpTrust;
        if ((i2 & 32) != 0) {
            set = mcpConnection.allowedTools;
        }
        return mcpConnection.copy(mcpEndpoint, mcpResultStore2, l2, i3, mcpTrust2, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final McpEndpoint getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final McpResultStore getResultStore() {
        return this.resultStore;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMaxCostUnits() {
        return this.maxCostUnits;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPreviewChars() {
        return this.previewChars;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final McpTrust getTrust() {
        return this.trust;
    }

    public final Set<String> component6() {
        return this.allowedTools;
    }

    public final McpConnection copy(McpEndpoint endpoint, McpResultStore resultStore, Long maxCostUnits, int previewChars, McpTrust trust, Set<String> allowedTools) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(trust, "trust");
        return new McpConnection(endpoint, resultStore, maxCostUnits, previewChars, trust, allowedTools);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpConnection)) {
            return false;
        }
        McpConnection mcpConnection = (McpConnection) other;
        return Intrinsics.areEqual(this.endpoint, mcpConnection.endpoint) && Intrinsics.areEqual(this.resultStore, mcpConnection.resultStore) && Intrinsics.areEqual(this.maxCostUnits, mcpConnection.maxCostUnits) && this.previewChars == mcpConnection.previewChars && this.trust == mcpConnection.trust && Intrinsics.areEqual(this.allowedTools, mcpConnection.allowedTools);
    }

    public int hashCode() {
        return (((((((((this.endpoint.hashCode() * 31) + (this.resultStore == null ? 0 : this.resultStore.hashCode())) * 31) + (this.maxCostUnits == null ? 0 : this.maxCostUnits.hashCode())) * 31) + Integer.hashCode(this.previewChars)) * 31) + this.trust.hashCode()) * 31) + (this.allowedTools != null ? this.allowedTools.hashCode() : 0);
    }

    public String toString() {
        return "McpConnection(endpoint=" + this.endpoint + ", resultStore=" + this.resultStore + ", maxCostUnits=" + this.maxCostUnits + ", previewChars=" + this.previewChars + ", trust=" + this.trust + ", allowedTools=" + this.allowedTools + ")";
    }

    public McpConnection(McpEndpoint endpoint, McpResultStore resultStore, Long maxCostUnits, int previewChars, McpTrust trust, Set<String> set) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(trust, "trust");
        this.endpoint = endpoint;
        this.resultStore = resultStore;
        this.maxCostUnits = maxCostUnits;
        this.previewChars = previewChars;
        this.trust = trust;
        this.allowedTools = set;
        if (this.previewChars > 0 && (this.maxCostUnits == null || this.maxCostUnits.longValue() >= 0)) {
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ McpConnection(McpEndpoint mcpEndpoint, McpResultStore mcpResultStore, Long l, int i, McpTrust mcpTrust, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mcpEndpoint, (i2 & 2) != 0 ? null : mcpResultStore, (i2 & 4) != 0 ? null : l, (i2 & 8) != 0 ? 4000 : i, (i2 & 16) != 0 ? McpTrust.Restricted : mcpTrust, (i2 & 32) == 0 ? set : null);
    }

    public final McpEndpoint getEndpoint() {
        return this.endpoint;
    }

    public final McpResultStore getResultStore() {
        return this.resultStore;
    }

    public final Long getMaxCostUnits() {
        return this.maxCostUnits;
    }

    public final int getPreviewChars() {
        return this.previewChars;
    }

    public final McpTrust getTrust() {
        return this.trust;
    }

    public final Set<String> getAllowedTools() {
        return this.allowedTools;
    }
}
