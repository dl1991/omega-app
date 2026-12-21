package com.mibot.core.model;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/model/ToolSpec;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "parametersJsonSchema", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "getParametersJsonSchema", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ToolSpec {
    private final String description;
    private final String name;
    private final String parametersJsonSchema;

    public static /* synthetic */ ToolSpec copy$default(ToolSpec toolSpec, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toolSpec.name;
        }
        if ((i & 2) != 0) {
            str2 = toolSpec.description;
        }
        if ((i & 4) != 0) {
            str3 = toolSpec.parametersJsonSchema;
        }
        return toolSpec.copy(str, str2, str3);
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
    public final String getParametersJsonSchema() {
        return this.parametersJsonSchema;
    }

    public final ToolSpec copy(String name, String description, String parametersJsonSchema) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parametersJsonSchema, "parametersJsonSchema");
        return new ToolSpec(name, description, parametersJsonSchema);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolSpec)) {
            return false;
        }
        ToolSpec toolSpec = (ToolSpec) other;
        return Intrinsics.areEqual(this.name, toolSpec.name) && Intrinsics.areEqual(this.description, toolSpec.description) && Intrinsics.areEqual(this.parametersJsonSchema, toolSpec.parametersJsonSchema);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.parametersJsonSchema.hashCode();
    }

    public String toString() {
        return "ToolSpec(name=" + this.name + ", description=" + this.description + ", parametersJsonSchema=" + this.parametersJsonSchema + ")";
    }

    public ToolSpec(String name, String description, String parametersJsonSchema) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parametersJsonSchema, "parametersJsonSchema");
        this.name = name;
        this.description = description;
        this.parametersJsonSchema = parametersJsonSchema;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParametersJsonSchema() {
        return this.parametersJsonSchema;
    }
}
