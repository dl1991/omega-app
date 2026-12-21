package com.openminis.app.data.db;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderModelGroupEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003Jn\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\tHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0016\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/openminis/app/data/db/ProviderModelGroupEntity;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "strategy", "fallbackStrategy", "defaultThinkingLevel", "contextLimitTokens", "", "lastContextLimitTokens", "memberEntryIdsJson", "sortOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getName", "getStrategy", "getFallbackStrategy", "getDefaultThinkingLevel", "getContextLimitTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastContextLimitTokens", "getMemberEntryIdsJson", "getSortOrder", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)Lcom/openminis/app/data/db/ProviderModelGroupEntity;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderModelGroupEntity {
    public static final int $stable = 0;
    private final Integer contextLimitTokens;
    private final String defaultThinkingLevel;
    private final String fallbackStrategy;
    private final String id;
    private final Integer lastContextLimitTokens;
    private final String memberEntryIdsJson;
    private final String name;
    private final int sortOrder;
    private final String strategy;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFallbackStrategy() {
        return this.fallbackStrategy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultThinkingLevel() {
        return this.defaultThinkingLevel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getContextLimitTokens() {
        return this.contextLimitTokens;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getLastContextLimitTokens() {
        return this.lastContextLimitTokens;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMemberEntryIdsJson() {
        return this.memberEntryIdsJson;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final ProviderModelGroupEntity copy(String id, String name, String strategy, String fallbackStrategy, String defaultThinkingLevel, Integer contextLimitTokens, Integer lastContextLimitTokens, String memberEntryIdsJson, int sortOrder) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
        Intrinsics.checkNotNullParameter(memberEntryIdsJson, "memberEntryIdsJson");
        return new ProviderModelGroupEntity(id, name, strategy, fallbackStrategy, defaultThinkingLevel, contextLimitTokens, lastContextLimitTokens, memberEntryIdsJson, sortOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderModelGroupEntity)) {
            return false;
        }
        ProviderModelGroupEntity providerModelGroupEntity = (ProviderModelGroupEntity) other;
        return Intrinsics.areEqual(this.id, providerModelGroupEntity.id) && Intrinsics.areEqual(this.name, providerModelGroupEntity.name) && Intrinsics.areEqual(this.strategy, providerModelGroupEntity.strategy) && Intrinsics.areEqual(this.fallbackStrategy, providerModelGroupEntity.fallbackStrategy) && Intrinsics.areEqual(this.defaultThinkingLevel, providerModelGroupEntity.defaultThinkingLevel) && Intrinsics.areEqual(this.contextLimitTokens, providerModelGroupEntity.contextLimitTokens) && Intrinsics.areEqual(this.lastContextLimitTokens, providerModelGroupEntity.lastContextLimitTokens) && Intrinsics.areEqual(this.memberEntryIdsJson, providerModelGroupEntity.memberEntryIdsJson) && this.sortOrder == providerModelGroupEntity.sortOrder;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.fallbackStrategy.hashCode()) * 31) + (this.defaultThinkingLevel == null ? 0 : this.defaultThinkingLevel.hashCode())) * 31) + (this.contextLimitTokens == null ? 0 : this.contextLimitTokens.hashCode())) * 31) + (this.lastContextLimitTokens != null ? this.lastContextLimitTokens.hashCode() : 0)) * 31) + this.memberEntryIdsJson.hashCode()) * 31) + Integer.hashCode(this.sortOrder);
    }

    public String toString() {
        return "ProviderModelGroupEntity(id=" + this.id + ", name=" + this.name + ", strategy=" + this.strategy + ", fallbackStrategy=" + this.fallbackStrategy + ", defaultThinkingLevel=" + this.defaultThinkingLevel + ", contextLimitTokens=" + this.contextLimitTokens + ", lastContextLimitTokens=" + this.lastContextLimitTokens + ", memberEntryIdsJson=" + this.memberEntryIdsJson + ", sortOrder=" + this.sortOrder + ")";
    }

    public ProviderModelGroupEntity(String id, String name, String strategy, String fallbackStrategy, String defaultThinkingLevel, Integer contextLimitTokens, Integer lastContextLimitTokens, String memberEntryIdsJson, int sortOrder) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
        Intrinsics.checkNotNullParameter(memberEntryIdsJson, "memberEntryIdsJson");
        this.id = id;
        this.name = name;
        this.strategy = strategy;
        this.fallbackStrategy = fallbackStrategy;
        this.defaultThinkingLevel = defaultThinkingLevel;
        this.contextLimitTokens = contextLimitTokens;
        this.lastContextLimitTokens = lastContextLimitTokens;
        this.memberEntryIdsJson = memberEntryIdsJson;
        this.sortOrder = sortOrder;
    }

    public /* synthetic */ ProviderModelGroupEntity(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : num2, str6, (i2 & 256) != 0 ? 0 : i);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public final String getFallbackStrategy() {
        return this.fallbackStrategy;
    }

    public final String getDefaultThinkingLevel() {
        return this.defaultThinkingLevel;
    }

    public final Integer getContextLimitTokens() {
        return this.contextLimitTokens;
    }

    public final Integer getLastContextLimitTokens() {
        return this.lastContextLimitTokens;
    }

    public final String getMemberEntryIdsJson() {
        return this.memberEntryIdsJson;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }
}
