package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "arguments", "", "Lcom/mibot/core/cap/mcp/McpPromptArgument;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getDescription", "getArguments", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class McpPromptDescriptor {
    private final List<McpPromptArgument> arguments;
    private final String description;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ McpPromptDescriptor copy$default(McpPromptDescriptor mcpPromptDescriptor, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpPromptDescriptor.name;
        }
        if ((i & 2) != 0) {
            str2 = mcpPromptDescriptor.description;
        }
        if ((i & 4) != 0) {
            list = mcpPromptDescriptor.arguments;
        }
        return mcpPromptDescriptor.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<McpPromptArgument> component3() {
        return this.arguments;
    }

    public final McpPromptDescriptor copy(String name, String description, List<McpPromptArgument> arguments) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new McpPromptDescriptor(name, description, arguments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpPromptDescriptor)) {
            return false;
        }
        McpPromptDescriptor mcpPromptDescriptor = (McpPromptDescriptor) other;
        return Intrinsics.areEqual(this.name, mcpPromptDescriptor.name) && Intrinsics.areEqual(this.description, mcpPromptDescriptor.description) && Intrinsics.areEqual(this.arguments, mcpPromptDescriptor.arguments);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.arguments.hashCode();
    }

    public String toString() {
        return "McpPromptDescriptor(name=" + this.name + ", description=" + this.description + ", arguments=" + this.arguments + ")";
    }

    public McpPromptDescriptor(String name, String description, List<McpPromptArgument> arguments) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.name = name;
        this.description = description;
        this.arguments = arguments;
    }

    public /* synthetic */ McpPromptDescriptor(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<McpPromptArgument> getArguments() {
        return this.arguments;
    }
}
