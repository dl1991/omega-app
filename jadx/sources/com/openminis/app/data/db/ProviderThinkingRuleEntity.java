package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderThinkingRuleEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/openminis/app/data/db/ProviderThinkingRuleEntity;", "", "id", "", "providerInstanceId", "label", "scopeKind", "scopePattern", "wireFormatJson", "reasoningEchoJson", "sortOrder", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getProviderInstanceId", "getLabel", "getScopeKind", "getScopePattern", "getWireFormatJson", "getReasoningEchoJson", "getSortOrder", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderThinkingRuleEntity {
    public static final int $stable = 0;
    private final String id;
    private final String label;
    private final String providerInstanceId;
    private final String reasoningEchoJson;
    private final String scopeKind;
    private final String scopePattern;
    private final int sortOrder;
    private final String wireFormatJson;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScopeKind() {
        return this.scopeKind;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScopePattern() {
        return this.scopePattern;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWireFormatJson() {
        return this.wireFormatJson;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReasoningEchoJson() {
        return this.reasoningEchoJson;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final ProviderThinkingRuleEntity copy(String id, String providerInstanceId, String label, String scopeKind, String scopePattern, String wireFormatJson, String reasoningEchoJson, int sortOrder) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(providerInstanceId, "providerInstanceId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(scopeKind, "scopeKind");
        return new ProviderThinkingRuleEntity(id, providerInstanceId, label, scopeKind, scopePattern, wireFormatJson, reasoningEchoJson, sortOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderThinkingRuleEntity)) {
            return false;
        }
        ProviderThinkingRuleEntity providerThinkingRuleEntity = (ProviderThinkingRuleEntity) other;
        return Intrinsics.areEqual(this.id, providerThinkingRuleEntity.id) && Intrinsics.areEqual(this.providerInstanceId, providerThinkingRuleEntity.providerInstanceId) && Intrinsics.areEqual(this.label, providerThinkingRuleEntity.label) && Intrinsics.areEqual(this.scopeKind, providerThinkingRuleEntity.scopeKind) && Intrinsics.areEqual(this.scopePattern, providerThinkingRuleEntity.scopePattern) && Intrinsics.areEqual(this.wireFormatJson, providerThinkingRuleEntity.wireFormatJson) && Intrinsics.areEqual(this.reasoningEchoJson, providerThinkingRuleEntity.reasoningEchoJson) && this.sortOrder == providerThinkingRuleEntity.sortOrder;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.providerInstanceId.hashCode()) * 31) + this.label.hashCode()) * 31) + this.scopeKind.hashCode()) * 31) + (this.scopePattern == null ? 0 : this.scopePattern.hashCode())) * 31) + (this.wireFormatJson == null ? 0 : this.wireFormatJson.hashCode())) * 31) + (this.reasoningEchoJson != null ? this.reasoningEchoJson.hashCode() : 0)) * 31) + Integer.hashCode(this.sortOrder);
    }

    public String toString() {
        return "ProviderThinkingRuleEntity(id=" + this.id + ", providerInstanceId=" + this.providerInstanceId + ", label=" + this.label + ", scopeKind=" + this.scopeKind + ", scopePattern=" + this.scopePattern + ", wireFormatJson=" + this.wireFormatJson + ", reasoningEchoJson=" + this.reasoningEchoJson + ", sortOrder=" + this.sortOrder + ")";
    }

    public ProviderThinkingRuleEntity(String id, String providerInstanceId, String label, String scopeKind, String scopePattern, String wireFormatJson, String reasoningEchoJson, int sortOrder) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(providerInstanceId, "providerInstanceId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(scopeKind, "scopeKind");
        this.id = id;
        this.providerInstanceId = providerInstanceId;
        this.label = label;
        this.scopeKind = scopeKind;
        this.scopePattern = scopePattern;
        this.wireFormatJson = wireFormatJson;
        this.reasoningEchoJson = reasoningEchoJson;
        this.sortOrder = sortOrder;
    }

    public /* synthetic */ ProviderThinkingRuleEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? 0 : i);
    }

    public final String getId() {
        return this.id;
    }

    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getScopeKind() {
        return this.scopeKind;
    }

    public final String getScopePattern() {
        return this.scopePattern;
    }

    public final String getWireFormatJson() {
        return this.wireFormatJson;
    }

    public final String getReasoningEchoJson() {
        return this.reasoningEchoJson;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }
}
