package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eHÆ\u0003J°\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\tHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b \u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b%\u0010\u001aR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006>"}, d2 = {"Lcom/mibot/core/model/ListedModel;", "", "id", "", "displayName", "toolCalls", "", "vision", "contextTokens", "", "reasoning", "endpoint", "Lcom/mibot/core/model/ModelEndpoint;", "unsupportedApis", "", "chat", "reasoningEfforts", "thinkingTypes", "protocols", "Lcom/mibot/core/model/ModelProtocol;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/mibot/core/model/ModelEndpoint;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getToolCalls", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVision", "getContextTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReasoning", "getEndpoint", "()Lcom/mibot/core/model/ModelEndpoint;", "getUnsupportedApis", "()Ljava/util/List;", "getChat", "getReasoningEfforts", "getThinkingTypes", "getProtocols", "usable", "getUsable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/mibot/core/model/ModelEndpoint;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/mibot/core/model/ListedModel;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ListedModel {
    private final Boolean chat;
    private final Integer contextTokens;
    private final String displayName;
    private final ModelEndpoint endpoint;
    private final String id;
    private final List<ModelProtocol> protocols;
    private final Boolean reasoning;
    private final List<String> reasoningEfforts;
    private final List<String> thinkingTypes;
    private final Boolean toolCalls;
    private final List<String> unsupportedApis;
    private final Boolean vision;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<String> component10() {
        return this.reasoningEfforts;
    }

    public final List<String> component11() {
        return this.thinkingTypes;
    }

    public final List<ModelProtocol> component12() {
        return this.protocols;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getToolCalls() {
        return this.toolCalls;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getVision() {
        return this.vision;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getContextTokens() {
        return this.contextTokens;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getReasoning() {
        return this.reasoning;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ModelEndpoint getEndpoint() {
        return this.endpoint;
    }

    public final List<String> component8() {
        return this.unsupportedApis;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getChat() {
        return this.chat;
    }

    public final ListedModel copy(String id, String displayName, Boolean toolCalls, Boolean vision, Integer contextTokens, Boolean reasoning, ModelEndpoint endpoint, List<String> unsupportedApis, Boolean chat, List<String> reasoningEfforts, List<String> thinkingTypes, List<? extends ModelProtocol> protocols) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(unsupportedApis, "unsupportedApis");
        return new ListedModel(id, displayName, toolCalls, vision, contextTokens, reasoning, endpoint, unsupportedApis, chat, reasoningEfforts, thinkingTypes, protocols);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListedModel)) {
            return false;
        }
        ListedModel listedModel = (ListedModel) other;
        return Intrinsics.areEqual(this.id, listedModel.id) && Intrinsics.areEqual(this.displayName, listedModel.displayName) && Intrinsics.areEqual(this.toolCalls, listedModel.toolCalls) && Intrinsics.areEqual(this.vision, listedModel.vision) && Intrinsics.areEqual(this.contextTokens, listedModel.contextTokens) && Intrinsics.areEqual(this.reasoning, listedModel.reasoning) && Intrinsics.areEqual(this.endpoint, listedModel.endpoint) && Intrinsics.areEqual(this.unsupportedApis, listedModel.unsupportedApis) && Intrinsics.areEqual(this.chat, listedModel.chat) && Intrinsics.areEqual(this.reasoningEfforts, listedModel.reasoningEfforts) && Intrinsics.areEqual(this.thinkingTypes, listedModel.thinkingTypes) && Intrinsics.areEqual(this.protocols, listedModel.protocols);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + (this.toolCalls == null ? 0 : this.toolCalls.hashCode())) * 31) + (this.vision == null ? 0 : this.vision.hashCode())) * 31) + (this.contextTokens == null ? 0 : this.contextTokens.hashCode())) * 31) + (this.reasoning == null ? 0 : this.reasoning.hashCode())) * 31) + (this.endpoint == null ? 0 : this.endpoint.hashCode())) * 31) + this.unsupportedApis.hashCode()) * 31) + (this.chat == null ? 0 : this.chat.hashCode())) * 31) + (this.reasoningEfforts == null ? 0 : this.reasoningEfforts.hashCode())) * 31) + (this.thinkingTypes == null ? 0 : this.thinkingTypes.hashCode())) * 31) + (this.protocols != null ? this.protocols.hashCode() : 0);
    }

    public String toString() {
        return "ListedModel(id=" + this.id + ", displayName=" + this.displayName + ", toolCalls=" + this.toolCalls + ", vision=" + this.vision + ", contextTokens=" + this.contextTokens + ", reasoning=" + this.reasoning + ", endpoint=" + this.endpoint + ", unsupportedApis=" + this.unsupportedApis + ", chat=" + this.chat + ", reasoningEfforts=" + this.reasoningEfforts + ", thinkingTypes=" + this.thinkingTypes + ", protocols=" + this.protocols + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListedModel(String id, String displayName, Boolean toolCalls, Boolean vision, Integer contextTokens, Boolean reasoning, ModelEndpoint endpoint, List<String> unsupportedApis, Boolean chat, List<String> list, List<String> list2, List<? extends ModelProtocol> list3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(unsupportedApis, "unsupportedApis");
        this.id = id;
        this.displayName = displayName;
        this.toolCalls = toolCalls;
        this.vision = vision;
        this.contextTokens = contextTokens;
        this.reasoning = reasoning;
        this.endpoint = endpoint;
        this.unsupportedApis = unsupportedApis;
        this.chat = chat;
        this.reasoningEfforts = list;
        this.thinkingTypes = list2;
        this.protocols = list3;
    }

    public /* synthetic */ ListedModel(String str, String str2, Boolean bool, Boolean bool2, Integer num, Boolean bool3, ModelEndpoint modelEndpoint, List list, Boolean bool4, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : bool3, (i & 64) != 0 ? null : modelEndpoint, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? null : bool4, (i & 512) != 0 ? null : list2, (i & 1024) != 0 ? null : list3, (i & 2048) == 0 ? list4 : null);
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Boolean getToolCalls() {
        return this.toolCalls;
    }

    public final Boolean getVision() {
        return this.vision;
    }

    public final Integer getContextTokens() {
        return this.contextTokens;
    }

    public final Boolean getReasoning() {
        return this.reasoning;
    }

    public final ModelEndpoint getEndpoint() {
        return this.endpoint;
    }

    public final List<String> getUnsupportedApis() {
        return this.unsupportedApis;
    }

    public final Boolean getChat() {
        return this.chat;
    }

    public final List<String> getReasoningEfforts() {
        return this.reasoningEfforts;
    }

    public final List<String> getThinkingTypes() {
        return this.thinkingTypes;
    }

    public final List<ModelProtocol> getProtocols() {
        return this.protocols;
    }

    public final boolean getUsable() {
        return this.endpoint != null || this.unsupportedApis.isEmpty();
    }
}
