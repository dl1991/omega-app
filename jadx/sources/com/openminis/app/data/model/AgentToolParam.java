package com.openminis.app.data.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AgentToolDefinition.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/openminis/app/data/model/AgentToolParam;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "description", "enumValues", "", "schema", "Lcom/openminis/app/data/model/AgentSchemaNode;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/data/model/AgentSchemaNode;)V", "getType", "()Ljava/lang/String;", "getDescription", "getEnumValues", "()Ljava/util/List;", "getSchema", "()Lcom/openminis/app/data/model/AgentSchemaNode;", "toJson", "Lorg/json/JSONObject;", "toGeminiJson", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AgentToolParam {
    public static final int $stable = 8;
    private final String description;
    private final List<String> enumValues;
    private final AgentSchemaNode schema;
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgentToolParam copy$default(AgentToolParam agentToolParam, String str, String str2, List list, AgentSchemaNode agentSchemaNode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = agentToolParam.type;
        }
        if ((i & 2) != 0) {
            str2 = agentToolParam.description;
        }
        if ((i & 4) != 0) {
            list = agentToolParam.enumValues;
        }
        if ((i & 8) != 0) {
            agentSchemaNode = agentToolParam.schema;
        }
        return agentToolParam.copy(str, str2, list, agentSchemaNode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component3() {
        return this.enumValues;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AgentSchemaNode getSchema() {
        return this.schema;
    }

    public final AgentToolParam copy(String type, String description, List<String> enumValues, AgentSchemaNode schema) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(description, "description");
        return new AgentToolParam(type, description, enumValues, schema);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentToolParam)) {
            return false;
        }
        AgentToolParam agentToolParam = (AgentToolParam) other;
        return Intrinsics.areEqual(this.type, agentToolParam.type) && Intrinsics.areEqual(this.description, agentToolParam.description) && Intrinsics.areEqual(this.enumValues, agentToolParam.enumValues) && Intrinsics.areEqual(this.schema, agentToolParam.schema);
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.description.hashCode()) * 31) + (this.enumValues == null ? 0 : this.enumValues.hashCode())) * 31) + (this.schema != null ? this.schema.hashCode() : 0);
    }

    public String toString() {
        return "AgentToolParam(type=" + this.type + ", description=" + this.description + ", enumValues=" + this.enumValues + ", schema=" + this.schema + ")";
    }

    public AgentToolParam(String type, String description, List<String> list, AgentSchemaNode schema) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(description, "description");
        this.type = type;
        this.description = description;
        this.enumValues = list;
        this.schema = schema;
    }

    public /* synthetic */ AgentToolParam(String str, String str2, List list, AgentSchemaNode agentSchemaNode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : agentSchemaNode);
    }

    public final String getType() {
        return this.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<String> getEnumValues() {
        return this.enumValues;
    }

    public final AgentSchemaNode getSchema() {
        return this.schema;
    }

    public final JSONObject toJson() throws JSONException {
        AgentSchemaNode it = this.schema;
        if (it != null) {
            JSONObject $this$toJson_u24lambda_u241_u24lambda_u240 = it.toJsonSchema(false);
            $this$toJson_u24lambda_u241_u24lambda_u240.put("description", this.description);
            return $this$toJson_u24lambda_u241_u24lambda_u240;
        }
        JSONObject $this$toJson_u24lambda_u242 = new JSONObject();
        $this$toJson_u24lambda_u242.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, this.type);
        $this$toJson_u24lambda_u242.put("description", this.description);
        if (this.enumValues != null) {
            $this$toJson_u24lambda_u242.put("enum", new JSONArray((Collection) this.enumValues));
        }
        return $this$toJson_u24lambda_u242;
    }

    public final JSONObject toGeminiJson() throws JSONException {
        AgentSchemaNode it = this.schema;
        if (it != null) {
            JSONObject $this$toGeminiJson_u24lambda_u244_u24lambda_u243 = it.toJsonSchema(true);
            $this$toGeminiJson_u24lambda_u244_u24lambda_u243.put("description", this.description);
            return $this$toGeminiJson_u24lambda_u244_u24lambda_u243;
        }
        JSONObject $this$toGeminiJson_u24lambda_u245 = new JSONObject();
        String upperCase = this.type.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        $this$toGeminiJson_u24lambda_u245.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, upperCase);
        $this$toGeminiJson_u24lambda_u245.put("description", this.description);
        if (this.enumValues != null) {
            $this$toGeminiJson_u24lambda_u245.put("enum", new JSONArray((Collection) this.enumValues));
        }
        return $this$toGeminiJson_u24lambda_u245;
    }
}
