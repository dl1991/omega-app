package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "inputSchema", "Lkotlinx/serialization/json/JsonObject;", "annotations", "Lcom/mibot/core/cap/mcp/McpAnnotations;", "estimatedCostUnits", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lcom/mibot/core/cap/mcp/McpAnnotations;J)V", "getName", "()Ljava/lang/String;", "getDescription", "getInputSchema", "()Lkotlinx/serialization/json/JsonObject;", "getAnnotations", "()Lcom/mibot/core/cap/mcp/McpAnnotations;", "getEstimatedCostUnits", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpToolDescriptor {
    private final McpAnnotations annotations;
    private final String description;
    private final long estimatedCostUnits;
    private final JsonObject inputSchema;
    private final String name;

    public static /* synthetic */ McpToolDescriptor copy$default(McpToolDescriptor mcpToolDescriptor, String str, String str2, JsonObject jsonObject, McpAnnotations mcpAnnotations, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpToolDescriptor.name;
        }
        if ((i & 2) != 0) {
            str2 = mcpToolDescriptor.description;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            jsonObject = mcpToolDescriptor.inputSchema;
        }
        JsonObject jsonObject2 = jsonObject;
        if ((i & 8) != 0) {
            mcpAnnotations = mcpToolDescriptor.annotations;
        }
        McpAnnotations mcpAnnotations2 = mcpAnnotations;
        if ((i & 16) != 0) {
            j = mcpToolDescriptor.estimatedCostUnits;
        }
        return mcpToolDescriptor.copy(str, str3, jsonObject2, mcpAnnotations2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getInputSchema() {
        return this.inputSchema;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final McpAnnotations getAnnotations() {
        return this.annotations;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEstimatedCostUnits() {
        return this.estimatedCostUnits;
    }

    public final McpToolDescriptor copy(String name, String description, JsonObject inputSchema, McpAnnotations annotations, long estimatedCostUnits) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(inputSchema, "inputSchema");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return new McpToolDescriptor(name, description, inputSchema, annotations, estimatedCostUnits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpToolDescriptor)) {
            return false;
        }
        McpToolDescriptor mcpToolDescriptor = (McpToolDescriptor) other;
        return Intrinsics.areEqual(this.name, mcpToolDescriptor.name) && Intrinsics.areEqual(this.description, mcpToolDescriptor.description) && Intrinsics.areEqual(this.inputSchema, mcpToolDescriptor.inputSchema) && Intrinsics.areEqual(this.annotations, mcpToolDescriptor.annotations) && this.estimatedCostUnits == mcpToolDescriptor.estimatedCostUnits;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.inputSchema.hashCode()) * 31) + this.annotations.hashCode()) * 31) + Long.hashCode(this.estimatedCostUnits);
    }

    public String toString() {
        return "McpToolDescriptor(name=" + this.name + ", description=" + this.description + ", inputSchema=" + this.inputSchema + ", annotations=" + this.annotations + ", estimatedCostUnits=" + this.estimatedCostUnits + ")";
    }

    public McpToolDescriptor(String name, String description, JsonObject inputSchema, McpAnnotations annotations, long estimatedCostUnits) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(inputSchema, "inputSchema");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.name = name;
        this.description = description;
        this.inputSchema = inputSchema;
        this.annotations = annotations;
        this.estimatedCostUnits = estimatedCostUnits;
    }

    public /* synthetic */ McpToolDescriptor(String str, String str2, JsonObject jsonObject, McpAnnotations mcpAnnotations, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        McpAnnotations mcpAnnotations2;
        long j2;
        if ((i & 8) == 0) {
            mcpAnnotations2 = mcpAnnotations;
        } else {
            mcpAnnotations2 = new McpAnnotations(null, null, null, 7, null);
        }
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = 0;
        }
        this(str, str2, jsonObject, mcpAnnotations2, j2);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final JsonObject getInputSchema() {
        return this.inputSchema;
    }

    public final McpAnnotations getAnnotations() {
        return this.annotations;
    }

    public final long getEstimatedCostUnits() {
        return this.estimatedCostUnits;
    }
}
