package com.openminis.app.usage;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003Jq\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u000eHÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010 \u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u00063"}, d2 = {"Lcom/openminis/app/usage/UsageGroup;", "", "key", "", "label", "tokens", "Lcom/openminis/app/usage/Tokens;", "hitNum", "", "hitDen", "rawIds", "", "children", "modelCount", "", "providerCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/usage/Tokens;JJLjava/util/List;Ljava/util/List;II)V", "getKey", "()Ljava/lang/String;", "getLabel", "getTokens", "()Lcom/openminis/app/usage/Tokens;", "getHitNum", "()J", "getHitDen", "getRawIds", "()Ljava/util/List;", "getChildren", "getModelCount", "()I", "getProviderCount", "hitRate", "", "getHitRate", "()Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageGroup {
    public static final int $stable = 8;
    private final List<UsageGroup> children;
    private final long hitDen;
    private final long hitNum;
    private final String key;
    private final String label;
    private final int modelCount;
    private final int providerCount;
    private final List<String> rawIds;
    private final Tokens tokens;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Tokens getTokens() {
        return this.tokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getHitNum() {
        return this.hitNum;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getHitDen() {
        return this.hitDen;
    }

    public final List<String> component6() {
        return this.rawIds;
    }

    public final List<UsageGroup> component7() {
        return this.children;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getModelCount() {
        return this.modelCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getProviderCount() {
        return this.providerCount;
    }

    public final UsageGroup copy(String key, String label, Tokens tokens, long hitNum, long hitDen, List<String> rawIds, List<UsageGroup> children, int modelCount, int providerCount) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rawIds, "rawIds");
        Intrinsics.checkNotNullParameter(children, "children");
        return new UsageGroup(key, label, tokens, hitNum, hitDen, rawIds, children, modelCount, providerCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageGroup)) {
            return false;
        }
        UsageGroup usageGroup = (UsageGroup) other;
        return Intrinsics.areEqual(this.key, usageGroup.key) && Intrinsics.areEqual(this.label, usageGroup.label) && Intrinsics.areEqual(this.tokens, usageGroup.tokens) && this.hitNum == usageGroup.hitNum && this.hitDen == usageGroup.hitDen && Intrinsics.areEqual(this.rawIds, usageGroup.rawIds) && Intrinsics.areEqual(this.children, usageGroup.children) && this.modelCount == usageGroup.modelCount && this.providerCount == usageGroup.providerCount;
    }

    public int hashCode() {
        return (((((((((((((((this.key.hashCode() * 31) + (this.label == null ? 0 : this.label.hashCode())) * 31) + this.tokens.hashCode()) * 31) + Long.hashCode(this.hitNum)) * 31) + Long.hashCode(this.hitDen)) * 31) + this.rawIds.hashCode()) * 31) + this.children.hashCode()) * 31) + Integer.hashCode(this.modelCount)) * 31) + Integer.hashCode(this.providerCount);
    }

    public String toString() {
        return "UsageGroup(key=" + this.key + ", label=" + this.label + ", tokens=" + this.tokens + ", hitNum=" + this.hitNum + ", hitDen=" + this.hitDen + ", rawIds=" + this.rawIds + ", children=" + this.children + ", modelCount=" + this.modelCount + ", providerCount=" + this.providerCount + ")";
    }

    public UsageGroup(String key, String label, Tokens tokens, long hitNum, long hitDen, List<String> rawIds, List<UsageGroup> children, int modelCount, int providerCount) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rawIds, "rawIds");
        Intrinsics.checkNotNullParameter(children, "children");
        this.key = key;
        this.label = label;
        this.tokens = tokens;
        this.hitNum = hitNum;
        this.hitDen = hitDen;
        this.rawIds = rawIds;
        this.children = children;
        this.modelCount = modelCount;
        this.providerCount = providerCount;
    }

    public /* synthetic */ UsageGroup(String str, String str2, Tokens tokens, long j, long j2, List list, List list2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, tokens, j, j2, (i3 & 32) != 0 ? CollectionsKt.emptyList() : list, (i3 & 64) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Tokens getTokens() {
        return this.tokens;
    }

    public final long getHitNum() {
        return this.hitNum;
    }

    public final long getHitDen() {
        return this.hitDen;
    }

    public final List<String> getRawIds() {
        return this.rawIds;
    }

    public final List<UsageGroup> getChildren() {
        return this.children;
    }

    public final int getModelCount() {
        return this.modelCount;
    }

    public final int getProviderCount() {
        return this.providerCount;
    }

    public final Double getHitRate() {
        return UsageReportKt.hitRate(this.hitNum, this.hitDen);
    }
}
