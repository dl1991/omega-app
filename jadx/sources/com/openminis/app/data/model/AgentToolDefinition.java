package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AgentToolDefinition.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006'"}, d2 = {"Lcom/openminis/app/data/model/AgentToolDefinition;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "parameters", "", "Lcom/openminis/app/data/model/AgentToolParam;", "required", "", "propertyOrdering", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getDescription", "getParameters", "()Ljava/util/Map;", "getRequired", "()Ljava/util/List;", "getPropertyOrdering", "coerceNestedJsonStrings", "Lorg/json/JSONObject;", "args", "toAnthropicJson", "toGeminiJson", "toOpenAIJson", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AgentToolDefinition {
    public static final int $stable = 8;
    private final String description;
    private final String name;
    private final Map<String, AgentToolParam> parameters;
    private final List<String> propertyOrdering;
    private final List<String> required;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgentToolDefinition copy$default(AgentToolDefinition agentToolDefinition, String str, String str2, Map map, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = agentToolDefinition.name;
        }
        if ((i & 2) != 0) {
            str2 = agentToolDefinition.description;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            map = agentToolDefinition.parameters;
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            list = agentToolDefinition.required;
        }
        List list3 = list;
        if ((i & 16) != 0) {
            list2 = agentToolDefinition.propertyOrdering;
        }
        return agentToolDefinition.copy(str, str3, map2, list3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final Map<String, AgentToolParam> component3() {
        return this.parameters;
    }

    public final List<String> component4() {
        return this.required;
    }

    public final List<String> component5() {
        return this.propertyOrdering;
    }

    public final AgentToolDefinition copy(String name, String description, Map<String, AgentToolParam> parameters, List<String> required, List<String> propertyOrdering) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(required, "required");
        return new AgentToolDefinition(name, description, parameters, required, propertyOrdering);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentToolDefinition)) {
            return false;
        }
        AgentToolDefinition agentToolDefinition = (AgentToolDefinition) other;
        return Intrinsics.areEqual(this.name, agentToolDefinition.name) && Intrinsics.areEqual(this.description, agentToolDefinition.description) && Intrinsics.areEqual(this.parameters, agentToolDefinition.parameters) && Intrinsics.areEqual(this.required, agentToolDefinition.required) && Intrinsics.areEqual(this.propertyOrdering, agentToolDefinition.propertyOrdering);
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.parameters.hashCode()) * 31) + this.required.hashCode()) * 31) + (this.propertyOrdering == null ? 0 : this.propertyOrdering.hashCode());
    }

    public String toString() {
        return "AgentToolDefinition(name=" + this.name + ", description=" + this.description + ", parameters=" + this.parameters + ", required=" + this.required + ", propertyOrdering=" + this.propertyOrdering + ")";
    }

    public AgentToolDefinition(String name, String description, Map<String, AgentToolParam> parameters, List<String> required, List<String> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(required, "required");
        this.name = name;
        this.description = description;
        this.parameters = parameters;
        this.required = required;
        this.propertyOrdering = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AgentToolDefinition(String str, String str2, Map map, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        List list3;
        if ((i & 8) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i & 16) == 0) {
            list3 = list2;
        } else {
            list3 = null;
        }
        this(str, str2, map, listEmptyList, list3);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<String, AgentToolParam> getParameters() {
        return this.parameters;
    }

    public final List<String> getRequired() {
        return this.required;
    }

    public final List<String> getPropertyOrdering() {
        return this.propertyOrdering;
    }

    public final JSONObject coerceNestedJsonStrings(JSONObject args) throws JSONException {
        Object v;
        Object c;
        Intrinsics.checkNotNullParameter(args, "args");
        JSONObject out = null;
        for (Map.Entry<String, AgentToolParam> entry : this.parameters.entrySet()) {
            String key = entry.getKey();
            AgentToolParam p = entry.getValue();
            AgentSchemaNode node = p.getSchema();
            if (node != null && args.has(key) && (c = node.coerce((v = args.opt(key)))) != v) {
                if (out == null) {
                    out = new JSONObject(args.toString());
                }
                out.put(key, c);
            }
        }
        return out == null ? args : out;
    }

    public final JSONObject toAnthropicJson() throws JSONException {
        JSONObject props = new JSONObject();
        for (Map.Entry<String, AgentToolParam> entry : this.parameters.entrySet()) {
            String key = entry.getKey();
            AgentToolParam param = entry.getValue();
            props.put(key, param.toJson());
        }
        JSONObject schema = new JSONObject();
        schema.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        schema.put("properties", props);
        if (!this.required.isEmpty()) {
            schema.put("required", new JSONArray((Collection) this.required));
        }
        JSONObject $this$toAnthropicJson_u24lambda_u241 = new JSONObject();
        $this$toAnthropicJson_u24lambda_u241.put(HintConstants.AUTOFILL_HINT_NAME, this.name);
        $this$toAnthropicJson_u24lambda_u241.put("description", this.description);
        $this$toAnthropicJson_u24lambda_u241.put("input_schema", schema);
        return $this$toAnthropicJson_u24lambda_u241;
    }

    public final JSONObject toGeminiJson() throws JSONException {
        JSONObject props = new JSONObject();
        for (Map.Entry<String, AgentToolParam> entry : this.parameters.entrySet()) {
            String key = entry.getKey();
            AgentToolParam param = entry.getValue();
            props.put(key, param.toGeminiJson());
        }
        JSONObject params = new JSONObject();
        params.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "OBJECT");
        params.put("properties", props);
        if (!this.required.isEmpty()) {
            params.put("required", new JSONArray((Collection) this.required));
        }
        if (this.propertyOrdering != null) {
            params.put("propertyOrdering", new JSONArray((Collection) this.propertyOrdering));
        }
        JSONObject $this$toGeminiJson_u24lambda_u243 = new JSONObject();
        $this$toGeminiJson_u24lambda_u243.put(HintConstants.AUTOFILL_HINT_NAME, this.name);
        $this$toGeminiJson_u24lambda_u243.put("description", this.description);
        $this$toGeminiJson_u24lambda_u243.put("parameters", params);
        return $this$toGeminiJson_u24lambda_u243;
    }

    public final JSONObject toOpenAIJson() throws JSONException {
        JSONObject props = new JSONObject();
        for (Map.Entry<String, AgentToolParam> entry : this.parameters.entrySet()) {
            String key = entry.getKey();
            AgentToolParam param = entry.getValue();
            props.put(key, param.toJson());
        }
        JSONObject params = new JSONObject();
        params.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        params.put("properties", props);
        if (!this.required.isEmpty()) {
            params.put("required", new JSONArray((Collection) this.required));
        }
        JSONObject $this$toOpenAIJson_u24lambda_u246 = new JSONObject();
        $this$toOpenAIJson_u24lambda_u246.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        JSONObject $this$toOpenAIJson_u24lambda_u246_u24lambda_u245 = new JSONObject();
        $this$toOpenAIJson_u24lambda_u246_u24lambda_u245.put(HintConstants.AUTOFILL_HINT_NAME, this.name);
        $this$toOpenAIJson_u24lambda_u246_u24lambda_u245.put("description", this.description);
        $this$toOpenAIJson_u24lambda_u246_u24lambda_u245.put("parameters", params);
        Unit unit = Unit.INSTANCE;
        $this$toOpenAIJson_u24lambda_u246.put("function", $this$toOpenAIJson_u24lambda_u246_u24lambda_u245);
        return $this$toOpenAIJson_u24lambda_u246;
    }
}
