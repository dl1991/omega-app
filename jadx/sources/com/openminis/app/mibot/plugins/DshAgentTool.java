package com.openminis.app.mibot.plugins;

import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.data.model.AgentToolDefinition;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010#J\u008a\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b%\u0010'¨\u00069"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshAgentTool;", "", "agentName", "", "pluginFullName", "slug", "hostTool", "risk", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "jsonStringParams", "", "schemaJson", RootControl.KEY_COMMANDS, "", "timeoutMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshToolRisk;Lcom/openminis/app/data/model/AgentToolDefinition;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "getAgentName", "()Ljava/lang/String;", "getPluginFullName", "getSlug", "getHostTool", "getRisk", "()Lcom/openminis/app/mibot/plugins/DshToolRisk;", "getDefinition", "()Lcom/openminis/app/data/model/AgentToolDefinition;", "getJsonStringParams", "()Ljava/util/Map;", "getSchemaJson", "getCommands", "()Ljava/util/List;", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "isCommand", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshToolRisk;Lcom/openminis/app/data/model/AgentToolDefinition;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lcom/openminis/app/mibot/plugins/DshAgentTool;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DshAgentTool {
    public static final int $stable = 8;
    private final String agentName;
    private final List<String> commands;
    private final AgentToolDefinition definition;
    private final String hostTool;
    private final Map<String, String> jsonStringParams;
    private final String pluginFullName;
    private final DshToolRisk risk;
    private final String schemaJson;
    private final String slug;
    private final Long timeoutMs;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentName() {
        return this.agentName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPluginFullName() {
        return this.pluginFullName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHostTool() {
        return this.hostTool;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DshToolRisk getRisk() {
        return this.risk;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AgentToolDefinition getDefinition() {
        return this.definition;
    }

    public final Map<String, String> component7() {
        return this.jsonStringParams;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSchemaJson() {
        return this.schemaJson;
    }

    public final List<String> component9() {
        return this.commands;
    }

    public final DshAgentTool copy(String agentName, String pluginFullName, String slug, String hostTool, DshToolRisk risk, AgentToolDefinition definition, Map<String, String> jsonStringParams, String schemaJson, List<String> commands, Long timeoutMs) {
        Intrinsics.checkNotNullParameter(agentName, "agentName");
        Intrinsics.checkNotNullParameter(pluginFullName, "pluginFullName");
        Intrinsics.checkNotNullParameter(slug, "slug");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(jsonStringParams, "jsonStringParams");
        Intrinsics.checkNotNullParameter(commands, "commands");
        return new DshAgentTool(agentName, pluginFullName, slug, hostTool, risk, definition, jsonStringParams, schemaJson, commands, timeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DshAgentTool)) {
            return false;
        }
        DshAgentTool dshAgentTool = (DshAgentTool) other;
        return Intrinsics.areEqual(this.agentName, dshAgentTool.agentName) && Intrinsics.areEqual(this.pluginFullName, dshAgentTool.pluginFullName) && Intrinsics.areEqual(this.slug, dshAgentTool.slug) && Intrinsics.areEqual(this.hostTool, dshAgentTool.hostTool) && this.risk == dshAgentTool.risk && Intrinsics.areEqual(this.definition, dshAgentTool.definition) && Intrinsics.areEqual(this.jsonStringParams, dshAgentTool.jsonStringParams) && Intrinsics.areEqual(this.schemaJson, dshAgentTool.schemaJson) && Intrinsics.areEqual(this.commands, dshAgentTool.commands) && Intrinsics.areEqual(this.timeoutMs, dshAgentTool.timeoutMs);
    }

    public int hashCode() {
        return (((((((((((((((((this.agentName.hashCode() * 31) + this.pluginFullName.hashCode()) * 31) + this.slug.hashCode()) * 31) + (this.hostTool == null ? 0 : this.hostTool.hashCode())) * 31) + this.risk.hashCode()) * 31) + this.definition.hashCode()) * 31) + this.jsonStringParams.hashCode()) * 31) + (this.schemaJson == null ? 0 : this.schemaJson.hashCode())) * 31) + this.commands.hashCode()) * 31) + (this.timeoutMs != null ? this.timeoutMs.hashCode() : 0);
    }

    public String toString() {
        return "DshAgentTool(agentName=" + this.agentName + ", pluginFullName=" + this.pluginFullName + ", slug=" + this.slug + ", hostTool=" + this.hostTool + ", risk=" + this.risk + ", definition=" + this.definition + ", jsonStringParams=" + this.jsonStringParams + ", schemaJson=" + this.schemaJson + ", commands=" + this.commands + ", timeoutMs=" + this.timeoutMs + ")";
    }

    public DshAgentTool(String agentName, String pluginFullName, String slug, String hostTool, DshToolRisk risk, AgentToolDefinition definition, Map<String, String> jsonStringParams, String schemaJson, List<String> commands, Long timeoutMs) {
        Intrinsics.checkNotNullParameter(agentName, "agentName");
        Intrinsics.checkNotNullParameter(pluginFullName, "pluginFullName");
        Intrinsics.checkNotNullParameter(slug, "slug");
        Intrinsics.checkNotNullParameter(risk, "risk");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(jsonStringParams, "jsonStringParams");
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.agentName = agentName;
        this.pluginFullName = pluginFullName;
        this.slug = slug;
        this.hostTool = hostTool;
        this.risk = risk;
        this.definition = definition;
        this.jsonStringParams = jsonStringParams;
        this.schemaJson = schemaJson;
        this.commands = commands;
        this.timeoutMs = timeoutMs;
    }

    public /* synthetic */ DshAgentTool(String str, String str2, String str3, String str4, DshToolRisk dshToolRisk, AgentToolDefinition agentToolDefinition, Map map, String str5, List list, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, dshToolRisk, agentToolDefinition, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? CollectionsKt.emptyList() : list, (i & 512) != 0 ? null : l);
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final String getPluginFullName() {
        return this.pluginFullName;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final String getHostTool() {
        return this.hostTool;
    }

    public final DshToolRisk getRisk() {
        return this.risk;
    }

    public final AgentToolDefinition getDefinition() {
        return this.definition;
    }

    public final Map<String, String> getJsonStringParams() {
        return this.jsonStringParams;
    }

    public final String getSchemaJson() {
        return this.schemaJson;
    }

    public final List<String> getCommands() {
        return this.commands;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final boolean isCommand() {
        return this.hostTool == null;
    }
}
